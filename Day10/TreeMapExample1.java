package com.collection;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample1 {

	public static void main(String[] args) {
		// 3.Scenario: A college stores student roll numbers and student names. The records must always be displayed in ascending order of roll numbers.

//Questions:
//
//Which Map implementation will you use?
System.out.println("TreeMap");
//How are keys sorted?
System.out.println("ascending order");
//Can duplicate keys be stored?
System.out.println("no duplicate values are not allowed");

TreeMap<Integer,String> e=new TreeMap<>();
e.put(1,"nivitha");
e.put(2,"swetha");
e.put(3,"sona");
e.put(4, "anu");
e.put(5, "dharshini");
System.out.println(e);
System.out.print(e.get(1));
System.out.println(e.remove(1));

System.out.println(e.size());
for(int i:e.keySet()) {
	System.out.print(i+" ");
}
for(String i:e.values()) {
	System.out.print(i+" ");
}

for(Map.Entry<Integer,String> entry:e.entrySet()) {
	System.out.print(entry.getKey()+" "+entry.getValue()+" ");
}
}

}
