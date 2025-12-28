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
import java.net.UnknownHostException;
import java.util.Arrays;

/**
 *
 * @author Admin
 */
public class EiaRLBdS {
    public static final String host = "203.162.10.109";
    public static final int port = 2207;
    public static final String sCode = "B22DCDT008";
    public static final String qCode = "EiaRLBdS";
    public static final int BUFF_SIZE = 1024;
    
    public static void main(String[] args) {
        DatagramSocket clienSocket = null;
        try{
            clienSocket = new DatagramSocket();
            
            //a.sv
            String sendMessage = ";" + sCode + ";" + qCode;
            byte[] sendData = sendMessage.getBytes();
            InetAddress serverAddress = InetAddress.getByName(host);
            DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, serverAddress, port);
            clienSocket.send(sendPacket);
            System.out.println("sent: "+ sendMessage);
            
            //b.receive
            byte[] receiveData = new byte[BUFF_SIZE];
            DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length, serverAddress, port);
            clienSocket.receive(receivePacket);
            String receiveMessage = new String(receivePacket.getData(),0,receivePacket.getLength());
            System.out.println("received: "+ receiveMessage);
            
            //c find min max
            String[] parts = receiveMessage.split(";", 2);
            if(parts.length<2){
                System.out.println("Invalid");
                return;
            }
            String requestId= parts[0];
            String[] numStrings = parts[1].split(",");
            int[] numbers = Arrays.stream(numStrings)
                                   .mapToInt(Integer::parseInt)
                                   .toArray();
            int max = Arrays.stream(numbers).max().getAsInt();
            int min = Arrays.stream(numbers).min().getAsInt();
            
            String responseMessage = requestId+";"+max+"," +min;
            byte[] responseData = responseMessage.getBytes();
            DatagramPacket responsePacket = new DatagramPacket(responseData, responseData.length, serverAddress, port);
            clienSocket.send(responsePacket);
            System.out.println("sent: "+ responseMessage);
            
        }catch(SocketException e){
            System.err.println("socket err:" + e.getMessage());
        }catch(UnknownHostException e){
            System.err.println("Host err: " + e.getMessage());
        } catch(IOException e){
            System.err.println("IO err: "+ e.getMessage());
        }
    }
}
