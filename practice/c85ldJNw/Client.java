/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice.c85ldJNw;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

/**
 *
 * @author Admin
 */
public class Client {
    public static void main(String[] args) {
        String sCode = "B22DCDT008";
        String qCode = "c85ldJNw";
        int port = 2207;
        String host = "203.162.10.109";
        
        try(Socket socket = new Socket(host,port)) {
            System.out.println("connected: "+ port);
            
            DataInputStream  in = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            
            //a. sv
            String req = sCode +";"+ qCode;
            out.writeUTF(req);
            out.flush();
            System.out.println("sent: "+ req);
            
            //b.recerive
            int k = in.readInt();
            String numbers = in.readUTF();
            System.out.println("received: " +k);
            System.out.println("received: "+ numbers);
            
            //c.split
            String[] splited = numbers.split(",");
            int n = splited.length;
            
            for(int i = 0; i < n; i+=k){
                int left = i;
                int right = Math.min(i+k-1, n-1);
                while(left<right){
                    String tmp = splited[left];
                    splited[left] = splited[right];
                    splited[right] = tmp;
                    left++;
                    right--;
                }
            }
            String res = String.join(",", splited);
            out.writeUTF(res);
            out.flush();
            System.out.println("sent: "+ res);
            
        } catch (IOException e) {
            System.err.println("IO err: " +e.getMessage());
        }
    }
}
