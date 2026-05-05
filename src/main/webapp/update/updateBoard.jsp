<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    String boardTitle = request.getParameter("boardTitle");
    String boardContent = request.getParameter("boardContent");
%>
<html>
<head>
    <title>게시글 수정하기</title>
</head>
<body>
<div class="form-container">
    <h1>게시글 수정</h1>
    <form action="/updateBoard" method="post">
        <div class="input-group">
            <label for="boardTitle">제목</label>
            <input type="hidden" id="oldTitle" name="oldTitle"
                   value="<%= boardTitle %>">
            <input type="text" id="boardTitle" name="boardTitle"
                   value="<%= boardTitle %>">
        </div>
        <div class="input-group">
            <label for="boardContent">내용</label>
            <input type="text" id="boardContent" name="boardContent" value="<%= boardContent %>">
        </div>

        <button type="submit" class="btn-primary btn-submit">수정하기</button>
    </form>
    <a href="./index.jsp" class="nav-link">취소하고 돌아가기</a>
</div>
</body>
</html>