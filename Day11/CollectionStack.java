package com.assignment.java;

import java.util.Stack;

public class CollectionStack {

	public static void main(String[] args) {
		// 5. Scenario: You are developing a text editor. You need to maintain recent operations and retrieve the latest operation first.

//Question: Which collection would you use?
		//stack because last in first out
		Stack<String> operations = new Stack<>();

		operations.push("Type");
		operations.push("Copy");
		operations.push("Paste");

		System.out.println(operations.pop());



	}

}
