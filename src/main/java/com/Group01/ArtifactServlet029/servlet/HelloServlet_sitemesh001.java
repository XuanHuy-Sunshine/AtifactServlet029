package com.Group01.ArtifactServlet029.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class HelloServlet_sitemesh
 */

@WebServlet({"/HelloServlet_sitemesh001"})
public class HelloServlet_sitemesh001 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public HelloServlet_sitemesh001() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.setAttribute("message", "Hello SiteMesh 3");
		System.out.println("HelloServlet_sitemesh called");
		
	    System.out.println("Servlet called");


	    //response.setContentType("text/html;charset=UTF-8");
//        request.getRequestDispatcher("/WEB-INF/views/home.jsp")
//               .forward(request, response);
        request.setAttribute("message", "Hello SiteMesh 3");
        request.getRequestDispatcher("/WEB-INF/views/home.jsp")
               .forward(request, response);

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
