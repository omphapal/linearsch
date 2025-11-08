package linearsch;

public class Solution {
	public static void main(String[] args) {
		
		//Create an instance of the soltion class to call its method
		Solution sol=new Solution();
		
		//Test case 1
		int [][]accounts1= {
				{1,2,3},
				{3,2,1}
		};
		System.out.println("Test case 1 Input [1,2,3],[3,2,1]");
		int result1=sol.maximumWealth(accounts1);
		System.out.println("Richest wealth "+result1);//Expected 6
		System.out.println("---------");
	
		
		//Test Case 2
		int [][] accounts2= {
				{1,5},
				{7,3},
				{3,5}
		};
		System.out.println("Test case2 input[1,5,],[7,3],[3,5]");
		int result2=sol.maximumWealth(accounts2);
		System.out.println("Richest wealth"+result2);//Expected 10
		System.out.println("-------------");
		
		//Test case 3
		int[][]accounts3= {
				{2,8,7},
				{7,1,3},
				{1,9,5}
		};
		System.out.println("Test Case 3 Input: [[2, 8, 7], [7, 1, 3], [1, 9, 5]]");
        int result3 = sol.maximumWealth(accounts3);
        System.out.println("Richest wealth: " + result3); // Expected: 17
        System.out.println("--------------------");
	}

	public int maximumWealth(int[][]accounts) {
		//Initialize a variable to track the maximum wealth found so far
		//we can use 0 or Integer.MIN_VALUE
		int maxWealthSoFar=0;
		
		//This is main "Linear Search"(or linear Scan)
		//we iterate through each cutomer(each row)
		for(int i=0; i<accounts.length; i++) {
			
			//for each customer ,calculate their total wealth
			int currentCustomerWealth=0;
			
			
			//This is nested linear scan throgh all their bank account(each column in the row)
			for(int j=0; j<accounts[i].length; j++) {
				currentCustomerWealth +=accounts[i][j];
			}
			
			//After summing this cutomer's wealth ,compare it to the max we've soon
			//This is the "check" part of our search for the max Value
			if(currentCustomerWealth >maxWealthSoFar) {
				maxWealthSoFar =currentCustomerWealth;
			}
			
			//A more concise way to write if block
			//maxwealthsoFar =Math.max
		}
		
		
		return maxWealthSoFar;
		
		
		
	}
}
