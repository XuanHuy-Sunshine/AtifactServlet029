<%@ page contentType="text/html; charset=UTF-8" %>

<html>
<head>
    <title><sitemesh:write property="title"/></title>

    <sitemesh:write property="head"/>

<%--     <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css"> --%>
</head>

<body>

    <header>
        <h1>main 001 jsp</h1>
    </header>
	<%
    System.out.println("=== main 001 DA CHAY ===");
	%>
    <nav>
        Menu
    </nav>

    <main>
        <sitemesh:write property="body"/>
    </main>

    <footer>
        Copyright 001 2026
    </footer>

</body>
</html>