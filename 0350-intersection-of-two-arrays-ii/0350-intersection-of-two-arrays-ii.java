class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Map <Integer,Integer> map=new HashMap<Integer,Integer>();
        for(int i:nums1){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        int[] intersect = new int[Math.min(nums1.length,nums2.length)];
        int j=0;
        for(int i:nums2){
            if(map.getOrDefault(i,0) >0){
                intersect[j++]=i;
                map.put(i,map.get(i)-1);
            }
        }
        return Arrays.copyOf(intersect,j);
    }
}