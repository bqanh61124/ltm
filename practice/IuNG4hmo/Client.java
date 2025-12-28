/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice.IuNG4hmo;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.*;
import java.util.*;

/**
 *
 * @author Admin
 */
public class Client {
    public static void main(String[] args) {
        String host = "203.162.10.109";
        String sCode = "B22DCDT008";
        int port = 2208;
        String qCode = "IuNG4hmo";
        
        try(Socket socket = new Socket(host,port)){
            System.out.println("Connected: "+port);
            
            BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            
            //a. sv
            String request = sCode + ";" + qCode;
            out.write(request);
            out.newLine();
            out.flush();
            
            //b.read
            String statement = in.readLine();
            System.out.println("received: "+ statement);
            
            //c.sort
            String[] words = statement.split(" ");
            Arrays.sort(words, Comparator.comparingInt(String::length));
            String response = String.join(", ", words);
            out.write(response);
            out.newLine();
            System.out.println("sent: "+response);
            out.flush();
        }catch(IOException e){
            System.err.println("IO err: "+ e.getMessage());
        }
    }
}
