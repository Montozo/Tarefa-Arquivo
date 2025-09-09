public class Funcionario {
    private String nome;
    private String cargo;

    public Funcionario(String nome , String cargo){
        this.nome = nome;
        this.cargo = cargo;
    }

    @Override
    public String toString(){
        return this.nome.concat("|").concat(this.cargo).concat("|");
    }
}
