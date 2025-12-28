/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UDP;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Collections;

/**
 *
 * @author Admin
 */
public class lVgIaA2b {
    public static final String host = "203.162.10.109";
    public static final int port = 2208;
    public static final String sCode = "B22DCDT008";
    public static final String qCode ="lVgIaA2b";
    public static final int BUFF_SIZE = 1024;
    
    public static void main(String[] args) {
        DatagramSocket clientSocket = null;
        try{
            clientSocket = new DatagramSocket();
            
            //a.sv
            String sendMessage = ";" + sCode + ";" + qCode;
            byte[] sendData = sendMessage.getBytes();
            InetAddress serverAddress = InetAddress.getByName(host);
            DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, serverAddress, port);
            clientSocket.send(sendPacket);
            System.out.println("sent: "+ sendMessage);
            
            //b.receive
            byte[] receiveData = new byte[BUFF_SIZE];
            DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length, serverAddress, port);
            clientSocket.receive(receivePacket);
            String receiveMessage = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("received: "+ receiveMessage);
            
            //c.modify
            String[] parts = receiveMessage.split(";", 2);
            if(parts.length <2){
                System.out.println("invalid");
                return;
            }
            String requestId =parts[0];
            String data = parts[1];
            String modified = modifyData(data);
            String responseMessage = requestId+ ";" + modified;
            byte[] responseData = responseMessage.getBytes();
            DatagramPacket responsePacket = new DatagramPacket(responseData, responseData.length, serverAddress, port);
            clientSocket.send(responsePacket);
            System.out.println("sent: "+ responseMessage);
            
        }catch(SocketException e){
            System.err.println("Socket err: "+ e.getMessage());
        }catch(UnknownHostException e){
            System.err.println("Host err: "+ e.getMessage());
        }catch(IOException e){
            System.err.println("IO err: "+ e.getMessage());
        }
    }
    public static String modifyData(String data){
        String[] words = data.split(" ");
        Arrays.sort(words, Collections.reverseOrder(String.CASE_INSENSITIVE_ORDER));
        String ans = String.join(",", words);
        return ans;
    }
}
