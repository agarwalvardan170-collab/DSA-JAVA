import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

// ////////// 1D ARRAY ////////
//         Declaration
//         int[] arr;

//         // Memory allocation
//         arr = new int[5];

//         Declaration + initialization
//         int[] brr = {1, 2, 3, 4, 5};

//         System.out.println(arr.length);
//         System.out.println(brr.length);

//         // Access Element
//         System.out.println(brr[0]);

//         // Apply loop on the array
//         //by the for loop
//         for(int i=0;i<brr.length;i++){
//           System.out.println(brr[i]);
//         }
//         // by the for each loop 
//         for(int val:brr){
//            System.out.println(val);
//         }


// take input and initialize the array
//         int arr [] = new int[5];
//         Scanner sc = new Scanner(System.in);
//         for(int i=0;i<5;i++){
//           arr[i] = sc.nextInt();
//         }
//         //print all values of array 
//         for(int i=0;i<arr.length;i++){
//           System.out.println(arr[i]);
//         }

//   sum all elements of given array 
//   int []brr = {12,3,45,5,6,70};
//   int sum =0;
//   for(int val:brr){
//      sum += val;
//   }
//   System.out.println(sum);
// int ans = 1;
//   int arr[] = {2,3,4,5,6,7};
//   for(int i = 0;i<arr.length;i++){
//     ans = arr[i]*ans;
//      arr[i]=ans;
//   }
//   int max1 =0;
//   int min1 =arr[0];
//   for(int val:arr){
//     max1 = Math.max(val,max1);
//   }
//   for(int val:arr){
//     min1 = Math.min(val,min1);
//   }
  // System.out.println(max1);
  //   System.out.println(min1);


///////////////////// 2D ARRAY ////////////////

//DECELERATION
// int [][] arr;
// int [][]brr = new int [4][5];
int [][]crr = {{1,2,3},{4,5,6},{7,8,9}};

// Accessing the element
// System.out.println(crr[3][3]);


// 2D ARRAY HAS EQUAL ROW AND EQUAL COLUMN

// int [][]arr = {{1,2},{3,4},{5,6}};
// for(int i=0;i<arr.length-1;i++){
//   // if we have a equal size of array so we check only 1 row column length and print all of them 
//   for(int j=0;j<arr[0].length-1;j++){
//     System.out.print(arr[i][j]+" ");
//   }
//   System.out.println();
// }

////// Jacked array
// int [][] brr ={{1,2},{3,4,5},{5,6,7,4},{3,5}};

// for(int i =0;i<brr.length-1;i++){
//   // if the column has different of each row  so that type of array is called jacked array 
//   // So we check each row length before printing the column
//   int c = brr[i].length;
//   for(int j =0;j<c-1;j++){
//     System.out.print(brr[i][j] + " ");
//   }
//   System.out.println();
// }


//LOOP
// for(int i=0;i<crr.length;i++){
//   for(int j = 0;j<crr[i].length;j++){
//     System.out.print(crr[i][j]+" ");
//   }
//   System.out.println();
// }
//TAKE INPUT

int [][] arr = new int[3][4];
Scanner sc = new Scanner(System.in);
for(int i=0;i<arr.length;i++){
  for(int j=0;j<arr[i].length;j++){
    arr[i][j] = sc.nextInt();
  }
}
for(int i=0;i<arr.length;i++){
  for(int j = 0;j<arr[i].length;j++){
    System.out.print(arr[i][j]+" ");
  }
  System.out.println();
}

//SUM OF 2D ARRAY
int sum = 0;
for(int i=0;i<arr.length;i++){
  for(int j = 0;j<arr[i].length;j++){
    sum+=arr[i][j];
  }
  
}
System.out.println(sum);

// MAX OF 2D ARRAY
int max1  = 0;
for(int i=0;i<arr.length;i++){
  for(int j = 0;j<arr[i].length;j++){
    max1 =Math.max(max1,arr[i][j]);
  }
  
}
System.out.println(max1);

// MIN OF 2D ARRAY
int min1  = arr[arr.length-1][arr[0].length-1];
for(int i=0;i<arr.length;i++){
  for(int j = 0;j<arr[i].length;j++){
    min1 =Math.min(min1,arr[i][j]);
  }
  
}
System.out.println(min1);



    }
}
