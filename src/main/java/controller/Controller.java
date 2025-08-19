package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.EmpDAO;
import dto.EmpDTO;

/**
 * Servlet implementation class Controller
 */
@WebServlet("/")
public class Controller extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Controller() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String view = null;
		String uri = request.getRequestURI();
		String conPath = request.getContextPath();
		String com = uri.substring(conPath.length());
		
		if(com.equals("/")) {
			view = "index.jsp";
	
		} else if(com.equals("/emp")) { //출력
			EmpDAO dao = new EmpDAO();
			List<EmpDTO> list = dao.select();
			request.setAttribute("list", list);
			request.setAttribute("isUpdate", "no");  // update / insert 구분
			view = "emp.jsp";
			
		} else if (com.equals("/update")) { //업데이트
			int empno = Integer.parseInt(request.getParameter("empno"));
			EmpDAO dao = new EmpDAO();
			EmpDTO dto = dao.selectOne(empno);
			request.setAttribute("dto", dto);
			List<EmpDTO> list = dao.select();
			request.setAttribute("list", list);
			request.setAttribute("isUpdate", "yes");  // update / insert 구분
			view = "emp.jsp";
			
		} else if (com.equals("/delete")) { //삭제
			String empno = request.getParameter("empno");
			EmpDAO dao = new EmpDAO();
			dao.deleteOne(empno);
			view = "redirect:emp";
			
		} else if (com.equals("/insert")) { //입력
			request.setCharacterEncoding("utf-8");
			String isUpdate = request.getParameter("isUpdate"); // update?
			int empno = Integer.parseInt(request.getParameter("empno"));
			String ename = request.getParameter("ename");
			String job = request.getParameter("job");
			int mgr = Integer.parseInt(request.getParameter("mgr"));
			String hiredate = request.getParameter("hiredate");
			int sal = Integer.parseInt(request.getParameter("sal"));
			int comm = Integer.parseInt(request.getParameter("comm"));
			int deptno = Integer.parseInt(request.getParameter("deptno"));
			
			EmpDTO dto = new EmpDTO(empno, ename, job, mgr, hiredate, sal, comm, deptno);
			EmpDAO dao = new EmpDAO();
			
			if (isUpdate.equals("no")) {
				dao.insert(dto);
			} else if (isUpdate.equals("yes")) {
				dao.update(dto);
			}
			
			view = "redirect:emp";
		}
		
		if (view.startsWith("redirect:")) {
			response.sendRedirect(view.substring(9));
		} else {
			request.getRequestDispatcher(view).forward(request, response);
		}
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
