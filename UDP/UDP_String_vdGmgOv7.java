/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UDP;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author Admin
 */
public class UDP_String_vdGmgOv7 {
    public static final String host = "203.162.10.109";
    public static final int port = 2208;
    public static final String sCode = "B22DCDT008";
    public static final String qCode = "vdGmgOv7";
    public static final int BUFF_SIZE = 1024;
    
    public static void main(String[] args) {
        DatagramSocket clientSocket = null;
        try {
            clientSocket = new DatagramSocket();
            
            String reqMess = ";" + sCode +";" +qCode;
            InetAddress address = InetAddress.getByName(host);
            byte[] reqData = reqMess.getBytes();
            DatagramPacket reqPacket = new DatagramPacket(reqData, reqData.length, address, port);
            clientSocket.send(reqPacket);
            System.out.println("sent: "+ reqMess);
            
            byte[] revData = new byte[BUFF_SIZE];
            DatagramPacket revPacket = new DatagramPacket(revData, revData.length, address, port);
            clientSocket.receive(revPacket);
            String revMess =  new String(revPacket.getData(),0, revPacket.getLength());
            System.out.println("reiceived: "+ revMess);
            
            String[] parts = revMess.split(";");
            String reqId = parts[0];
            String s1 = parts[1];
            String s2 = parts[2];
            String ans = remove(s1, s2);
            
            String resMess = reqId+";"+ans;
            byte[] resData = resMess.getBytes();
            DatagramPacket resPacket = new DatagramPacket(resData, resData.length, address, port);
            clientSocket.send(resPacket);
            System.out.println("sent: "+ resMess);
            
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static String remove(String s1, String s2){
        Set<Character> set = new HashSet<>();
        for(char c : s2.toCharArray()){
            set.add(c);
        }
        StringBuilder sb = new StringBuilder();
        for(char c: s1.toCharArray()){
            if(!set.contains(c)){
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
