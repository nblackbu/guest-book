package ru.lesson.guestbook.servlet;

import java.io.IOException;
import java.time.LocalTime;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import ru.lesson.guestbook.storage.MessageStorage;

@WebServlet("/start")
public class StartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");

        if (name != null) {
            HttpSession session = request.getSession(true);
            session.setAttribute("username", name.trim());
            session.setAttribute("loginTime", LocalTime.now().withNano(0).toString());
        }

        doGet(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        String username = session == null ? null : (String) session.getAttribute("username");

        if (username == null) {
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        long myCount = MessageStorage.findAll().stream()
                .filter(message -> message.getAuthor().equals(username))
                .count();

        request.setAttribute("messages", MessageStorage.findAll());
        request.setAttribute("myCount", myCount);
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }

}
