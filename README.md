# Amanda Lash - Sistema de controle da clinica

Sistema web de uso solo para substituir o controle em caderno: agenda, atendimentos do
dia e faturamento da clinica de estetica Amanda Lash.

Java 17 + Spring Boot + Thymeleaf + Bootstrap 5 + SQLite. Sem servidor de banco separado
(o banco e um arquivo unico, `amanda-lash.db`) e sem cadastro de usuarios (login unico).

## Requisitos

- Java 17 (JDK)
- Maven 3.8+
- Internet apenas na primeira compilacao (para baixar as dependencias do Maven Central)

## Como rodar localmente

```bash
cd amanda-lash
mvn spring-boot:run
```

Acesse **http://localhost:8080**

- Usuario: `amanda`
- Senha: `trocar123`

**Troque a senha assim que possivel** (veja a secao "Trocar a senha" abaixo).

## Gerar o JAR para implantar em um servidor / VM

```bash
mvn clean package -DskipTests
java -jar target/amanda-lash.jar
```

O arquivo `amanda-lash.db` (banco SQLite) e criado automaticamente na pasta onde o
comando `java -jar` for executado. Para backup, basta copiar esse arquivo.

### Rodando em VM com pouca RAM (~1GB)

Limite a memoria da JVM para deixar recursos livres para o sistema operacional:

```bash
java -Xms128m -Xmx256m -jar target/amanda-lash.jar
```

Exemplo de servico systemd (`/etc/systemd/system/amanda-lash.service`):

```ini
[Unit]
Description=Amanda Lash
After=network.target

[Service]
WorkingDirectory=/opt/amanda-lash
ExecStart=/usr/bin/java -Xms128m -Xmx256m -jar /opt/amanda-lash/amanda-lash.jar
Restart=on-failure
User=amanda-lash

[Install]
WantedBy=multi-user.target
```

```bash
sudo systemctl enable --now amanda-lash
```

## Trocar a senha de login

A senha nao fica salva em texto puro: o arquivo `src/main/resources/application.properties`
guarda apenas o **hash BCrypt** dela, na chave `amanda.security.password-hash`.

Para trocar:

1. Gere um novo hash BCrypt da nova senha (qualquer gerador BCrypt online, ou rodando
   um pequeno script Java/Python com uma lib de bcrypt).
2. Substitua o valor de `amanda.security.password-hash` no `application.properties`.
3. Reinicie a aplicacao.

## Estrutura do projeto

```
amanda-lash/
  pom.xml
  src/main/java/com/amandalash/
    config/          -> Spring Security (login unico)
    controller/       -> rotas MVC (agenda, atendimentos, clientes, procedimentos, dashboard)
    model/            -> Cliente, Procedimento, Agendamento e DTOs de tela
    repository/        -> acesso ao SQLite via JdbcTemplate (sem JPA/Hibernate, mais leve)
    service/          -> regras de negocio
  src/main/resources/
    application.properties
    schema.sql        -> criacao das tabelas (roda automaticamente ao subir)
    templates/        -> telas Thymeleaf (Bootstrap 5, tema rosa)
    static/css/       -> identidade visual (cores em style.css)
```

## Telas

1. **Login** - usuario/senha unicos.
2. **Agenda** - visao do dia e da semana; criar, editar e remover agendamentos.
3. **Atendimentos do dia** - marcar atendimento como concluido (com ajuste de valor
   cobrado), marcar falta ou cancelamento, reabrir por engano.
4. **Clientes** - CRUD simples (nome, telefone, observacoes/alergias).
5. **Procedimentos** - CRUD simples (nome, valor padrao, duracao estimada).
6. **Dashboard** - ganho de hoje/semana/mes, numero de atendimentos concluidos no
   periodo, ranking dos procedimentos que mais renderam no mes e proximos agendamentos.

## Identidade visual

As cores ficam centralizadas em `src/main/resources/static/css/style.css`
(variaveis `--al-rosa-claro`, `--al-rosa-suave`, `--al-rosa-medio`, etc.), caso queira
ajustar os tons.

## Observacoes tecnicas

- Banco: SQLite (`spring-boot-starter-jdbc` + driver `org.xerial:sqlite-jdbc`, sem
  Hibernate/JPA para manter a aplicacao leve).
- O pool de conexoes e limitado a 1 conexao simultanea, pois o SQLite so aceita uma
  escrita por vez (evita erros de "database is locked").
- Excluir uma cliente ou procedimento que ja tem agendamentos vinculados nao e permitido
  (o sistema avisa na tela).
