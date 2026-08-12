# Deploy do Amanda Lash na Oracle Cloud (Always Free)

Guia passo a passo para colocar o sistema no ar numa VM gratuita da Oracle Cloud
(Always Free — gratuita para sempre, não é trial).

## 0. Antes de comecar: versionar o codigo

Na pasta `amanda-lash` (onde estao o `pom.xml` e o `src`):

```bash
git init
git add .
git commit -m "Primeira versao do sistema Amanda Lash"
```

Se quiser guardar em um repositorio remoto (recomendado, facilita atualizar o servidor
depois com `git pull`): crie um repositorio vazio no GitHub e rode:

```bash
git remote add origin https://github.com/SEU-USUARIO/amanda-lash.git
git branch -M main
git push -u origin main
```

Se preferir nao usar GitHub, tudo bem — mais adiante mostro como enviar o projeto
direto pro servidor com `scp`, sem precisar de repositorio nenhum.

---

## 1. Criar a conta e a VM na Oracle Cloud

1. Crie uma conta em https://www.oracle.com/cloud/free/ (pede cartao de credito para
   verificacao de identidade, mas os recursos "Always Free" nunca sao cobrados).
2. No console da Oracle Cloud, va em **Compute > Instances > Create Instance**.
3. Em **Image and shape**, clique em **Edit** e escolha:
   - **Image:** Canonical Ubuntu (22.04 ou mais recente)
   - **Shape:** clique em "Change shape" → aba **Ampere** → `VM.Standard.A1.Flex`
     (essa e a elegivel para "Always Free"). Configure **1 OCPU e 6 GB de RAM**
     (bem mais que suficiente pro sistema — a franquia gratuita atual e de 2 OCPU / 12 GB
     no total, entao ainda sobra pra outra coisa se quiser).
4. Em **Networking**, deixe criar a VCN e subnet publica padrao.
5. Em **Add SSH keys**, escolha "Generate a key pair for me" e **baixe a chave privada**
   (arquivo `.key` ou `.pem`) — sem ela voce nao consegue entrar na VM depois.
6. Clique em **Create**. Em 1-2 minutos a instancia fica "Running" — anote o **Public IP**
   que aparece na pagina da instancia.

## 2. Abrir a porta 8080 no firewall da Oracle

A Oracle bloqueia portas por padrao em dois lugares — precisa liberar nos dois:

**a) Security List (lado da nuvem):**
1. Na pagina da instancia, clique na subnet (em "Primary VNIC") → na Security List padrao.
2. **Add Ingress Rules**: Source CIDR `0.0.0.0/0`, IP Protocol `TCP`, Destination Port `8080`.

**b) Firewall do proprio Ubuntu (dentro da VM, depois de conectar por SSH — passo 3):**
```bash
sudo iptables -I INPUT -p tcp --dport 8080 -j ACCEPT
sudo netfilter-persistent save
```

## 3. Conectar na VM por SSH

No seu computador (ajuste o caminho da chave e o IP):

```bash
chmod 600 caminho/para/sua-chave.key
ssh -i caminho/para/sua-chave.key ubuntu@SEU_IP_PUBLICO
```

## 4. Instalar o Java 17 na VM

```bash
sudo apt update
sudo apt install -y openjdk-17-jdk
java -version
```

## 5. Enviar o projeto para a VM

**Opcao A — com Git (recomendado se voce fez push pro GitHub):**
```bash
sudo apt install -y git maven
git clone https://github.com/SEU-USUARIO/amanda-lash.git
cd amanda-lash
mvn clean package -DskipTests
```

**Opcao B — sem Git, copiando o .jar ja pronto do seu computador:**

No seu computador, dentro da pasta `amanda-lash`, gere o jar (`mvn clean package -DskipTests`,
como fez pra rodar no IntelliJ) e depois copie pro servidor:

```bash
scp -i caminho/para/sua-chave.key target/amanda-lash.jar ubuntu@SEU_IP_PUBLICO:/home/ubuntu/
```

## 6. Rodar como servico (systemd)

Assim o sistema sobe sozinho se a VM reiniciar, e reinicia sozinho se cair.

Na VM, crie a pasta e mova o jar para la:
```bash
sudo mkdir -p /opt/amanda-lash
sudo mv ~/amanda-lash.jar /opt/amanda-lash/    # ajuste o caminho se usou a Opcao A
```

Crie o servico:
```bash
sudo nano /etc/systemd/system/amanda-lash.service
```

Cole isto (mesmo conteudo do README do projeto):
```ini
[Unit]
Description=Amanda Lash
After=network.target

[Service]
WorkingDirectory=/opt/amanda-lash
ExecStart=/usr/bin/java -Xms128m -Xmx256m -jar /opt/amanda-lash/amanda-lash.jar
Restart=on-failure
User=ubuntu

[Install]
WantedBy=multi-user.target
```

Salve (Ctrl+O, Enter, Ctrl+X) e ative:
```bash
sudo systemctl daemon-reload
sudo systemctl enable --now amanda-lash
sudo systemctl status amanda-lash
```

O banco `amanda-lash.db` sera criado em `/opt/amanda-lash/` — esse arquivo e o que
guarda todos os dados da clinica. **Faca backup dele de vez em quando** (basta copiar
o arquivo, ex: `scp` para o seu computador).

## 7. Acessar

Abra no navegador: `http://SEU_IP_PUBLICO:8080`

Login: `amanda` / `trocar123` (troque assim que possivel — veja o README principal).

## 8. (Opcional, recomendado) HTTPS com dominio

Como o login trafega pela internet, o ideal e nao deixar em `http://` puro (sem
criptografia) se for acessar fora de casa. Isso exige um dominio (pode ser gratuito,
ex. um subdominio da DuckDNS/No-IP) apontando pro IP da VM, mais Nginx como proxy e
Certbot pro certificado SSL gratis (Let's Encrypt). Se quiser, me chama que eu te
guio nesse passo tambem — e mais trabalho, entao deixei separado do essencial.

## Atualizando o sistema depois

Com Git:
```bash
cd amanda-lash
git pull
mvn clean package -DskipTests
sudo systemctl restart amanda-lash
```

Sem Git (repita o `scp` do passo 5 e depois):
```bash
sudo systemctl restart amanda-lash
```
