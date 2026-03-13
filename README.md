# Sistema de CRUD de Alunos (Spring Boot + Thymeleaf)

Este projeto é um sistema web para cadastro, listagem, edição, exclusão e busca de alunos, utilizando Spring Boot, Thymeleaf e armazenamento em memória.

## Funcionalidades

- Listar todos os alunos cadastrados
- Cadastrar novo aluno
- Editar dados de um aluno existente
- Excluir aluno
- Buscar aluno por ID
- Validação de campos no formulário
- Mensagens de sucesso/erro para todas as operações
- Interface web estilizada com CSS customizado

## Endpoints

### Listar todos os alunos
- **GET** `/alunos`
- Exibe a lista de todos os alunos cadastrados.

### Cadastrar novo aluno
- **GET** `/alunos/novo`
- Exibe o formulário para cadastro de um novo aluno.

- **POST** `/alunos/salvar`
- Salva um novo aluno ou atualiza um existente (caso o campo `id` esteja preenchido).

### Editar aluno
- **GET** `/alunos/editar/{id}`
- Exibe o formulário preenchido com os dados do aluno para edição.

- **POST** `/alunos/salvar`
- Salva as alterações feitas no aluno.

### Excluir aluno
- **POST** `/alunos/excluir/{id}`
- Exclui o aluno com o id informado.

### Buscar aluno por ID
- **GET** `/alunos/buscar?id={id}`
- Exibe apenas o aluno correspondente ao id informado. Se não encontrado, exibe mensagem de erro.

## Estrutura dos Dados do Aluno
- `id` (Long): Identificador único (gerado automaticamente)
- `nome` (String): Nome do aluno
- `email` (String): Email do aluno
- `idade` (int): Idade do aluno
- `curso` (String): Curso do aluno

## Como usar
1. Execute o projeto Spring Boot (`mvnw spring-boot:run` ou via sua IDE)
2. Acesse [http://localhost:8080/alunos](http://localhost:8080/alunos)
3. Utilize a interface web para cadastrar, editar, excluir e buscar alunos.

## Observações
- O sistema utiliza armazenamento em memória (os dados são perdidos ao reiniciar a aplicação).
- O formulário é utilizado tanto para cadastro quanto para edição de alunos.
- Todas as operações exibem mensagens de sucesso ou erro na interface.

---


