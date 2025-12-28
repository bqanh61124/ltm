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
import java.util.ArrayList;
import java.util.Collections;
public class RMI_Data_scvtEIPu {
    public static int findThirdMax(String s){
        String[] parts= s.split("; ");
        String nums = parts[0];
        int k = Integer.parseInt(parts[1]);
        String[] numArr = nums.split(", ");
        ArrayList<Integer> numbers = new ArrayList<>();
        
        for(String x: numArr){
            numbers.add(Integer.parseInt(x));
        }
        Collections.sort(numbers);
        int ans = numbers.get(numbers.size()-k);
        return ans;
    }
    public static void main(String[] args) {
        try {
            Registry rg = LocateRegistry.getRegistry("203.162.10.109");
            DataService service = (DataService)rg.lookup("RMIDataService");
            
            String sCode = "B22DCDT008";
            String qCode = "scvtEIPu";
            
            Object receive = service.requestData(sCode, qCode);
            String s = receive.toString();
            System.out.println("received: "+ s);
            
            Object response = findThirdMax(s);
            service.submitData(sCode, qCode, response);
            System.out.println("sent: "+ response.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
