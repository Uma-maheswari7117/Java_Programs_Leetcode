import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ori=n;
        int ar=0;
        while(n>0){
            int digit=n%10;
            ar=ar+digit*digit*digit;
            n=n/10;
        }
        if(ar==ori){
            System.out.println("Armstrong");
        }else{
            System.out.println("Not Armstromg");
        }
        
    }
}
