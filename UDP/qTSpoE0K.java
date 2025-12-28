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
import javax.swing.plaf.basic.BasicBorders;

/**
 *
 * @author Admin
 */
public class qTSpoE0K {
   private static final String host = "203.162.10.109";
   private static final String sCode = "B22DCDT008";
   private static final String qCode = "qTSpoE0K";
   private static final int port = 2209;
   private static final int BUFF_SIZE= 4096;
    public static void main(String[] args) {
        DatagramSocket clienSocket = null;
        try{
            clienSocket = new DatagramSocket();
            
            //a sv 
            String requestMessage = ";" + sCode + ";" + qCode;
            InetAddress serverAddress = InetAddress.getByName(host);
            byte[] requestData = requestMessage.getBytes();
            DatagramPacket requestPacket = new DatagramPacket(requestData, requestData.length, serverAddress, port);
            clienSocket.send(requestPacket);
            
            //b.reveive
            byte[] receivedData = new byte[BUFF_SIZE];
            DatagramPacket receivedPacket = new DatagramPacket(receivedData, receivedData.length, serverAddress, port);
            clienSocket.receive(receivedPacket);
            int length = receivedPacket.getLength();
            
            String reqID = new String(receivedData, 0,8, "UTF-8");
            System.out.println("reqID: "+ reqID);
            
            ByteArrayInputStream bais = new ByteArrayInputStream(receivedData, 8, length-8);
            ObjectInputStream ois = new ObjectInputStream(bais);
            Customer customer = (Customer) ois.readObject();
            System.out.println("received: "+ customer.getId() + ";"+ customer.getCode()+";"+customer.getName()+";"+ customer.getDayOfBirth());
            
            //name
            String name = customer.getName();
            String fixedName = modifyName(name);
            customer.setName(fixedName);
            //dob
            String dob = customer.getDayOfBirth();
            String fixedDOB = modifyDOB(dob);
            customer.setDayOfBirth(fixedDOB);
            //username
            String userName = modifyUserName(name);
            customer.setUserName(userName);
            System.out.println(customer.getName()+";"+customer.getDayOfBirth()+";"+customer.getUserName());
            
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);
            oos.writeObject(customer);
            oos.flush();
            byte[] objBytes = baos.toByteArray();
            byte[] responseData = new byte[8+ objBytes.length];
            System.arraycopy(reqID.getBytes("UTF-8"), 0, responseData, 0, 8);
            System.arraycopy(objBytes, 0, responseData, 8, objBytes.length);
            DatagramPacket responsePacket = new DatagramPacket(responseData, responseData.length, serverAddress, port);
            clienSocket.send(responsePacket);
            System.out.println("sent: " + customer.getName()+";"+customer.getDayOfBirth()+";"+customer.getUserName());
            
        }catch(SocketException e){
            System.err.println("Socket err: "+ e.getMessage());
        }catch(UnknownHostException e){
            System.err.println("Host err: "+ e.getMessage());
        }catch(IOException e){
            System.err.println("IO err: "+ e.getMessage());
        }catch(ClassNotFoundException e){
            System.err.println("Class err: "+e.getMessage());
        }
    }
    private static String modifyName(String s){
        String[] words = s.split(" ");
        StringBuilder sb = new StringBuilder();
        sb.append(words[words.length-1].toUpperCase());
        sb.append(", ");
        for(int i = 0; i< words.length-1; i++){
            sb.append(words[i].substring(0, 1).toUpperCase())
              .append(words[i].substring(1).toLowerCase())
              .append(" ");
        }
        return sb.toString().trim();
    }
    
    private static String modifyDOB(String s){
        String[] parts = s.split("-");
        String m = parts[0];
        String d = parts[1];
        String y = parts[2];
        StringBuilder sb = new StringBuilder();
        sb.append(d);
        sb.append("/");
        sb.append(m);
        sb.append("/");
        sb.append(y);
        return sb.toString();
    }
    
    private static String modifyUserName(String s){
        String[] words = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i< words.length-1;i++){
            sb.append(Character.toLowerCase(words[i].charAt(0)));
        }
        sb.append(words[words.length-1].toLowerCase());
        return sb.toString();
    }
}
