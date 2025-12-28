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
import java.util.LinkedHashMap;
import java.util.Map;
public class RMi_Character_oQLS9jW8 {
    public static String countChar(String s){
        Map<Character,Integer> freq = new LinkedHashMap<>();
        for(char c : s.toCharArray()){
            freq.put(c, freq.getOrDefault(c, 0)+1);
        }
        StringBuilder sb = new StringBuilder("{");
        int index = 0;
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            sb.append("\"");
            sb.append(entry.getKey());
            sb.append("\": ");
            sb.append(entry.getValue());
            if(index< freq.size()-1){
                sb.append(", ");
            }
            
            index++;
        }
        sb.append("}");
        return sb.toString();
    }
    public static void main(String[] args) {
        try {
            Registry rg = LocateRegistry.getRegistry("203.162.10.109");
            CharacterService service =(CharacterService) rg.lookup("RMICharacterService");

            String sCode = "B22DCDT008";
            String qCode = "oQLS9jW8";

            String receive = service.requestCharacter(sCode, qCode);
            System.out.println("received: "+ receive);
            
            String ans = countChar(receive).toString();
            service.submitCharacter(sCode, qCode, ans);
            System.out.println("sent: "+ ans);
        } catch (Exception e) {
            e.printStackTrace();        }
    }
}
