public class trappedRainWater {
    
    public static int trappedWater(int height[]){
        int n = height.length;

        // left max boundary..!

        int leftMax[] = new int[n];
        leftMax[0] = height[0];           // leftMax for the first element will be itself only..!
        for(int i=1; i<n; i++){          // so we start finding leftMax form the 2nd element..!
            leftMax[i] = Math.max(height[i],leftMax[i-1]);
        }

        // Right max boundary..!

        int rightMax[] = new int[n];
        rightMax[n-1] = height[n-1];  // rightMax for the last element will be that same same element only..!
        for(int i=n-2; i>=0; i--){   // we will satrt loop form the 2nd last element of the array..!
            rightMax[i] = Math.max(height[i], rightMax[i+1]);
        }

        // now for finding waterlevel -- we will pick the min form the leftmax and rigthmax..!
        // for finding trappedwater(tw) -- (waterlevel - height)..!

        int tw = 0;
        for(int i=0; i<n; i++){
            int waterlevel = Math.min(leftMax[i], rightMax[i]);
            tw += waterlevel - height[i]; // it will count trappedwater at each block and add it as total ..!
        }
        return tw;
     }






public static void main(String args[]){
    int height[] = {4,2,0,6,3,2,5};
    System.out.println(trappedWater(height));




}
}
