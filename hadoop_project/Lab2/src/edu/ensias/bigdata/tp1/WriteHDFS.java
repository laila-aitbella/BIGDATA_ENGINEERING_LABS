package edu.ensias.bigdata.tp1;

import java.io.*;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class WriteHDFS {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) { System.err.println("Usage: WriteHDFS <chemin_fichier> [contenu]"); System.exit(1); }
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path p = new Path(args[0]);
        String cont = args.length > 1 ? args[1] : "Bonjour tout le monde !";
        if (fs.exists(p)) { System.out.println("Existe déjà: " + p); fs.close(); return; }
        FSDataOutputStream out = fs.create(p);
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(out, "UTF-8"));
        bw.write(cont); bw.newLine(); bw.close();
        System.out.println("Fichier créé: " + p);
        fs.close();
    }
}
