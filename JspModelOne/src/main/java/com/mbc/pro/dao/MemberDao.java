package com.mbc.pro.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.eclipse.jdt.internal.compiler.ast.ReturnStatement;

import com.mbc.pro.db.DBClose;
import com.mbc.pro.db.DBConnection;
import com.mbc.pro.dto.MemberDto;

public class MemberDao {

	private static MemberDao dao = null;
	
	private MemberDao() {
		DBConnection.initConnection();
	}
	public static MemberDao getInstance() {
		if(dao == null) {
			dao = new MemberDao();
		}
		return dao;
	}
	
	// id check
	public int idcheck(String id) {
		
		String sql = " 	select count(*) "
				+ "		from member "
				+ "		where id = ? ";
		
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		
		int count = 0;
		
		try {
			conn = DBConnection.getConnection();
			System.out.println("idcheck 1/3 success");
				
			psmt = conn.prepareStatement(sql);
			psmt.setString(1, id);
			System.out.println("idcheck 2/3 success");
			
			rs = psmt.executeQuery();
			if(rs.next()) {
				count = rs.getInt(1);
			}		
			System.out.println("idcheck 3/3 success");
			
		} catch (SQLException e) {
			System.out.println("idcheck fail");
			e.printStackTrace();
		} finally {
			DBClose.close(psmt, conn, rs);
		}
				
		return count;
	}	
	
	// member insert
	public int addMember(MemberDto dto) {
		
		String sql = " 	insert into member(id, pw, name, email, auth) "
				+ "		values(?, ?, ?, ?, 3) ";
				
		Connection conn = null;
		PreparedStatement psmt = null;
		
		int count = 0;
		
		try {
			conn = DBConnection.getConnection();
			System.out.println("addMember 1/3 success");
				
			psmt = conn.prepareStatement(sql);
			psmt.setString(1, dto.getId());
			psmt.setString(2, dto.getPw());
			psmt.setString(3, dto.getName());
			psmt.setString(4, dto.getEmail());
			System.out.println("addMember 2/3 success");
			
			count = psmt.executeUpdate();	
			System.out.println("addMember 3/3 success");
			
		} catch (SQLException e) {			
			e.printStackTrace();
		} finally {
			DBClose.close(psmt, conn, null);
		}
		return count;
	}
		
	// log-in
	public MemberDto login(String id, String pw) {
		
		String sql = " 	select id, name, email, auth "
				+ "		from member "
				+ "		where id = ? and pw = ? ";
		
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		
		MemberDto dto = null;
		
		try {
			conn = DBConnection.getConnection();
			System.out.println("login 1/3 success");
				
			psmt = conn.prepareStatement(sql);
			psmt.setString(1, id);
			psmt.setString(2, pw);
			System.out.println("login 2/3 success");
			
			rs = psmt.executeQuery();
			if(rs.next()) {
				String _id = rs.getString("id");
				String _name = rs.getString("name");
				String _email = rs.getString("email");
				int _auth = rs.getInt("auth");
				
				dto = new MemberDto(_id, "", _name, _email, _auth);
			}			
			System.out.println("login 3/3 success");
			
		} catch (SQLException e) {			
			e.printStackTrace();
		} finally {
			DBClose.close(psmt, conn, rs);
		}
		
		return dto;
	}
	
}






