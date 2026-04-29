<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>게시글 쓰기</title>
</head>
<body>


<div class="form-container" style="text-align: center; margin-top: 100px;">
    <h1>새 게시글 작성</h1>
    <form action="/insertBoard" method="post">
        <div class="input-group">
            <label for="boardTitle">제목</label>
            <input type="text" id="boardTitle" name="boardTitle" placeholder="제목을 입력하세요">
        </div>

        <div class="input-group">
            <label for="boardContent">내용</label>
            <input type="text" id="boardContent" name="boardContent" placeholder="내용을 입력하세요">
        </div>

        <button type="submit" class="btn-primary btn-submit">제출하기</button>
    </form>
    <a href="index.jsp" class="nav-link">취소하고 돌아가기</a>
</div>

</body>
</html>
