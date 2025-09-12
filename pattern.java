// class pattern{
//     public static void main(String args[]){
                /*
        
        *****
        **** 
        ***  
        **   
        *
        
        for(int i = 1; i<= 5; i++){
            for(int j = 1; j<=5; j++){
                if(j<=6-i)
                {
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
         }
        
        /*
        
            *
           **
          ***
         ****
        *****
         for(int i = 1; i<= 5; i++){
            for(int j = 1; j<=5; j++){
                if(j>=6-i)
                {
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
         }
        */
        
        /*
        
        *****
         ****
          ***
           **
            *
        for(int i = 1; i<= 5; i++){
            for(int j = 1; j<=5; j++){
                if(j>=i)
                {
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        */
        
        
        /*
        
             *             
          *  *  *          
       *  *  *  *  *       
    *  *  *  *  *  *  *    
 *  *  *  *  *  *  *  *  * 
        */
        
        // for(int i =1; i<=5; i++){
        //     for(int j = 1; j<=9; j++){
        //         if(j>=6-i && j<=4+i){
        //             System.out.print(" * ");
        //         }
        //         else{
        //             System.out.print("   ");
        //         }
        //         continue;
        //     }
        //     System.out.println();
        // }
        
        
        
        /*
        
            *    
           * *   
          * * *  
         * * * * 
        * * * * *
        boolean k;
        for(int i = 1; i<=5; i++){
            k = true;
            for(int j = 1; j<=9; j++){
                if(j >= 6-i && j<= 4+i && k){
                    System.out.print("*");
                    k = false;
                }
                else{
                    System.out.print(" ");
                    k = true;
                }
                
            }
            System.out.println();
        }
        
        
        // *********
        // **** ****
        // ***   ***
        // **     **
        // *       *
        for(int i = 1; i<=5; i++){
            for(int j = 1; j<=9; j++){
                if(j<=6-i || j>=4+i){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
            
            
    }
}
*/


// // sum of two n dimention arrays
// public class pattern{
//     public static void main(String[] args){
//         int sum[][] = new int[6][2];
//         int arr1[][] = {{1,2},{3,4},{5,6},{7,8},{9,10},{11,12}};
//         int arr2[][] = {{1,2},{3,4},{5,6},{7,8},{9,10},{11,12}};

//         for(int i = 0; i<arr1.length; i++){
//             for(int j = 0; j< arr1[0].length; j++){
//                 sum[i][j] = arr1[i][j] + arr2[i][j];

//             }
//         }
//         for(int i = 0; i<arr1.length; i++){
//             for(int j = 0; j<arr1[0].length; j++){
                
//                 System.out.print(sum[i][j] + " ");

//             }
//             System.out.println();
//         }

//     }
// }



// # Array Manipulation 
class pattern{
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5,3,2,1};
        for(int i = 0; i<arr.length; i++){
            for(int j = i+1; j<arr.length; j++){
                if(arr[i] == arr[j]){
                    arr[i]= -1;
                    arr[j]= -1;
                }
            }
        }
        int ans = -1;
        for(int i = 0; i<arr.length; i++){
            if(arr[i] > 0){
                ans = arr[i];
            }
        }
        System.out.println(ans);

    }
}