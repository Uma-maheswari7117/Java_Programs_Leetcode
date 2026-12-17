import java.util.*;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Integer> num = new ArrayList<>();

        for(int i=0; i<n; i++){
            num.add(sc.nextInt());
        }

        ArrayList<Integer> seen = new ArrayList<>();
        ArrayList<Integer> res = new ArrayList<>();

        for(int i=0; i<n; i++){
            int value = num.get(i);

            if(seen.contains(value)){
                if(!res.contains(value)){
                    res.add(value);
                }
            }
            else{
                seen.add(value);
            }
        }

        System.out.print(res);
    }
}
