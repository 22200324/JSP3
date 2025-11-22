<%@ page contentType="text/html; charset=UTF-8" %>

<%@ include file="header.jsp" %>
<jsp:include page="top.jsp" />

<h3>글쓰기</h3>

<form action="write_ok.jsp" method="post">

    <div class="mb-3">
        <label class="form-label">제목</label>
        <input type="text" name="title" class="form-control" required>
    </div>

    <div class="mb-3">
        <label class="form-label">작성자</label>
        <input type="text" name="writer" class="form-control" required>
    </div>

    <div class="mb-3">
        <label class="form-label">내용</label>
        <textarea name="content" rows="5" class="form-control" required></textarea>
    </div>

    <button type="submit" class="btn btn-primary">등록</button>
</form>

<jsp:include page="bottom.jsp" />
<%@ include file="footer.jsp" %>
