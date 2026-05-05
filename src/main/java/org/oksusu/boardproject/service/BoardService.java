package org.oksusu.boardproject.service;

import org.oksusu.boardproject.repository.BoardRepository;

public class BoardService {
    private static BoardRepository boardRepository = new BoardRepository();

    public void insertBoard(String boardTitle, String boardContent) {
        boardRepository.insertBoard(boardTitle, boardContent);
    }

    public void updateBoard(String oldTitle, String boardTitle, String boardContent) {
        boardRepository.updateBoard(oldTitle, boardTitle, boardContent);
    }
}
