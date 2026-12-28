class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n+1];
        
        //lets first mark all the illuminated 
        boolean[] visible = new boolean[n];
        for(int i = 0 ; i < n ; i++){
            if(lights[i] > 0){
                //mark that region 
                int left = Math.max(0 , i - lights[i]);
                int right = Math.min(n-1 , i+ lights[i]);

                //mark the region from left to right 
                // for(int j = left ; j <= right ; j++){
                //     visible[j] = true;
                // }
                diff[left]++;
                diff[right+1]--;
            }
        }

        int cur =0 ;
        for(int i = 0 ; i < n ; i++){
            cur = cur + diff[i];
            visible[i] = cur > 0;
        }


        //now lets focus only on the non - visible portion 
        int idx = 0 ;
        int count = 0 ;
        while(idx < n){
            if(visible[idx]==true){
                //do nothing 
                idx++;
                continue;
            }

            count++;
            //where to place the light 
            int bulbPos =Math.min(idx+1 , n-1);

            for(int k = Math.max(0 , bulbPos - 1) ; k <= Math.min(n-1 , bulbPos + 1) ; k++){
                visible[k] = true;
            }
            
        }

        return count ;
    }
}

// class Solution {
//     public void mark(int start , int end , boolean[] isGlow){
//         while(start != end){
//             isGlow[start] = true;
//             start++;
//         }
//     }
//     public int minLights(int[] lights) {
//         int n = lights.length;
//         boolean[] isGlow = new boolean[n];

//         for(int i = 0 ; i < n ; i++){
//             if(lights[i] > 0){
//                int start = Math.max(0,i-lights[i]);
//                int end = Math.min(n-1 , i+lights[i]);
//                mark(start , end , isGlow); 
//             }
//         }

//         //to find the continuous non illuminating portion
//         int i = 0 ;
//         int j = 0 ;
//         int ans = 0 ;
//         while(j < n ){
//             while(i < n && isGlow[i] == true){
//                 i++;
//             }
//             if(i==n)break;
//             j=i;
//             while(j<n && isGlow[j] == false){
//                 j++;
//             }
           
//             int nonGlow = j-i;

//             ans += (nonGlow+3-1)/3;
//             i=j;
//         }

//         return ans ;
//     }
// }