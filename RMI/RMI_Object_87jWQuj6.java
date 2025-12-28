/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RMI;

/**
 *
 * @author Admin
 */
import java.io.Serializable;
import java.rmi.*;
import java.rmi.registry.*;
public class RMI_Object_87jWQuj6 {
    public static void main(String[] args) {
        try {
            Registry rg = LocateRegistry.getRegistry("203.162.10.109");
            ObjectService service = (ObjectService)rg.lookup("RMIObjectService");
            
            String sCode = "B22DCDT008";
            String qCode = "87jWQuj6";
            
            
            Serializable req = service.requestObject(sCode, qCode);
            
                Product product = (Product) req;
                System.out.println("received: "+ product.toString());
                
                String code = product.getCode();
                String newCode = modCode(code);
                product.setCode(newCode);
                
                double imp = product.getImportPrice();
                product.setExportPrice(modExp(imp));
                
                service.submitObject(newCode, qCode, product);
                System.out.println("sent: "+ product.toString());
            
        } catch (Exception e) {
        }
    }
    public static String modCode(String s){
        return s.toUpperCase();
    }
    public static double modExp(double n){
        return n + (n*20/100);
    }
}
