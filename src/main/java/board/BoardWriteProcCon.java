package board;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.taglibs.standard.lang.jstl.test.Bean1;


@WebServlet("/BoardWriteProcCon.do")
public class BoardWriteProcCon extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		reqPro(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		reqPro(request, response);
	}
	
	protected void reqPro(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("utf-8");
		
		//----------------JSP(Front)----------------------------
		
		String writer = request.getParameter("writer");
		String subject = request.getParameter("SUBJECT");
		String email = request.getParameter("email");
		String password = request.getParameter("PASSWORD");
		String content = request.getParameter("CONTENT");
		
		
		BoardDTO bean = new BoardDTO();
		//-------------JAVA(Back)---------------------------
		bean.setWriter(writer);
		bean.setSUBJECT(subject);
		bean.setEmail(email);
		bean.setPASSWORD(password);
		bean.setCONTENT(content);
		
		
		//------------Modle(Database)------------------------
		BoardDAO bdao = new BoardDAO();
		
		bdao.insertBoard(bean);
		
		//글번호 처리 ("BoardListCon.do")
		//포워드(다끌고), 리다이렉트..?
		
		//RequestDispatcher dis = request.getRequestDispatcher("BoardListCon.do");
		//dis.forward(request, response);
		
		response.sendRedirect("BoardListCon.do");
		
		
		
		//세션, 애플리케이션,리퀘스트
				
		//센드리다이렉트, 포워드
		
		
		
		
		
		
		
		
		
		
	}

}
