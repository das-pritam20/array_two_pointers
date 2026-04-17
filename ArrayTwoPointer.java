/*
 Q1. Detect Duplicate Product IDs
The company occasionally receives duplicate product entries due to synchronization 
errors between branch servers.
Write a Java program to print all duplicate product IDs from a given product list.

Example:

Input:
productIDs = [101, 205, 101, 310, 101, 420, 605, 205, 518, 420]

Output:
Duplicate Product IDs: 101 205 420
 */

package com.nit.array_two_pointers;

public class ArrayTwoPointer {
	public static void findDuplicate(int[] productIDs) {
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
			if(found == 0 && count>1) {
				System.out.print(" " + productIDs[i]);
			}
		}
	}
	
	public static void main(String[] args) {
		int[] productIDs = {101, 205, 101, 310, 101, 420, 605, 205, 518, 420} ;
		System.out.print("Duplicate Product IDs:");
		findDuplicate(productIDs);
	}
}
