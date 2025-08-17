public class Missing_num {
    public static void main(String[] args) {
        int[] arr = {3, 0, 1}; 
        System.out.println(missingNumber(arr));
    }
    
    public static int missingNumber(int[] nums) {
        int s=0;
        int b=0;
        int size=nums.length;
        int a=(size*(size+1))/2;
        for(int i=0;i<size;i++){
            s=s+nums[i];

        }

    
        
         return a-s;
        }

       
    }
    


