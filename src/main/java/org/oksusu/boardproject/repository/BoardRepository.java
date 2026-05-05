package org.oksusu.boardproject.repository;

import java.util.HashMap;
import java.util.Map;

public class BoardRepository {
    private static Map<String, String> boards = new HashMap<>();

    public void insertBoard(String boardTitle, String boardContent) {
        boards.put(boardTitle, boardContent);
    }

    public Map<String, String> selectBoard() {
        return boards;
    }

    public void deleteBoard(String boardTitle) {
        boards.remove(boardTitle);
    }

    public void updateBoard(String oldTitle, String boardTitle, String boardContent) {
        if (boards.containsKey(oldTitle)) {
            boards.remove(oldTitle);
        }
        boards.put(boardTitle, boardContent);
    }
}
