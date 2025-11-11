//funcções de departamento
function cadastrarDepartamento(event) { 
    event?.preventDefault(); // Evita recarregar a página ao clicar no botão

    const depnome = document.getElementById('depnome').value; // campo de nome do departamento

    // Corpo da requisição conforme sua entidade Departamento
    const requestBody = {
        depnome
    };

    // Envio via API REST
    fetch('http://localhost:8080/departamento/', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(requestBody),
    })
    .then(response => {
        if (!response.ok) {
            throw new Error(`Erro HTTP: ${response.status}`);
        }
        return response.json();
    })
    .then(data => {
        alert('Departamento cadastrado com sucesso!');
        document.getElementById('cadastroForm').reset();
        console.log('Departamento cadastrado:', data);
    })
    .catch(error => {
        console.error('Erro ao cadastrar departamento:', error);
        alert('Erro ao cadastrar departamento!');
    });
}

//pesquisar departamento
function pesquisardep() {
    const nomeDepto = document.getElementById('depnome').value.trim();

    if (nomeDepto === '') {
        alert('Digite o nome do departamento para pesquisar!');
        return;
    }

    fetch(`http://localhost:8080/departamento/depto/${nomeDepto}`)
        .then(response => {
            if (!response.ok) {
                throw new Error(`Erro HTTP: ${response.status}`);
            }
            return response.json();
        })
        .then(data => {
            // Filtra departamentos pelo nome digitado
            const resultados = data.filter(dep =>
                dep.depnome.toLowerCase().includes(nomeDepto.toLowerCase())
            );

            // Limpa a tabela
            const tbody = document.getElementById('departamento-tabela').querySelector('tbody');
            tbody.innerHTML = '';

            if (resultados.length === 0) {
                alert('Nenhum departamento encontrado.');
                return;
            }

            // Exibe os resultados
            resultados.forEach(dep => {
                const linha = document.createElement('tr');
                linha.innerHTML = `
                    <td>${dep.depcogigo}</td>
                    <td>${dep.depnome}</td>
                `;
                tbody.appendChild(linha);
            });
        })
        .catch(error => {
            console.error('Erro ao pesquisar departamentos:', error);
            alert('Erro ao buscar departamentos!');
        });
}


//função para capturar o valor o index da caixa de seleção
function loadbox() {
	const departamentoSelect = document.getElementById('departamento');

departamentoSelect.addEventListener('change', function() {
    const selectedOption = departamentoSelect.options[departamentoSelect.selectedIndex];    
    const valor = selectedOption.value;
    const texto = selectedOption.text;
    console.log('Valor selecionado:', valor);
    console.log('Texto selecionado:', texto);
});
	
}

function carregarOpcoesDepartamento() {
    fetch(`http://localhost:8080/departamento/`)
        .then(response => response.json())
        .then(data => {
            const departamentoSelect = document.getElementById('departamento');
            departamentoSelect.innerHTML = ''; 

            data.forEach(departamento => {
                const option = document.createElement('option');
                option.value = departamento.depcogigo;
                option.text = departamento.depnome;
                departamentoSelect.appendChild(option);
            });
        })
        .catch(error => {
            console.error('Erro ao carregar departamentos:', error);           
        });
}

function cadastrarFuncionario() { 
	loadbox() 
    const funnome = document.getElementById('funnome').value;
    const funnascimento = document.getElementById('funnascimento').value;
    const salario = document.getElementById('salario').value;
    const departamentoSelect = document.getElementById('departamento');    
    const selectedOption = departamentoSelect.options[departamentoSelect.selectedIndex];    
    const depcogigo = selectedOption.value;
    const depnome = selectedOption.text;
    
     const requestBody = {
        funnome,
        funnascimento,
        salario,
        departamento: {
            depcogigo,
            depnome
        }
    };

    fetch('http://localhost:8080/funcionario/', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(requestBody),
    })
        .then(response => response.json())
        .then(data => {
            alert('Novo Cadastro Realizado!');
            document.getElementById('cadastroForm').reset();
        })
        .catch(error => {
            console.error('Erro ao cadastrar funcionario:', error);
            alert('erro ao Cadastrar, Cadastro não Realizado!');
            alert(error);
        });
}
// Renomeie uma das funções
function pesquisarFuncionarioPorNome() {
    const searchNome = document.getElementById('searchNome').value;
    alert(searchNome);

    fetch(`http://localhost:8080/funcionario/nome/${searchNome}`)
        .then(response => {
            if (response.status === 404) {
                return Promise.reject('Funcionário não encontrado');
            }
            return response.json();
        })
        .then(data => {
            // Limpa o corpo da tabela antes de adicionar novas linhas
            const tbodyElement = document.getElementById('funcionarios-tabela').querySelector('tbody');
            tbodyElement.innerHTML = '';

            // Preenche a tabela com os resultados da pesquisa
            data.forEach(funcionario => {
                const linhaFuncionario = document.createElement('tr');
                linhaFuncionario.innerHTML = `
                    <td>${funcionario.funcodigo}</td>
                    <td>${funcionario.funnome}</td>
                    <td>${funcionario.funnascimento}</td>
                    <td>${funcionario.salario}</td>
                    <td>${funcionario.departamento.depnome}</td>
                `;
                tbodyElement.appendChild(linhaFuncionario);
            });
        })
        .catch(error => {
            console.error('Erro ao pesquisar funcionário:', error);
            const resultadoPesquisa = document.getElementById('resultadoPesquisa');
            resultadoPesquisa.innerHTML = 'Funcionário não encontrado.';
        });
}

// ===========================================================
// DEPENDENTES
// ===========================================================

// Carregar lista de funcionários no select (como faz com departamentos)
function carregarOpcoesFuncionario() {
    fetch(`http://localhost:8080/funcionario/`)
        .then(response => response.json())
        .then(data => {
            const funcionarioSelect = document.getElementById('funcionario');
            funcionarioSelect.innerHTML = ''; 

            data.forEach(func => {
                const option = document.createElement('option');
                option.value = func.funcodigo;
                option.text = func.funnome;
                funcionarioSelect.appendChild(option);
            });
        })
        .catch(error => {
            console.error('Erro ao carregar funcionários:', error);
        });
}

// Cadastrar novo dependente
function cadastrarDependente() {
    const depenome = document.getElementById('depenome').value;
    const depenascimento = document.getElementById('depenascimento').value;
    const funcionarioSelect = document.getElementById('funcionario');
    const funcodigo = funcionarioSelect.options[funcionarioSelect.selectedIndex].value;
    const funnome = funcionarioSelect.options[funcionarioSelect.selectedIndex].text;

    const requestBody = {
        depenome,
        depenascimento,
        funcionario: {
            funcodigo,
            funnome
        }
    };

    fetch('http://localhost:8080/dependente/dependentecriar', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(requestBody),
    })
        .then(response => {
            if (!response.ok) {
                throw new Error('Erro ao cadastrar dependente');
            }
            return response.json();
        })
        .then(data => {
            alert('Dependente cadastrado com sucesso!');
            document.getElementById('cadastroForm').reset();
        })
        .catch(error => {
            console.error('Erro ao cadastrar dependente:', error);
            alert('Erro ao cadastrar dependente. Verifique os dados.');
        });
}

// Buscar dependentes por funcionário (funcodigo)
function buscarDependentesPorFuncionario() {
    const funcodigo = document.getElementById('searchFuncionarioId').value;

    if (!funcodigo) {
        alert('Informe o ID do funcionário!');
        return;
    }

    fetch(`http://localhost:8080/dependente/funcionario/${funcodigo}`)
        .then(response => {
            if (!response.ok) {
                throw new Error('Erro na busca');
            }
            return response.json();
        })
        .then(data => {
            const tbody = document.getElementById('dependentes-tabela').querySelector('tbody');
            tbody.innerHTML = '';

            if (data.length === 0) {
                alert('Nenhum dependente encontrado para este funcionário.');
                return;
            }

            data.forEach(dependente => {
                const linha = document.createElement('tr');
                linha.innerHTML = `
                    <td>${dependente.iddepe}</td>
                    <td>${dependente.depenome}</td>
                    <td>${dependente.depenascimento}</td>
                    <td>${dependente.funcionario.funnome}</td>
                `;
                tbody.appendChild(linha);
            });
        })
        .catch(error => {
            console.error('Erro ao buscar dependentes:', error);
            alert('Erro ao buscar dependentes.');
        });
}


// Listar todos os dependentes
function ListarDependentes() {
    fetch('http://localhost:8080/dependente')
        .then(response => {
            if (!response.ok) {
                throw new Error('Erro ao buscar dependentes');
            }
            return response.json();
        })
        .then(data => {
            const tbody = document.getElementById('dependentes-tabela').querySelector('tbody');
            tbody.innerHTML = ''; // Limpa antes de preencher

            if (data.length === 0) {
                alert('Nenhum dependente cadastrado.');
                return;
            }

            data.forEach(dependente => {
                const linha = document.createElement('tr');
                linha.innerHTML = `
                    <td>${dependente.iddepe}</td>
                    <td>${dependente.depenome}</td>
                    <td>${dependente.depenascimento}</td>
                    <td>${dependente.funcionario ? dependente.funcionario.funnome : '—'}</td>
                `;
                tbody.appendChild(linha);
            });
        })
        .catch(error => {
            console.error('Erro ao listar dependentes:', error);
            alert('Erro ao listar dependentes.');
        });
}





