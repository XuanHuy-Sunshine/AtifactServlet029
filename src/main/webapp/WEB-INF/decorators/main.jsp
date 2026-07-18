<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>

<t:header/>

<head>
    <title><sitemesh:write property="title"/></title>

    <sitemesh:write property="head"/>


</head>

<body>

    <header>
        <h1>main jsp</h1>
    </header>
	<%
    System.out.println("=== main DA CHAY ===");
	%>
    <nav>
        Menu
    </nav>
    <c:import url="/WEB-INF/layout/menu.jsp"/>

    <main>
        <sitemesh:write property="body"/>
    </main>

    <footer>
        Copyright 2026
    </footer>
	<jsp:include page="/WEB-INF/layout/footer.jsp"/>
</body>
</html>