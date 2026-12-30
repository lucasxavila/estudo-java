package JavaNIO;

// Java NIO (New I/O): alternativa mais moderna e eficiente ao java.io, com buffers, canais e (no NIO.2) Path/Files.
// Obs.: este exemplo ainda usa java.io.File (IO clássico), não java.nio.

import java.io.File;
import java.io.IOException;

public class JavaFileIO {
    public static void main(String[] args) {
        File diretorio = new File("c:\\rocket\\curso-java");
        System.out.println("Diretório existe? " + diretorio.exists());
        if(!diretorio.exists()) {
            diretorio.mkdirs();
            // mkdir cria um por um, se for mais de uma pasta como no exemplo, é necessário utilizar mkdirs
            System.out.println("Diretório criado");
        }

        try {
            File arquivo = new File(diretorio, "aula-java.txt");
            System.out.println(arquivo.exists());

            arquivo.createNewFile();
            System.out.println(arquivo.exists());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
