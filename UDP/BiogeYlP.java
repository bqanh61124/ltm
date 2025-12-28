/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UDP;

import java.io.IOException;
import java.math.BigInteger;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

/**
 *
 * @author Admin
 */
public class BiogeYlP {
    private static final String host = "203.162.10.109";
    private static final int port = 2207;
    private static final String sCode = "B22DCDT008";
    private static final String qCode = "BiogeYlP";
    private static final int BUFF_SIZE = 1024;
    
    public static void main(String[] args) {
        DatagramSocket clientSocket = null;
        try{
            clientSocket = new DatagramSocket();
            
            //a.sv
            String requestMessage = ";"+ sCode+ ";"+ qCode;
            byte[] requestData = requestMessage.getBytes();
            InetAddress serverAddress = InetAddress.getByName(host);
            DatagramPacket requestPacket = new DatagramPacket(requestData,requestData.length, serverAddress, port);
            clientSocket.send(requestPacket);
            System.out.println("sent: "+ requestMessage);
            
            //b.receive
            byte[] receivedData = new byte[BUFF_SIZE];
            DatagramPacket receivedPacket = new DatagramPacket(receivedData, receivedData.length, serverAddress, port);
            clientSocket.receive(receivedPacket);
            String receivedMessage = new String(receivedPacket.getData(),0, receivedPacket.getLength());
            System.out.println("received: "+ receivedMessage);
            
            //c.sum diff
            String[] parts = receivedMessage.split(";", 3);
            if(parts.length<3){
                System.out.println("invalid");
                return;
            }
            String reqId = parts[0];
            BigInteger one = new BigInteger(parts[1]);
            BigInteger two = new BigInteger(parts[2]);
            
            BigInteger sum = one.add(two);
            BigInteger diff = one.subtract(two);
            
            
            String responseMessage = reqId+";"+sum+ ","+diff;
            byte[] responseData = responseMessage.getBytes();
            DatagramPacket responsePacket = new DatagramPacket(responseData, responseData.length, serverAddress, port);
            clientSocket.send(responsePacket);
            System.out.println("sent: "+ responseMessage);
            
        }catch(SocketException e){
            System.err.println("Socket err: "+ e.getMessage());
        }catch(IOException e){
            System.err.println("IO err: "+ e.getMessage());
        }
    }
}
