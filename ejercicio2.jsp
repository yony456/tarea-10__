<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
   <div>
       <h1>Ejercicio 02</h1>
       <hr>
       <form action="">
           <input type="text" name="txtnombre" placeholder="Ingrese nombre">
           <input type="text" name="txtedad" placeholder="Ingrese Edad">
           <input type="submit" value="Procesar">
       </form>
   </div>
</body>
</html>
<%
    //CÓDIGO JAVA PARA PROCESAR LOS DATOS
    if(request.getParameter("txtnombre")!=null){
        String nombre= request.getParameter("txtnombre");
        int edad= Integer.parseInt(request.getParameter("txtedad"));
        out.print("<h2>Hola " + nombre + " tu edad es " + edad+"</h2>");
    }
%>