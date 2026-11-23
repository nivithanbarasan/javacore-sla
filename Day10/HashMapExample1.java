package com.collection;

import java.util.HashMap;
import java.util.Map;

public class HashMapExample1 {

	public static void main(String[] args) {
		// 1.Scenario:A company maintains employee records. Each employee has a unique Employee ID and an Employee Name. When a new employee is added with an existing ID, 
//		the old employee name should be replaced.
//      Questions:
//         Which Map implementation will you use?
		System.out.println("Hashmap because it store key pairs");
//         Can duplicate keys be stored?
		System.out.println("no,hashmap doesn't allow duplicate");
//         What happens when the same key is inserted again?
		System.out.println("old value replace by new value");
		HashMap<Integer,String> e=new HashMap<>();
		e.put(101,"Nivitha");
		e.put(102,"swetha");
		e.put(103, "dharshini");
		System.out.println(e);
		System.out.println(e.get(101));
		System.out.println(e.remove(101));
		System.out.println(e);
		//  keys
		System.out.println(e.size());
		for(int i: e.keySet()) {
			System.out.print(i +" ");
		}
		System.out.println();
		//values
		for(String i: e.values()) {
			System.out.print(i +" ");
		}
		System.out.println();
		for(Map.Entry<Integer,String> entry: e.entrySet()) {
			System.out.print( entry.getKey()+" "+entry.getValue()+" ");
		}

	}

}
