<%@ page import="java.util.Map" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>전체 게시글 조회</title>
</head>
<body>


<div class="container" style="text-align: center; margin-top: 100px;">
    <h1>전체 조회</h1>
        <%
        Map<String, String> boards = (Map<String, String>) request.getAttribute("boards");
        if (boards != null && !boards.isEmpty()) {
            for (Map.Entry<String, String> entry : boards.entrySet()) {
                String boardTitle = entry.getKey();
                String boardContent = entry.getValue();
    %>
    <div class="board-card">
        <h3><%= boardTitle %>
        </h3>
        <p><%= boardContent %>
        </p>

        <form action="deleteBoard" method="post">
            <input type="hidden" name="boardTitle" value="<%= boardTitle %>"/>
            <button type="submit" class="btn-primary btn-submit">삭제하기</button>
        </form>
        <%
            }
        } else {
        %>
        <p class="empty-msg">등록된 게시글이 없습니다.</p>
        <%
            }
        %>
    </div>

</body>
</html>