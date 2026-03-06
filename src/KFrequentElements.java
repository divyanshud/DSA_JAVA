import java.util.*;

public class KFrequentElements {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> frequencyMap = new HashMap();
        for(int n: nums){
            frequencyMap.merge(n,1,Integer::sum);
        }
        ArrayList<Integer>[] list = new ArrayList[nums.length+1];

        for(int i =0;i<=nums.length;i++)
            list[i] = new ArrayList<Integer>();

        frequencyMap.forEach((k1, v) -> list[v].add(k1));

        System.out.println(Arrays.toString(list));
        int[] result = new int[k];
        int index = 0;
        for(int i = nums.length; i>=0;i--){
            if((list[i].size()>0) && (index < k)){
                for(int record: list[i]){
                    result[index] = record;
                    index++;
                    if(index == k){
                        break;
                    }
                }
            }
        }
        return result;
    }


    public static void main(String[] args){
        int[] nums = {1,1,1,2,2,3,4,3,2,1,3};
        KFrequentElements obj = new KFrequentElements();
        System.out.println(Arrays.toString(obj.topKFrequent(nums,2)));
    }
}
