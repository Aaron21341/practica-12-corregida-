package Contactos; 
import java.io.DataOutputStream; 
import java.io.FileNotFoundException; 
import java.io.FileOutputStream;
import java.io.IOException;
import javax.swing.JOptionPane; 
public class CrearArchivos { 
public void creaArchivo() { 
//Creación del Archivo 
try {
    FileOutputStream f = new FileOutputStream("agenda.dat");
    DataOutputStream archivo = new DataOutputStream(f);

    archivo.close();
    f.close();

} catch (FileNotFoundException ex) {
    System.out.println("Existe un error " + ex);
} catch (IOException ex) {
    System.out.println("Error " + ex);
}
}
}
