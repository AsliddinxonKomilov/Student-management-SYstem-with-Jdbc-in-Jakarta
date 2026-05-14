package project;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "jdbc", urlPatterns = "/students")
public class StudentServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        StudentDAO studentDAO = new StudentDAO();

        if ("delete".equals(action)) {
            String idStr = req.getParameter("id");
            if (idStr != null) {
                int id = Integer.parseInt(idStr);
                studentDAO.deleteStudent(id);
                resp.sendRedirect("students");
                return;
            }
        }
        if ("edit".equals(action)) {
            String parameter = req.getParameter("id");
            if (parameter != null) {
                int id = Integer.parseInt(parameter);
                Student student = studentDAO.getStudentById(id);
                req.setAttribute("st", student);
                List<Student> students = studentDAO.getStudents();
                req.setAttribute("students", students);
                req.getRequestDispatcher("index.jsp").forward(req, resp);
                return;
            }
        }
        List<Student> students = studentDAO.getStudents();
        req.setAttribute("students", students);
        req.getRequestDispatcher("index.jsp").forward(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String parameter = req.getParameter("id");

        String fullName = req.getParameter("fullName");
        int age = Integer.parseInt(req.getParameter("age"));
        String country = req.getParameter("country");

        StudentDAO studentDAO = new StudentDAO();
        if (parameter == null || parameter.isEmpty()) {
            Student newStudent = Student.builder()
                    .fullName(fullName)
                    .age(age)
                    .country(country)
                    .build();
            studentDAO.saveStudent(newStudent);
        } else {
            int id = Integer.parseInt(parameter);
            Student existingStudent = Student.builder()
                    .id(id)
                    .fullName(fullName)
                    .age(age)
                    .country(country)
                    .build();
            studentDAO.updateStudent(existingStudent);
        }
        resp.sendRedirect("students");
    }
}