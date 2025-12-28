/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice.XN1Dlgzq;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

/**
 *
 * @author Admin
 */
public class Client {
    public static void main(String[] args) {
        String sCode = "B22DCDT008";
        String qCode = "XN1Dlgzq";
        int port = 2208;
        String host = "203.162.10.109";
        
        try(Socket socket = new Socket(host,port)){
            System.out.println("connected: "+port);
            
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            
            //a.sv
            String request = sCode + ";" + qCode;
            out.write(request);
            out.newLine();
            out.flush();
            
            //b.receive
            String statement = in.readLine();
            System.out.println("received: "+ statement);
            
            //c.modify
            String[] words = statement.split(" ");
            for(int i = 0; i < words.length; i++){
                String rev = reverseWord(words[i]);
                words[i] = encode(rev);
            }
            String response = String.join(" ", words);
            out.write(response);
            out.newLine();
            System.out.println("sent: "+response);
            out.flush();
            
        }catch (IOException e){
            System.out.println("IO err: "+ e.getMessage());
        }
    }
    public static String encode(String word){
        StringBuilder sb = new StringBuilder();
        int cnt = 1;
        for(int i = 1; i <= word.length();i++){
            if(i < word.length() && word.charAt(i) == word.charAt(i-1)){
                cnt++;
            }else{
                sb.append(word.charAt(i-1));
                if(cnt >1){
                sb.append(cnt);
                }
                cnt = 1;
            }  
        }
        return sb.toString();
    }
    public static String reverseWord(String word){
        return new StringBuilder(word).reverse().toString();
    }
}
