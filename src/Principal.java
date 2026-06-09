import com.cadastrointeligenteprojeto.entity.Pessoa;

import java.util.HashSet;
import java.util.Set;

public class Principal {
    public static void main(String[] args) {

       Pessoa pessoa1 = new Pessoa(20,"Maria");
       Pessoa pessoa2 = new Pessoa(20,"Maria");
       Pessoa pessoa3 = new Pessoa(19,"Manoel");
       Pessoa pessoa4 = new Pessoa(25,"Joelson");


        Set<Pessoa> pessoas = new HashSet<>();
        pessoas.add(pessoa1);
        pessoas.add(pessoa2);
        pessoas.add(pessoa3);
        pessoas.add(pessoa4);

        for(Pessoa pessoa : pessoas){
            System.out.println(pessoa);
        }

        System.out.println("Os dados adicionados mais de uma vez que correspondem a mesma pessoa, não foram mostrados, devido a estrutura utilizada( que é o set). " +
                "Essa estrutura não permite a duplicata de dados.");
    }
}
