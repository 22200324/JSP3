package org.example.jsp3.board;

import org.example.jsp3.util.JDBCUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BoardDAO {

    // 1. 목록 가져오기
    public List<BoardVO> getBoardList() {
        List<BoardVO> list = new ArrayList<>();
        String sql = "SELECT * FROM BOARD ORDER BY id DESC";

        try (
                Connection conn = JDBCUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery();
        ) {
            while (rs.next()) {
                BoardVO vo = new BoardVO();
                vo.setId(rs.getInt("id"));
                vo.setTitle(rs.getString("title"));
                vo.setWriter(rs.getString("writer"));
                vo.setContent(rs.getString("content"));
                vo.setRegdate(rs.getTimestamp("regdate"));
                vo.setCnt(rs.getInt("cnt"));
                list.add(vo);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 2. 글 저장
    public int insertBoard(BoardVO vo) {
        String sql = "INSERT INTO BOARD (title, writer, content) VALUES (?, ?, ?)";

        try (
                Connection conn = JDBCUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
        ) {
            pstmt.setString(1, vo.getTitle());
            pstmt.setString(2, vo.getWriter());
            pstmt.setString(3, vo.getContent());
            return pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // 3. 글 삭제
    public int deleteBoard(int id) {
        String sql = "DELETE FROM BOARD WHERE id = ?";

        try (
                Connection conn = JDBCUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
        ) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // DB 연결 테스트
    public static void main(String[] args) {
        BoardDAO dao = new BoardDAO();
        List<BoardVO> list = dao.getBoardList();

        for (BoardVO vo : list) {
            System.out.println(vo.getId() + " | " + vo.getTitle() + " | " + vo.getWriter());
        }
    }
}
