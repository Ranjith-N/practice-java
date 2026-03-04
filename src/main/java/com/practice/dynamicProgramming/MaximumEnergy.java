package com.practice.dynamicProgramming;

import java.util.Arrays;

public class MaximumEnergy {

	public static void main(String[] args) {
		
		int[] costs = { 5, 10, 15};
		int[] energy = { 10,20,30};
		int totalMoney = 20 ;
		System.out.println(maxEnergy(costs, energy, totalMoney));;
		
	}
	
	public static double maxEnergy(int[] costs, int[] energy, int totalMoney){
		double[] ratio = new double[costs.length];
		
		for(int i=0; i<costs.length; i++) {
			ratio[i] = Double.valueOf(energy[i])/Double.valueOf(costs[i]);
		}
		System.out.println(Arrays.toString(ratio));
		int remainingMoney = totalMoney;
		double energyAcquired= 0;
		while(remainingMoney > 0) {
			int index = findMaxIndex(ratio);
			if(remainingMoney - costs[index] >= 0) {
				System.out.println(remainingMoney);
				remainingMoney = remainingMoney - costs[index];
				energyAcquired +=energy[index];
				ratio[index] = 0;
			}else if(remainingMoney - costs[index] < 0) {
				energyAcquired += (Double.valueOf(remainingMoney)/Double.valueOf(costs[index]))*energy[index];
				remainingMoney = 0;
			}
			System.out.println(remainingMoney +":"+ index+":"+ energyAcquired);

		}
		System.out.println(energyAcquired);
		return energyAcquired;
	}
	
	public static int findMaxIndex(double[] ratio) {
		int res = 0;
		double maxValue = 0;
		
		for(int i=0; i<ratio.length; i++) {
			if(maxValue<ratio[i]) {
				res = i;
				maxValue = ratio[i];
			}
		}
		
		return res;
	}
	
	

}
