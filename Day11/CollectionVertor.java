package com.assignment.java;

import java.util.Vector;

public class CollectionVertor {

	public static void main(String[] args) {
		//3. Scenario: Multiple threads are accessing and modifying a student record collection. You need synchronized collection methods.

//Question: Which collection would you choose?
		//Vector because when synchronized access to a list is required
		Vector<String> students = new Vector<>();

        students.add("Arun");
        students.add("Priya");
        students.add("Kumar");

        System.out.println(students);

	}

}
