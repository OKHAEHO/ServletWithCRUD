package org.oksusu.boardproject.servlet;


import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.oksusu.boardproject.repository.BoardRepository;


@WebServlet("/insertBoard")
public class InsertBoardServlet extends HttpServlet {
    private static BoardRepository boardRepository = new BoardRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        RequestDispatcher rd = req.getRequestDispatcher("/insert/insertBoard.jsp");
        rd.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String boardTitle = req.getParameter("boardTitle");
        String boardContent = req.getParameter("boardContent");

        boardRepository.insertBoard(boardTitle, boardContent);

        req.setAttribute("boardTitle", boardTitle);
        req.setAttribute("boardContent", boardContent);
        RequestDispatcher rd = req.getRequestDispatcher("/index.jsp");
        rd.forward(req, resp);
    }

}
