/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice.F7gEFglX;

/**
 *
 * @author Admin
 */
import java.io.*;
import java.net.*;
import java.util.*;
public class Client {
    public static void main(String[] args) {
        String host = "203.162.10.109";
        int port = 2206;
        String sCode = "B22DCDT008";
        String qCode = "F7gEFglX";
        
        try(Socket socket = new Socket(host,port)){
            System.out.println("Connected: " +port);
            
            OutputStream out = socket.getOutputStream();
            InputStream in = socket.getInputStream();
            
            //a.sv
            String request = sCode + ";" + qCode + "\n";
            out.write(request.getBytes("UTF-8"));
            out.flush();
            
            //b.receive
            byte[] buffer = new byte[1024];
            int bytesRead;
            StringBuilder sb = new StringBuilder();
            while((bytesRead = in.read(buffer)) != -1){
                sb.append(new String(buffer,0,bytesRead,"UTF-8"));
                if(sb.indexOf("\n") != -1 || bytesRead < buffer.length) break;
            }
            String numbers = sb.toString().trim();
            System.out.println("received: "+numbers);
            
            //c.get sum, return two number
            String[] numList = numbers.split(",");
            int[] numInt = new int[numList.length];
            for(int i = 0; i < numList.length;i++){
                numInt[i] = Integer.parseInt(numList[i].trim());
            }
            double sum = 0;
            for(int number : numInt){
                sum += number;
            }
            double avg = (sum /numInt.length) * 2;
            System.out.println("avg: "+avg);
            
            int minDiff = Integer.MAX_VALUE;
            int num1 = 0, num2 = 0;
            for(int i = 0; i < numInt.length;i++){
                for(int j = i+1; j < numInt.length;j++){
                    int currentSum = numInt[i] + numInt[j];
                    int diff = Math.abs(currentSum- (int)avg);
                    if(diff < minDiff){
                        minDiff = diff;
                        num1 = Math.min(numInt[i], numInt[j]);
                        num2 = Math.max(numInt[i], numInt[j]);
                    }
                }
            }
            String response = num1 + "," + num2 + "\n";
            out.write(response.getBytes("UTF-8"));
            System.out.println("num1: "+ num1);
            System.out.println("num2: "+num2);
            out.flush();
            
        }catch(IOException e){
            System.err.println("IO err" + e.getMessage());
        }
    }
}
