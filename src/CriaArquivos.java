
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CriaArquivos {

    public void adicionaFuncionario(Funcionario f){

        BufferedWriter writter = null;

        try {
            writter = new BufferedWriter(new FileWriter(Caminho.CAMINHO_ARQUIVO , true));
            writter.write(f.toString());
            writter.close();
            
    
        } catch (IOException e) {
            
            e.printStackTrace();
        }

        
    }

    public Funcionario buscaFuncionario(String nome){
        BufferedReader reader = null;

        try {
            reader = new BufferedReader(new FileReader(Caminho.CAMINHO_ARQUIVO));
            Funcionario f;
            String[] linhasLidas = reader.readLine().split("\\|" );
            for (int i = 0; i < linhasLidas.length; i++) {
                if (linhasLidas[i] == null ? nome == null : linhasLidas[i].equals(nome)){
                    f = new Funcionario(linhasLidas[i], linhasLidas[i + 1]);
                    return f;
                }
            }
            System.out.println("Funcionario nao encontrado");
            reader.close();
            return null;
            
        } catch (IOException ex) {
        }
            return null;        
    }

}
