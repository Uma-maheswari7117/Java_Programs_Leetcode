import java.util.*;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Integer> num1 = new ArrayList<>();

        for(int i=0; i<n; i++){
            num1.add(sc.nextInt());
        }
        int m = sc.nextInt();

        ArrayList<Integer> num2 = new ArrayList<>();

        for(int i=0; i<m; i++){
            num2.add(sc.nextInt());
        }
        ArrayList<Integer> res=new ArrayList<>();
        for(int i=0; i<n; i++){
            if(num2.contains(num1.get(i)) && !res.contains(num1.get(i)) ){
                res.add(num1.get(i));
            }
        }

        System.out.print(res);
    }
}
