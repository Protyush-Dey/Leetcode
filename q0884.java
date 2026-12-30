import java.util.HashMap;
import java.util.List;

class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        HashMap<String, Integer> map = new HashMap<>();
        String[] w1 = s1.split(" "); 
        String[] w2 = s2.split(" ");
        for(int i= 0;i< w1.length; i++){
            map.put(w1[i], map.getOrDefault(w1[i], 0)+1);
        } 
        for(int i= 0;i< w2.length; i++){
            map.put(w2[i], map.getOrDefault(w2[i], 0)+1);
        }
        List<String> res = new ArrayList<>();
        for(String st : map.keySet()){
                if(map.get(st)==1) res.add(st);
        }
        return res.toArray(new String[0]);
    }
}
