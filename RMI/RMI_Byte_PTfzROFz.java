/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RMI;

/**
 *
 * @author Admin
 */
import java.rmi.*;
import java.rmi.registry.*;
import java.util.Arrays;
public class RMI_Byte_PTfzROFz {
    public static byte [] shiftByte(byte [] receive){
        int n = receive.length;
        byte[] res = new byte[n];
        for(int i = 0; i< n; i++){
            res[i] = (byte) (receive[i]+ n);
        }
        return res;
    }
    public static void main(String[] args) {
        try {
            Registry rg = LocateRegistry.getRegistry("203.162.10.109");
            ByteService service = (ByteService)rg.lookup("RMIByteService");
            
            String sCode = "B22DCDT008";
            String qCode= "PTfzROFz";
            
            byte[] receive = service.requestData(sCode, qCode);
            System.out.println("received: "+ Arrays.toString(receive));
            
            byte[] ans = shiftByte(receive);
            service.submitData(sCode, qCode, ans);
            System.out.println("sent: " +Arrays.toString(ans));
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
