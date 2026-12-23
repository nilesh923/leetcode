class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        //     int sum=0;
        //     int output=0;
        //     for(int i=0;i<=arr.length-k;i++){
        //         sum=0;
        //         for(int j=i;j<i+k;j++){
        //             sum=sum+arr[j];

        //         }
        //         if(sum >=k*threshold){
        //                 output = output+1;
        //             }
        //     }
        // return output;
        int sum = 0;
        int output = 0;
        for (int i = 0; i < k; i++) {
            sum = sum + arr[i];
        }
        if (sum >= k * threshold) {
            output++;
        }
        for (int j = k; j < arr.length; j++) {
            sum = sum + arr[j];
            sum = sum - arr[j - k];
            if (sum >= k * threshold) {
                output+= 1;
            }
        }
    return output;
    }
}