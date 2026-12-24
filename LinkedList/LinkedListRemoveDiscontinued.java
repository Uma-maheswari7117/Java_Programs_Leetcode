import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        LinkedList<Integer> num=new LinkedList<>();
        for(int i=0;i<n;i++){
            num.add(sc.nextInt());
        }
        int a=sc.nextInt();
        LinkedList<Integer> re=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(a.equal(num.get(i))){
                re.add(num.get(i));
            }
        }
        System.out.println(re);
    }
}
