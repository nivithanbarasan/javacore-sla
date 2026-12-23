package com.student.project.util;

public class Htmlutil {

	public static String escape(String value) {
		if(value==null) {
			return "";
		}
			return value.replace("&", "&amp").replace("<","&lt;")
					.replace(">", "&gt;")
					.replace("\"", "&quot;")
					.replace("'","&#39;");
							}

	}



