import java.util.*;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Integer> num1 = new ArrayList<>();

        for(int i=0; i<n; i++){
            num1.add(sc.nextInt());
        }
        ArrayList<Integer> res=new ArrayList<>();
        for(int i=0;i<n;i++){
            int c=0;
            for(int j=0;j<n;j++){
                if(num1.get(i)==num1.get(j)){
                    c++;
                }
                
            }
            if(!res.contains(num1.get(i))){
                res.add(num1.get(i));
            
            System.out.println(num1.get(i)+" ->"+c);
            }
        }
        
        

       
    }
}
