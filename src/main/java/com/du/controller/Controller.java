package com.du.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.du.dao.MemberDao;
import com.du.dto.Member;

@WebServlet("/")
public class Controller extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public Controller() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String view = null;
		String uri = request.getRequestURI();
		String conPath = request.getContextPath();
		String com = uri.substring(conPath.length());
		
		HttpSession session = request.getSession(); // 세션이 있으면 가져오고 없으면 새로 만듭니다
		if (com.equals("/") || com.equals("/main")) {
			
			String userId = (String) session.getAttribute("userId");
		    if (userId != null) {
		    	view = "loginOk.jsp";
		    } else {
		    	view = "redirect:loginForm.jsp";
		    }
			
		} else if(com.equals("/login")) {
			
			String id = request.getParameter("id");
		    String pw = request.getParameter("pw");
		    
		    MemberDao dao = new MemberDao();
		    Member member = dao.isLogin(id, pw);
		    
		    if (member != null) {
		    	session.setAttribute("member", member);
		        view = "loginOk.jsp";
		    } else {
		    	view = "redirect:loginFail.jsp";
		    }
		} else if(com.equals("/logout")) {
			session.invalidate();
			view = "redirect:loginForm.jsp";
		} else if(com.equals("/member_join_form")) {
			
			view = "redirect:member_join_form.jsp";
		} else if(com.equals("/member_update_form")) {
			
			
			view = "member_update_form.jsp";
		}else if(com.equals("/member_join")) {
			request.setCharacterEncoding("UTF-8");
			String id = request.getParameter("id");
			String pw = request.getParameter("pw");
			String name = request.getParameter("name");
			MemberDao dao = new MemberDao();
			dao.oneJoin(new Member(id, pw, name));
			view = "redirect:insertOk.jsp";
			
		}else if(com.equals("/member_update")) {
			request.setCharacterEncoding("UTF-8");
			String id = request.getParameter("id");
			String pw = request.getParameter("pw");
			String name = request.getParameter("name");
			MemberDao dao = new MemberDao();
			dao.memUpdate(new Member(id, pw, name));
			view = "redirect:insertOk.jsp";
		}
		
		if (view.startsWith("redirect:")) {
			response.sendRedirect(view.substring(9));
		} else {
			request.getRequestDispatcher(view).forward(request, response);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
