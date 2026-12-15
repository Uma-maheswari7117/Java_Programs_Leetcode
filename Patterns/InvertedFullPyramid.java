import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        for(int i=1;i<=a;i++){
            for(int j=0;j<i-1;j++){
                System.out.print(" ");
            }
            for(int j=0;j<a*2-2*i+1;j++){
                System.out.print("*");
            }
             System.out.println();
        }
        
    }
}
