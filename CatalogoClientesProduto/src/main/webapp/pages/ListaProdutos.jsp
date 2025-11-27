
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Lista de Produtos</title>

    <style>
        body {
            font-family: Arial;
            background: #2e2e2e;
            margin: 0;
            padding: 30px;
            display: flex;
            flex-direction: column;
            align-items: center;
            color: #fff;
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


        .card {
            background: #3b3b3b;
            width: 450px;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0px 0px 12px rgba(0,0,0,0.4);
            margin-bottom: 30px;
        }

        .cliente {
            padding: 12px;
            border: 1px solid #4a4a4a;
            border-radius: 8px;
            margin-bottom: 10px;
            cursor: pointer;
            background: #2e2e2e;
            transition: 0.2s;
            color: #fff;
        }

        .cliente:hover {
            background: #e4132c;
        }

        .detalhes {
            display: none;
            padding: 12px;
            background: #4a4a4a;
            border-radius: 6px;
            margin-top: -5px;
            margin-bottom: 15px;
            color: #fff;
        }

        .btnAcao {
            display: inline-block;
            padding: 8px 12px;
            margin-right: 8px;
            text-decoration: none;
            border-radius: 5px;
            font-weight: bold;
            color: #fff;
        }

        .btnExcluir,
        .btnAlterar {
            background: #bb0c21;
            border-radius: 8px;
            color: #fff;
            margin: 10px 5px 0 0;
            padding: 10px 18px;
        }

        .btnExcluir:hover,
        .btnAlterar:hover {
            background: #e4132c;
            border-radius: 8px;
            color: #fff;
        }
        

        .novoCliente {
            font-weight: bold;
            text-decoration: none;
            color: white;
            margin-bottom: 20px;
            display: inline-block;
        }

        .novoCliente:hover {
            color: #e4132c;
        }

        .btnVoltar {
            margin-top: 20px;
            background: #e4132c;
            color: #fff;
            padding: 10px 18px;
            border-radius: 6px;
            text-decoration: none;
            font-weight: bold;
            display: inline-block;
        }

        .btnVoltar:hover {
            color: #fff;
            background: #bb0c21;
        }
    </style>

</head>
<body>
  <h1>Lista de Produtos</h1>
    
    <c:if test="${param.from == 'AlteraProduto'}">
        <h3>Alteração em produto realizada com sucesso!</h3>
    </c:if>
    
    <a href="${pageContext.request.contextPath}/pages/FormCriaProduto.jsp">Criar Novo Produto</a>
    <br><br>
    
    <c:if test="${empty ListaProdutos}">
        <p>Nenhum produto encontrado.</p>
    </c:if>
    
    <c:forEach var="p" items="${ListaProdutos}">
        <div class="card">
            <p>Cod: ${p.codigo}</p>
            <p><strong>${p.nome}</strong> - R$ ${p.preco}</p>
            
            <br>
            <a class="btnExcluir" href="${pageContext.request.contextPath}/ExcluirProdutoServlet?codigo=${p.codigo}">Excluir</a>
            <a class="btnAlterar" href="${pageContext.request.contextPath}/AlteraProdutoServlet?codigo=${p.codigo}">Alterar Dados</a>
        </div>
    </c:forEach>
    
    <br>
    
    <c:choose>
	    <c:when test="${param.from == 'FormCriaProduto'}">
	        <button class="btnVoltar" onclick="botaoVoltar()">Voltar</button>
	        <button class="btnVoltar" onclick="botaoInicio()">Inicio</button>
	    </c:when>
	    
	    <c:otherwise>
	        <button class="btnVoltar" onclick="botaoInicio()">inicio</button>
	    </c:otherwise>
	</c:choose>
    
</body>
<script>
		const params = new URLSearchParams(window.location.search);
		
		if (params.get("sucesso") === "0") {
		    alert("Este produto não pode ser excluído, pois já está associado a uma venda.");
		} else if (params.get("sucesso") === "1") {
		    alert("Produto excluído com sucesso!");
		}
		
		function botaoVoltar(){
	        location.href = '${pageContext.request.contextPath}/pages/FormCriaProduto.jsp'; 
	    }
	    
		function botaoInicio(){
	   		location.href = '${pageContext.request.contextPath}/modules.jsp'
		}
</script>
</html>