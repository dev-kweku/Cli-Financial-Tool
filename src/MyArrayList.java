import java.util.*;

public class MyArrayList {
    public void myArrayList(){



        List<String> items = new ArrayList<>(List.of("apple", "mango", "avocado", "cocoa", "lemon"));
        System.out.println(items.getLast());
        System.out.println(items);

        int ind=items.indexOf("avocado");
        System.out.println(ind);
        items.set(1,"water melon");

        System.out.println(items);

        List<Integer> nums=new ArrayList<>(Arrays.asList(1,3,2,4,5,7,2));
         Collections.sort(nums);
        System.out.println(nums);
        Collections.shuffle(nums);
        System.out.println(nums);
        int count =Collections.frequency(nums,1);
        System.out.println(count);
    }

    public static int[] TwoSum(int[] nums,int target){
        Map<Integer,Integer> seen=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int compliment=target-nums[i];
            if(seen.containsKey(compliment)){
                return new int[] {seen.get(compliment),i};
            }
            seen.put(nums[i],i);
        }
        return new int[] {};
    }
}
