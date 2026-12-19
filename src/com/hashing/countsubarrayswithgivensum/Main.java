/**
 * 
 */
package com.hashing.countsubarrayswithgivensum;

import java.util.HashMap;

/**
 * 
 */
public class Main {
	public static void main(String[] args) {
		
		int[] nums = {1,1,1};
		int k = 2;
		Main main = new Main();
		System.out.println(main.subarraySum(nums, k));
	}
	
	public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map =new HashMap<Integer,Integer>();
     
     int preSum=0;
     int count=0;
     map.put(0,1);

     for(int i =0; i < nums.length;i++){
         preSum+=nums[i];
         int reqSum = preSum - k;

         if(map.containsKey(reqSum)){
             count+=map.get(reqSum);
         }

         map.put(preSum,map.getOrDefault(preSum,0)+1);
     }
     return count;
     
 }

}
