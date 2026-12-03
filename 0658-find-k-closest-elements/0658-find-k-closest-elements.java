class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {

        int s = 0;
        int e = arr.length-1;

        while(e -s  >= k){
            if(Math.abs(arr[s]-x)>Math.abs(arr[e]-x)){
                s++;
            }
            else {
e--;
            } 
        }

 List<Integer> result = new ArrayList<>(k);
    for(int i = s;i<=e;i++){
        result.add(arr[i]);
    }
    return result;
        
    }

   
}