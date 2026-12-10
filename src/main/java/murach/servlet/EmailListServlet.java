package murach.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import murach.model.business.User;
import murach.model.data.UserDB;

import java.io.IOException;

@WebServlet("/EmailList")
public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost (HttpServletRequest req , HttpServletResponse rep)
        throws ServletException, IOException{

        String url = "/index.jsp";
        String action = req.getParameter("action");

        if( action == null ){
            action = "join";
        }

        if(action.equals("join") ){
            url = "/index.jsp";
        }else if( action.equals("add") ){
            String email = req.getParameter("email");
            String firstName = req.getParameter("firstName");
            String lastName = req.getParameter("lastName");

            String message;

            User user = new User(email, firstName, lastName);

            if( UserDB.emailExist(email)){
                message = "This email address already exists.<br>" +
                        "Please enter another email address.";

                url = "/index.jsp";

            }else {
                message = "";
                url = "/thanks.jsp";
                UserDB.Insert(user);
            }
                req.setAttribute("user", user);
                req.setAttribute("message", message);

        }
        getServletContext().getRequestDispatcher(url).forward(req,rep);
        }

}
