<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard</title>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/3.9.1/chart.min.js"></script>
    <style>
        body{
            background-color: #2e2e2e;
            font-family: Arial, sans-serif;
            color: white;
        }
        h1{
            text-align: center;
            margin-top: 50px;
            margin-bottom: 30px;
            font-size: 32px;
        }
        div.container {
            margin: 0 auto;
            background-color: #3b3b3b;
            max-width: 1200px;
            border-radius: 15px;
            padding: 30px;
            box-shadow: 0 4px 20px rgba(0, 0, 0, 0.5);
        }
        .btn-inicio {
            text-align: center;
            margin-top: 30px;
            margin-bottom: 15px;
        }
        .btn-inicio button {
            padding: 10px 30px;
            font-size: 16px;
            background-color: #e4132c;
            color: white;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            transition: background-color 0.3s;
        }
        .btn-inicio button:hover {
            background-color: #bb0c21;
        }
        .metrics-grid {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 20px;
            margin-bottom: 30px;
        }
        .metric-card {
            background-color: #4a4a4a;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.3);
            transition: transform 0.2s;
        }
        .metric-card:hover {
            transform: translateY(-5px);
        }
        .metric-card h3 {
            margin: 0 0 15px 0;
            font-size: 16px;
            color: #fff;
            text-transform: uppercase;
            letter-spacing: 1px;
            text-align: center;
        }
        .metric-card .value {
            font-size: 28px;
            font-weight: bold;
            color: #e4132c;
            text-align: center;
            margin-bottom: 15px;
        }
        .chart-container {
            position: relative;
            height: 200px;
            margin-top: 10px;
        }
        .top-section {
            background-color: #4a4a4a;
            padding: 25px;
            border-radius: 10px;
            margin-bottom: 20px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.3);
        }
        .top-section h2 {
            margin: 0 0 20px 0;
            text-align: center;
            color: #fff;
            font-size: 22px;
        }
        .top-chart-container {
            position: relative;
            height: 300px;
            margin-top: 20px;
        }
        .empty-message {
            text-align: center;
            color: #a0a0a0;
            padding: 20px;
            font-style: italic;
        }
        @media (max-width: 900px) {
            .metrics-grid {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Dashboard de Vendas</h1>
        
        <div class="metrics-grid">
            <!-- Total em Vendas e Quantidade - Gráfico de Linha -->
            <div class="metric-card">
                <h3>Total em Vendas</h3>
                <div class="value" id="totalVendas">R$ 0,00</div>
                <div class="chart-container">
                    <canvas id="chartTotalVendas"></canvas>
                </div>
            </div>
            
            <div class="metric-card">
                <h3>Quantidade de Vendas</h3>
                <div class="value" id="qtdVendas">0</div>
                <div class="chart-container">
                    <canvas id="chartQtdVendas"></canvas>
                </div>
            </div>
            
            <!-- Comparação Maior vs Menor Venda - Gráfico de Barras -->
            <div class="metric-card">
                <h3>Maior vs Menor Venda</h3>
                <div class="value" id="maiorVenda">R$ 0,00</div>
                <div class="chart-container">
                    <canvas id="chartMaiorMenor"></canvas>
                </div>
            </div>
            
            <!-- Ticket Médio - Gráfico de Gauge/Doughnut -->
            <div class="metric-card">
                <h3>Valor de Venda Médio</h3>
                <div class="value" id="ticketMedio">R$ 0,00</div>
                <div class="chart-container">
                    <canvas id="chartTicketMedio"></canvas>
                </div>
            </div>
            
            <!-- Total de Produtos e Clientes - Gráfico de Pizza -->
            <div class="metric-card">
                <h3>Produtos vs Clientes</h3>
                <div class="value" id="totalProdutos">0 Produtos</div>
                <div class="chart-container">
                    <canvas id="chartProdutosClientes"></canvas>
                </div>
            </div>
            
            <!-- Preço Médio Produtos - Gráfico de Barras Horizontal -->
            <div class="metric-card">
                <h3>Preço Médio Produtos</h3>
                <div class="value" id="precoMedio">R$ 0,00</div>
                <div class="chart-container">
                    <canvas id="chartPrecoMedio"></canvas>
                </div>
            </div>
        </div>
        
        <!-- Top Clientes - Gráfico de Barras Horizontal -->
        <div class="top-section">
            <h2>5 Clientes que mais compraram</h2>
            <div class="top-chart-container">
                <canvas id="chartTopClientes"></canvas>
            </div>
        </div>
        
        <!-- Top Produtos - Gráfico de Barras -->
        <div class="top-section">
            <h2>5 Produtos mais vendidos</h2>
            <div class="top-chart-container">
                <canvas id="chartTopProdutos"></canvas>
            </div>
        </div>
        
        <div class="btn-inicio">
            <button onclick="location.href='IniciaModulesServlet'">Início</button>
        </div>
    </div>

    <script>
        // Configuração padrão de cores
        Chart.defaults.color = '#fff';
        Chart.defaults.borderColor = '#555';
        
        // Dados vindos do JSP
        const dadosVendas = {
            totalVendas: ${totalVendas},
            qtdVendas: ${qtdVendas},
            ticketMedio: ${ticketMedio},
            maiorVenda: ${maiorVenda},
            menorVenda: ${menorVenda},
            totalProdutos: ${totalProdutos},
            totalClientes: ${totalClientes},
            precoMedioProdutos: ${precoMedioProdutos},
            topClientes: [
                <c:forEach var="cliente" items="${topClientes}" varStatus="status">
                { nome: '${cliente.nome}', total: ${cliente.total} }<c:if test="${!status.last}">,</c:if>
                </c:forEach>
            ],
            topProdutos: [
                <c:forEach var="produto" items="${topProdutos}" varStatus="status">
                { nome: '${produto.nome}', quantidade: ${produto.quantidade} }<c:if test="${!status.last}">,</c:if>
                </c:forEach>
            ]
        };

        // Atualizar valores na página
        document.getElementById('totalVendas').textContent = 'R$ ' + dadosVendas.totalVendas.toLocaleString('pt-BR', {minimumFractionDigits: 2});
        document.getElementById('qtdVendas').textContent = dadosVendas.qtdVendas;
        document.getElementById('ticketMedio').textContent = 'R$ ' + dadosVendas.ticketMedio.toLocaleString('pt-BR', {minimumFractionDigits: 2});
        document.getElementById('maiorVenda').textContent = 'R$ ' + dadosVendas.maiorVenda.toLocaleString('pt-BR', {minimumFractionDigits: 2});
        document.getElementById('totalProdutos').textContent = dadosVendas.totalProdutos + ' Produtos';
        document.getElementById('precoMedio').textContent = 'R$ ' + dadosVendas.precoMedioProdutos.toLocaleString('pt-BR', {minimumFractionDigits: 2});

        // 1. Gráfico de Linha - Total em Vendas (simulando evolução)
        new Chart(document.getElementById('chartTotalVendas'), {
            type: 'line',
            data: {
                labels: ['Jan', 'Fev', 'Mar', 'Abr', 'Mai', 'Jun'],
                datasets: [{
                    label: 'Vendas',
                    data: [85000, 92000, 105000, 110000, 118000, 125430],
                    borderColor: '#e4132c',
                    backgroundColor: 'rgba(228, 19, 44, 0.1)',
                    tension: 0.4,
                    fill: true
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    legend: { display: false }
                },
                scales: {
                    y: { 
                        beginAtZero: true,
                        ticks: { color: '#fff' }
                    },
                    x: { ticks: { color: '#fff' } }
                }
            }
        });

        // 2. Gráfico de Área - Quantidade de Vendas
        new Chart(document.getElementById('chartQtdVendas'), {
            type: 'line',
            data: {
                labels: ['Jan', 'Fev', 'Mar', 'Abr', 'Mai', 'Jun'],
                datasets: [{
                    label: 'Qtd Vendas',
                    data: [250, 275, 290, 310, 328, 342],
                    borderColor: '#e4132c',
                    backgroundColor: 'rgba(228, 19, 44, 0.3)',
                    tension: 0.4,
                    fill: true
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    legend: { display: false }
                },
                scales: {
                    y: { 
                        beginAtZero: true,
                        ticks: { color: '#fff' }
                    },
                    x: { ticks: { color: '#fff' } }
                }
            }
        });

        // 3. Gráfico de Barras - Maior vs Menor Venda
        new Chart(document.getElementById('chartMaiorMenor'), {
            type: 'bar',
            data: {
                labels: ['Menor', 'Média', 'Maior'],
                datasets: [{
                    data: [dadosVendas.menorVenda, dadosVendas.ticketMedio, dadosVendas.maiorVenda],
                    backgroundColor: ['#ff6b6b', '#ffd93d', '#6bcf7f']
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    legend: { display: false }
                },
                scales: {
                    y: { 
                        beginAtZero: true,
                        ticks: { color: '#fff' }
                    },
                    x: { ticks: { color: '#fff' } }
                }
            }
        });

        // 4. Gráfico de Doughnut - Ticket Médio
        new Chart(document.getElementById('chartTicketMedio'), {
            type: 'doughnut',
            data: {
                labels: ['Ticket Médio', 'Potencial'],
                datasets: [{
                    data: [dadosVendas.ticketMedio, dadosVendas.maiorVenda - dadosVendas.ticketMedio],
                    backgroundColor: ['#e4132c', '#555']
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    legend: { 
                        display: true,
                        position: 'bottom',
                        labels: { color: '#fff' }
                    }
                }
            }
        });

        // 5. Gráfico de Pizza - Produtos vs Clientes
        new Chart(document.getElementById('chartProdutosClientes'), {
            type: 'pie',
            data: {
                labels: ['Produtos', 'Clientes'],
                datasets: [{
                    data: [dadosVendas.totalProdutos, dadosVendas.totalClientes],
                    backgroundColor: ['#e4132c', '#4a90e2']
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    legend: { 
                        display: true,
                        position: 'bottom',
                        labels: { color: '#fff' }
                    }
                }
            }
        });

        // 6. Gráfico de Barras Horizontal - Preço Médio
        new Chart(document.getElementById('chartPrecoMedio'), {
            type: 'bar',
            data: {
                labels: ['Mínimo', 'Médio', 'Máximo'],
                datasets: [{
                    data: [100, dadosVendas.precoMedioProdutos, 350],
                    backgroundColor: ['#6bcf7f', '#e4132c', '#ff6b6b']
                }]
            },
            options: {
                indexAxis: 'y',
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    legend: { display: false }
                },
                scales: {
                    x: { 
                        beginAtZero: true,
                        ticks: { color: '#fff' }
                    },
                    y: { ticks: { color: '#fff' } }
                }
            }
        });

        // 7. Gráfico de Barras Horizontal - Top Clientes
        new Chart(document.getElementById('chartTopClientes'), {
            type: 'bar',
            data: {
                labels: dadosVendas.topClientes.map(c => c.nome),
                datasets: [{
                    label: 'Total em Compras (R$)',
                    data: dadosVendas.topClientes.map(c => c.total),
                    backgroundColor: '#e4132c'
                }]
            },
            options: {
                indexAxis: 'y',
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    legend: { display: false }
                },
                scales: {
                    x: { 
                        beginAtZero: true,
                        ticks: { color: '#fff' }
                    },
                    y: { ticks: { color: '#fff' } }
                }
            }
        });

        // 8. Gráfico de Barras - Top Produtos
        new Chart(document.getElementById('chartTopProdutos'), {
            type: 'bar',
            data: {
                labels: dadosVendas.topProdutos.map(p => p.nome),
                datasets: [{
                    label: 'Quantidade Vendida',
                    data: dadosVendas.topProdutos.map(p => p.quantidade),
                    backgroundColor: ['#e4132c', '#c41126', '#a60f20', '#880d1b', '#6a0b15']
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    legend: { display: false }
                },
                scales: {
                    y: { 
                        beginAtZero: true,
                        ticks: { color: '#fff' }
                    },
                    x: { ticks: { color: '#fff' } }
                }
            }
        });
    </script>
</body>
</html>