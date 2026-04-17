/*
Q3. Find Frequency of Product Sales

To determine the popularity of products, the marketing team wants to know how many times
each product was sold.
Write a Java program to display the frequency of each product ID in the sales list.

Example:
Input:
salesData = [101, 102, 101, 103, 104, 102, 101, 104, 104]

Output:
101 → 3 times
102 → 2 times
103 → 1 time
104 → 3 times
*/

package com.nit.array_two_pointers;

public class FrequencyOfProduct {
	public static void findFrequency(int[] productIDs) {
		for(int i = 0; i<productIDs.length; i++) {
			int count = 1, found = 0;
			for(int j = 0; j<productIDs.length; j++) {
				if(productIDs[i] == productIDs[j] && i<j) {
					count++;
				}
				if(productIDs[i] == productIDs[j] && i>j) {
					found++;
					break;
				}
			}
			if(found == 0) {
				System.out.println(productIDs[i] + " --> " + count);
			}
		}
	}
	
	public static void main(String[] args) {
		int[] productIDs = {101, 205, 101, 310, 101, 420, 605, 205, 518, 420} ;
		findFrequency(productIDs);
	}
}
