package RMI;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
import java.rmi.*;
import java.rmi.registry.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class RMI_Character_KtUnjtHH {
    public static String countChar(String s){
        Map<Character, Integer> freq = new LinkedHashMap<>();
        
        for(char c: s.toCharArray()){
            freq.put(c, freq.getOrDefault(c, 0)+1);
        }
        StringBuilder sb =new StringBuilder();
        for(Map.Entry<Character, Integer> entry: freq.entrySet()){
            sb.append(entry.getKey()).append(entry.getValue());
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        try {
            Registry rg = LocateRegistry.getRegistry("203.162.10.109");
            CharacterService service = (CharacterService) rg.lookup("RMICharacterService");
            
            String sCode = "B22DCDT008";
            String qCode = "KtUnjtHH";
            
            String receive = service.requestCharacter(sCode, qCode);
            System.out.println("received: "+ receive);
            String response = countChar(receive);
            service.submitCharacter(sCode, qCode, response);
            System.out.println("sent: "+ response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
