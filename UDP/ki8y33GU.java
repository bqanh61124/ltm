/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UDP;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

/**
 *
 * @author Admin
 */
public class ki8y33GU {
    private static final String host = "203.162.10.109";
    private static final int port = 2208;
    private static final String sCode = "B22DCDT008";
    private static final String qCode = "ki8y33GU";
    private static final int BUFF_SIZE = 1024;
    
    public static void main(String[] args) {
        DatagramSocket clientSocket = null;
        try{
            clientSocket = new DatagramSocket();
            
            //a sv
            String sendMessage = ";" +sCode + ";" + qCode;
            byte[] sendData = sendMessage.getBytes();
            //server
            InetAddress serveAddress = InetAddress.getByName(host);
            //tao packet
            DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, serveAddress, port);
            //send
            clientSocket.send(sendPacket);
            System.out.println("sent: "+ sendMessage);
            
            //b receive
            byte[] receiveData = new byte[BUFF_SIZE];
            DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length, serveAddress, port);
            clientSocket.receive(receivePacket);
            String receivedMessage = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("received:" + receivedMessage);
            
            //c reqestID + data
            String[] parts = receivedMessage.split(";",2);
            if(parts.length <2){
                System.out.println("err");
                return;
            }
            String requestId = parts[0];
            String data = parts[1];
            
            String modified = modifyData(data);
            
            String responseMessage = requestId + ";" + modified;
            byte[] responseData = responseMessage.getBytes();
            
            DatagramPacket responePacket = new DatagramPacket(responseData, responseData.length, serveAddress, port);
            
            clientSocket.send(responePacket);
            System.out.println("sent: "+ responseMessage);
            
        } catch(SocketException e){
            System.err.println("Socket err:" + e.getMessage());
        } catch(IOException e){
            System.err.println("IO err: "+ e.getMessage());
                
        }
    }
    private static String modifyData(String s){
        if(s == null || s.isEmpty()){
            return s;
        }
        String[] words = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for(String word : words){
            if(!word.isEmpty()){
                sb.append(word.substring(0, 1).toUpperCase())
                  .append(word.substring(1).toLowerCase())
                  .append(" ");    
            }
        }
        return sb.toString().trim();
    }
}
