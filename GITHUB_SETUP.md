# Publicar Petcare no GitHub

Siga os passos abaixo para publicar este projeto no GitHub com o nome **Petcare**.

## Passo 1: Criar Repositório no GitHub

1. Acesse [github.com](https://github.com) e faça login na sua conta
2. Clique no ícone **+** no canto superior direito
3. Selecione **New repository**
4. Preencha os dados:
   - **Repository name**: `Petcare` (ou `petcare`)
   - **Description**: `Sistema de agendamentos e gestão para petshops`
   - **Public** ou **Private** (sua escolha)
   - **NÃO** inicialize com README, .gitignore ou LICENSE (já temos)
5. Clique em **Create repository**

## Passo 2: Configurar Remoto Local

Após criar o repositório, você receberá um URL como `https://github.com/SEU_USUARIO/Petcare.git` ou `git@github.com:SEU_USUARIO/Petcare.git`.

Execute no terminal (substitua `SEU_USUARIO` pelo seu username GitHub):

```powershell
cd "C:\Users\eliel\Computaria\care\care"
git remote add origin https://github.com/SEU_USUARIO/Petcare.git
# Ou se preferir usar SSH:
# git remote add origin git@github.com:SEU_USUARIO/Petcare.git
```

Verifique se foi configurado corretamente:
```powershell
git remote -v
```

Deve aparecer algo como:
```
origin  https://github.com/SEU_USUARIO/Petcare.git (fetch)
origin  https://github.com/SEU_USUARIO/Petcare.git (push)
```

## Passo 3: Fazer Push para GitHub

Execute:

```powershell
git branch -M main
git push -u origin main
```

**Nota**: Se você receber erro de autenticação:
- **HTTPS**: Você precisará de um **Personal Access Token**. Veja: https://github.com/settings/tokens
- **SSH**: Você precisará gerar e adicionar uma chave SSH. Veja: https://github.com/settings/ssh/new

## Passo 4: Verificar no GitHub

Acesse `https://github.com/SEU_USUARIO/Petcare` no navegador e confirme que o repositório foi criado com todos os arquivos.

---

## Alternativa: Se Preferir Usar GitHub Desktop

1. Abra **GitHub Desktop**
2. Clique em **File** → **Add Local Repository**
3. Selecione a pasta `C:\Users\eliel\Computaria\care\care`
4. Clique em **Publish repository**
5. Preencha:
   - **Name**: `Petcare`
   - **Description**: `Sistema de agendamentos e gestão para petshops`
   - **Keep this code private** (opcional)
6. Clique em **Publish Repository**

---

## Troubleshooting

### Erro: "fatal: 'origin' does not appear to be a 'git' repository"
Certifique-se de que você está no diretório correto:
```powershell
cd "C:\Users\eliel\Computaria\care\care"
```

### Erro: "Authentication failed"
Se estiver usando HTTPS, crie um Personal Access Token em https://github.com/settings/tokens e use como senha ao fazer push.

Se estiver usando SSH, gere uma chave:
```powershell
ssh-keygen -t ed25519 -C "seu_email@example.com"
```

E adicione ao GitHub em https://github.com/settings/ssh/new

---

## Próximas Ações

Após publicar no GitHub, considere:

1. **Proteger a branch `main`**:
   - Vá para Settings → Branches
   - Ative "Require pull request reviews before merging"

2. **Adicionar Issues & Projects**:
   - Use a seção Issues para rastrear bugs e features
   - Configure um Project para gerenciar tarefas

3. **Configurar Actions (CI/CD)**:
   - Crie um workflow em `.github/workflows/maven.yml` para compilar automaticamente

4. **Adicionar Colaboradores** (se necessário):
   - Vá para Settings → Collaborators

---

**Dúvidas?** Consulte a documentação oficial: https://docs.github.com/pt/get-started

