class Solution {
    public boolean isAnagram(String s, String t) {

        HashMap<Character,Integer> freq = new HashMap<>();
        char c ='\0';
        if(s.length()!=t.length()){
            return false;
        }

        else{

            for(int i=0;i<=s.length()-1;i++){

                   c=s.charAt(i);
                if(!freq.containsKey(c)){
                    freq.put(c,1);
                }
                else{

                    freq.put(c,freq.get(c)+1);
                }
            }

            for(int i=0;i<=t.length()-1;i++){
                c=t.charAt(i);
                if(freq.containsKey(c)){
                    freq.put(c,freq.get(c)-1);
                    if(freq.get(c)==0){
                        freq.remove(c);
                    }
                }
            }

            if(freq.isEmpty()){
                return true;
            }

            return false;
        }

    }
}
