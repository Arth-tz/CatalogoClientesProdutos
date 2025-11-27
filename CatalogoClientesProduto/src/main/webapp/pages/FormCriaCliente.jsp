<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Cadastro de Novo Cliente</title>
	<style>
		body {
			background-color: #2e2e2e;
			font-family: Arial;
			font-size: 13.5px;
			color: white;
			margin: 0;
			padding: 0;
		}
		h1 {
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
		label {
			font-weight: bold;
		}
		input[type="text"],
		input[type="email"] {
			margin-top: 10px;
			width: calc(100% - 20px);
			padding: 10px;
			border: 1px solid #555;
			border-radius: 5px;
			background-color: #4a4a4a;
			color: white;
		}
		input[type="text"]:focus,
		input[type="email"]:focus {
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
	</style>
</head>
<body>
	<h1>Cadastro de novo cliente</h1>
	<br>
	<div class="divPrincipal">
		<form action="${pageContext.request.contextPath}/CriarUsuarioServlet" method="post">
    		
			<label for = "Nome" >Nome: </label>
			<input type = "text" id = "Nome" name = "Nome" required>
			<br><br>
			
			<label for = "CPF" >CPF: </label>
			<input type = "text" id = "CPF" name = "CPF"  maxlength="14" required>
			<br><br>
			
			<label for = "RG" >RG: </label>
			<input type = "text" id = "RG" name = "RG" maxlength="10" required>
			<br><br>
			
			<label for = "Email" >E-mail: </label>
			<input type = "email" id = "Email" name = "Email" required>
			<br><br><br>
			
			<input type = "submit" value = "Enviar">
		</form>
	</div>
	
	
	<br>
	
    <div style="display:flex; justify-content:space-between; align-items:center; width:820px; margin:0 auto; margin-top:15px;">
    	<button class="button" type="button" onclick="botaoVoltar()">Voltar</button>
    	<button class="button" type="button" onclick="botaoInicio()">Inicio</button>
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
		
		document.getElementById('CPF').addEventListener('input', function (e) {
			let value = e.target.value.replace(/\D/g, '');
			if (value.length > 11) value = value.slice(0, 11);
			value = value.replace(/(\d{3})(\d)/, '$1.$2');
			value = value.replace(/(\d{3})(\d)/, '$1.$2');
			value = value.replace(/(\d{3})(\d{1,2})$/, '$1-$2');
			e.target.value = value;
		});
	</script>
</html>