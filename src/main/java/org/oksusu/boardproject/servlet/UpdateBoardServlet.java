package org.oksusu.boardproject.servlet;


import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.oksusu.boardproject.service.BoardService;

@WebServlet("/updateBoard")
public class UpdateBoardServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String oldTitle = req.getParameter("oldTitle");
        String boardTitle = req.getParameter("boardTitle");
        String boardContent = req.getParameter("boardContent");

        BoardService boardService = new BoardService();
        boardService.updateBoard(oldTitle, boardTitle, boardContent);
        RequestDispatcher rd = req.getRequestDispatcher("./index.jsp");
        rd.forward(req, resp);
    }
}
