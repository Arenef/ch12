package ch12.controller;

import ch12.config.DBContext;
import ch12.util.SQLUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SQLGatewayServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String sqlStatement = request.getParameter("sqlStatement");
        sqlStatement = sqlStatement == null ? "" : sqlStatement.trim();

        String sqlResult = "<p>Enter an SQL statement.</p>";
        if (!sqlStatement.isEmpty()) {
            try (Connection connection = DBContext.getConnection();
                 Statement statement = connection.createStatement()) {
                if (statement.execute(sqlStatement)) {
                    try (ResultSet resultSet = statement.getResultSet()) {
                        sqlResult = SQLUtil.getHtmlTable(resultSet);
                    }
                } else {
                    int rowCount = statement.getUpdateCount();
                    sqlResult = rowCount > 0
                            ? "<p>The statement executed successfully.<br>"
                                + rowCount + " row(s) affected.</p>"
                            : "<p>The statement executed successfully.</p>";
                }
            } catch (SQLException e) {
                sqlResult = "<p>Error executing the SQL statement:<br>"
                        + SQLUtil.escapeHtml(e.getMessage()) + "</p>";
            }
        }

        HttpSession session = request.getSession();
        session.setAttribute("sqlResult", sqlResult);
        session.setAttribute("sqlStatement", sqlStatement);
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }
}
