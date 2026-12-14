class Solution {
     Map<Integer,Integer> parent = new HashMap<>();
        Map<Integer,Integer> size = new HashMap<>();

        public int find(int x){
            if(parent.get(x)!=x){
                parent.put(x,find(parent.get(x)));
            }
            return parent.get(x);
        }
        
        public void union(int a , int b){

            int rootA = find(a);
            int rootB=find(b);
            if(rootA==rootB){
                return;
            }
            //Larger sequence becomes the ultimate parent.
            if(size.get(rootA)< size.get(rootB)){
                int temp =rootA;
                rootA=rootB;
                rootB=temp;
            }
            parent.put(rootB,rootA);
            size.put(rootA,size.get(rootA)+size.get(rootB));
        }
    public int longestConsecutive(int[] nums) {

        int maxLength=0;
        for(int num:nums){
            //Ignore Duplicates.
            if(parent.containsKey(num)){
                continue;
            }
            //create a new sequence.
            parent.put(num,num);
            size.put(num,1);
            //connect to existing consecutive neighours.
            if(num!=Integer.MAX_VALUE && parent.containsKey(num-1)){
                union(num,num-1);
            }
            if(num!=Integer.MAX_VALUE && parent.containsKey(num+1)){
                union(num,num+1);
            }
            int root = find(num);
            maxLength = Math.max(maxLength,size.get(root));
        }
        return maxLength;
       
    }
}
