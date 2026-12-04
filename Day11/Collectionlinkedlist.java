package com.assignment.java;

import java.util.LinkedList;

public class Collectionlinkedlist {

	public static void main(String[] args) {
		// 2. Scenario: You are developing a music player. Users can add songs at the beginning, remove songs from the end, and navigate through songs.

//Question: Which collection is suitable?
		//LinkedList beacause easy insertion and deletion at beginning and ending
		LinkedList<String> str=new LinkedList<>();
		str.addFirst("song 1");
		str.addLast("song 2");
		System.out.println(str);
		str.removeLast();
		System.out.println(str);

	}

}
