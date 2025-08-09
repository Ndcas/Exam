package servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import sessionbeans.MDBHandlerSBLocal;

@WebServlet(name = "MDBServlet", urlPatterns = {"/"})
public class MDBServlet extends HttpServlet {
    
    @EJB
    private MDBHandlerSBLocal mDBHandlerSB;
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ArrayList<HashMap<String, String>> sentMessage = mDBHandlerSB.getSentMessage();
        request.setAttribute("tinNhan", sentMessage);
        RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
        dispatcher.forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String email = request.getParameter("email");
        String chuongTrinh = request.getParameter("chuongTrinh");
        mDBHandlerSB.sendMessage(email, chuongTrinh);
        response.sendRedirect("/MDB/");
        System.out.println("ok");
    }
    
    @Override
    public String getServletInfo() {
        return "Short description";
    }
    
}
