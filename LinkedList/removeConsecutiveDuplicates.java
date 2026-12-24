import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        LinkedList<Integer> num=new LinkedList<>();
        for(int i=0;i<n;i++){
            num.add(sc.nextInt());
        }
        LinkedList<Integer> re=new LinkedList<>();
        re.add(num.get(0));
        for(int i=1;i<n;i++){
            if(!re.getLast().equals(num.get(i))){
                re.add(num.get(i));
            }
        }
        System.out.println(re);
    }
}
