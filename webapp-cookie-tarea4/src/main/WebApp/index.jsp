<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Title</title>
</head>
<body>
<form action="cambiar-color" method="get">
<h3 style="color: ${cookie.color.getValue() == null? "black": cookie.color.getValue()}">Tarea 4: cambiar el color de los textos</h3>
<p style="color: ${cookie.color.getValue() == null? "black": cookie.color.getValue()}">Hola este es un texto que cambia de color segun las opciones</p>
<select name="color" id="color">
    <option value="blue">Azul</option>
    <option value="red">Rojo</option>
    <option value="green">Verde</option>
    <option value="aqua">Aqua</option>
    <option value="BlueViolet">Violeta</option>
    <option value="Gray">Gris</option>
    <option value="Cyan">Cyan</option>
</select>
<br>
<button>confirmar</button>
</form>
</body>
</html>