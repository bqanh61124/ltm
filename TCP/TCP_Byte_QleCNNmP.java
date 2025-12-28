/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TCP;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;

import java.net.Socket;

/**
 *
 * @author Admin
 */
public class TCP_Byte_QleCNNmP {
    public static void main(String[] args) {
        String host = "203.162.10.109";
        int port = 2206;
        String sCode = "B22DCDT008";
        String qCode = "QleCNNmP";
        
        try {
            Socket socket = new Socket(host, port);
            System.out.println("connected: "+ port);
            
            InputStream in = socket.getInputStream();
            OutputStream out = socket.getOutputStream();
            
            String req = sCode + ";"+ qCode;
            out.write(req.getBytes());
            out.flush();
            System.out.println("sent: "+ req);
            
            byte[] buffer = new byte[1024];
            int bytesRead = in.read(buffer);
            String numbers = new String(buffer, 0, bytesRead, "UTF-8").trim();
            int n = Integer.parseInt(numbers);
            System.out.println("Received n = " + n); 
            
            String ans = numMod(n);
            out.write(ans.getBytes());
            out.flush();
            System.out.println("sent: "+ ans);
            socket.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static String numMod(int n){
        StringBuilder sb = new StringBuilder();
        int cnt = 0;
        while(true){
            sb.append(n).append(" ");
            cnt++;
            if(n ==1 ) break;
            if(n %2 == 0){
                n /= 2;
            }
            else n = 3* n+1;
        }
        return sb.toString().trim() + "; " + cnt;
    }
}
