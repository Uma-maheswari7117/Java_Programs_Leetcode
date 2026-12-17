import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Integer> num=new ArrayList<>();
        for(int i=0;i<n;i++){
            num.add(sc.nextInt());
        }
        boolean sorted=true;
        for(int i=1;i<n;i++){
            if(num.get(i-1)>num.get(i)){
                 sorted=false;
                break;
            }
        }
        
        System.out.print(sorted);
    }
}
