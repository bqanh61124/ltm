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
public class RMI_Data_bqxm6JCB {
    public static String nextPemu(String s){
        String[] nums = s.split(", ");
        int[] numInt = new int[nums.length];
        int idx = nums.length -2;
        for(int i = 0; i < nums.length;i++){
            numInt[i] = Integer.parseInt(nums[i]);
        }
        while(idx >= 0 && numInt[idx] >= numInt[idx+1]){
            idx--;
        }
        if(idx >= 0){
            int idx1 = nums.length-1;
            while(numInt[idx1] <= numInt[idx]){
               idx1--;
            }
            swap(numInt, idx, idx1);
        }
        reverse(numInt, idx+1, nums.length-1);
        StringBuilder sb = new StringBuilder();
        for(int k = 0; k < nums.length;k++){
            sb.append(numInt[k]);
            if(k <nums.length-1){
                sb.append(",");
            }
        }
        return sb.toString();
    }
    public static void swap(int[] numInt, int i, int j) {
        int tmp = numInt[i];
        numInt[i] = numInt[j];
        numInt[j] = tmp;
    }
    public static void reverse(int[] numInt, int start, int end) {
        while(start <end){
            swap(numInt, start, end);
            start++;
            end--;
        }
    }
    public static void main(String[] args) {
        try {
           Registry rg = LocateRegistry.getRegistry("203.162.10.109");
           DataService service = (DataService)rg.lookup("RMIDataService");
           
           String sCode = "B22DCDT008";
           String qCode = "bqxm6JCB";
           
           Object receive = service.requestData(sCode, qCode);
           String received = receive.toString();
           System.out.println("received:" + received);
           String ans = nextPemu(received);
           Object response = ans;
           service.submitData(sCode, qCode, response);
            System.out.println("sent: "+ response.toString());
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
