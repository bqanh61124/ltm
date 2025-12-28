/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TCP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;

import java.net.Socket;

/**
 *
 * @author Admin
 */
public class TCP_Data_5disaZmr {
    public static void main(String[] args) {
        String host = "203.162.10.109";
        int port = 2206;
        String sCode = "B22DCDT008";
        String qCode = "5disaZmr";
        
        try {
            Socket socket = new Socket(host, port);
            System.out.println("connected: "+ port);
            
            DataInputStream in = new DataInputStream(socket.getInputStream());
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            
            String req = sCode +";"+ qCode;
            out.writeUTF(req);
            out.flush();
            System.out.println("sent: "+ req);
            
            String s = in.readUTF();
            int n = in.readInt();
            System.out.println("received: "+ s+ " "+ n);
            
            String ans = decryptCaesar(s, n);
            out.writeUTF(ans);
            out.flush();
            System.out.println("sent: "+ ans);
            
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    public static String decryptCaesar(String text, int s) {
        StringBuilder decrypted = new StringBuilder();
        
        // Chuẩn hóa s nếu nó lớn hơn 26
        s = s % 26;

        for (char c : text.toCharArray()) {
            // Kiểm tra xem có phải là ký tự chữ không
            if (Character.isLetter(c)) {
                // Kiểm tra chữ hoa
                if (c >= 'A' && c <= 'Z') {
                    char shiftedChar = (char) (c - s);
                    // Nếu quay vòng (ví dụ: 'C' - 5 = 'X')
                    if (shiftedChar < 'A') {
                        shiftedChar = (char) (shiftedChar + 26);
                    }
                    decrypted.append(shiftedChar);
                } 
                // Kiểm tra chữ thường
                else if (c >= 'a' && c <= 'z') {
                    char shiftedChar = (char) (c - s);
                    // Nếu quay vòng
                    if (shiftedChar < 'a') {
                        shiftedChar = (char) (shiftedChar + 26);
                    }
                    decrypted.append(shiftedChar);
                }
            } else {
                // Nếu là số hoặc ký tự đặc biệt, giữ nguyên
                decrypted.append(c);
            }
        }
        return decrypted.toString();
    }
    }

