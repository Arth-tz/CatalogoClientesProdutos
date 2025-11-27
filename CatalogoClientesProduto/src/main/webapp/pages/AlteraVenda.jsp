<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Alterar Venda</title>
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
        h3{
            text-align: center;
			margin: 30px 0;
			font-size: 16px;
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
        
        input[type="text"],
        select {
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
		input[type="number"]:focus, 
        select:focus {
			border-color: #e4132c;
			outline: none;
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

        button{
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
        button:hover{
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
    </style>
</head>
<body>
    <h1>Alterar Venda #${venda.idVenda}</h1>
    
    <!-- Cliente (não editável) -->
    <div class="divPrincipal">
        <h2>Cliente</h2>
        <p><strong>Nome:</strong> ${venda.cliente.nome}</p>
        <p><strong>Email:</strong> ${venda.cliente.email}</p>
        <p><strong>CPF:</strong> ${venda.cliente.CPF }</p>
        <br>
        
        <!-- Produtos -->
        <h2>Adicionar/Remover Produtos</h2>
        <label>Produto:</label>
        <select id="selectProduto">
        <option value="">-- Carregando... --</option>
        </select>
        <br><br>
            
        <label>Preço:</label>
        <input type="text" id="precoProduto" disabled>
        <br>
            
        <label>Quantidade:</label>
        <input type="number" id="quantidadeProduto" min="1" value="1">
        <br><br>
            
        <button onclick="adicionarProduto()">Adicionar Produto</button>
        <br><br>

        <h3>Produtos da Venda:</h3>
        <table border="1" cellpadding="5" id="tabelaProdutos">
            <thead>
                <tr>
                    <th>Código</th>
                    <th>Produto</th>
                    <th>Preço</th>
                    <th>Quantidade</th>
                    <th>Subtotal</th>
                    <th>Ações</th>
                </tr>
            </thead>
            <tbody id="corpoTabela"></tbody>
        </table>
            
        <h2>Total: R$ <span id="valorTotal">0.00</span></h2>
        <br>
            
        <button onclick="salvarAlteracoes()">Salvar Alterações</button>
        <button onclick="location.href='ListarVendasServlet'">Cancelar</button>
    </div>

    <script>
        const idVenda = ${venda.idVenda};
        const idCliente = ${venda.idCliente};
        let produtosDisponiveis = [];
        let produtosAdicionados = [];

        window.onload = function() {
            carregarProdutos();
            carregarItensExistentes();
        };

        function carregarProdutos() {
            fetch('${pageContext.request.contextPath}/ListaProdParaVendaServlet')
                .then(r => r.json())
                .then(data => {
                    produtosDisponiveis = data;
                    const select = document.getElementById('selectProduto');
                    select.innerHTML = '<option value="">-- Selecione --</option>';
                    data.forEach(p => {
                        const opt = document.createElement('option');
                        opt.value = p.codigo;
                        opt.textContent = p.nome;
                        select.appendChild(opt);
                    });
                });
        }

        function carregarItensExistentes() {
            <c:forEach var="item" items="${venda.itens}">
                produtosAdicionados.push({
                    codigo: ${item.idProduto},
                    nome: "Produto ${item.idProduto}",
                    preco: ${item.preco},
                    quantidade: ${item.qtd}
                });
            </c:forEach>
            atualizarTabela();
        }

        document.getElementById('selectProduto').addEventListener('change', function() {
            const codigo = this.value;
            if (!codigo) {
                document.getElementById('precoProduto').value = '';
                return;
            }
            const produto = produtosDisponiveis.find(p => p.codigo == codigo);
            if (produto) {
                document.getElementById('precoProduto').value = 'R$ ' + produto.preco.toFixed(2);
            }
        });

        function adicionarProduto() {
            const codigo = document.getElementById('selectProduto').value;
            const quantidade = parseInt(document.getElementById('quantidadeProduto').value);
            
            if (!codigo || quantidade <= 0) {
                alert('Selecione um produto e quantidade válida');
                return;
            }

            const produto = produtosDisponiveis.find(p => p.codigo == codigo);
            const existe = produtosAdicionados.find(p => p.codigo == codigo);
            
            if (existe) {
                existe.quantidade += quantidade;
            } else {
                produtosAdicionados.push({
                    codigo: produto.codigo,
                    nome: produto.nome,
                    preco: produto.preco,
                    quantidade: quantidade
                });
            }

            atualizarTabela();
            document.getElementById('quantidadeProduto').value = '1';
        }

        function removerProduto(index) {
            produtosAdicionados.splice(index, 1);
            atualizarTabela();
        }

        function atualizarTabela() {
            const tbody = document.getElementById('corpoTabela');
            tbody.innerHTML = '';  
            let total = 0;

            produtosAdicionados.forEach((prod, index) => {
                const subtotal = prod.preco * prod.quantidade;
                total += subtotal;

                const tr = document.createElement('tr');
                
                const tdCodigo = document.createElement('td');
                tdCodigo.textContent = prod.codigo;
                tr.appendChild(tdCodigo);
                
                const tdNome = document.createElement('td');
                tdNome.textContent = prod.nome;
                tr.appendChild(tdNome);
                
                const tdPreco = document.createElement('td');
                tdPreco.textContent = 'R$ ' + prod.preco.toFixed(2);
                tr.appendChild(tdPreco);
                
                const tdQtd = document.createElement('td');
                tdQtd.textContent = prod.quantidade;
                tr.appendChild(tdQtd);
                
                const tdSubtotal = document.createElement('td');
                tdSubtotal.textContent = 'R$ ' + subtotal.toFixed(2);
                tr.appendChild(tdSubtotal);
                
                const tdAcao = document.createElement('td');
                const btnRemover = document.createElement('button');
                btnRemover.className = 'btn-danger';
                btnRemover.textContent = 'Remover';
                btnRemover.onclick = function() { removerProduto(index); };
                tdAcao.appendChild(btnRemover);
                tr.appendChild(tdAcao);
                
                tbody.appendChild(tr);
            });

            document.getElementById('valorTotal').textContent = total.toFixed(2);
        }

        function salvarAlteracoes() {
            if (produtosAdicionados.length === 0) {
                alert('Adicione pelo menos um produto');
                return;
            }

            const dados = {
                idVenda: idVenda,
                idCliente: idCliente,
                produtos: produtosAdicionados.map(p => ({
                    idProduto: parseInt(p.codigo),
                    preco: p.preco,
                    quantidade: p.quantidade
                }))
            };

            fetch('${pageContext.request.contextPath}/AlteraVendaServlet', {
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                body: JSON.stringify(dados)
            })
            .then(r => r.json())
            .then(data => {
                if (data.sucesso) {
                    alert('Venda alterada com sucesso!');
                    location.href = 'ListarVendasServlet';
                } else {
                    alert('Erro ao alterar venda');
                }
            });
        }
    </script>
</body>
</html>