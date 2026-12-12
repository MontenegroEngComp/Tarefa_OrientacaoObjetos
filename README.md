# Pessoa Física e Pessoa Jurídica

Atividade de Java sobre orientação a objetos: uma classe abstrata `Pessoa`, com as propriedades comuns, e duas subclasses concretas, `PessoaFisica` e `PessoaJuridica`, cada uma com as suas propriedades específicas.

**Autora:** Clarisse Montenegro

## As classes

```mermaid
classDiagram
    class Pessoa {
        <<abstract>>
        -String nome
        -String email
        +getDocumento()* String
    }
    class PessoaFisica {
        -String cpf
        -LocalDate dataNascimento
        +getDocumento() String
    }
    class PessoaJuridica {
        -String cnpj
        -String razaoSocial
        +getDocumento() String
    }
    Pessoa <|-- PessoaFisica
    Pessoa <|-- PessoaJuridica
```

O diagrama omite os construtores, os getters, os setters e o `toString`.

| Classe | Tipo | Propriedades |
|---|---|---|
| [Pessoa](src/Pessoa.java) | Abstrata | `nome`, `email` |
| [PessoaFisica](src/PessoaFisica.java) | Concreta | `cpf`, `dataNascimento` |
| [PessoaJuridica](src/PessoaJuridica.java) | Concreta | `cnpj`, `razaoSocial` |

Na pessoa jurídica, `nome` é o nome fantasia e `razaoSocial` é o nome de registro da empresa.

A classe [Main](src/Main.java) cria um objeto de cada subclasse e imprime os dois.

## Conceitos aplicados

| Conceito | Onde aparece |
|---|---|
| Abstração | `Pessoa` é `abstract`: representa a ideia geral e não pode ser instanciada |
| Herança | `PessoaFisica` e `PessoaJuridica` usam `extends Pessoa` e chamam o construtor dela com `super(nome, email)` |
| Encapsulamento | Os atributos são `private` e o acesso é feito por getters e setters |
| Método abstrato | `getDocumento()` é declarado em `Pessoa` sem implementação, e cada subclasse é obrigada a implementá-lo |
| Polimorfismo | `Main` percorre uma `List<Pessoa>`, e cada objeto responde com o seu próprio `toString()` e `getDocumento()` |

Tentar criar uma `Pessoa` diretamente gera erro de compilação:

```text
error: Pessoa is abstract; cannot be instantiated
```

## Ambiente

| Item | Versão validada |
|---|---|
| Java (JDK) | 21.0.13 |

O projeto usa só a biblioteca padrão do Java. Não há dependências para instalar.

## Instalação

```powershell
git clone https://github.com/MontenegroEngComp/Tarefa_OrientacaoObjetos.git
cd Tarefa_OrientacaoObjetos
```

## Execução

Na raiz do projeto, compile e execute:

```powershell
javac -d out src/*.java
java -cp out Main
```

O primeiro comando gera os arquivos compilados na pasta `out/`, que fica fora do Git. O segundo inicia o programa.

## Saída

Os dados são fictícios e estão definidos na classe `Main`.

```text
Pessoa física
Nome: Ana Souza
E-mail: ana@example.com
Documento: CPF 000.000.000-00
Data de nascimento: 20/05/1998

Pessoa jurídica
Nome: Café Central
E-mail: contato@example.com
Documento: CNPJ 00.000.000/0000-00
Razão social: Café Central Ltda.
```

## Melhorias aplicadas

Correção feita depois da primeira versão:

| Melhoria | Antes | Agora |
|---|---|---|
| Pessoa física sem data de nascimento | Imprimir o objeto encerrava o programa com `NullPointerException` | A data aparece como "não informada" |

## Limites do projeto

- O foco é a modelagem das classes. O programa não lê dados do console.
- CPF, CNPJ e e-mail são guardados como texto, sem validação.
- Os dados ficam só na memória durante a execução.
