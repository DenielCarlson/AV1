# 📂 Projeto AV1 — Sistema de Gerenciamento de Funcionários e Departamentos

Este projeto é um sistema web desenvolvido em **Spring Boot** com persistência em **H2 Database** e interface em **Thymeleaf**.  
O sistema gerencia **Departamentos** e **Funcionários**, permitindo operações de **CRUD** (Criar, Ler, Atualizar e Deletar).

---

## 📌 Funcionalidades

- Cadastrar, listar, atualizar e deletar departamentos
- Cadastrar, listar e atualizar funcionários
- Relacionamento entre funcionários e departamentos (`@ManyToOne`)
- Interface amigável com **Thymeleaf**
- Estilização personalizada em **CSS**

---

## 🛠 Tecnologias Utilizadas

- Java 21+
- Spring Boot
- Spring Data JPA
- H2 Database
- Thymeleaf
- Maven
- HTML5 / CSS3

---

## 🚀 Passo a Passo de Uso

    - Clone o projeto

    - Faça o import do projeto em uma IDE que execute JAVA e Spring Boot (Certifique-se
    de possuir o jdk 21+)

    - Caso use algum banco de dados, faça a conexão no arquivo application.yml,
    caso contrário o projeto usará um H2

    - Execute a aplicação na IDE

    - Abra o Navegador
    
    - Considere a tela inicial: http://localhost:8080/funcionario/listar

    - Inicialmente não haverá nenhum dado cadastrado
        1 Faça o cadastro dos departamentos
        2 Faça o cadastro dos funcionários

### 1️⃣ Cadastrar Departamento

Acesse a tela de cadastro de departamento no sistema.  
Preencha os campos e clique em **"Cadastrar Departamento"**.

**Imagem ilustrativa:**  
![Cadastrar Departamento](readme_assets/cadastrar_departamento.png)

---

### 2️⃣ Listar Departamentos

Acesse a página de listagem de departamentos para visualizar todos os registros cadastrados.  
Cada departamento exibido terá opções para editar ou excluir.

**Imagem ilustrativa:**  
![Listar Departamentos](readme_assets/listar_departamentos.png)

---

### 3️⃣ Atualizar Departamento

Na listagem de departamentos, clique no botão **"Editar"** correspondente ao departamento desejado.  
Altere os dados e clique em **"Salvar"**.

**Imagem ilustrativa:**  
![Atualizar Departamento](readme_assets/editar_departamento.png)

---

### 4️⃣ Cadastrar Funcionário

Acesse a tela de cadastro de funcionário.  
Preencha todos os campos obrigatórios e selecione o departamento correspondente.  
Clique em **"Cadastrar Funcionário"**.

**Imagem ilustrativa:**  
![Cadastrar Funcionário](readme_assets/cadastrar_funcionario.png)

---

### 5️⃣ Listar Funcionários

Acesse a página de listagem de funcionários para visualizar todos os registros.  
Cada funcionário exibido terá opções para editar ou excluir.

**Imagem ilustrativa:**  
![Listar Funcionários](readme_assets/listar_funcionarios.png)

---

### 6️⃣ Atualizar Funcionário

Na listagem de funcionários, clique no botão **"Editar"** correspondente ao funcionário desejado.  
Altere os dados necessários e clique em **"Salvar"**.

**Imagem ilustrativa:**  
![Atualizar Funcionário](readme_assets/editar_funcionario.png)

---

