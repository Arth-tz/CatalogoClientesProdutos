<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Cadastro de Produto</title>
	<style>
		body {
			background-color: #2e2e2e;
			font-family: Arial;
			font-size: 13.5px;
			color: white;
			margin: 0;
			padding: 0;
		}
		h2 {
			text-align: center;
			margin: 50px 0 30px;
			font-size: 36px;
			font-weight: bold;
			text-transform: uppercase;
		}
		a {
			color: white;
			text-decoration: none;
			transition: color 0.3s;
		}
		a:hover {
			color: #e4132c;
		}

		label {
			font-weight: bold;
		}

		input[type="text"]{
			margin-top: 10px;
			width: calc(100% - 20px);
			padding: 10px;
			border: 1px solid #555;
			border-radius: 5px;
			background-color: #4a4a4a;
			color: white;
		}
		
		input[type="number"]{
			margin-top: 10px;
			width: calc(100% - 20px);
			padding: 10px;
			border: 1px solid #555;
			border-radius: 5px;
			background-color: #4a4a4a;
			color: white;
			-moz-appearance: textfield;
   			appearance: textfield;
		}
		input[type=number]::-webkit-inner-spin-button { 
			-webkit-appearance: none;
		}

		input[type="text"]:focus,
		input[type="number"]:focus {
			border-color: #e4132c;
			outline: none;
		}
		input[type="submit"] {
			margin-top: 20px;
			padding: 10px;
			width: 100%;
			background: #e4132c;
			color: #fff;
			border: none;
			border-radius: 5px;
			cursor: pointer;
			transition: background 0.3s;
		}
		input[type="submit"]:hover {
			background: #bb0c21;
		}

		.divPrincipal {
			margin: 0 auto;
			background-color: #3b3b3b;
			width: 820px;
			border-radius: 15px;
			padding: 30px;
			box-shadow: 0 4px 20px rgba(0, 0, 0, 0.5);
			display: flex;
			flex-direction: column;
			gap: 15px;
		}

		.button {
			margin-top: 20px;
			padding: 10px;
			width: 200px;
			background: #e4132c;
			color: #fff;
			border: none;
			border-radius: 5px;
			cursor: pointer;
			transition: background 0.3s;
		}
		.button:hover {
			background: #bb0c21;
		}
		.DivButton{
			display:flex; 
			justify-content:space-between; 
			align-items:center; 
			width:820px; 
			margin:0 auto; 
			margin-top:15px;
		}
	</style>
</head>
<body>
	<h2>Cadastrar Novo Produto</h2>
	<div class="divPrincipal">
		<form action="${pageContext.request.contextPath}/CriarProdutoServlet" method = "post">

			<label for="Nome">Nome do Produto:</label>
			<input type="text" id="Nome" name="Nome" required>
			<br><br>
		
			<label for="Preco">Preço:</label>
			<input type="number" id="Preco" name="Preco" step=".01" required>
			<br><br>
		
			<input type="submit" value="Cadastrar">
		</form>
	</div>
<br>
	<div class="DivButton">
            <div style="display:flex; justify-content:space-between; align-items:center; width:820px; margin:0 auto; margin-top:15px;">
            	<button class="button" type="button" onclick="botaoVoltar()">Voltar</button>
            	<button class="button" type="button" onclick="botaoInicio()">Inicio</button>
       		</div>
        </div>
</body>
	<script>
		function botaoVoltar(){
	        if (history.length > 1) {
	            history.back();
	            return;
	        }
	        if (document.referrer) {
	            location.href = document.referrer;
	            return;
	        }
	        	location.href = '${request.getContextPath()}/modules.jsp'; 
	    	}
	    
		function botaoInicio(){
	   		location.href = '${pageContext.request.contextPath}/modules.jsp'
		}
	</script>
</html>