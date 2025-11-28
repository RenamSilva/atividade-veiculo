# Sistema de Gerenciamento de Veículos e Condutores

Aplicação Java de console que demonstra **Orientação a Objetos** na prática:

- ✅ Classes, herança e polimorfismo (`Veiculo`, `Carro`, `Moto`)
- ✅ Associação entre objetos (`Condutor` possui uma lista de `Veiculo`)
- ✅ Leitura e gravação em arquivo `.txt`
- ✅ Reconstrução dos objetos a partir do arquivo salvo
- ✅ Menu interativo no terminal
- ✅ Projeto estruturado em **Maven**

---

## 🎯 Objetivo pedagógico

Este projeto foi desenvolvido para praticar:

- Criação de hierarquias de classes
- Sobrescrita de métodos (`detalhes()`)
- Uso de coleções (`List`)
- Persistência simples em arquivo texto
- Organização de projeto com Maven

---

## 🗂 Estrutura do projeto

```text
gerenciamento-veiculos-maven/
├── pom.xml
├── README.md
├── dados.txt              # Arquivo de dados (gerado em tempo de execução)
├── docs/
│   ├── diagrama-classes.png
│   └── demo-terminal.png
└── src/
    └── main/
        └── java/
            ├── App.java
            ├── model/
            │   ├── Veiculo.java
            │   ├── Carro.java
            │   ├── Moto.java
            │   └── Condutor.java
            └── repository/
                └── ArquivoRepository.java
```

---

## 🧬 Diagrama (conceitual) de classes

![Diagrama de Classes](docs/diagrama-classes.png)

**Descrição simplificada:**

- `Veiculo` é uma classe abstrata com os atributos: `placa`, `modelo`, `marca`, `ano`.
- `Carro` e `Moto` herdam de `Veiculo` e adicionam:
  - `Carro`: atributo `portas`
  - `Moto`: atributo `cilindradas`
- `Condutor` contém:
  - `nome`
  - `cpf`
  - `List<Veiculo>` (associação um-para-muitos)

---

## 💾 Formato do arquivo `dados.txt`

O arquivo é salvo em um formato simples e legível, permitindo reconstruir os objetos:

```text
C;Nome do Condutor;CPF
V;CARRO;PLACA;MODELO;MARCA;ANO;PORTAS
V;MOTO;PLACA;MODELO;MARCA;ANO;CILINDRADAS
---
C;Outro Condutor;CPF
V;CARRO;...
---
```

- Linhas iniciadas com `C` representam **Condutores**
- Linhas iniciadas com `V` representam **Veículos** associados ao último condutor lido
- `---` separa blocos de condutores

Na inicialização, o programa lê o arquivo (se existir) e reconstrói os objetos em memória.

---

## ▶️ Execução com Maven (recomendado)

### 1. Pré-requisitos

- Java JDK 17 ou superior instalado
- Maven instalado e configurado no `PATH`

### 2. Compilar o projeto

No diretório do projeto:

```bash
mvn clean compile
```

### 3. Gerar o `.jar` executável

```bash
mvn package
```

O arquivo será gerado em:

```text
target/gerenciamento-veiculos-1.0-SNAPSHOT.jar
```

### 4. Executar o sistema

```bash
java -jar target/gerenciamento-veiculos-1.0-SNAPSHOT.jar
```

---

## ▶️ Execução sem Maven (opcional)

Se preferir compilar manualmente:

### 1. Compilar

Dentro da pasta raiz do projeto:

```bash
javac -d out $(find src/main/java -name "*.java")
```

### 2. Gerar o JAR

```bash
jar cfe app.jar App -C out .
```

### 3. Executar

```bash
java -jar app.jar
```

---

## 🧮 Funcionamento do menu

Exemplo de tela (conceitual):

![Demonstração no Terminal](docs/demo-terminal.png)

### Opções do menu

1. **Cadastrar Condutor**  
   - Informa `nome` e `CPF`
   - Verifica duplicidade de CPF

2. **Cadastrar Veículo**  
   - Solicita CPF do condutor
   - Permite escolher **Carro** ou **Moto**
   - Pede dados básicos do veículo
   - Associa o veículo ao condutor escolhido

3. **Listar Condutores**  
   - Exibe todos os condutores cadastrados
   - Lista também seus veículos, usando **polimorfismo** em `detalhes()`

4. **Salvar em arquivo**  
   - Grava o estado atual da lista de condutores/veículos em `dados.txt`

0. **Salvar e sair**  
   - Chama o método de salvar e termina o programa

---

## 🧠 Conceitos de OO demonstrados

- **Herança**:  
  `Carro` e `Moto` herdam de `Veiculo`.

- **Polimorfismo**:  
  O método `detalhes()` é declarado em `Veiculo` e sobrescrito em `Carro` e `Moto`.  
  Ao listar os veículos de um condutor, o programa chama `v.detalhes()` sem precisar saber o tipo concreto.

- **Abstração**:  
  `Veiculo` é abstrata, não faz sentido ser instanciada diretamente.

- **Encapsulamento**:  
  Atributos privados com getters (e o mínimo de exposição possível).

- **Associação**:  
  Um `Condutor` possui uma coleção (`List<Veiculo>`) de `Veiculo`.

---

## 📌 Sugestão de uso em trabalhos acadêmicos

No seu relatório/TCC/trabalho:

- Inclua o diagrama de classes (arquivo em `docs/diagrama-classes.png`)
- Discuta:
  - Como o polimorfismo simplifica a exibição dos detalhes
  - Como a herança evita duplicação de código entre `Carro` e `Moto`
  - Como a persistência em arquivo permite simular um “mini banco de dados”

---

Bom estudo e bons códigos! 🚗🏍️
