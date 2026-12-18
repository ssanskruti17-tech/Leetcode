class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st = new Stack<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        //Traverse
        for(int i=nums2.length-1;i>=0;i--){
            int curr = nums2[i];
            //Remove smaller and equal elements
            while(!st.isEmpty() && st.peek()<=curr){
                st.pop();
            }

            //Find next greater el
            if(st.isEmpty()){
                map.put(curr,-1);
            }else{
                map.put(curr , st.peek());
            }
            st.push(curr);
        }
        //Build ans for nums1
        int[] ans = new int[nums1.length];
        for(int i=0;i<nums1.length;i++){
            ans[i] = map.get(nums1[i]);
        }
        return ans;
    }
}