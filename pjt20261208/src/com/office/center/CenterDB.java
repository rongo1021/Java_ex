package com.office.center;

import java.util.ArrayList;

public class CenterDB {
	
	/*
	public static void main(String[] args) {
	
		ArrayList<String> list = new ArrayList<String>();
		
		list.add("hello");
		list.add("good");
		
		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
		}
	
	}
	*/
	
	private ArrayList<Member> members = new ArrayList<Member>();

	public void addNewMenber(Member member) {
		this.members.add(member);
		
		for (int i = 0; i < members.size(); i++) {
			System.out.println(members.get(i).getMemId());
			System.out.println(members.get(i).getMemPw());
			System.out.println(members.get(i).getMemMail());
			System.out.println(members.get(i).getMemPhone());
		}
		
	}
	
	public void searchMember(Member currentMember) {
		
		for (int i = 0; i < members.size(); i++) {
			
			if (
			members.get(i).getMemId().equals(currentMember.getMemId())
			&&
			members.get(i).getMemPw().equals(currentMember.getMemPw())
			) {
				System.out.println("회원 정보 있음");
				
				System.out.println(members.get(i).getMemMail());
				System.out.println(members.get(i).getMemPhone());
				
			} else {
				System.out.println("없는듯?");
			}
			
		}
		
	}
	
	
//	for (int i = 0; i < members.size(); i++) {
//		System.out.println(members);
//	}
	
	
}
