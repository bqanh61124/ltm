/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UDP;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

/**
 *
 * @author Admin
 */
public class uwAmGsv4 {
    public static final String host = "203.162.10.109";
    public static final String sCode = "B22DCDT008";
    public static final String qCode = "uwAmGsv4";
    public static final int port = 2209;
    public static final int BUFF_SIZE = 4096;
    
    public static void main(String[] args) {
        DatagramSocket clientSocket = null;
        try{
            clientSocket = new DatagramSocket();
            
            String requestMessage = ";"+sCode+";"+qCode;
            InetAddress serverAddress = InetAddress.getByName(host);
            byte[] requestData = requestMessage.getBytes();
            DatagramPacket requestPacket = new DatagramPacket(requestData, requestData.length, serverAddress, port);
            clientSocket.send(requestPacket);
            System.out.println("sent: "+ requestMessage);
            
            byte[] receivedData= new byte[BUFF_SIZE];
            DatagramPacket receivedPacket = new DatagramPacket(receivedData, receivedData.length, serverAddress, port);
            clientSocket.receive(receivedPacket);
            int length = receivedPacket.getLength();
            
            String reqID = new String(receivedData, 0, 8, "UTF-8");
            System.out.println("reqID: "+ reqID);
            
            ByteArrayInputStream bais = new ByteArrayInputStream(receivedData, 8, length-8);
            ObjectInputStream ois = new ObjectInputStream(bais);
            Book book = (Book) ois.readObject();
            System.out.println(book.getId()+ ";" + book.getAuthor()+";"+ book.getTitle()+";"+ book.getPublishDate()+";"+ book.getIsbn());
            
            String title = book.getTitle();
            String fixedTitle = modifyTitle(title);
            book.setTitle(fixedTitle);
            
            String author = book.getAuthor();
            String fixedAuthor = modifyAuthor(author);
            book.setAuthor(fixedAuthor);
            
            String isbn = book.getIsbn();
            String fixedIsbn = modifyISBN(isbn);
            book.setIsbn(fixedIsbn);
            
            String pub = book.getPublishDate();
            String fixedPub = modifyPub(pub);
            book.setPublishDate(fixedPub);
            System.out.println(book.getTitle()+";"+ book.getAuthor()+";"+ book.getIsbn()+";"+ book.getPublishDate());
            
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);
            oos.writeObject(book);
            oos.flush();
            byte[] objBytes = baos.toByteArray();
            byte[] responseData = new byte[8 + objBytes.length];
            System.arraycopy(reqID.getBytes("UTF-8"), 0, responseData, 0, 8);
            System.arraycopy(objBytes, 0, responseData, 8, objBytes.length);
            DatagramPacket responsePacket = new DatagramPacket(responseData, responseData.length, serverAddress, port);
            clientSocket.send(responsePacket);
            
            
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    private static String modifyTitle(String s){
        String[] words = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for(String word: words){
            sb.append(word.substring(0,1).toUpperCase())
              .append(word.substring(1).toLowerCase())
              .append(" ");
        }
        return sb.toString().trim();
    }
    private static String modifyAuthor(String s){
        String[] words = s.split(" ");
        StringBuilder sb = new StringBuilder();
        String ho = words[0];
        sb.append(ho.toUpperCase());
        sb.append(", ");
        for(int i = 1; i < words.length;i++){
            sb.append(words[i].substring(0, 1).toUpperCase())
              .append(words[i].substring(1).toLowerCase())
              .append(" ");
        }
        return sb.toString().trim();
    }
    private static String modifyISBN(String s){
        StringBuilder sb = new StringBuilder();
        sb.append(s.substring(0,3));
        sb.append("-");
        sb.append(s.substring(3, 4));
        sb.append("-");
        sb.append(s.substring(4, 6));
        sb.append("-");
        sb.append(s.substring(6, 12));
        sb.append("-");
        sb.append(s.substring(12));
        return sb.toString();
    }
    private static String modifyPub(String s){
        StringBuilder sb = new StringBuilder();
        String[] parts = s.split("-");
        String y = parts[0];
        String m = parts[1];
        sb.append(m)
          .append("/")
          .append(y);
        return sb.toString();
    }
}
