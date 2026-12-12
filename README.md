# Cadastro Inteligente com HashSet
 
Exercício de Java sobre a interface `Set`, que mostra como evitar dados duplicados ao cadastrar pessoas. Duas pessoas com o mesmo nome e a mesma idade são tratadas como a mesma pessoa e entram apenas uma vez na coleção.
 
## Como funciona
 
1. A classe `Pessoa` sobrescreve os métodos `equals` e `hashCode`, usando `idade` e `nome` como critério de igualdade.
2. Na classe `Principal`, quatro pessoas são adicionadas a um `HashSet`. Duas delas, `Maria` com 20 anos, são idênticas.
3. Como o `Set` não aceita duplicatas, a segunda `Maria` é ignorada.
4. O programa percorre o conjunto e imprime as três pessoas distintas.
 
Sem a sobrescrita de `equals` e `hashCode`, o `HashSet` compararia as referências dos objetos e aceitaria as duas `Maria` como pessoas diferentes.
 
## Estrutura
 
| Arquivo | Descrição |
|---|---|
| `Principal.java` | Classe principal: cria as pessoas, adiciona ao `HashSet` e exibe o resultado |
| `com/cadastrointeligenteprojeto/entity/Pessoa.java` | Entidade `Pessoa` com `equals`, `hashCode` e `toString` |

## Exemplo de execução
 
```
Pessoa{idade=25, nome='Joelson'}
Pessoa{idade=20, nome='Maria'}
Pessoa{idade=19, nome='Manoel'}
Os dados adicionados mais de uma vez que correspondem a mesma pessoa, não foram mostrados, devido a estrutura utilizada( que é o set). Essa estrutura não permite a duplicata de dados.
```
 
O `HashSet` não garante ordem, então as pessoas podem aparecer em outra sequência na sua máquina.
 
## Conceitos praticados
 
- Interface `Set` e a implementação `HashSet`
- Sobrescrita de `equals` e `hashCode`
- Uso de `Objects.equals` e `Objects.hash`
- Sobrescrita de `toString`
- Laço `for-each` para percorrer coleções
- Organização em pacotes (`com.cadastrointeligenteprojeto.entity`)
