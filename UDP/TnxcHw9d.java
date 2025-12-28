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
import java.util.Arrays;

/**
 *
 * @author Admin
 */
public class TnxcHw9d {
    public static final String host = "203.162.10.109";
    public static final int port = 2207;
    public static final String sCode = "B22DCDT008";
    public static final String qCode = "TnxcHw9d";
    public static final int BUFF_SIZE = 1024;
    
    public static void main(String[] args) {
        DatagramSocket clientSocket = null;
        try{
            clientSocket = new DatagramSocket();
            
            //a.sv
            String requestMessage = ";" + sCode + ";" + qCode;
            byte[] requestData = requestMessage.getBytes();
            InetAddress serverAddress = InetAddress.getByName(host);
            DatagramPacket requestPacket = new DatagramPacket(requestData, requestData.length, serverAddress, port);
            clientSocket.send(requestPacket);
            System.out.println("sent: " + requestMessage);
            
            //b.receive
            byte[] receivedData = new byte[BUFF_SIZE];
            DatagramPacket receivedPacket = new DatagramPacket(receivedData, receivedData.length, serverAddress, port);
            clientSocket.receive(receivedPacket);
            String receivedMessage = new String(receivedPacket.getData(),0, receivedPacket.getLength());
            System.out.println("received: "+ receivedMessage);
            
            //c. minmax
            String[] parts = receivedMessage.split(";",2);
            if(parts.length<2){
                System.out.println("Invalid");
                return;
            }
            String reqID = parts[0];
            String[] numStrings = parts[1].split(",");
            int[] numbers = new int[numStrings.length];
            for(int i = 0; i < numStrings.length;i++){
                numbers[i] = Integer.parseInt(numStrings[i].trim());
            }
            Arrays.sort(numbers);
            int min = numbers[1];
            int max = numbers[numbers.length-2];
            
            //d. send
            String responseMessage = reqID+";"+max+","+min;
            byte[] responseData = responseMessage.getBytes();
            DatagramPacket responsePacket = new DatagramPacket(responseData, responseData.length, serverAddress, port);
            clientSocket.send(responsePacket);
            System.out.println("sent: "+ responseMessage);
            
            
        } catch(SocketException e){
            System.err.println("Socket err: "+ e.getMessage());
        }catch (IOException e){
            System.err.println("IO err: "+ e.getMessage());
        }
    }
}
