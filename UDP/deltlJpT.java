/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UDP;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;

/**
 *
 * @author Admin
 */
public class deltlJpT {
    public static final String host = "203.162.10.109";
    public static final String sCode = "B22DCDT008";
    public static final String qCode = "deltlJpT";
    public static final int port = 2209;
    private static final int BUFF_SIZE = 4096;
    
    public static void main(String[] args) {
        DatagramSocket clientSocket = null;
        try{
            clientSocket = new DatagramSocket();
            
            //a.sv
            String sendMessage = ";"+sCode+";"+qCode;
            InetAddress serverAddress = InetAddress.getByName(host);
            byte[] sendData = sendMessage.getBytes();
            DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, serverAddress, port);
            clientSocket.send(sendPacket);
            System.out.println("send: "+ sendMessage);
            
            //b receive
            byte[] receivedData = new byte[BUFF_SIZE];
            DatagramPacket receivedPacket = new DatagramPacket(receivedData, receivedData.length, serverAddress, port);
            clientSocket.receive(receivedPacket);
            int length = receivedPacket.getLength();
            
            //reqID
            String reqID = new String(receivedData,0,8,"UTF-8");
            System.out.println("received reqID: "+ reqID);
            
            //product
            ByteArrayInputStream bais = new ByteArrayInputStream(receivedData, 8, length-8);
            ObjectInputStream ois = new ObjectInputStream(bais);
            Product product = (Product) ois.readObject();
            System.out.println("received: "+ product.getId()+ product.getCode()+ product.getName()+ product.getQuantity());
            
            //fix name
            String name = product.getName();
            String[] words = name.split(" ");
            if(words.length >1){
                String tmp = words[0];
                words[0] = words[words.length-1];
                words[words.length-1] = tmp;
            }
            String fixedName = String.join(" ", words);
            product.setName(fixedName);
            
            //fix quantity
            String quantity = Integer.toString(product.getQuantity());
            String revQuantity = new StringBuilder(quantity).reverse().toString();
            int fixedQuantity = Integer.parseInt(revQuantity);
            product.setQuantity(fixedQuantity);
            
            //serialize
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);
            oos.writeObject(product);
            oos.flush();
            byte[] objBytes = baos.toByteArray();
            
            byte[] responseData = new byte[8 + objBytes.length];
            System.arraycopy(reqID.getBytes("UTF-8"), 0, responseData, 0, 8);
            System.arraycopy(objBytes, 0, responseData, 8, objBytes.length);
            
            DatagramPacket responsePacket = new DatagramPacket(responseData, responseData.length, serverAddress, port);
            clientSocket.send(responsePacket);
            System.out.println("send: " + product.getName()+ product.getQuantity());
            
            
           
            
        }catch(Exception e){
           e.printStackTrace();
        }
    }
    
}
