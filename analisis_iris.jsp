<%@page import="weka.core.converters.ConverterUtils.DataSource"%>
<%@page import="weka.core.Instances"%>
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
        <h1>Analisis Exploratorio</h1>
        <hr>
        <%
           String ruta=application.getRealPath("/iris.arff");    
           Instances iris=DataSource.read(ruta);
           int natributos=iris.numAttributes();
           int ninstancias= iris.numInstances();
           //out.print(iris.numAttributes());
           //out.print("<br>");
           //out.print(iris.numInstances());
        %>
        <!-- ITERACION DE ATRIBUTOS EM IRTS -->>
        <table border="1">
            <tr>
                <%
                    for(int i=0; i< natributos; i++){
                %>
                <td><%=iris.attribute(i).name() %></td>
               <%
                    }
               %>
               <td>Clasificar</td>
            </tr>
            <!-- ITERACION DE REGISTRO N IRIS -->
            <%
               for(int i=0; i< ninstancias; i++){
            %>
            <tr>
                <td><%=iris.instance(i).value(0) %></td>
                <td><%=iris.instance(i).value(1) %></td>
                <td><%=iris.instance(i).value(2) %></td>
                <td><%=iris.instance(i).value(3) %></td>
                <!-- NUESTRO TARGET -->
                <td><%=iris.instance(i).stringValue(4) %></td>
                <!-- reelenamos la columna adisional -->
                <td>
                   <a href="clasificar_iris.jsp?sl=<%=iris.instance(i).value(0) %>&sw=<%=iris.instance(i).value(1) %>&pl=<%=iris.instance(i).value(2) %>&pw=<%=iris.instance(i).value(3) %>">Clasifivcar</a>
                </td>
            </tr>
            <%
               }
            %>
        </table>
    </div>
</body>
</html>