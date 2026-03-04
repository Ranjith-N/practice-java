package com.practice.dsa;

import java.util.Arrays;

public class MinimumCoins {

	public static void main(String[] args) {
		
		int coins[] = {25, 10, 5, 1};;
		
		minimumCoinsRequired(coins, 31);

	}
	
	public static Integer minimumCoinsRequired(int[] coins, int v) {
		
		int[] dp = new int[v + 1];
        Arrays.fill(dp, v + 1);
        System.out.println(Arrays.toString(dp));
        
        dp[0] = 0;
        
     // Iterate through all values from 1 to V
        for (int i = 1; i <= v; i++) {
            // Try every coin denomination
            for (int coin : coins) {
                if (i - coin >= 0) {
                    // Update dp[i] if using this coin results in fewer coins
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        System.out.println(Arrays.toString(dp));
int t = Integer.MAX_VALUE;
        
     // If dp[V] is still V + 1, it means no combination was found
        return (dp[v] > v) ? -1 : dp[v];
	}

}
