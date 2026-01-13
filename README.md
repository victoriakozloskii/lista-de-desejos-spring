# 🛒 Lista de Desejos Inteligente (Smart Wishlist)

Aplicação Fullstack para gestão financeira de desejos de compra, focada em organização pessoal, controle de orçamento e segurança. Desenvolvida como projeto prático de estudos em Java e Spring Boot.

## 🚀 Tecnologias Utilizadas
* **Java 21:** Versão LTS mais recente para alta performance.
* **Spring Boot 3:** Framework para criação de APIs REST e aplicações web robustas.
* **Thymeleaf:** Engine de template para renderização dinâmica (Server-Side).
* **PostgreSQL:** Banco de dados relacional para persistência dos dados.
* **Bootstrap 5:** Framework CSS para interface moderna, responsiva e com suporte a temas (Dark/Light).
* **JavaScript:** Interatividade no frontend (validação, PIN de segurança, modais).

## ✨ Funcionalidades Principais
* 🔐 **Segurança Avançada:** Sistema de bloqueio de tela com PIN e proteção de sessão via Browser Storage.
* 🌙 **Temas Dinâmicos:** Alternância entre Modo Claro (Light) e Modo Escuro (Dark) com persistência visual.
* 💰 **Orçamento Inteligente:** Cálculo automático do valor total "A Comprar", ignorando itens já adquiridos.
* ✏️ **CRUD Completo:** Permite Adicionar, Editar, Excluir e Marcar itens como "Comprados".
* 🔗 **Suporte a Links:** Armazenamento otimizado para links longos (e-commerces) e redirecionamento direto.
* ⭐ **Priorização:** Classificação de desejos por nível de prioridade (Alta, Média, Baixa) com indicadores visuais.

## 🔧 Como Rodar o Projeto
### Pré-requisitos
* Java 21 instalado.
* PostgreSQL instalado e rodando.
* Maven.

### Passo a Passo
1.  **Clone o repositório:**
    ```bash
    git clone [https://github.com/victoriakozloskii/lista-de-desejos-spring.git](https://github.com/victoriakozloskii/lista-de-desejos-spring.git)
    ```
2.  **Configure o Banco de Dados:**
    * No arquivo `src/main/resources/application.properties`, insira seu usuário e senha do PostgreSQL.
3.  **Execute a aplicação:**
    * Via terminal: `mvn spring-boot:run`
    * Ou pela sua IDE favorita (VS Code, IntelliJ).
4.  **Acesse:**
    * Abra o navegador em `http://localhost:8080/lista-desejos`.
    * Senha padrão do PIN: `1234`.
  
Desenvolvido por **Victoria Kozloskii**.

---
Desenvolvido por **Victoria Kozloskii**.
