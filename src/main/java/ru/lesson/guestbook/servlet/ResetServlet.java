package ru.lesson.guestbook.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import ru.lesson.guestbook.storage.MessageStorage;

@WebServlet("/reset")
public class ResetServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        MessageStorage.clear();
        request.getRequestDispatcher("/start").forward(request, response);
    }

}
