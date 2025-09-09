
import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class CriaPagina {
    
    public void geraXml(Funcionario f){
        
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document d = db.newDocument();
            Element raiz = d.createElement("Raiz");
            d.appendChild(raiz);
            Element msg = d.createElement("Objeto");
            raiz.appendChild(msg);
            msg.appendChild(d.createTextNode(f.toString()));

            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer t = tf.newTransformer();
            
            DOMSource ds = new DOMSource(d);
            StreamResult sr = new StreamResult(new File("D:\\Curso Java\\Tarefa-Arquivo\\Arquivo\\Pagina" + ".xml"));

            t.transform(ds, sr);


        } catch (ParserConfigurationException | TransformerConfigurationException ex) {
            ex.printStackTrace();
        } catch (TransformerException ex) {
        } 

    }
}
