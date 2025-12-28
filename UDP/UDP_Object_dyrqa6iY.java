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
public class UDP_Object_dyrqa6iY {
    public static final String host = "203.162.10.109";
    public static final String sCode = "B22DCDT008";
    public static final String qCode = "dyrqa6iY";
    public static final int port = 2209;
    public static final int BUFF_SIZE = 4096;
    
    public static void main(String[] args) {
        DatagramSocket clientSocket = null;
        try{
            clientSocket = new DatagramSocket();

            String requestMessage = ";" + sCode + ";" + qCode;
            InetAddress serverAddress = InetAddress.getByName(host);
            byte[] requestData = requestMessage.getBytes();
            DatagramPacket requestPacket = new DatagramPacket(requestData, requestData.length, serverAddress, port);
            clientSocket.send(requestPacket);
            System.out.println("sent: "+ requestMessage);
            
            byte[] receivedData = new byte[BUFF_SIZE];
            DatagramPacket receivedPacket = new DatagramPacket(receivedData, receivedData.length, serverAddress, port);
            clientSocket.receive(receivedPacket);
            int length = receivedPacket.getLength();
            
            String reqID = new String(receivedData, 0, 8, "UTF-8");
            System.out.println("reqID: "+ reqID);
            
            ByteArrayInputStream bais = new ByteArrayInputStream(receivedData, 8, length-8);
            ObjectInputStream ois = new ObjectInputStream(bais);
            Employee employee = (Employee) ois.readObject();
            System.out.println("employee: "+ employee.toString());
            
            String name = employee.getName();
            String newName = modifyName(name);
            employee.setName(newName);
            
            String hireDate = employee.getHireDate();
            String newDate = modifyDate(hireDate);
            employee.setHireDate(newDate);
            
            String[] parts = hireDate.split("-");
            String year = parts[0];
            int y = Integer.parseInt(year);
            double sal = employee.getSalary();
            double newSal = modifySalary(sal,y);
            employee.setSalary(newSal);
            
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);
            oos.writeObject(employee);
            oos.flush();
            byte[] objBytes = baos.toByteArray();
            byte[] resData = new byte[8 + objBytes.length];
            
            System.arraycopy(reqID.getBytes("UTF-8"), 0, resData, 0, 8);
            System.arraycopy(objBytes, 0, resData, 8, objBytes.length);
            
            DatagramPacket resPacket = new DatagramPacket(resData, resData.length, serverAddress, port);
            clientSocket.send(resPacket);
            System.out.println("sent: "+ employee.toString());
            
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    private static String modifyName(String s){
        String[] words = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for(String word : words){
            sb.append(word.substring(0, 1).toUpperCase());
            sb.append(word.substring(1).toLowerCase());
            sb.append(" ");
        }
        return sb.toString().trim();
    }
    private static double modifySalary(double n, int a){
        int x = 0;
        while(a > 0){
            x += a %10;
            a /=10;
        }
        double sal = (n * x / 100)+ n;
        return sal;
    }
    
    private static String modifyDate(String s){
        String[] parts = s.split("-");
        String y = parts[0];
        String m = parts[1];
        String d = parts[2];
        
        StringBuilder sb = new StringBuilder();
        sb.append(d)
          .append("/")
          .append(m)
          .append("/")
          .append(y);
        return sb.toString();
    }
}
