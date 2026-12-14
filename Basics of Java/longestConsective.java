import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] arr = {1, 1, 0, 1, 1, 1, 0, 1};
        int longest=1; 
        int  c=0;
        for(int i=0;i<arr.length;i++){
          
           if(arr[i]==1){
               c++;
               if(c>longest){
                longest=c;
                }
           }else{
               c=0;
           }
            
        }
        System.out.print(longest);
    }
}
