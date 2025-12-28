/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TCP;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

/**
 *
 * @author Admin
 */


public class TCP_Object_UcIWXQRp {
    public static final String sCode = "B22DCDT008";
    public static final String qCode = "UcIWXQRp";
    public static final int port = 2209;
    public static final String host = "203.162.10.109";
    public static void main(String[] args) {
        try {
            Socket socket = new Socket(host, port);
            System.out.println("Connect: "+ port);
            Object req = sCode + ";" + qCode;
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
            
            oos.writeObject(req);
            System.out.println("write:" +req);
            oos.flush();
            Customer customer = (Customer) ois.readObject();
            System.out.println("Customer: "+ customer.toString());
            
            String name = customer.getName();
            String newName = modName(name);
            customer.setName(newName);
            
            String DOB = customer.getDayOfBirth();
            String newDOB = modDate(DOB);
            customer.setDayOfBirth(newDOB);
            
            String newUser = modUser(name);
            customer.setUserName(newUser);
            
            oos.writeObject(customer);
            oos.flush();
            System.out.println("sent: "+ customer.toString());
            socket.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static String modName(String s){
        String[] words= s.split(" ");
        String lastName = words[words.length -1];
        StringBuilder sb = new StringBuilder();
        sb.append(lastName.toUpperCase()).append(", ");
        for(int i = 0; i <words.length-1; i++){
            sb.append(Character.toUpperCase(words[i].charAt(0)));
            sb.append(words[i].substring(1).toLowerCase());
            sb.append(" ");
        }
        return sb.toString().trim();
    }
    public static String modDate(String s){
        String[] parts = s.split("-");
        String m = parts[0];
        String d = parts[1];
        String y = parts[2];
        StringBuilder sb = new StringBuilder();
        sb.append(d).append("/").append(m).append("/").append(y);
        return sb.toString();
    }
    public static String modUser(String s){
        String[] words= s.split(" ");
        StringBuilder sb =  new StringBuilder();
        for(int i = 0; i < words.length-1;i++){
            sb.append(words[i].substring(0, 1).toLowerCase());
        }
        sb.append(words[words.length-1].toLowerCase());
        return sb.toString();
    }
}
