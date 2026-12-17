import java.util.*;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Integer> num1 = new ArrayList<>();

        for(int i=0; i<n-1; i++){
            num1.add(sc.nextInt());
        }

        int sum = 0;

        for(int i=0; i<n-1; i++){
            sum += num1.get(i);
        }

        int exp = n * (n + 1) / 2;

        System.out.print(exp - sum);
    }
}
