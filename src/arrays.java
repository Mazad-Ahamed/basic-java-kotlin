public class arrays {
 public static void main(String[]args){
                                            //array treversing
   /*  int []arary={10,25,67,55,87,84,88};
     for(int i:arary){
         System.out.println(i);}
     //for (int i =1;i<arary.length;i++){
// for reverse treversing
     for (int i =arary.length-1;i>=0;i--){
         System.out.println(arary[i])};*/

                                            // search in array

    /* int []array={10,25,67,55,87,84,88};
     int n = 55;
     for(int i = 0;i<array.length;i++){
         if (array[i]==n){
             System.out.println("found");
         }
         }
     for (int i:array){
         if (i==n){
             System.out.println("found");

         }
     }*/

                                          // finding maximum value
    /*  int []array={10,25,67,55,87,84,88};
    int maximum =0;
     int min= Integer.MIN_VALUE;
     for (int i = 0;i<array.length;i++){
         if (array[i]>min){
             maximum=array[i];

         }
     }
     System.out.println(maximum);
     */
                                            // sum of arrays eliments

    /* int []array={10,25,67,55,87,84,88};
     int sum=0;
     for (int i=0;i<array.length;i++){
         sum=sum+array[i];
     }
     System.out.println(sum);

     for(int i:array){
         sum=sum+i;
     }
     System.out.println(sum);*/
                                                        //2D array treversing
  /*   int [][]array={
             {1,5,7},
             {2,3,4},
             {5,6,7}
     };

   for (int i=0;i<array.length;i++){
       for (int j =0 ; j<array.length;j++){
           System.out.print(array[i][j]+" ");

       }System.out.println(" ");
   }
*/
     int [][]array={
             {1,5},
             {2,3,6},
             {5,6}
     };

     for (int i=0;i<array.length;i++){
         for (int j =0 ; j<array[i].length;j++){
             System.out.print(array[i][j]+" ");

         }System.out.println(" ");
     }
                                              // sum of 2D array eliments
   /*  int [][]array={
             {1,5,7},
             {2,3,4},
             {5,6,7}
     };
     int sum =0;
     for (int i=0;i<array.length;i++){
         for (int j =0 ; j<array.length;j++){
             sum=sum+array[i][j];
         }
     }
     System.out.println(sum);*/

     }
 }


