# Manual Técnico – TP2 AED 2025/26

**Autores:** João Azul (a91152), Martim Aquino (a94178) 
**Curso:** CTeSP Tecnologias Informáticas - 1º Ano 
**Unidade Curricular:** Algoritmos e Estruturas de Dados  

## 1. Estrutura das Classes

O projeto é composto por quatro classes principais, cada uma com responsabilidades bem definidas:

### `Person`
Representa um nó da lista ligada simples. Armazena os dados de uma pessoa e uma referência para o próximo nó da lista.

```java
public class Person {
    String name;
    String birthDate;
    String phoneNumber;
    Person next; // referência para o próximo elemento da lista
}
```

**Responsabilidades:** Guardar os atributos de cada pessoa (`name`, `birthDate`, `phoneNumber`) e manter a ligação ao próximo nó através do campo `next`.

---

### `LETTER`
Classe estruturalmente idêntica à `Person`, funcionando como nó para uma lista ligada alternativa (utilizada internamente para suporte a variações de estrutura).

```java
public class LETTER {
    String name;
    String birthDate;
    String phoneNumber;
    LETTER next;
}
```

**Responsabilidades:** Mesmas que `Person` — armazenar dados de um registo e encadear nós na lista.

---

### `People`
Classe central do projeto. Gere a lista ligada de objetos `Person` e encapsula toda a lógica de operação sobre os dados.

```java
public class People {
    Person listHead; // cabeça da lista ligada
    // Métodos para carregar, adicionar, visualizar, guardar e dividir
}
```

**Responsabilidades:**
- Carregar dados a partir de ficheiro (`loadFromFileInternal`)
- Adicionar novos elementos à lista (`addPerson`)
- Visualizar os elementos da lista (`showPeople`)
- Guardar a lista num ficheiro (`saveToFile`)
- Dividir a lista por género e gravar em dois ficheiros distintos (`splitByGender`)
- Validar dados de entrada (nome, data de nascimento, número de telefone)

**Relações:** Agrega e gere objetos do tipo `Person`. É utilizada diretamente pela classe `Main`.

---

### `Main`
Ponto de entrada do programa. Apresenta um menu interativo em consola que permite ao utilizador executar todas as operações disponíveis.

```java
public class Main {
    public static void main(String[] args) { ... }
    private static void printMenu() { ... }
}
```

**Responsabilidades:** Gerir o ciclo de interação com o utilizador através de um menu com as opções disponíveis, chamando os métodos da classe `People` conforme a escolha.

**Relações:** Instancia e utiliza a classe `People`.

---

## 2. Funcionamento do Programa

### Carregamento de Dados
Ao iniciar, o programa instancia um objeto `People` passando o caminho do ficheiro `data.bin`. O construtor chama internamente `loadFromFileInternal`, que utiliza um `BufferedReader` para ler o ficheiro linha a linha. Cada registo é composto por três linhas consecutivas: nome, data de nascimento e número de telefone. Antes de inserir o registo, os dados são validados — o nome não pode estar vazio, a data tem de respeitar o formato `dd/MM/yyyy` com data válida (usando `ResolverStyle.STRICT`), e o número de telefone deve conter exatamente 9 dígitos. Registos inválidos ou incompletos são ignorados com uma mensagem de aviso.

### Visualização e Inserção
A visualização percorre a lista ligada desde a cabeça (`listHead`) até ao último nó, imprimindo os dados de cada `Person`. A inserção de novos elementos (`addPerson`) percorre a lista até ao último nó e acrescenta o novo objeto no final, preservando a ordem de inserção. O utilizador introduz os dados através do menu interativo (opção 2), sendo os dados validados antes de qualquer inserção.

### Divisão da Lista
O método `splitByGender` percorre toda a lista e determina o género de cada pessoa com base na última letra do primeiro nome. Se essa letra for `'a'` (ignorando maiúsculas/minúsculas), a pessoa é classificada como feminina e o registo é escrito no ficheiro `Female.bin`; caso contrário, é escrita em `Male.bin`. A ordem original dos elementos é preservada, pois a lista é percorrida sequencialmente do início ao fim.

---

## 3. Estrutura do Ficheiro

**Tipo:** Ficheiro de texto simples (`.bin` como extensão, mas com conteúdo em texto legível — lido e escrito com `BufferedReader`/`BufferedWriter`).

**Estrutura dos dados:** Cada registo ocupa três linhas consecutivas no ficheiro, sem separadores adicionais:

```txt
Nome completo
Data de nascimento no formato dd/MM/yyyy
Número de telefone com 9 dígitos
```


**Justificação da escolha:** O formato de texto simples foi escolhido pela sua legibilidade e facilidade de debug. A utilização de três linhas por registo torna a leitura sequencial direta e previsível, sem necessidade de parsers complexos. A extensão `.bin` foi mantida conforme requisito do enunciado, embora o conteúdo seja texto.

---

## 4. Exemplo de Ficheiro

Exemplo representativo do ficheiro `data.bin`:

```txt
Maria Rita Amparo
12/03/2000
289800100
Pedro Adão Silva
23/01/1991
923456722
Joana Maria Guimarães
14/09/1945
234152145
Rui Bacelar dos Santos
23/12/1974
251321987
Ana Filipa Correia
05/07/1988
912345678
```

Cada bloco de três linhas constitui um registo completo. O programa ignora registos com dados inválidos ou incompletos, emitindo uma mensagem de aviso na consola.

---

## 5. Observações Finais

- **Critério de divisão por género:** A inferência do género baseia-se na última letra do primeiro nome. Nomes terminados em `'a'` são classificados como femininos, os restantes como masculinos. Esta heurística, embora simples, cobre a maioria dos nomes portugueses. Casos como "Luca" ou "Nikita" poderiam ser classificados incorretamente, o que constitui uma limitação conhecida.
- **Validação de dados:** A validação da data de nascimento usa `ResolverStyle.STRICT` com o formatter `dd/MM/uuuu`, garantindo que datas como `31/02/2000` são rejeitadas. O número de telefone é validado por expressão regular (`\d{9}`).
- **Persistência automática:** Ao sair pelo menu (opção 0), a lista é automaticamente guardada no ficheiro `data.bin`, evitando perda de dados não guardados.
- **Extensibilidade:** A separação entre `Person` (modelo de dados) e `People` (lógica de negócio) segue o princípio de responsabilidade única, facilitando futuras extensões como ordenação, pesquisa ou suporte a outros formatos de ficheiro.