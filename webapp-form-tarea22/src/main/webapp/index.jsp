<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.Map"%>
<!DOCTYPE html>
<%
     Map <String,String> errores = (Map <String, String>) request.getAttribute("errores");
 %>
<html lang="en">
<head>
    <meta charset="UTF-8">
     <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <title>Title</title>
</head>
<body>
<h1> Formulario </h1>
<%
    if(errores !=null && errores.size() > 0){
%>
<ul class = "alert alert-danger">
<%for(String error:errores.values()){%>
    <li><%=error%></li>
<%    }
 }
%>
</ul>
<div class="px-5">
<form action="/webapp-form-tarea22/crear" method="post">
    <div class= "row mb-3">
        <label for="nombre" class= "col-form-label col-sm-2"> Nombre</label>
        <div class= "col-sm-4">
            <input type="text" name="nombre" id="nombre" class = "form-control" value="${param.nombre}">
        </div>
        <%
        if (errores != null && errores.containsKey("nombre")){
            out.println("<small class = 'alert alert-danger col-sm-4'>" + errores.get("nombre") + "</small");
        }
        %>
    </div>
    <div class= "row mb-3">
        <label for="precio"  class= "col-form-label col-sm-2"> Precio</label>
        <div class= "col-sm-4">
            <input type="text" name="precio" id="precio" class = "form-control" value="${param.precio}">
        </div>

         <%if (errores != null && errores.containsKey("precio")){
                     out.println("<small class = 'alert alert-danger col-sm-4'>" + errores.get("precio") + "</small");
              }
          %>
</div>
    <div class= "row mb-3">
        <label for="fabricante"  class= "col-form-label col-sm-2" > Fabricante</label>
        <div class= "col-sm-4">
            <input type="text" name="fabricante" id="fabricante" class = "form-control" value="${param.fabricante}">
        </div>
         <%if (errores != null && errores.containsKey("fabricante")){
                   out.println("<small class = 'alert alert-danger col-sm-4'>" + errores.get("fabricante") + "</small");
         }%>
    </div>
    <div class= "row mb-3">
        <label for="categoria" class= "col-form-label col-sm-2" >Categorías</label>
        <div  class= "col-sm-4">
            <select name="categoria" id="categoria" class="form-select" value="${param.categoria}">
                <option value="">Seleccionar categoría</option>
                <option value="JUG"> Juguetes</option>
                <option value="ROP"> Ropa</option>
            </select>
        </div>
         <%
         if (errores != null && errores.containsKey("categoria")){
                    out.println("<small class = 'alert alert-danger col-sm-4'>" + errores.get("categoria") + "</small");
                }
        %>
        <div>
            <div>
                <input type="submit" value="Enviar" class="btn btn-primary">
            </div>
        </div>
    </div>
</form>
</div>
</body>
</html>