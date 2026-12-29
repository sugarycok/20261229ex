package com.office.ex;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("*.mem")
public class MemberController extends HttpServlet {

	public MemberController() {
		super();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String requestURI = request.getRequestURI();// /MemPjt/signup.mem
		String contextPath = request.getContextPath();// /MemPjt

		String command = requestURI.substring(contextPath.length());

		String nextPage = "";

		switch (command) {
		case "/signup.mem":

			nextPage = "signup_form.jsp";

			break;
		}

		// dispatcher 구하기 및 설정
		RequestDispatcher dispatcher = request.getRequestDispatcher(nextPage);
		dispatcher.forward(request, response); // 이떄 응답 처리 된다.

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		doGet(request, response);
	}

}
