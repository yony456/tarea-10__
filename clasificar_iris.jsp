<%@page import="weka.core.DenseInstance"%>
<%@page import="weka.core.Instance"%>
<%@page import="weka.classifiers.trees.J48"%>
<%@page import="weka.classifiers.Classifier"%>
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
    <h1>Clasificación de la muestra: </h1>
    <%
        double sl=Double.parseDouble(request.getParameter("sl"));
        double sw=Double.parseDouble(request.getParameter("sw"));
        double pl=Double.parseDouble(request.getParameter("pl"));
        double pw=Double.parseDouble(request.getParameter("pw"));
    %>
    <ul>
         <li>sepallength: <%=sl %></li>
         <li>sepalwidth: <%=sw %></li>
         <li>petallength: <%=pl %></li>
         <li>petalwidth: <%=pw %></li>
   </ul>
   <%
   //1. obtenemos ruta del archivo
    String ruta= application.getRealPath("/iris.arff");
   //2.Declaramos nuestra data set mediasnte la lectura previamente encontyrado
    Instances iris= DataSource.read(ruta);
   //3.establecemos la variable objetivo
    iris.setClassIndex(iris.numAttributes()-1);
   //4.declaramos nuestro arbol j48 para clasificacion
    Classifier model= new J48();
   //5.Entrenamos el modelo
    model.buildClassifier(iris);
  //6.preparamos una muestra individual y establecemos valores para cada atributo
    Instance muestra= new DenseInstance(iris.numAttributes());
    muestra.setValue(0, sl);
    muestra.setValue(1, sw);
    muestra.setValue(2, pl);
    muestra.setValue(3, pw);
    muestra.setDataset(iris);
   //7. Realizemos una pendiente: Obtenemos el indice de la clase y sus clase en formato texto
    double indice= model.classifyInstance(muestra);
    String clase= iris.classAttribute().value((int) indice);
   %>
   <hr>
   <h2>Predicción del modelo</h2>
   <p><%=clase %></p>
   <p><%=model %></p>
</body>
</html>