package com.ps.StudentApp.Servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Logout")
public class Logout extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // ✅ Get existing session without creating a new one
        HttpSession session = req.getSession(false);

        if (session != null) {
            session.invalidate(); // ✅ Ends the session
        }

        // ✅ Redirect to login page after logout
        resp.sendRedirect("Login.jsp");
    }
}
