<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Page_Control</title>

<link rel="stylesheet" type="text/css"
      href="<%= request.getContextPath() %>/css/page_contorl.css">

</head>
<body>

<h2>Forward_SendRedirect</h2>
<hr />

<form action="forward_action.jsp" method="post">
    <table>
        <tr>
            <td>forward_action</td>
            <td>
                <input type="text" name="id" />
            </td>
        </tr>
        <tr>
            <td colspan="2" align="center">
                <input type="submit" value="Request" />
            </td>
        </tr>
    </table>
</form>

<br/>

<form action="response_sendRedirect.jsp" method="post">
    <table>
        <tr>
            <td>response_sendRedirect</td>
            <td>
                <input type="text" name="id" />
            </td>
        </tr>
        <tr>
            <td colspan="2" align="center">
                <input type="submit" value="Response" />
            </td>
        </tr>
    </table>
</form>

</body>
</html>
