/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TCP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;

import java.net.Socket;

/**
 *
 * @author Admin
 */
public class TCP_Character_xKzjZoKU {
    public static void main(String[] args) {
        String host = "203.162.10.109";
        int port = 2206;
        String sCode = "B22DCDT008";
        String qCode = "xKzjZoKU";
        
        try {
            Socket socket = new Socket(host, port);
            System.out.println("connected: "+ port);
            
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            
            String req = sCode+";"+ qCode;
            out.write(req);
            out.newLine();
            out.flush();
            
            String rev = in.readLine();
            System.out.println("received: "+ rev);
            
            String[] domains = rev.split(", ");
            StringBuilder sb = new StringBuilder();
            for(String s : domains){
                if (s.endsWith(".edu")){
                    if(sb.length() > 0){
                        sb.append(", ");
                    }
                    sb.append(s);
                }
            }
            
            out.write(sb.toString());
            out.newLine();
            out.flush();
            System.out.println("sent: "+ sb.toString());
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
