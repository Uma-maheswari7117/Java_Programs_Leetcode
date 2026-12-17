import java.util.*;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Integer> num = new ArrayList<>();

        for(int i=0; i<n; i++){
            num.add(sc.nextInt());
        }

        int large = num.get(0);
        int sec = Integer.MIN_VALUE;

        for(int i=1; i<n; i++){
            if(num.get(i) > large){
                sec = large;
                large = num.get(i);
            }
            else if(num.get(i) > sec && num.get(i) != large){
                sec = num.get(i);
            }
        }

        if(sec == Integer.MIN_VALUE){
            System.out.print(-1);
        }
        else{
            System.out.print(sec);
        }
    }
}
