public class Main {
    
    public static void main(String[] args) {

        CriaArquivos ca = new CriaArquivos();
        ca.adicionaFuncionario(new Funcionario ("jao" , "Gerente"));
        ca.adicionaFuncionario(new Funcionario ("Carlos" , "Fachineiro"));
        ca.adicionaFuncionario(new Funcionario ("Marlon" , "A Coisa"));
        Funcionario f = ca.buscaFuncionario("Marlon");
        System.out.println(f);
        CriaPagina cp = new CriaPagina();
        cp.geraXml(f);
    }
}
