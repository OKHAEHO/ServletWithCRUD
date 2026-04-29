package org.oksusu.boardproject.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.oksusu.boardproject.repository.BoardRepository;


@WebServlet("/deleteBoard")
public class DeleteBoardServlet extends HttpServlet {
    private static BoardRepository boardRepository = new BoardRepository();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String boardTitle = req.getParameter("boardTitle");
        boardRepository.deleteBoard(boardTitle);
        resp.sendRedirect(req.getContextPath() + "/selectBoard");
    }
}
