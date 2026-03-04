package email;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

import business.User;
import data.UserDB;

import jakarta.servlet.annotation.WebServlet;

@WebServlet("/emailList")
public class EmailListServlet extends HttpServlet {
        
    @Override
    protected void doPost(HttpServletRequest request, 
                          HttpServletResponse response) 
                          throws ServletException, IOException {

        String url = "/index.html";

        String action = request.getParameter("action");
        if (action == null) {
            action = "join";
        }

        if (action.equals("join")) {
            url = "/index.html";
        }
        else if (action.equals("add")) {                

            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");

            // 🔥 LẤY DANH SÁCH CHECKBOX
            String[] musicList = request.getParameterValues("music");

            String music = "";
            if (musicList != null) {
                music = String.join(", ", musicList);
            }

            // Tạo user có thêm music
            User user = new User(firstName, lastName, email, music);

            UserDB.insert(user);
            
            request.setAttribute("user", user);
            url = "/thanks.jsp";
        }
        
        getServletContext()
            .getRequestDispatcher(url)
            .forward(request, response);
    }    
    
    @Override
    protected void doGet(HttpServletRequest request, 
                          HttpServletResponse response) 
                          throws ServletException, IOException {
        doPost(request, response);
    }    
}