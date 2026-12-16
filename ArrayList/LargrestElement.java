import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Integer> nums = new ArrayList<>();

        for(int i = 0; i < n; i++){
            nums.add(sc.nextInt());
        }

        int largest = nums.get(0);

        for(int i = 1; i < n; i++){
            if(nums.get(i) > largest){
                largest = nums.get(i);
            }
        }

        System.out.print(largest);
    }
}
