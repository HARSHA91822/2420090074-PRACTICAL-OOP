package hmproject;

import java.util.Scanner;

public class string {

	public static void main(String args[]) {
		Scanner h=new Scanner(System.in);
		String str="hello this is java class";
		String str1="hello ";
		String str2="HeLLO";
		String str3="hi how are you";
		String str4="hello";
		String str5="1234";
		String str6="Java234";
		String str7="";
		String str9="  hello java  ";
		System.out.println(str.length());
		System.out.println(str.toUpperCase());
		System.out.println(str2.toLowerCase());
		System.out.println(str.charAt(7));
		//compares both strings and ascii code is output
		System.out.println(str1.compareTo(str2));
		//ignores the case
		System.out.println(str1.compareToIgnoreCase(str2));
		//combines both strings
		System.out.println(str1.concat(str3));
		//returns length of the string
		System.out.println(str.length());
		//checks availability
		System.out.println(str.contains("ell"));
		//checks equal availability
		System.out.println(str1.contentEquals(str2));
		//checks returns boolean as out put/.
		System.out.println(str.endsWith("lo"));
		//checks strings equality
		System.out.println(str1.equals(str2));
		//returns position with integer
		System.out.println(str.indexOf("c"));
		//searches a string for a match against a regular expression.
		System.out.println(str2.matches("[a-zA-Z]+"));
		System.out.println(str5.matches("\\d+"));
		System.out.println(str6.matches("[a-zA-Z]+\\d+"));
		System.out.println(str2.isEmpty());
		System.out.println(String.join("  r", str2, str3, str4));
		System.out.println(str1.lastIndexOf("l"));
		System.out.println(str.replace('l','p'));
		System.out.println(str.replaceFirst("ell","tro"));
		String str10="hi;how;are;you";
		String str8[]=str10.split(" ");//splits the string w.r.t delimiters
     	for(String i:str8) {
     		System.out.println(i);
		}
     	System.out.println(str2.startsWith("j"));
     	System.out.println(str2.subSequence(1,3));
}
}
