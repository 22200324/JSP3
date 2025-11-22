<%@ page import="org.example.jsp3.board.*" %>
<%@ page contentType="text/html; charset=UTF-8" %>

<%
    request.setCharacterEncoding("UTF-8");

    BoardVO vo = new BoardVO();
    vo.setTitle(request.getParameter("title"));
    vo.setWriter(request.getParameter("writer"));
    vo.setContent(request.getParameter("content"));

    BoardDAO dao = new BoardDAO();
    dao.insertBoard(vo);

    response.sendRedirect("list.jsp");
%>
