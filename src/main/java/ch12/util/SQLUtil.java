
package ch12.util;

import java.sql.*;

public class SQLUtil {

    public static String getHtmlTable(ResultSet results)
            throws SQLException {

        StringBuilder htmlTable = new StringBuilder();

        ResultSetMetaData metaData = results.getMetaData();
        int columnCount = metaData.getColumnCount();

        htmlTable.append("<table>");

        // Add header row
        htmlTable.append("<tr>");

        for (int i = 1; i <= columnCount; i++) {
            htmlTable.append("<th>");
            htmlTable.append(escapeHtml(metaData.getColumnName(i)));
            htmlTable.append("</th>");
        }

        htmlTable.append("</tr>");

        // Add all other rows
        while (results.next()) {
            htmlTable.append("<tr>");

            for (int i = 1; i <= columnCount; i++) {
                htmlTable.append("<td>");
                htmlTable.append(escapeHtml(results.getString(i)));
                htmlTable.append("</td>");
            }

            htmlTable.append("</tr>");
        }

        htmlTable.append("</table>");

        return htmlTable.toString();
    }

    public static String escapeHtml(String value) {
        if (value == null) {
            return "null";
        }
        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
