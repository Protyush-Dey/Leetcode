import java.util.HashMap;

class Solution {
    public int countWords(String[] words1, String[] words2) {
        int c = 0;
        HashMap<String, Integer> map = new HashMap<>();
        for(int i= 0; i< words1.length; i++){
            map.put(words1[i], map.getOrDefault(words1[i], 0)+1);
        }
        for(int i= 0; i< words2.length; i++){
           if (map.containsKey(words2[i])) {
                if (map.get(words2[i]) == 1) {
                    map.put(words2[i], -1);
                } else {
                    map.put(words2[i], -2);
                }
            }
        }
        for(String st : map.keySet()){
            if(map.get(st)==-1) c++;
        }
        return c;
    }
}

// import java.util.HashMap;

// class Solution {
//     public int countWords(String[] words1, String[] words2) {
//         int c = 0;
//         HashMap<String, Integer> map1 = new HashMap<>();
//         HashMap<String, Integer> map2 = new HashMap<>();
//         for(int i= 0; i< words1.length; i++){
//             map1.put(words1[i], map1.getOrDefault(words1[i], 0)+1);
//         }
//         for(int i= 0; i< words2.length; i++){
//             map2.put(words2[i], map2.getOrDefault(words2[i], 0)+1);
//         }
//         for(String st : map1.keySet()){
//             if(map1.get(st)>1) continue;
//             else if(map2.getOrDefault(st,0)!=1) continue;
//             else c++;
//         }
//         return c;
//     }
// }
