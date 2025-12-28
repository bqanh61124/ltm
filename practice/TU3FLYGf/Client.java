/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice.TU3FLYGf;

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
        String qCode = "TU3FLYGf";
        int port = 2207;
        String host = "203.162.10.109";
        
        try(Socket socket = new Socket(host,port)){
            System.out.println("connected: "+port);
            
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            DataInputStream in = new DataInputStream(socket.getInputStream());
            
            //a.sv
            String req = sCode + ";" + qCode;
            out.writeUTF(req);
            System.out.println("sent: " + req);
            out.flush();
            
            //b.receive
            int a = in.readInt();
            int b = in.readInt();
            System.out.println("received: a = "+ a + " b = " +b);
            
            //c.sum product
            int sum = a+b;
            int product = a*b;
            out.writeInt(sum);
            out.writeInt(product);
            out.flush();
            System.out.println("sent: " + sum + " " + product);
        }catch(IOException e){
            System.err.println("IO err: "+ e.getMessage());
        }
    }
}
