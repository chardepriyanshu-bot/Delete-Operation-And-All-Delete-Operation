/*
 * Q2. Delete-One Operation (Remove First Occurrence of a Token)
=================================================
If a patient leaves the queue without consultation, the hospital removes only the first occurrence of their token.

Question:
Given the tokens:
tokens = {10, 11, 12, 11, 13, 14}

The patient with token 11 leaves.
Write a program to delete only the first occurrence of token 11.

Expected Output:
{10, 12, 11, 13, 14}

&&

Q3. Delete-All Operation (Remove All Tokens of a Cancelled Patient)
=================================================
If a patient mistakenly has multiple tokens and cancels their visit, the hospital deletes all occurrences of their token.

Question:
Given the tokens:
tokens = {21, 22, 22, 23, 24, 22, 25}

The patient with token 22 cancels.
Write a program to remove all occurrences of 22.

Expected Output:
{21, 23, 24, 25}
 */


package lab.array;

import java.util.Arrays;
import java.util.Scanner;

public class DeleteOperation {
	
	public static int[] delete(int[] patientList, int token) {
		
		int[] newList=new int[patientList.length-1];
		int index=0,count=1;
		for(int element:patientList) {
			if(token==element && count==1) {
				count=0;
				continue;
			}
			else {
				newList[index++]=element;
			}
		}
		
		return newList;
	}
	public static int[] deleteAll(int[] patientList, int token) {
			
			int[] newList=new int[patientList.length];
			int index=0,count=0;
			for(int element:patientList) {
				if(token==element) {
					count++;
					newList[index++]=Integer.MIN_VALUE;
				}
				else {
					newList[index++]=element;
				}
			}
			System.out.println(count++);
			int[] modifyList=new int[newList.length-count+1];
			int i=0;
			for(int element:newList) {
				if(element==Integer.MIN_VALUE) {
					continue;
				}
				else {
					modifyList[i++]=element;
				}
			}
			
			
			return modifyList;
		}
	
	public static void main(String[] args) {
		 int [] patientList= {21, 22, 22, 23, 24, 22, 25};
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter your token: ");
		 int token=sc.nextInt();
		 System.out.println(Arrays.toString(delete(patientList,token)));
		 System.out.println(Arrays.toString(deleteAll(patientList,token)));
		 sc.close();
	}

}
