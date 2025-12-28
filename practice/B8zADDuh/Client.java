/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice.B8zADDuh;

import java.net.*;
import java.io.*;

/**
 *
 * @author Admin
 */
public class Client {
    public static void main(String[] args) {
        String host = "203.162.10.109";
        int port = 2208;
        String sCode = "B22DCDT008";
        String qCode = "B8zADDuh";
        
        try (Socket socket = new Socket(host,port)){
            socket.setSoTimeout(5000);
            System.out.println("Connected: "+port);
            
            BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            
            //a. Gui chuoi
            String request = sCode + ";" + qCode;
            out.write(request);
            out.newLine();
            out.flush();
            
            //b. nhan chuoi
            String domains = in.readLine();
            System.out.println("Received: " + domains);
            
            //c. edu
            String[] domainList = domains.split(", ");
            StringBuilder eduDomains = new StringBuilder();
            for(String domain : domainList){
                if(domain.endsWith(".edu")){
                    if(eduDomains.length() > 0){
                        eduDomains.append(", ");
                    }
                    eduDomains.append(domain);
                }
            }
            out.write(eduDomains.toString());
            out.newLine();
            System.out.println("sent: "+ eduDomains);
            out.flush();
        //d. close
        } catch(SocketTimeoutException e){
            System.err.println("Timeout: " + e.getMessage());
        } catch (IOException e){
            System.err.println("I/O error: " +e.getMessage());
        }
    }
}
