package com.office.ex.member;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MemberDao {
	
	public int insertNewMember(MemberDto memberDto) {
		
		final String DRIVER = "com.mysql.cj.jdbc.Driver";
		final String URL = "jdbc:mysql://localhost:3306/db_ourmember";
		final String USERNAME = "root";
		final String PASSWORD = "1234";
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;
		
		try {
			// 1. 드라이버 로딩 in 메모리
			Class.forName(DRIVER);
			
			// 2. app과 database 연결 - Connection
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			// 3. 작업지시서 - Query
			String sql =  "insert into tbl_member(memId, memPw, memMail) "
						+ "value(?, ?, ?)";
			
			// 4. 일꾼 구인 - PreparedStatement
			pstmt = conn.prepareStatement(sql);
			
			// 5. 일꾼한테 데이터를 주입
			pstmt.setString(1, memberDto.getMemId());
			pstmt.setString(2, memberDto.getMemPw());
			pstmt.setString(3, memberDto.getMemMail());
			
			// 6. 일꾼한테 업무 지시 한다.  | int -> 쿼리문이 영향을 끼친 행의 개수
			result = pstmt.executeUpdate();   // 0:실패 , 1:성공
			
			if (result <= 0) {
				System.out.println("FAIL");
			} else {
				System.out.println("SUCCESS");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			// 7. 외부 자원 해제
			try {
				
				// 8. 외부 자원 객체가 null인지 아닌지 판단한다.
				// 9. 외부 자원 객체 해제 순서 정한다.
				if(pstmt != null) pstmt.close();
				if (conn != null) conn.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
				
			}
			
		}
		
		return result;
		
	}

	public void selectMemberByMemIdAndMemPw(MemberDto memberDto) {
		
		final String DRIVER = "com.mysql.cj.jdbc.Driver";
		final String URL = "jdbc:mysql://localhost:3306/db_ourmember";
		final String USERNAME = "root";
		final String PASSWORD = "1234";
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		ArrayList<MemberDto> memberDtos = new ArrayList<MemberDto>();
		
		try {
			// 1. 드라이버 로딩 in 메모리
			Class.forName(DRIVER);
			
			// 2. app과 database 연결 - Connection
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			// 3. 작업지시서 - Query
			String sql =  "select * from tbl_member(memId, memPw, memMail) "
						+ "where memId = ? and memPw = ?";
			
			// 4. 일꾼 구인 - PreparedStatement
			pstmt = conn.prepareStatement(sql);
			
			// 5. 일꾼한테 데이터를 주입
			pstmt.setString(1, memberDto.getMemId());
			pstmt.setString(2, memberDto.getMemPw());
			
			// 6. 일꾼한테 업무 지시 한다.  | int -> 쿼리문이 영향을 끼친 행의 개수
			rs = pstmt.executeQuery();   // 0:실패 , 1:성공
			
			while (rs.next()) {
				
				MemberDto dto = new MemberDto();
				
				int memNo = rs.getInt("memNo");
				String memId = rs.getString("memId");
				String memPw = rs.getString("memPw");
				String memMail = rs.getString("memMail");
				String memPhone = rs.getString("memPhone");
				
				dto.setMemNo(memNo);
				dto.setMemId(memId);
				dto.setMemPw(memPw);
				dto.setMemMail(memMail);
				
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			// 7. 외부 자원 해제
			try {
				
				// 8. 외부 자원 객체가 null인지 아닌지 판단한다.
				// 9. 외부 자원 객체 해제 순서 정한다.
				if(pstmt != null) pstmt.close();
				if (conn != null) conn.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
				
			}
			
		}
		
	}

}
