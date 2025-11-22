<%@ page import="java.util.List" %>
<%@ page import="org.example.jsp3.board.*" %>
<%@ page contentType="text/html; charset=UTF-8" %>

<%@ include file="header.jsp" %>
<jsp:include page="top.jsp" />

<%
    BoardDAO dao = new BoardDAO();
    List<BoardVO> list = dao.getBoardList();
%>

<div class="mb-3 text-end">
    <a href="write.jsp" class="btn btn-primary">글쓰기</a>
</div>

<table class="table table-bordered">
    <thead class="table-dark">
    <tr>
        <th>ID</th>
        <th>제목</th>
        <th>작성자</th>
        <th>등록일</th>
        <th>삭제</th>
    </tr>
    </thead>
    <tbody>
    <% for(BoardVO vo : list) { %>
    <tr>
        <td><%= vo.getId() %></td>
        <td><%= vo.getTitle() %></td>
        <td><%= vo.getWriter() %></td>
        <td><%= vo.getRegdate() %></td>
        <td>
            <a href="delete_ok.jsp?id=<%= vo.getId() %>"
               class="btn btn-danger btn-sm"
               onclick="return confirm('삭제하시겠습니까?');">
                삭제
            </a>
        </td>
    </tr>
    <% } %>
    </tbody>
</table>

<jsp:include page="bottom.jsp" />
<%@ include file="footer.jsp" %>
