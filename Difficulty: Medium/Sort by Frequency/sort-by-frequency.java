class Solution {
    public String frequencySort(String s) {
        // code here
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        ArrayList<Character> list = new ArrayList<>(map.keySet());

        list.sort((a, b) ->{
            if(map.get(a).equals(map.get(b))){
                return a-b;
            }
            return map.get(a) - map.get(b);
        }); 
        StringBuilder ans=new StringBuilder();
        for(char ch:list){
        for(int i=0;i<map.get(ch);i++){
            ans.append(ch);
        }
        
        
    }
    return ans.toString();
    }
}