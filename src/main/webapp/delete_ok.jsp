<%@ page import="org.example.jsp3.board.*" %>
<%@ page contentType="text/html; charset=UTF-8" %>

<%
    int id = Integer.parseInt(request.getParameter("id"));

    BoardDAO dao = new BoardDAO();
    dao.deleteBoard(id);

    response.sendRedirect("list.jsp");
%>
