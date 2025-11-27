<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lista de Vendas</title>
     <style>
     	body {
            font-family: Arial, sans-serif;
            background: #2d3436;
            padding: 20px;
            margin: 0;
        }
        
        .container {
            max-width: 1200px;
            margin: 0 auto;
            background: #3d4446;
            border-radius: 10px;
            padding: 30px;
        }
        
        h1 {
            color: white;
            margin-bottom: 25px;
        }
        
        h3 {
            color: white;
        }
        
        button {
            background: #e63946;
            color: white;
            padding: 10px 20px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-size: 14px;
            margin: 5px;
            transition: background 0.3s;
        }
        
        button:hover {
            background: #d62828;
        }
        
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        
        table th {
            background: #2d3436;
            color: white;
            padding: 12px;
            text-align: left;
        }
        
        table td {
            padding: 12px;
            border-bottom: 1px solid #555;
            color: white;
        }
        
        table tr:hover {
            background: #474d4f;
        }
        
        .detalhes-row {
            background: #2d3436;
        }
        
        .detalhes-content {
            padding: 20px;
        }
        
        .moedas {
            font-size: 12px;
            color: #aaa;
            margin-top: 3px;
        }
        
        .empty-message {
            text-align: center;
            color: #aaa;
            padding: 40px;
        }
        
        .header-actions {
            margin-bottom: 20px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Lista de Vendas</h1>
        
        <div style="margin-bottom: 20px;">
            <button class="button" onclick="location.href='${pageContext.request.contextPath}/IniciaVendaServlet'">Nova Venda</button>
            <button class="button" onclick="location.href='${pageContext.request.contextPath}/IniciaModulesServlet'">Inicio</button>
        </div>
        
        <c:if test="${empty vendas}">
            <p class="empty-message">Nenhuma venda cadastrada.</p>
        </c:if>
        
        <c:if test="${not empty vendas}">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Cliente</th>
                        <th>Data</th>
                        <th>Total de Itens</th>
                        <th>Valor Teotal</th>
                        <th>Ações</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="venda" items="${vendas}">
                        <c:set var="total" value="0" />
                        <c:forEach var="item" items="${venda.itens}">
                            <c:set var="total" value="${total + (item.preco * item.qtd)}" />
                        </c:forEach>
                        
                        <tr>
                            <td><strong>#${venda.idVenda}</strong></td>
                            <td>${venda.cliente.nome}</td>
                            <td>${venda.dataVenda}</td>
                            <td>${venda.itens.size()} produto(s)</td>
                            <td>
                                <strong>R$ <span class="valor-brl" data-valor="${total}">
                                	<fmt:formatNumber value="${total}" type="currency"/>
                                </span></strong>
                                <div class="moedas">
                                    <span class="loading-conversao">Carregando...</span>
                                </div>
                            </td>
                            <td>
                                <button class="button" onclick="verDetalhes(${venda.idVenda})">Detalhes</button>
                                <button class="button" onclick="alterarVenda(${venda.idVenda})">Alterar</button>
                                <button class="button" onclick="excluirVenda(${venda.idVenda})">Excluir</button>
                            </td>
                        </tr>
                        
                        <tr id="detalhes-${venda.idVenda}" class="detalhes" style="display:none;">
                            <td colspan="6">
                                <div class="detalhes-content">
                                    <h3>Itens da Venda #${venda.idVenda}:</h3>
                                    <table>
                                        <tr style="background: #f8f9fa;">
                                            <th>Produto ID</th>
                                            <th>Quantidade</th>
                                            <th>Preço Unit.</th>
                                            <th>Subtotal</th>
                                        </tr>
                                        <c:forEach var="item" items="${venda.itens}">
                                            <c:set var="subtotal" value="${item.preco * item.qtd}" />
                                            <tr>
                                                <td>${item.idProduto}</td>
                                                <td>${item.qtd}</td>
                                                <td>R$ <fmt:formatNumber value="${item.preco}" type="currency" maxFractionDigits="2"/></td>
                                                <td>R$ <fmt:formatNumber value=" ${subtotal}" type="currency"/></td>
                                            </tr>
                                        </c:forEach>
                                    </table>
                                </div>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>
    </div>

    <script>
        let taxaUSD = null;
        let taxaEUR = null;

        window.onload = function() {
            fetch('https://api.exchangerate-api.com/v4/latest/BRL')
                .then(response => response.json())
                .then(data => {
                    taxaUSD = data.rates.USD;
                    taxaEUR = data.rates.EUR;
                    atualizarConversoes();
                })
                .catch(error => {
                    document.querySelectorAll('.loading-conversao').forEach(el => {
                        el.textContent = 'Erro ao carregar';
                        el.style.color = '#e74c3c';
                    });
                });
        };

        function atualizarConversoes() {
            document.querySelectorAll('.valor-brl').forEach(span => {
                const valorBRL = parseFloat(span.dataset.valor);
                const valorUSD = (valorBRL * taxaUSD).toFixed(2);
                const valorEUR = (valorBRL * taxaEUR).toFixed(2);
                
                const moedasDiv = span.closest('td').querySelector('.moedas');
                const loadingSpan = moedasDiv.querySelector('.loading-conversao');
                loadingSpan.textContent = 'USD ' + valorUSD + ' | EUR ' + valorEUR;
            });
        }

        function verDetalhes(id) {
            const detalhes = document.getElementById('detalhes-' + id);
            detalhes.style.display = detalhes.style.display === 'none' ? 'table-row' : 'none';
        }

        function excluirVenda(id) {
            if (confirm('Tem certeza que deseja excluir esta venda?')) {
                location.href = '${pageContext.request.contextPath}/ExcluirVendaServlet?idVenda=' + id;
            }
        }

        function alterarVenda(id) {
            location.href = '${pageContext.request.contextPath}/AlteraVendaServlet?idVenda=' + id;
        }
    </script>
</body>
</html>