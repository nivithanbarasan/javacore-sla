package com.assignment.java;

import java.util.ArrayList;

public class Collectionarraylist {

	public static void main(String[] args) {
		//1.Scenario: You are developing a student management application. You need to store student marks, allow duplicate marks, and retrieve marks using an index.
    	//Question: Which collection would you use and why?
		
		// arraylist,beacause its allow the duplicate values,easy to access the index .
		ArrayList<Integer> arr=new ArrayList<>();
		arr.add(50);
		arr.add(90);
		arr.add(80);
		arr.add(50);
		System.out.println(arr);
		System.out.println(arr.get(1));
	}

}
