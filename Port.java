import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Port extends HttpServlet {
    //
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head><title>Dynamic Page</title></head>");
        out.println("<body>");
        out.println("<nav class=\"navbar\">");
        out.println("<div class=\"nav-logo\">MyPortfolio</div>");
        out.println("<ul class=\"nav-links\" display=\"flex\" style=\"list-style: none; gap: 20px;\">");
        out.println("<li><a href=\"#about\">About Me</a></li>");
         out.println("<li><a href=\"#education\">Education</a></li>");
        out.println("<li><a href=\"#skills\">Skills</a></li>");
        out.println("<li><a href=\"#projects\">Projects</a></li>");
        out.println("<li><a href=\"#contact\">Contact</a></li>");
        out.println("</ul>");
        out.println("</nav>");
        out.println("<h2>Welcome to Durga's Portfolio</h2>");
        out.println("<div style=\"display: flex; align-items: center; justify-content: space-between; gap: 20px;\">");
        out.println("<div style=\"flex: 1;\">");

        out.println("<div id=\"about\">");
        out.println("<h2 >About Me</h2>");
        out.println("<p>My name is Durga Prasad Rath, and my portfolio is a representation of all that I've learned and accomplished as a science and engineering student. I am focused on renewable energy solutions and looking to contribute to innovative, sustainable projects.</p>");
        out.println("</div>");
        out.println("<!-- Right Side: Photo -->");
        out.println("<div style=\"flex: 1; text-align: right;\">");
        out.println("<img src=\"durga pass.jpg\" alt=\"My Photo\" style=\"max-width: 100%; height: auto; border-radius: 50%;\">");
        out.println("</div>");
        out.println("</div></div>");

        
        out.println("<hr>");
        out.println("<div id=\"education\">");
        out.println("<h3>Education</h3>");
        out.println("<ul>");
        out.println("<li>Bachelor of technology in Computer science and Engineering, GIET University, 2020-2024</li>");
        out.println("</ul>");
        out.println("</div>");

        out.println("<hr>");

        out.println("<div id=\"skills\">");
        out.println("<h3>Skills</h3>");
        out.println("<ul>");
        out.println("<li>Programming languages: Java, Python, C++</li>");
        out.println("<li>Web development: HTML, CSS, JavaScript</li>");
        out.println("<li>Database management: MySQL, MongoDB</li>");
        out.println("</ul>");
        out.println("</div>");


        out.println("<hr>");

        out.println("<div id=\"projects\">");
        out.println("<h3>Projects</h3>");
        out.println("<ul>");
        out.println("<table border='1'>");
        out.println("<tr><th>slno</th><th>Project Name</th><th>Description</th></tr>");
        out.println("<tr><td>1</td><td>Smart Home Automation System</td><td>A system that allows users to control their home appliances remotely using a mobile app.</td></tr>");
        out.println("<tr><td>2</td><td>Emocare</td><td>An emotion detection system using machine learning algorithms.</td></tr>");
        out.println("<tr><td>3</td><td>TransDoot</td><td>A transportation management system for optimizing routes and schedules.</td></tr>");
        out.println("</table>");
        out.println("</ul>");
        out.println("</div>");


        out.println("<hr>");
        out.println("<div id=\"contact\">");
        out.println("<h3 >Contact Information</h3>");
        out.println("<ul>");
        out.println("<li>Email: durgaprasadrath6004@gmail.com</li>");
        out.println("<li>Phone: +91 7978943171</li>");
        out.println("<li>LinkedIn: linkedin.com/in/durga-prasad-rath</li>");
        out.println("</ul></div>");
        out.println("<hr>");
        out.println("<h3>Enter your details to contact me:</h3>");
        out.println("<div><form method='post' action='Form'>");
        out.println("Name: <input type='text' name='username'><br><br>");
        out.println("email: <input type='email' name='email'><br><br>");
        out.println("phone: <input type='number' name='phone'><br><br>");
        out.println("<input type='submit' value='submit'></form></div>");
        out.println("</body></html>");
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("username");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String pname = request.getParameter("projectname");
        out.println("<html>");
        out.println("<head><title>Response Page</title></head>");
        out.println("<body>");

        out.println("<h2>Welcome " + name + "!</h2>");
        out.println("<p>Thank you for reaching out to me. I will get back to you as soon as possible.</p>");

        out.println("<table border='1'>");
        out.println("<tr><th>Name</th><th>Email</th><th>Phone</th></tr>");
        out.println("<tr><td>" + name + "</td><td>" + email + "</td><td>" + phone + "</td></tr>");
        out.println("</table>");
        out.println("<br><a href='Form'>Go Back</a>");

        out.println("</body></html>");
    }
};