public class forloops {
    public static void main (String[]args){
 /*

                                          table of 19
 for (int j=1;j<=10;j++){
     System.out.println(j+" x 19 ="+ j*19);}*/


              //              finding sum of some natural numbers
 // int sum=0;
  /*for (int a = 1;a<=10;a++){
      sum=sum+a;
      System.out.println(sum);
  }*/
 /* int a=1;
  while (a<=10){
      sum=sum+a;
      a++;
      System.out.println(sum);
  }*/

                   //                   counting numbers
      /*  int a =661026587;
        int count = 0;
        while(a>0){
            a=a/10;
            count=count+1;
            }
            System.out.println(count);
       */
       /* int count = 0;
        for ( int a =661026587;a>0;a=a/10){
            count++;
        }
        System.out.println(count);*/


                                          //factorial
        /*int factorial=1;
        for (int a =6;a>0;a--){
            factorial=factorial*a;
            System.out.println(factorial);
        }*/

        /*int a =6;
        int fact=1;
        while(a>0){
            fact=fact*a;
            a--;
            System.out.println(fact);
        }*/



                                   //use of break  and continue
      /*  for (int i =0;i<10;i++){
            if (i==5) {
                break;//continue;
            }
            System.out.println(i);
        }
        System.out.println("hello i am out of loop");*/
     /*   int i = 0;
        while(i<10){
            System.out.println(i);
            i++;
            if (i==5){
                i++;
            continue;}
        }
        System.out.println("i am out");*/
      /*  int i = 0;
        while(i<10){
            System.out.println(i);
            i++;
            if (i==5){
                break;}
        }
        System.out.println("i am out");*/


                                             //nested for loop
       for (int i =0;i<6;i++){
            for (int j=0;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }

                                      //use of multiple initialization

      /*  for(int i=1, j=1;j<=5;i=i*10,j++){
            System.out.println(i);
        }*/



    }
}
