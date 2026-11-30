# 📚 Sistema de Biblioteca Digital (Java + PostgreSQL)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Java_Swing-007396?style=for-the-badge)
![JDBC](https://img.shields.io/badge/Persistência-JDBC-2ea44f?style=for-the-badge)

Aplicação desktop desenvolvida em **Java** com interface gráfica **Swing** e persistência relacional em **PostgreSQL** via **JDBC**. O sistema automatiza o gerenciamento completo do acervo e das operações de empréstimo de uma biblioteca, aplicando modelagem de dados normalizada, padrão de projeto **DAO (Data Access Object)** e consultas SQL analíticas.

---

## 🗄️ Arquitetura e Modelagem do Banco de Dados

O banco de dados relacional foi projetado a partir dos modelos **Conceitual (MER)** e **Lógico**, contemplando **8 entidades principais** e tabelas associativas para resolução de relacionamentos `N:N`:

- **Acervo:** `Livro`, `Autor`, `Editora`, `Categoria` e tabela associativa `livro_autor`
- **Pessoas:** `Usuario` e `Funcionario`
- **Movimentação:** `Emprestimo`, `Devolucao` e tabela associativa `emprestimo_livro`

> 📄 O script completo de criação das tabelas (`DDL`) e as consultas SQL estão disponíveis em [`schema.sql`](./schema.sql).  
> 📑 A documentação técnica completa (diagramas ER, modelo lógico e detalhamento) pode ser consultada em [`docs/RelatorioBanco.pdf`](./docs/RelatorioBanco.pdf).

---

## ✨ Funcionalidades

- **Interface Desktop Multi-janelas:** Construída com `JDesktopPane` e `JInternalFrame`, organizando a navegação em três módulos principais:
  - **Cadastro:** Gestão de `Funcionário` e `Usuário`.
  - **Biblioteca:** Gestão de `Autor`, `Editora`, `Categoria` e `Livro` (com vínculo automático aos autores).
  - **Negociação:** Registro de `Empréstimo` (com associação direta aos livros), `Devolução` e painel de `Consultas`.
- **Operações CRUD via DAO:** Camada de acesso a dados desacoplada, com classes DAO dedicadas para inserção, listagem e exclusão em cada tabela respeitando a integridade referencial.
- **Consultas SQL Avançadas:** Execução de consultas nativas utilizando `JOIN`, `LEFT JOIN`, `GROUP BY` e funções de agregação (`COUNT`) para gerar indicadores de:
  - Total de livros emprestados por usuário;
  - Relação completa de títulos e seus respectivos autores;
  - Volume de empréstimos realizados por funcionário.

---

## 📂 Estrutura do Projeto

```text
sistema-biblioteca-jdbc/
├── src/                      # Código-fonte Java (Telas Swing, Conexão JDBC e DAOs)
├── docs/
│   └── RelatorioBanco.pdf    # Documentação do projeto (MER, Modelo Lógico, DDL e Consultas)
├── schema.sql                # Script SQL de criação das tabelas e consultas analíticas
├── .classpath                # Configurações de dependências do projeto
└── .project                  # Metadados do projeto Java
```

---

## 💻 Como Executar Localmente

### Pré-requisitos
- **Java JDK** (versão 8 ou superior)
- **PostgreSQL** instalado e em execução
- **Driver JDBC do PostgreSQL** (`postgresql-*.jar`) adicionado ao *Build Path*

### Passo a passo

1. **Clone o repositório:**
   ```bash
   git clone [https://github.com/bialboo/sistema-biblioteca-jdbc.git](https://github.com/bialboo/sistema-biblioteca-jdbc.git)
   ```

2. **Crie o banco de dados no PostgreSQL:**
   - Crie um banco de dados vazio (ex: `biblioteca`) e execute o script disponível em [`schema.sql`](./schema.sql) para gerar todas as tabelas e chaves estrangeiras.

3. **Configure a conexão:**
   - Abra o projeto na sua IDE Java de preferência (Eclipse, IntelliJ ou VS Code) e ajuste a URL, usuário e senha do PostgreSQL na classe de conexão dentro de `src/`.

4. **Execute a aplicação:**
   - Rode a classe principal (`Main`) para abrir a janela principal do sistema.

---

## 🎓 Contexto Acadêmico

Trabalho Final desenvolvido na disciplina de **Gerenciamento de Dados I** do curso de **Ciência da Computação — UNESC**, por **Beatriz Vieira Guollo**, **Larissa Inacio de Oliveira** e **Raissa Kestring Salvaro**.
