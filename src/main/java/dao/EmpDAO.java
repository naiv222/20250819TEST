package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import dto.EmpDTO;


public class EmpDAO {
	
	private Connection getConnection() throws ClassNotFoundException, SQLException {  // DBMS 접속
		Class.forName("oracle.jdbc.driver.OracleDriver");
	    Connection conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1522:xe", "scott", "tiger");
		return conn;
	}
	
	public List<EmpDTO> select() {
		List<EmpDTO> list = new ArrayList<EmpDTO>();
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		
		try {
		    conn = getConnection();
		    stmt = conn.createStatement();
		    rs = stmt.executeQuery("SELECT empno, ename, job, mgr, to_char(hiredate, 'YYYY-MM-DD') as hiredate, sal, comm, deptno FROM emp");
		    while (rs.next()) {
		    	int empno = rs.getInt("empno");
		    	String ename = rs.getString("ename");
		    	String job = rs.getString("job");
		    	Integer mgr = rs.getObject("mgr", Integer.class);
		    	String hiredate = rs.getString("hiredate");
		    	int sal = rs.getInt("sal");
		    	Integer comm = rs.getObject("comm", Integer.class);
		    	int deptno = rs.getInt("deptno");
		    	EmpDTO dto = new EmpDTO(empno, ename, job, mgr, hiredate, sal, comm, deptno);
		        list.add(dto);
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
	
	public EmpDTO selectOne(int empno) {
		Connection conn = null;
	    Statement stmt = null;
	    ResultSet rs = null;
	    EmpDTO dto = null;
	    
	    try {
	        conn = getConnection();
	        stmt = conn.createStatement();
	        rs = stmt.executeQuery("SELECT empno, ename, job, mgr, to_char(hiredate, 'YYYY-MM-DD') as hiredate, sal, comm, deptno FROM emp WHERE empno = " + empno);

	        if (rs.next()) {
		    	String ename = rs.getString("ename");
		    	String job = rs.getString("job");
		    	Integer mgr = rs.getObject("mgr", Integer.class);
		    	String hiredate = rs.getString("hiredate");
		    	int sal = rs.getInt("sal");
		    	Integer comm = rs.getObject("comm", Integer.class);
		    	int deptno = rs.getInt("deptno");
	            dto = new EmpDTO(empno, ename, job, mgr, hiredate, sal, comm, deptno);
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
	
	public void insert(EmpDTO dto) {
		Connection conn = null;
		Statement stmt = null;
		
		try {
		    conn = getConnection();
		    stmt = conn.createStatement();
		    stmt.executeUpdate(String.format("INSERT into emp (empno, ename, job, mgr, hiredate, sal, comm, deptno) values (%d, '%s', '%s', %d, to_date('%s', 'YYYY-MM-DD'), %d, %d, %d)",
		    		dto.getEmpno(), dto.getEname(), dto.getJob(), dto.getMgr(), dto.getHiredate(), dto.getSal(), dto.getComm(), dto.getDeptno()));
		    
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
	
	public void update(EmpDTO dto) {
		Connection conn = null;
		Statement stmt = null;
		
		try {
		    conn = getConnection();
		    stmt = conn.createStatement();
		    stmt.executeUpdate(String.format("UPDATE emp set ename = '%s', job = '%s', mgr = '%s', hiredate = to_date('%s', 'YYYY-MM-DD'), sal = '%d', comm = '%s', deptno = '%d' where empno = %d",
		    		dto.getEname(), dto.getJob(), dto.getMgr(), dto.getHiredate(), dto.getSal(), dto.getComm(), dto.getDeptno(), dto.getEmpno()));
		    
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
	
	public EmpDTO deleteOne(String empno) {
		Connection conn = null;
		Statement stmt = null;
		EmpDTO dto = null;
		
		try {
		    conn = getConnection();
		    stmt = conn.createStatement();
		    stmt.executeUpdate("DELETE from emp where empno = " + empno);
		    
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
