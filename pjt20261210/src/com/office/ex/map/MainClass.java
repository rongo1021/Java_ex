package com.office.ex.map;

import java.util.HashMap;
import java.util.Iterator;

public class MainClass {

	public static void main(String[] args) {
		
		// HashMap
		
		HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
		
		// 데이터 추가
		
		hashMap.put("박찬호", 80);
		hashMap.put("박지성", 90);
		hashMap.put("박세리", 100);
		
		// 데이터 조회
		
		int score = hashMap.get("박찬호");
		System.out.println("score: " + score);
		score = hashMap.get("박세리");
		System.out.println("score: " + score);
		
		// 전체 데이터 조회
		
		Iterator<String> iter = hashMap.keySet().iterator();	// 키 모음
		
		while (iter.hasNext()) {	// 다음 요소의 존재 여부를 불리언 타입으로 반환해준다.
			String key = iter.next();
			int value = hashMap.get(key);
			System.out.println("key: " + key + ", value: " + value);
		}	
			
		// 데이터 수정	
		
		System.out.println("박찬호: " + hashMap.get("박찬호"));
		
		hashMap.put("박찬호", 100);
		
		System.out.println("박찬호: " + hashMap.get("박찬호"));
		
		// 데이터 삭제
		
		hashMap.remove("박찬호");
		
		iter = hashMap.keySet().iterator();
		
		while (iter.hasNext()) {	// 다음 요소의 존재 여부를 불리언 타입으로 반환해준다.
			String key = iter.next();
			int value = hashMap.get(key);
			System.out.println("key: " + key + ", value: " + value);
		}	
		
	}
	
}
