package com.collection;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapexample1 {

	public static void main(String[] args) {
		// 2.An e-commerce application stores customer orders. The orders must be displayed in the same order in which customers placed them. Duplicate order IDs should not be allowed.

//Questions:
//
//Which Map implementation will you use?
System.out.println("LinkedHashMap");
//Does it maintain insertion order?
System.out.println("yes,its maintain the insertion order");
//What happens if a duplicate key is inserted?
System.out.println("old value replace by new value,but it insertion position is maintain");

LinkedHashMap<Integer,String> map=new LinkedHashMap<>();

map.put(1,"ice cream");
map.put(2,"apples");
map.put(3,"juice");
System.out.println(map);

System.out.println(map.size());

System.out.println(map.get(1));

System.out.println(map.values());

for(int i:map.keySet()) {
	System.out.print(i+" ");
}
System.out.println();

for(String i:map.values()) {
	System.out.print(i+" ");
}
System.out.println();
for(Map.Entry<Integer,String> entry:map.entrySet()) {
	System.out.print(entry.getKey()+" "+entry.getValue()+" ");
}
	}

}
