package com.ps.StudentApp.Servlets;

import java.io.IOException;

import com.ps.StudentApp.DAO.StudentDAO;
import com.ps.StudentApp.DAO.StudentDAOimplement;
import com.ps.StudentApp.DTO.Student;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Delete")
public class Delete extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        Student loggedInUser = (Student) session.getAttribute("student");

        // ✅ Allow only the first user (id == 1) to delete users
        if (loggedInUser == null || loggedInUser.getId() != 1) {
            req.setAttribute("error", "Access Denied: Only the first registered user can delete users.");
            RequestDispatcher rd = req.getRequestDispatcher("Dashboard.jsp");
            rd.forward(req, resp);
            return;
        }

        String sid = req.getParameter("id");

        try {
            int id = Integer.parseInt(sid);

            StudentDAO sdao = new StudentDAOimplement();
            boolean result = sdao.deleteStudent(id);

            if (result) {
                req.setAttribute("success", "Student deleted successfully.");
            } else {
                req.setAttribute("error", "Failed to delete student.");
            }

        } catch (NumberFormatException e) {
            req.setAttribute("error", "Invalid student ID.");
        }

        RequestDispatcher rd = req.getRequestDispatcher("Dashboard.jsp");
        rd.forward(req, resp);
    }
}
