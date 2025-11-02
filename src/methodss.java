public class methodss {
    public static boolean isprime (int x){
        int boo = 0;
        for (int i=1;i<=x/2;i++){
            if (x%i==0){
                boo++;
            }
        }return boo==1;
    }
    public static void main (String[]args){
        System.out.println( isprime(13));

        int n = 13;
        int count=0;
        for (int  i = 1 ;i<= n;i++){
            if (n%i==0){
                count = count +1;
            }
        }
        if (count==2){
            System.out.println("its a prime");
        }else {
            System.out.println(" not a prime");
        }

    }
}

