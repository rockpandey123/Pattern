// import java.util.*;
// class Array{




// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Scanner;
import java.util.Arrays;
class Array{
        static void printArray(int[] arr){
            for(int i = 0; i<arr.length; i++){
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
        
        static void changeArray(int[] arr){
            for(int i = 0; i<arr.length; i++){
                arr[i] = 0;
            }
        }
        
        static void findOccurenceOfElement(int[] arr, int x){
            int count = 0;
            for(int i = 0; i<arr.length; i++){
                if(arr[i] == x){
                    count += 1;
                }
            }
            System.out.println("Occurence of " + x + " : " + count);
        }
        
        static void lastOccurenceOfElement(int[] arr, int x){
            int count = -1;
            for(int i = 0; i<arr.length; i++){
                if(arr[i] == x){
                    count = i;
                     
                }
            }
            System.out.println("last Occurence of " + x + " : " + count);
        }
        
        static int countStrictlyGreaterElement(int[] arr, int x){
            int count = 0;
            for(int i = 0; i<arr.length; i++){
                if(arr[i] > x){
                    count +=1;
                }
            }
            return count;
        }
        
        static boolean isSorted(int arr[]){
            boolean ans = true;
            for(int i = 1; i<arr.length; i++){
                
                if(arr[i] < arr[i-1]){
                    ans = false;
                    break;
                }
            }
            return ans;
        }
        
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Try programiz.pro");
        // int arr[] = new int[5];
        // find the Occurence of a target element of an given array
        int[] arr = {1,2,3,4,1,6,7,8,9};
        int x = 5;
        findOccurenceOfElement(arr,x);
        // lastOccurenceOfElement(arr,x);
        System.out.println("No of Elment Strictly Greater than "+x + " is :" + countStrictlyGreaterElement(arr,x));
        // System.out.println("Sorted array (true/false) :" + isSorted(arr));
        
        
        // changeArray(arr); 
        
        // for(int i = 0; i<arr.length; i++){
        //     arr[i] = sc.nextInt();
        // }
        // System.out.println("Original array");
        // printArray(arr);
        
        // // trying to copy arr to arr_2
        // System.out.println("Copy array ");
        // // int[] arr_2 = arr.clone();
        // // int[] arr_2 = Arrays.copyOf(arr,arr.length);
        // int[] arr_2 = Arrays.copyOfRange(arr,1,4);
        // printArray(arr_2);
        
        // // changing some values of arr_2
        // arr_2[0] = 10;
        // arr_2[1] = 20;
        
        // System.out.println("Original array");
        // printArray(arr);
        
        // System.out.println("Copy array ");
        // printArray(arr_2);
        
          
        
// 



        
        // System.out.print("Enter the size of array: ");
        // int n = sc.nextInt();
        // int[] k = new int[n];
        
        
        // for(int i = 0; i<k.length; i++){
        //     k[i] = sc.nextInt();
        // }
        // for(int i = 0; i<k.length; i++)
        // {
        //     System.out.println(2 * k[i]);
        // }
        // System.out.print("Enter the element of array :");
        // for(int i = 0; i<k.length; i++){
        //     k[i] = sc.nextInt();
        // }
        // int sum = 1;
        // System.out.println("Negative element of array: ");
        // for(int i = 0; i<k.length; i++){
        //   System.out.print(k[i]);
        //   sum = sum * k[i];
        // }
        // System.out.println("Sum of array :" + sum);
        
        
        // int a[] = {-1, -10, 10, 20, 30, 40, 50, 50};
        // int max = Integer.MIN_VALUE;
        // // int smax = a[0];
        // for(int i = 0; i<a.length; i++){
        //     if(a[i] > max){
        //         max = a[i];
        //     // }else if(a[i] > max){
        //     //     max = a[i];
        //     // }else{
        //     //     smax = a[i];
        //     }
        // }
        // System.out.println("Max element: " + max);
        // System.out.println("Max element: " + smax);
        
        
        
        // double arr[] = new double[10];
        // int r = 0;
        // char ch = '\t';
        // System.out.println((char)r);
        // for(int i = 0; i<arr.length; i++){
        //     System.out.println(arr[i] + " ");
        // }
        
        
        // int x[] = {10,20,30,40};
        // change(x);
        // System.out.println(x[2]);
        
//     public static void main(String args[]){
        // Syntax  ->  type[] arrayName = new type[size];
        // int [] marks = new int[5];
        // marks[0] = 95;
        // marks[2] = 98;
        // marks[3] = 98;
        // marks[4] = 98;
        // marks[1] = 36;
// Second methods
        // int marks[] = {95,94,39};
        // for (int a = 0; a <= marks.length-1; a++){
        //    System.out.println(marks[a]); 
        // }
        // System.out.println("The size of array:" + marks.length);

//         Scanner sc = new Scanner(System.in);
//         // we take size as input fron the user (size)
//         int size = sc.nextInt();
//         int numbers[] = new int[size];
// // This while loop will run to take input from user?
//         for(int i = 0; i< numbers.length; i++){
//             numbers[i] = sc.nextInt();
//         }
//         System.out.println("The element of array");
//         for(int a = 0; a<numbers.length; a++)
//         {
//             System.out.print(numbers[a] +" ");
//         }


        // int arr[] = {0,4,2,6,4,78,2,3,33};
        // int target = 0;
        // for (int i = 0; i< arr.length; i++){
        //     for (int j = i; j< arr.length; j++){
        //         if(target == arr[j]){
        //             System.out.println(j);
        //             break;
        //         }
        //         break;
        //     }
        // }

        // for (int i =0; i<arr.length; i++){
        //     if (arr[i] == target){
        //         System.out.println(i);
        //     }
        // }

        // Scanner sc = new Scanner(System.in);
        // int arr[] = new int[5];
        // // int sum =0;
        // int target = 4;
        // for(int i = 0; i<arr.length; i++)
        // {
        //     arr[i] = sc.nextInt();
        //     // sum = sum +arr[i];
        //     // System.out.println(sum);
        // }

        
        // System.out.println(sum);
        // System.out.println("Array output:");
        // for (int i = 0; i<arr.length; i++){
        //     System.out.print(arr[i] + " ");
        // }


// =========LINEAR SEARCH MECHANISM==========
//         int ans  = -1;
//         for (int i =0; i< arr.length; i++)
//         {
//             if(arr[i] == target){
//                 ans = i;
//                 break;
//             }
//         }
//         System.out.println(ans);
//     }
// }

// ============BINARY SEARCH=============
// import java.util.Scanner;
// class Array{
//         public static void main(args String[]){
        //        int arr[] = {1,2,3,4,5,6,7,9};//array must be follow the condition
        //        int target = 100;
        //        int end = arr.length - 1;
        //        int start = 0;
        //        int flag = 0;
        //        while(start <= end){
        //         int mid = start + (end - start)/2;

        //         if(arr[mid]==target){
        //                 break;
        //         }
        //         else if(arr[mid] < target){
        //                 start = mid + 1;
        //         }
        //         else{
        //                 end = mid -1;
        //         }
        //        }

        //        if(flag == 1){
        //         System.out.println("Found");
        //        }else{
        //         System.out.print("NOT Found.");
        //        }

//         int arr1[] = {1,2};
//         int arr2[] = {1,2};
       
        
//         for(int i = 0; i<=arr2.length-1; i++){
//                 System.out.println(arr2[i]);
//         }

//         }
// }



/*



// LInked list--->
// Use this editor to write, compile and run your Java code online


class Node //Object or class
{
    int data;
    Node next;
    Node ptr;  // reference variable
    
    Node(int data) // constructor
    {
        this.data = data;
        
    }
}
class Main {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
    
 
        Node n1 = new Node(17);  // method to access the object and class
        Node n2 = new Node(16);
        Node n3 = new Node(12);

        n1.next = n2;
        n2.next = n3;
        
        Node ptr = n1;
        
        while(ptr != null)
        {
            System.out.print(ptr.data + " ->");
            ptr = ptr.next;   
        }
    }
}
*/
//  BOOBLE SHORTING---------
// public class Array{

//         public static void printArray(int arr[]){
//                 for(int i = 0; i <= arr.length-1; i++){
//                         System.out.print(arr[i] +" ");

//                 }
//                 System.out.println();
//         }
//         public static void main(String[] args){
//                 // ==========  BOOBLE SHORT ALGORITHM ==========
//                 int arr[] = {7,8,3,1,2};
//                 // insertion sort
//                 for(int i =1; i<arr.length; i++){
//                         int current = arr[i];
//                         int j = i-1;
//                         while(j >= 0 && current < arr[j]){
//                                 arr[j+1] = arr[j];
//                                 j--;
//                         }
//                         // placement
//                         arr[j+1] = current;

//                 }




//                 // Selection sort..
//                 // for(int i = 0; i<arr.length-1; i++){
//                 //         int smallest = i;
//                 //         for(int j = i+1; j<arr.length; j++){
//                 //                 if(arr[smallest] > arr[j]){
//                 //                         smallest = j;
//                 //                 }
//                 //         }

//                 //         int temp = arr[smallest];
//                 //         arr[smallest] = arr[i];
//                 //         arr[i] = temp;
//                 // }
                


//                 // bubblw short
//                 // for (int i = 0; i < arr.length-1; i++){
//                 //         for (int j = 0; j < arr.length-i-1; j++){
//                 //                 if(arr[j] > arr[j+1]){
//                 //                         // swap
//                 //                         int temp = arr[j];
//                 //                         arr[j] = arr[j+1];
//                 //                         arr[j+1] = temp;
//                 //                 }
//                 //         }
//                 // }
//                 printArray(arr);
//         }
// }





// Online Java Compiler
// Use this editor to write, compile and run your Java code online
// LInkedList
// class Node
// {
//     int data;
//     Node next;
    
//     Node(int data)
//     {
//         this.data = data;
//     }
// }

// class LinkedList
// {
//     Node head;
    
//     void add(int data)
//     {
//         if(head==null)
//         {
//             Node n = new Node(data);
//             head = n;
//         }
//         else
//         {
//            Node ptr = head; //ptr to head
           
//            while(ptr.next!=null) //ptr to last node
//            {
//                ptr=ptr.next;
//            }
           
//            Node n = new Node(data); //create new node
           
//            ptr.next = n; //attach last node with new node
//         }
//     }
    
    
//     void printlist()
//     {
//         Node ptr = head;
        
//         while(ptr!=null)
//         {
//             System.out.println(ptr.data);
//             ptr=ptr.next;
//         }
//     }
    
// }

// class Main {
//     public static void main(String[] args) {
     
//      //End Goal...
     
//      LinkedList list = new LinkedList();
     
//      list.add(10);
//      list.add(20);
//      list.add(45);
     
//      list.printlist();
     
//     }




//      int[][] num = new int[3][3]; // 3x3 array
        
//         num[0][0] = 10; // 1 row, 1 column
//         num[0][1] = 20; // 1 row, 2 column
        
//         int[][] matrix = {
//             {1,2,3,456},
//             {4,5,6,123},
//             {7,8,9,789}
//         };
        
//         System.out.println(matrix[1][2]);
        
//         for(int i = 0; i<matrix.length; i++){
//             for(int j = 0; j < matrix[i].length; j++){
//                 System.out.print(matrix[i][j] + " ");
                
//             }
//             System.out.println();
//         }
// }
  