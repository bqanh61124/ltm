/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TCP;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

/**
 *
 * @author Admin
 */
public class Client {
    public static void main(String[] args) {
        String sCode = "B22DCDT008";
        String qCode = "3miETVdD";
        String host = "203.162.10.109";
        int port = 2209;
        
        try(Socket socket = new Socket(host,port)){
            System.out.println("Connected: "+port);
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
            
            //a.sv
            String req = sCode +";" + qCode;
            oos.writeObject(req);
            oos.flush();
            System.out.println("sent: "+req);
            
            //b.receive
            Product product = (Product) ois.readObject();
            System.out.println("received: "+ product);
            
            //c.discount
            int priceInt = (int)Math.abs(product.price);
            int discount = 0;
            while(priceInt > 0){
                discount += priceInt %10;
                priceInt /=10;
            }
            product.discount = discount;
            
            oos.writeObject(product);
            System.out.println("new discount: "+ product.discount);
            oos.flush();
        }catch(IOException | ClassNotFoundException e){
           e.printStackTrace();
        }
    }
}
