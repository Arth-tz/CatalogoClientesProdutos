<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Nova Venda</title>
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
        select{
			margin-top: 5px;
			width: calc(100% - 20px);
			padding: 10px;
			border: 1px solid #555;
			border-radius: 5px;
			background-color: #4a4a4a;
			color: white;
		}
		input[type="submit"] {
			margin-top: 10px;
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
        input[type="number"]{
			margin-top: 5px;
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
        
        h3 {
            color: #e63946;
            margin-bottom: 15px;
            font-size: 1.3em;
            font-weight: 600;
        }

        #tabelaProdutos {
            background-color: #fff;
            border-radius: 8px;
            overflow: hidden;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
        }

        #tabelaProdutos thead {
            background: linear-gradient(135deg, #4a4a4a 0%, #3b3b3b 100%);
        }

        #tabelaProdutos thead tr th {
            color: #fff;
            padding: 15px 12px;
            text-align: left;
            font-weight: 600;
            font-size: 0.95em;
            text-transform: uppercase;
            letter-spacing: 0.5px;
            border-bottom: 3px solid #e4132c;
        }

        #tabelaProdutos tbody tr {
            border-bottom: 1px solid #e0e0e0;
            transition: background-color 0.2s ease;
        }

        #tabelaProdutos tbody tr:hover {
            background-color: #f5f5f5;
        }

        #tabelaProdutos tbody tr:last-child {
            border-bottom: none;
        }

        #tabelaProdutos tbody td {
            padding: 12px;
            color: #3b3b3b;
            font-size: 0.95em;
        }

        #tabelaProdutos tbody td:first-child {
            font-weight: 600;
            color: #4a4a4a;
        }

        #tabelaProdutos tbody td:nth-child(3),
        #tabelaProdutos tbody td:nth-child(5) {
            font-weight: 600;
            color: #e4132c;
        }

        #tabelaProdutos tbody td:nth-child(4) {
            text-align: center;
        }

        #tabelaProdutos tbody td:last-child {
            text-align: center;
        }

        #tabelaProdutos button {
            background-color: #e4132c;
            color: #fff;
            border: none;
            padding: 6px 14px;
            border-radius: 4px;
            cursor: pointer;
            font-size: 0.85em;
            font-weight: 600;
            transition: background-color 0.3s ease, transform 0.1s ease;
        }

        #tabelaProdutos button:hover {
            background-color: #bb0c21;
            transform: translateY(-1px);
        }

        #tabelaProdutos button:active {
            transform: translateY(0);
        }

        @media (max-width: 768px) {
            #tabelaProdutos {
                font-size: 0.85em;
            }
            
            #tabelaProdutos thead tr th,
            #tabelaProdutos tbody td {
                padding: 10px 8px;
            }
            
            #tabelaProdutos button {
                padding: 5px 10px;
                font-size: 0.8em;
            }
        }

		.button {
			background: #e4132c;
            color: white;
            padding: 10px 20px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-size: 14px;
            margin: 5px;
            transition: background 0.3s;
		}
		.button:hover {
			background: #bb0c21;
		}
	</style>
</head>
<body>
    <h1>Nova Venda</h1>
    <div class="divPrincipal">
        <h2>Cliente</h2>
        <label>Código do Cliente:</label>
        <input type="number" id="codigoCliente" placeholder="Digite o código e pressione Enter">
        
        <label>Nome:</label>
        <input type="text" id="nomeCliente" disabled>
        
        <label>Email:</label>
        <input type="text" id="emailCliente" disabled>
        
        <label>CPF:</label>
        <input type="text" id="cpfCliente" disabled>
        
        <label>RG:</label>
        <input type="text" id="rgCliente" disabled>
        
        <!-- Seção Produtos -->
        <h2>Adicionar Produtos</h2>
        <label>Produto:</label>
        <select id="selectProduto">
            <option value="">-- Carregando... --</option>
        </select>
        
        <label>Preço:</label>
        <input type="text" id="precoProduto" disabled>
        
        <label>Quantidade:</label>
        <input type="number" id="quantidadeProduto" min="1" value="1">
        
        <button class="button" onclick="adicionarProduto()">Adicionar Produto</button>
        <br>
       
        <!-- Tabela de Produtos -->
        <h3>Produtos Adicionados:</h3>
            <table id="tabelaProdutos" style="display:none; width:100%; border-collapse: collapse;">
                <thead>
                    <tr>
                        <th>Código</th>
                        <th>Produto</th>
                        <th>Preço Unit.</th>
                        <th>Quantidade</th>
                        <th>Subtotal</th>
                        <th>Ações</th>
                    </tr>
                </thead>
                <tbody id="corpoTabela"></tbody>
            </table>

        <p id="mensagemVazia">Nenhum produto adicionado</p>

        <h3>Total: R$ <span id="valorTotal">0.00</span></h3>
            <button class="button" onclick="finalizarVenda()">Finalizar Venda</button>
            <button class="button" onclick="cancelar()">Cancelar</button>

    </div>
    <script>
        let clienteSelecionado = null;
        let produtosDisponiveis = [];
        let produtosAdicionados = [];

        window.onload = function() {
            carregarProdutos();
        };

        document.getElementById('codigoCliente').addEventListener('keypress', function(e) {
            if (e.key === 'Enter') {
                buscarCliente();
            }
        });

        document.getElementById('selectProduto').addEventListener('change', function() {
            atualizarPrecoProduto();
        });

        function carregarProdutos() {
            fetch('${pageContext.request.contextPath}/ListaProdParaVendaServlet')
                .then(response => response.json())
                .then(data => {
                    produtosDisponiveis = data;
                    const select = document.getElementById('selectProduto');
                    select.innerHTML = '<option value="">-- Selecione um produto --</option>';
                    
                    data.forEach(produto => {
                        const option = document.createElement('option');
                        option.value = produto.codigo;
                        option.textContent = produto.nome;
                        select.appendChild(option);
                    });
                })
                .catch(error => {
                    alert('Erro ao carregar produtos');
                });
        }

        function buscarCliente() {
            const codigo = document.getElementById('codigoCliente').value;
            
            if (!codigo) {
                alert('Digite o código do cliente');
                return;
            }

            fetch('${pageContext.request.contextPath}/BuscarClienteServlet?codigo=' + codigo)
                .then(response => response.json())
                .then(data => {
                    if (data.erro) {
                        alert('Cliente não encontrado');
                        limparCamposCliente();
                        clienteSelecionado = null;
                    } else {
                        document.getElementById('nomeCliente').value = data.nome;
                        document.getElementById('emailCliente').value = data.email;
                        document.getElementById('cpfCliente').value = data.cpf;
                        document.getElementById('rgCliente').value = data.rg;
                        clienteSelecionado = codigo;
                    }
                })
                .catch(error => {
                    alert('Erro ao buscar cliente');
                });
        }

        function atualizarPrecoProduto() {
            const codigo = document.getElementById('selectProduto').value;
            
            if (!codigo) {
                document.getElementById('precoProduto').value = '';
                return;
            }
            
            const produto = produtosDisponiveis.find(p => p.codigo == codigo);
            if (produto) {
                document.getElementById('precoProduto').value = 'R$ ' + produto.preco.toFixed(2);
            }
        }

        function adicionarProduto() {
            try {
                if (!clienteSelecionado) {
                    alert('Selecione um cliente primeiro');
                    return;
                }

                const codigo = document.getElementById('selectProduto').value;
                const quantidade = parseInt(document.getElementById('quantidadeProduto').value, 10);

                if (!codigo) { alert('Selecione um produto'); return; }
                if (!quantidade || quantidade <= 0) { alert('Quantidade deve ser maior que zero'); return; }

         
                const produto = produtosDisponiveis.find(p => String(p.codigo) === String(codigo));
                if (!produto) { console.error('Produto não encontrado:', codigo, produtosDisponiveis); alert('Produto não encontrado'); return; }

                
                const produtoExistente = produtosAdicionados.find(p => String(p.codigo) === String(codigo));
                if (produtoExistente) {
                    produtoExistente.quantidade = (Number(produtoExistente.quantidade) || 0) + quantidade;
                } else {
                    produtosAdicionados.push({
                        codigo: produto.codigo,
                        nome: produto.nome || '(sem nome)',
                        preco: Number(String(produto.preco).replace(',', '.')) || 0,
                        quantidade: quantidade
                    });
                }

                console.log('produto adicionado, produtosAdicionados =');
                console.table(produtosAdicionados);
                atualizarTabela();
                document.getElementById('quantidadeProduto').value = '1';
            } catch (err) {
                console.error('Erro em adicionarProduto:', err);
                alert('Erro ao adicionar produto (ver console)');
            }
        }

        function removerProduto(index) {
            try {
                if (typeof index !== 'number' || index < 0 || index >= produtosAdicionados.length) {
                    console.warn('Índice inválido em removerProduto:', index);
                    return;
                }
                produtosAdicionados.splice(index, 1);
                console.log('produto removido, produtosAdicionados =');
                console.table(produtosAdicionados);
                atualizarTabela();
            } catch (err) {
                console.error('Erro em removerProduto:', err);
                alert('Erro ao remover produto (ver console)');
            }
        }

        function atualizarTabela() {
            try {
                const tbody = document.getElementById('corpoTabela');
                const tabela = document.getElementById('tabelaProdutos');
                const mensagemVazia = document.getElementById('mensagemVazia');

                console.log('Atualizando tabela com', produtosAdicionados.length, 'itens');
                while (tbody.firstChild) tbody.removeChild(tbody.firstChild);

                let total = 0;

                if (!produtosAdicionados || produtosAdicionados.length === 0) {
                    tabela.style.display = 'none';
                    mensagemVazia.style.display = 'block';
                } else {
                    tabela.style.display = 'table';
                    mensagemVazia.style.display = 'none';

                    produtosAdicionados.forEach((produto, index) => {
                        console.log('renderizando item', index, produto);
                        console.log('tipos:', {
                            codigo: typeof produto.codigo,
                            nome: typeof produto.nome,
                            preco: typeof produto.preco,
                            quantidade: typeof produto.quantidade
                        });

                        const precoNum = Number(String(produto.preco).replace(',', '.')) || 0;
                        const qtdNum = Number(produto.quantidade) || 0;
                        const subtotal = precoNum * qtdNum;
                        total += subtotal;

                        const tr = document.createElement('tr');

                        const tdCodigo = document.createElement('td');
                        tdCodigo.style.cssText = 'border: 1px solid #ccc; padding: 8px;';
                        tdCodigo.textContent = produto.codigo;

                        const tdNome = document.createElement('td');
                        tdNome.style.cssText = 'border: 1px solid #ccc; padding: 8px;';
                        tdNome.textContent = produto.nome;

                        const tdPreco = document.createElement('td');
                        tdPreco.style.cssText = 'border: 1px solid #ccc; padding: 8px;';
                        tdPreco.textContent = 'R$ ' + precoNum.toFixed(2);

                        const tdQuantidade = document.createElement('td');
                        tdQuantidade.style.cssText = 'border: 1px solid #ccc; padding: 8px;';
                        tdQuantidade.textContent = qtdNum;

                        const tdSubtotal = document.createElement('td');
                        tdSubtotal.style.cssText = 'border: 1px solid #ccc; padding: 8px;';
                        tdSubtotal.textContent = 'R$ ' + subtotal.toFixed(2);

                        const tdAcoes = document.createElement('td');
                        tdAcoes.style.cssText = 'border: 1px solid #ccc; padding: 8px;';
                        const btnRem = document.createElement('button');
                        btnRem.textContent = 'Remover';
                        btnRem.addEventListener('click', function () { removerProduto(index); });
                        tdAcoes.appendChild(btnRem);

                        tr.appendChild(tdCodigo);
                        tr.appendChild(tdNome);
                        tr.appendChild(tdPreco);
                        tr.appendChild(tdQuantidade);
                        tr.appendChild(tdSubtotal);
                        tr.appendChild(tdAcoes);

                        tbody.appendChild(tr);
                    });
                }

                document.getElementById('valorTotal').textContent = total.toFixed(2);
            } catch (err) {
                console.error('Erro em atualizarTabela:', err);
                alert('Erro ao atualizar tabela — veja console');
            }
        }
        
        function finalizarVenda() {
            if (!clienteSelecionado) {
                alert('Selecione um cliente');
                return;
            }

            if (produtosAdicionados.length === 0) {
                alert('Adicione pelo menos um produto');
                return;
            }

            const dados = {
                idCliente: parseInt(clienteSelecionado),
                produtos: produtosAdicionados.map(p => ({
                    idProduto: parseInt(p.codigo),
                    preco: p.preco,
                    quantidade: p.quantidade
                }))
            };

            fetch('CriarVendaServlet', {
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                body: JSON.stringify(dados)
            })
            .then(response => response.json())
            .then(data => {
                if (data.sucesso) {
                    alert('Venda criada com sucesso! ID: ' + data.idVenda);
                    window.location.href = 'ListarVendasServlet';
                } else {
                    alert('Erro ao criar venda');
                }
            })
            .catch(error => {
                alert('Erro ao processar venda');
            });
        }

        function cancelar() {
            if (confirm('Cancelar esta venda?')) {
                window.location.href = 'IniciaModulesServlet';
            }
        }

        function limparCamposCliente() {
            document.getElementById('nomeCliente').value = '';
            document.getElementById('emailCliente').value = '';
            document.getElementById('cpfCliente').value = '';
            document.getElementById('rgCliente').value = '';
        }
    </script>
</body>
</html>