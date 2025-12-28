/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice.Ek4i1wJd;

/**
 *
 * @author Admin
 */
import java.net.*;
import java.io.*;
public class Client {
    public static void main(String[] args) {
        String host = "203.162.10.109";
        int port = 2206;
        String sCode = "B22DCDT008";
        String qCode = "Ek4i1wJd";
        
        try( Socket socket = new Socket(host,port)){
            System.out.println("Connected: " +port);
            OutputStream out = socket.getOutputStream();
            InputStream in = socket.getInputStream();
            
            //a.	Gửi mã sinh viên và mã câu hỏi theo định dạng "studentCode;qCode". Ví dụ: "B16DCCN999;C64967DD"
            String request = sCode + ";"+ qCode + "\n";
            out.write(request.getBytes("UTF-8"));
            out.flush();
            
            //b.	Nhận dữ liệu từ server là một chuỗi gồm các giá trị nguyên được phân tách với nhau bằng  "|"
            //Ex: 2|5|9|11
            byte[] buffer = new byte[1024];
            int bytesRead;
            StringBuilder sb = new StringBuilder();
            while((bytesRead = in.read(buffer)) != -1){
                sb.append(new String(buffer, 0, bytesRead, "UTF-8"));
                if(sb.indexOf("\n") != -1 || bytesRead < buffer.length) break;
            }
            String numbers = sb.toString().trim();
            System.out.println("received:" + numbers);
            
            //c.	Thực hiện tìm giá trị tổng của các số nguyên trong chuỗi và gửi lên server
            //Ex: 27
            String[] numList = numbers.split("\\|");
            long sum = 0;
            for (String num : numList){
                sum += Long.parseLong(num.trim());
            }
            String response = String.valueOf(sum) + "\n";
            out.write(response.getBytes("UTF-8"));
            System.out.println("send: "+response);
            out.flush();
            
            //d.	Đóng kết nối và kết thúc            
        } catch (IOException e){
            System.err.println("I/O err: "+ e.getMessage());
        }
    }
}
