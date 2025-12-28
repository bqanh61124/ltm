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

/**
 *
 * @author Admin
 */
public class st0SBoi7 {
    public static final String host = "203.162.10.109";
    public static final String sCode = "B22DCDT008";
    public static final String qCode = "st0SBoi7";
    public static final int port = 2209;
    public static final int BUFF_SIZE = 4069;
    
    public static void main(String[] args) {
        DatagramSocket clientSocket = null;
        try{
            clientSocket = new DatagramSocket();
            
            //a.sv
            String requestMessage = ";" + sCode + ";" + qCode;
            InetAddress serverAddress = InetAddress.getByName(host);
            byte[] requestData = requestMessage.getBytes();
            DatagramPacket requestPacket = new DatagramPacket(requestData, requestData.length, serverAddress, port);
            clientSocket.send(requestPacket);
            System.out.println("sent: "+ requestMessage);
            
            //b.receive
            byte[] receivedData = new byte[BUFF_SIZE];
            DatagramPacket receivedPacket = new DatagramPacket(receivedData, receivedData.length, serverAddress, port);
            clientSocket.receive(receivedPacket);
            int length = receivedPacket.getLength();
            
            String reqId = new String(receivedData,0,8, "UTF-8");
            System.out.println("received reqID: "+ reqId);
            
            ByteArrayInputStream bais = new ByteArrayInputStream(receivedData, 8, length-8);
            ObjectInputStream ois = new ObjectInputStream(bais);
            Student  student = (Student) ois.readObject();
            System.out.println("received: "+ student.getId()+";" + student.getCode()+";"+ student.getName()+";" + student.getEmail());
            
            //fix name
            String name = student.getName();
            String fixedName = modifyName(name);
            student.setName(fixedName);
            //fix email
            String fixedEmail = modifyEmail(name);
            student.setEmail(fixedEmail);
            //send
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);
            oos.writeObject(student);
            oos.flush();
            byte[] objBytes = baos.toByteArray();
            
            byte[]responseData = new byte[8 + objBytes.length];
            System.arraycopy(reqId.getBytes("UTF-8"), 0, responseData, 0, 8);
            System.arraycopy(objBytes, 0,responseData,8 ,  objBytes.length);
            
            DatagramPacket responsePacket = new DatagramPacket(responseData, responseData.length, serverAddress, port);
            clientSocket.send(responsePacket);
            System.out.println("sent: "+ student.getName() + ";"+ student.getEmail());
            
        }catch(SocketException e){
            System.err.println("Socket err: "+ e.getMessage());
        }catch(IOException e){
            System.err.println("IO err: "+ e.getMessage());
        }catch(ClassNotFoundException e){
            System.err.println("Class not found: "+ e.getMessage());
        }
    }
    private static String modifyName(String s){
        if(s == null || s.isEmpty()){
            return s;
        } 
        String[] words = s.split(" ");
            StringBuilder sb = new StringBuilder();
            for(String word: words){
                if(!word.isEmpty()){
                    sb.append(word.substring(0, 1).toUpperCase())
                      .append(word.substring(1).toLowerCase())
                      .append(" ");
                }
            }
            return sb.toString().trim();
    }
    private static String modifyEmail(String s){
         if(s == null || s.trim().isEmpty()){
            return s;
        } 
        String[] words = s.split("\\s+");
        StringBuilder sb = new StringBuilder();
        sb.append(words[words.length-1].toLowerCase());
        for(int i = 0; i<words.length-1; i++){
            sb.append(Character.toLowerCase(words[i].charAt(0)));
        }
        sb.append("@ptit.edu.vn");
        return sb.toString();
    }
}
