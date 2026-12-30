class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n=arr.length;
        int []count = new int[n];
       
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
               if(arr[i].equals(arr[j])){
                count[i]++;
               }
            }
        }
        for(int i=0;i<n;i++){
        if(count[i]==1){
            k--;
        if(k==0){
        return arr[i];
        }
        }
        }
        return "";
}
}