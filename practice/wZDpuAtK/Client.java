/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice.wZDpuAtK;

/**
 *
 * @author Admin
 */
import java.io.*;
import java.net.*;
import java.math.*;
import java.util.*;
public class Client {
    public static void main(String[] args) {
        String host = "203.162.10.109";
        int port = 2206;
        String sCode = "B22DCDT008";
        String qCode = "wZDpuAtK";
        
        try( Socket socket = new Socket(host,port)){
            System.out.println("Connected: "+port);
            
            OutputStream out = socket.getOutputStream();
            InputStream in = socket.getInputStream();
            
            //a. ma sv
            String request = sCode + ";" + qCode + "\n";
            out.write(request.getBytes("UTF-8"));
            out.flush();
            
            //b.read
            byte[] buffer = new byte[1024];
            int bytesRead;
            StringBuilder sb = new StringBuilder();
            while((bytesRead = in.read(buffer)) != -1){
                sb.append(new String(buffer, 0,bytesRead, "UTF-8"));
                if(sb.indexOf("\n") != -1 || bytesRead < buffer.length) break;
            }
            String numbers = sb.toString().trim();
            System.out.println("received: " +numbers);
            
            //c.sum
            String[] numList = numbers.split("\\,");
            long sum = 0;
            for(String num : numList){
                long number = Long.parseLong(num.trim());
                if(prime(number)){
                    sum += number;
                }
            }
            String respone = String.valueOf(sum)+ "\n";
            out.write(respone.getBytes("UTF-8"));
            System.out.println("Sent:" + respone);
            out.flush();
        } catch(IOException e){
            System.err.println("IO err: "+ e.getMessage());
        }
    }
    public static boolean prime(long n){
        if(n <= 1) return false;
        for(long i = 2; i < Math.sqrt(n); i++){
            if (n % i ==0){
                return false;
            }
        }
        return true;
    }
}
