package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import dto.DeptDTO;

public class DeptDAO {
	
	private Connection getConnection() throws ClassNotFoundException, SQLException {  // DBMS 접속
		Class.forName("oracle.jdbc.driver.OracleDriver");
	    Connection conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1522:xe", "scott", "tiger");
		return conn;
	}
	
	public List<DeptDTO> select() {  //DEPT table Select
		List<DeptDTO> list = new ArrayList<DeptDTO>();
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		
		try {
		    conn = getConnection();
		    stmt = conn.createStatement();
		    rs = stmt.executeQuery("SELECT * FROM dept");
		    while (rs.next()) {
		    	int deptno = rs.getInt("deptno");
		    	String dname = rs.getString("dname");
		    	String loc = rs.getString("loc");
		        list.add(new DeptDTO(deptno, dname, loc));
		    }
		} catch (SQLException e) {
			System.out.println("데이터베이스 오류: " + e.getMessage());
		} catch (ClassNotFoundException e) {
			System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		} finally {
		    try {
		        if (rs != null) rs.close();
		        if (stmt != null) stmt.close();
		        if (conn != null) conn.close();
		    } catch (SQLException e) {
		    	System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage());
		    }
		}

		return list;
		
	}
	
	public DeptDTO selectOne(int deptno) {
	    Connection conn = null;
	    Statement stmt = null;
	    ResultSet rs = null;
	    DeptDTO dto = null;

	    try {
	        conn = getConnection();
	        stmt = conn.createStatement();
	        rs = stmt.executeQuery("SELECT * FROM dept WHERE deptno = " + deptno);

	        if (rs.next()) {
	            String dname = rs.getString("dname");
	            String loc = rs.getString("loc");
	            dto = new DeptDTO(deptno, dname, loc);
	        }

	    } catch (SQLException e) {
	        System.out.println("데이터베이스 오류: " + e.getMessage());
	    } catch (ClassNotFoundException e) {
	        System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
	    } finally {
	        try {
	            if (rs != null) rs.close();
	            if (stmt != null) stmt.close();
	            if (conn != null) conn.close();
	        } catch (SQLException e) {
	            System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage());
	        }
	    }

	    return dto;
	}
	
	public void insert(DeptDTO dto) { //dept insert data
		Connection conn = null;
		Statement stmt = null;
		
		try {
		    conn = getConnection();
		    stmt = conn.createStatement();
		    stmt.executeUpdate(String.format("INSERT into dept (deptno, dname, loc) values(%d, '%s', '%s')", dto.getDeptno(), dto.getDname(), dto.getLoc()));
		    
		} catch (SQLException e) {
			System.out.println("데이터베이스 오류: " + e.getMessage());
		} catch (ClassNotFoundException e) {
			System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		} finally {
		    try {
		        if (stmt != null) stmt.close();
		        if (conn != null) conn.close();
		    } catch (SQLException e) {
		    	System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage());
		    }
		}
	}
	
	public void update(DeptDTO dto) { //dept update data
		Connection conn = null;
		Statement stmt = null;
		
		try {
		    conn = getConnection();
		    stmt = conn.createStatement();
		    stmt.executeUpdate(String.format("UPDATE dept set dname = '%s', loc = %s' where deptno = %d", dto.getDname(), dto.getLoc(), dto.getDeptno()));
		    
		} catch (SQLException e) {
			System.out.println("데이터베이스 오류: " + e.getMessage());
		} catch (ClassNotFoundException e) {
			System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		} finally {
		    try {
		        if (stmt != null) stmt.close();
		        if (conn != null) conn.close();
		    } catch (SQLException e) {
		    	System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage());
		    }
		}
	}
	
	public DeptDTO deleteOne(int deptno) { //dept delete data
		Connection conn = null;
		Statement stmt = null;
		DeptDTO dto = null;
		
		try {
		    conn = getConnection();
		    stmt = conn.createStatement();
		    stmt.executeUpdate("DELETE from dept where deptno = " + deptno);
		    
		} catch (SQLException e) {
			System.out.println("데이터베이스 오류: " + e.getMessage());
		} catch (ClassNotFoundException e) {
			System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		} finally {
		    try {
		        if (stmt != null) stmt.close();
		        if (conn != null) conn.close();
		    } catch (SQLException e) {
		    	System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage());
		    }
		}
		
		return dto;
	}
	
}
