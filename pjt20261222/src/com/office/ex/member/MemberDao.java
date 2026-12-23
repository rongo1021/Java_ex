package com.office.ex.member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class MemberDao extends DatabaseConnection {

	public int insertNewMember(MemberDto memberDto) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;
		
		try {
			
			Class.forName(DRIVER);
			
			conn = getConnetction();
			
			String sql = "insert into tbl_member(memId, memPw, memMail, memPhone) " + "value(?, ?, ?, ?)";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, memberDto.getMemId());
			pstmt.setString(2, memberDto.getMemPw());
			pstmt.setString(3, memberDto.getMemMail());
			pstmt.setString(4, memberDto.getMemPhone());
			
			result = pstmt.executeUpdate();
			
			if (result <= 0) {
				System.out.println("FAIL");
			} else {
				System.out.println("SUCCESS");
			}
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
		} finally {
			
			try {
				
				if (pstmt != null) pstmt.close();
				if (conn != null) pstmt.close();
				
			} catch (Exception e2) {
				
				e2.printStackTrace();
				
			}
			
		}
		
		
		return result;
	}

	public MemberDto selectMemberByMemIdAndMemPw(MemberDto memberDto) {

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		ArrayList<MemberDto> memberDtos = new ArrayList<MemberDto>();
		
		try {
			
			Class.forName(DRIVER);
			
			conn = getConnetction();
			
			/*
			String sql =  "select * from tbl_member " + "where memId = ? and memPw = ?";
			
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, memberDto.getMemId());
			pstmt.setString(2, memberDto.getMemPw());
			
			rs = pstmt.executeQuery();
			*/
			
			Statement stmt = conn.createStatement();
			String sql = "select * from tbl_member where memId = '" + memberDto.getMemId() + "' and memPw = '" + memberDto.getMemPw() + "'";
			
			rs = stmt.executeQuery(sql);
			
			while (rs.next()) {
				
				MemberDto dto = new MemberDto();
				
				int memNo = rs.getInt("memNo");
				String memId = rs.getString("memId");
				String memPw = rs.getString("memPw");
				String memMail = rs.getString("memMail");
				String memPhone = rs.getString("memPhone");
				String memRegDate = rs.getString("memRegDate");
				
				dto.setMemNo(memNo);
				dto.setMemId(memId);
				dto.setMemPw(memPw);
				dto.setMemMail(memMail);
				dto.setMemPhone(memPhone);
				dto.setMemRegDate(memRegDate);
				
				memberDtos.add(dto);
				
			}
			
			if (memberDtos.size() > 0) {
				System.out.println("탐색 완료");
			} else {
				System.out.println("탐색 실패");
			}
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
		} finally {
			
			try {
				
				if (pstmt != null) pstmt.close();
				if (conn != null) pstmt.close();
				
			} catch (Exception e2) {
				
				e2.printStackTrace();
				
			}
			
		}
		
		return memberDtos.size() > 0 ? memberDtos.get(0) : null;
		
	}

	public int deleteMemberByMemIdAndMemPw(MemberDto memberdto) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;
		
		try {
			
			Class.forName(DRIVER);
			
			conn = getConnetction();
			
			String sql = "delete from tbl_member " + "where memId = ?";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, memberdto.getMemId());
			
			result = pstmt.executeUpdate();
			
			if (result <= 0) {
				System.out.println("실패");
			} else {
				System.out.println("성공");
			}
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
		} finally {
			
			try {
				
				if (pstmt != null) pstmt.close();
				if (conn != null) pstmt.close();
				
			} catch (Exception e2) {
				
				e2.printStackTrace();
				
			}
			
		}
		
		return result;
	}

	public int updateByMemId(MemberDto memberDto) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;
		
		try {
			
			Class.forName(DRIVER);
			
			conn = getConnetction();
			
			String sql = "update tbl_member " + "set memPw = ?, memMail = ?, memPhone = ? " + "where memId = ?";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1, memberDto.getMemPw());
			pstmt.setString(2, memberDto.getMemMail());
			pstmt.setString(3, memberDto.getMemPhone());
			pstmt.setString(4, memberDto.getMemId());
			
			result = pstmt.executeUpdate();
			
			if (result <= 0) {
				System.out.println("실패");
			} else {
				System.out.println("성공");
			}
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
		} finally {
			
			try {
				
				if (pstmt != null) pstmt.close();
				if (conn != null) pstmt.close();
				
			} catch (Exception e2) {
				
				e2.printStackTrace();
				
			}
			
		}
		
		return result;
	}

}
