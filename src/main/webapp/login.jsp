<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Вход</title>
</head>
<body>

<h1>Гостевая книга</h1>

<p>Представьтесь, чтобы оставить запись:</p>

<form action="${pageContext.request.contextPath}/start" method="post" accept-charset="UTF-8">
    <input name="name" placeholder="Ваше имя" required>
    <button type="submit">Войти</button>
</form>

</body>
</html>
