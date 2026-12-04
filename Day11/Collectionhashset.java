package com.assignment.java;

import java.util.HashSet;

public class Collectionhashset {

	public static void main(String[] args) {
		// 4. A registration system should not allow duplicate email addresses.
//Question: Which collection should be used?
		// hashset because it doesn't allow the duplicate value
		HashSet<String> emails = new HashSet<>();

		emails.add("a@gmail.com");
		emails.add("b@gmail.com");
		emails.add("a@gmail.com");

		System.out.println(emails.size());



	}

}
