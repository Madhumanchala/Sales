//package com.comunus.sales.config;
//
//
//import java.util.Arrays;
//import java.util.HashSet;
//import java.util.List;
//import java.util.Set;
//import java.util.stream.Collectors;
//
//public class demo {
//	
//	//2,1,10,15,8,49,25,98,98,32,1,49 
//		//Using java 8 stream api, find the duplicates in the list of integers provided
//
//	public static void main(String[] args) {
//		List<Integer> numbers=  Arrays.asList(2,1,10,15,8,49,25,98,98,32,1,49);
//		Set<Integer> seen=new HashSet<>();
//		List<Integer> duplicates = numbers.stream().filter(n -> ! seen.add(n))
//				.collect(Collectors.toList());
//		System.out.println("Duplicate Elements "+duplicates);
//		
//	}
//	}
