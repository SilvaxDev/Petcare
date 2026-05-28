# Petcare 🐾

Sistema de agendamentos e gestão para petshops. Desenvolvido em **Java 21** com **Spring Boot**, fornecendo uma API REST completa para gerenciar clientes, pets, usuários, serviços e agendamentos.

## Stack Tecnológico

- **Java 21** + **Spring Boot 4.0.5**
- **Spring Data JPA** + **Hibernate** (ORM)
- **MySQL** (Database)
- **MapStruct** (Mapeamento de DTOs)
- **Lombok** (Redução de boilerplate)
- **Jakarta Validation** (Validações)
- **libphonenumber** (Validação de telefone)
- **Maven** (Build & Package Management)

## Estrutura do Projeto

```
src/main/java/com/petshop/care/
├── CareApplication.java          # Classe principal Spring Boot
├── config/                         # Configurações
├── controller/                     # Controllers REST
│   ├── ClienteController.java
│   ├── PetController.java
│   ├── UsuarioController.java
│   ├── ServicoController.java
│   ├── MedicamentoController.java
│   └── AgendamentoController.java
├── dto/                           # Data Transfer Objects
│   ├── ClienteDto.java
│   ├── PetDto.java
│   ├── UsuarioDto.java
│   ├── ServicoDto.java
│   ├── MedicamentoDto.java
│   └── AgendamentoDto.java
├── mapper/                        # MapStruct Mappers
│   ├── ClienteMapper.java
│   ├── PetMapper.java
│   ├── UsuarioMapper.java
│   ├── ServicoMapper.java
│   ├── MedicamentoMapper.java
│   └── AgendamentoMapper.java
├── model/                         # Entidades JPA
│   ├── ClienteEntity.java
│   ├── PetEntity.java
│   ├── UsuarioEntity.java
│   ├── ServicoEntity.java
│   ├── MedicamentoEntity.java
│   └── AgendamentoEntity.java
├── repository/                    # Spring Data JPA Repositories
│   ├── IClienteRepository.java
│   ├── IPetRepository.java
│   ├── IUsuarioRepository.java
│   ├── IServicoRepository.java
│   ├── IMedicamentoRepository.java
│   └── IAgendamentoRepository.java
└── service/                       # Serviços de negócio
    ├── ClienteService.java
    ├── PetService.java
    ├── UsuarioService.java
    ├── ServicoService.java
    ├── MedicamentoService.java
    └── AgendamentoService.java
```

## Entidades Principais

### Cliente
- Informações do cliente (nome, email, telefone, CPF)
- Endereço (rua, número, cidade, CEP)
- Relacionamento com Pets (1:N)

### Pet
- Nome, raça, espécie, peso, idade
- Relacionamento com Cliente (N:1)

### Usuário
- Credenciais (email, senha)
- Perfil (ADMIN, FUNCIONARIO, VETERINARIO, CLIENTE)
- Informações pessoais (nome, telefone)

### Serviço
- Tipo (BANHO, TOSA, VACINACAO, VETERINARIO)
- Preço, duração
- Descrição

### Medicamento
- Nome, dosagem, estoque
- Preço, descrição
- Relacionamento muitos-para-muitos com Agendamentos

### Agendamento
- Data, hora, status (PENDENTE, CONFIRMADO, CANCELADO, CONCLUIDO)
- Observações
- Relacionamentos: Pet, Serviço, Usuário, Medicamentos

## API REST - Endpoints

### Clientes
```
GET    /v1/cliente              # Listar todos
GET    /v1/cliente/{id}         # Obter por ID
POST   /v1/cliente              # Criar
PUT    /v1/cliente/{id}         # Atualizar
DELETE /v1/cliente/{id}         # Deletar
```

### Pets
```
GET    /v1/pet                  # Listar todos
GET    /v1/pet/{id}             # Obter por ID
POST   /v1/pet                  # Criar
PUT    /v1/pet/{id}             # Atualizar
DELETE /v1/pet/{id}             # Deletar
```

### Usuários
```
GET    /v1/usuario              # Listar todos
GET    /v1/usuario/{id}         # Obter por ID
POST   /v1/usuario              # Criar
PUT    /v1/usuario/{id}         # Atualizar
DELETE /v1/usuario/{id}         # Deletar
```

### Serviços
```
GET    /v1/servico              # Listar todos
GET    /v1/servico/{id}         # Obter por ID
POST   /v1/servico              # Criar
PUT    /v1/servico/{id}         # Atualizar
DELETE /v1/servico/{id}         # Deletar
```

### Medicamentos
```
GET    /v1/medicamento          # Listar todos
GET    /v1/medicamento/{id}     # Obter por ID
POST   /v1/medicamento          # Criar
PUT    /v1/medicamento/{id}     # Atualizar
DELETE /v1/medicamento/{id}     # Deletar
```

### Agendamentos
```
GET    /api/agendamentos        # Listar todos
GET    /api/agendamentos/{id}   # Obter por ID
POST   /api/agendamentos        # Criar
PUT    /api/agendamentos/{id}   # Atualizar
DELETE /api/agendamentos/{id}   # Deletar
```

## Compilação e Execução

### Pré-requisitos
- Java 21+
- Maven 3.8+
- MySQL 8.0+ (para ambiente de produção)

### Compilar
```bash
cd petcare
./mvnw clean compile
```

### Executar Testes
```bash
./mvnw test
```

### Executar a Aplicação
```bash
./mvnw spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`

## Configuração

Edite `src/main/resources/application.yaml`:

```yaml
spring:
  application:
    name: care
  datasource:
    url: jdbc:mysql://localhost:3306/petcare
    username: root
    password: sua_senha
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: false
```

## Padrões de Design Utilizados

- **MapStruct**: Mapeamento automático de DTOs para Entities
- **Service Layer**: Lógica de negócio centralizada
- **Repository Pattern**: Abstração de dados com Spring Data JPA
- **DTO Pattern**: Transferência de dados entre camadas
- **Dependency Injection**: Injeção de dependências via Spring

## Decisões de Arquitetura

- **DTOs**: Utilizados para expor dados via API REST (evita exposição de entidades internas)
- **Resolução de Relacionamentos**: Services resolvem entidades complexas por ID (não há buscas automáticas nos Mappers)
- **Validação**: DTOs incluem validações Jakarta Validation (`@NotBlank`, `@Email`, `@Positive`, etc.)
- **Tratamento de Exceções**: Exceções do negócio são lançadas pelos Services e devem ser tratadas por um `@ControllerAdvice` global

## Melhorias Planejadas

- [ ] Implementar `ControllerAdvice` global para padronização de erros HTTP
- [ ] Retornar DTOs em todos os endpoints (não entidades)
- [ ] Adicionar autenticação/autorização com Spring Security
- [ ] Implementar paginação nos endpoints de listagem
- [ ] Adicionar transações (`@Transactional`) nos Services
- [ ] Hashing de senhas (BCrypt) para `UsuarioEntity`
- [ ] Testes unitários e de integração
- [ ] Documentação Swagger/OpenAPI

## Contribuindo

1. Faça um fork do repositório
2. Crie uma branch para sua feature (`git checkout -b feature/minha-feature`)
3. Commit suas mudanças (`git commit -m 'Adiciona minha feature'`)
4. Push para a branch (`git push origin feature/minha-feature`)
5. Abra um Pull Request

## Licença

Este projeto está licenciado sob a MIT License — veja o arquivo LICENSE para detalhes.

## Autor

Desenvolvido por Eliel.

---

**Última atualização**: Maio de 2026

