<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ page isErrorPage="true" %>

<html>
    <head>
        <title>Editar Canción</title>
    </head>
    <body>
        <h2>Editar Canción</h2>

        <form:form modelAttribute="cancion" method="POST" action="${pageContext.request.contextPath}/canciones/procesa/editar/${cancion.id}">
        <input type="hidden" name="_method" value="PUT" />
            <div>
                <form:label path="titulo">Título:</form:label>
                <form:input path="titulo" />
                <form:errors path="titulo" cssClass="error" />
            </div>

            <div>
                <form:label path="artista">Artista:</form:label>
                <form:input path="artista" />
                <form:errors path="artista" cssClass="error" />
            </div>

            <div>
                <form:label path="album">Álbum:</form:label>
                <form:input path="album" />
                <form:errors path="album" cssClass="error" />
            </div>

            <div>
                <form:label path="genero">Género:</form:label>
                <form:input path="genero" />
                <form:errors path="genero" cssClass="error" />
            </div>

            <div>
                <form:label path="idioma">Idioma:</form:label>
                <form:input path="idioma" />
                <form:errors path="idioma" cssClass="error" />
            </div>

        <a href="${pageContext.request.contextPath}/canciones">
            <button>Volver a lista de canciones</button>
        </a>
        </form:form>

    </body>
</html>