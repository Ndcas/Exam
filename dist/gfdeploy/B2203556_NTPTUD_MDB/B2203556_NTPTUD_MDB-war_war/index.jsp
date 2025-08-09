<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Message Driven Bean</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-LN+7fdVzj6u52u30Kp6M/trliBMCMKTyK833zpbD+pXdCLuTusPj697FH4R/5mcr" crossorigin="anonymous">
    </head>
    <body class="container">
        <h1>Yêu cầu thông tin chương trình đào tạo</h1>
        <form action="/MDB" method="post">
            <div class="control-group">
                <label for="email">Email</label>
                <input class="form-control" name="email" type="email" required/>
            </div>
            <div class="control-group">
                <label for="email">Tên chương trình</label>
                <input class="form-control" name="chuongTrinh" type="text" required/>
            </div>
            <button class="btn btn-success">Gửi</button>
        </form>
        <table class="table table-striped">
            <thead>
                <tr>
                    <th>Email</th>
                    <th>Chương trình muốn tìm hiểu</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="item" items="${tinNhan}">
                    <tr>
                        <td>${item.get("email")}</td>
                        <td>${item.get("chuongTrinh")}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js" integrity="sha384-ndDqU0Gzau9qJ1lfW4pNLlhNTkCfHzAVBReH9diLvGRem5+R9g2FzA8ZGN954O5Q" crossorigin="anonymous"></script>
    </body>
</html>
