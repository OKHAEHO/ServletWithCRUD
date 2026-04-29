package org.oksusu.boardproject.servlet;


import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;
import org.oksusu.boardproject.repository.BoardRepository;

@WebServlet("/selectBoard")
public class SelectBoardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        Map<String, String> boards = new BoardRepository().selectBoard();

        req.setAttribute("boards", boards);

        RequestDispatcher rd = req.getRequestDispatcher("/select/selectBoard.jsp");
        rd.forward(req, resp);
    }
}
