<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:if test="${sessionScope.username == null}">
    <jsp:forward page="/start"/>
</c:if>

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Гостевая книга</title>
</head>
<body>

<h1>Гостевая книга</h1>

<p>
    Привет, <b>${sessionScope.username}</b>!
    <a href="${pageContext.request.contextPath}/logout">Выйти</a>
</p>

<p>
    Вы вошли в ${sessionScope.loginTime}. Ваших записей: ${myCount}
</p>

<form action="${pageContext.request.contextPath}/add" method="post" accept-charset="UTF-8">
    <input name="text" placeholder="Сообщение" required>
    <button type="submit">Отправить</button>
</form>

<hr>

<h2>Записи</h2>

<c:if test="${empty messages}">
    <p>Пока пусто</p>
</c:if>

<c:forEach items="${messages}" var="msg">
    <p>
        <b>${msg.author}:</b> ${msg.text}
        <a href="${pageContext.request.contextPath}/delete?id=${msg.id}">удалить</a>
    </p>
</c:forEach>

<p>
    <a href="${pageContext.request.contextPath}/reset">Очистить всё</a>
</p>

</body>
</html>
