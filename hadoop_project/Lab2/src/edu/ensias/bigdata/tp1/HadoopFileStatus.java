package edu.ensias.bigdata.tp1;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class HadoopFileStatus {
    public static void main(String[] args) throws IOException {
        if (args.length < 3) {
            System.err.println("Usage: HadoopFileStatus <chemin_dossier> <nom_fichier> <nouveau_nom>");
            System.exit(1);
        }
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path fullPath = new Path(args[0], args[1]);
        if (!fs.exists(fullPath)) { System.out.println("Fichier introuvable: " + fullPath); fs.close(); return; }
        FileStatus status = fs.getFileStatus(fullPath);
        System.out.println("File Name: " + status.getPath().getName());
        System.out.println("File Size: " + status.getLen() + " octets");
        System.out.println("File Replication: " + status.getReplication());
        System.out.println("File Block Size: " + status.getBlockSize());
        boolean ok = fs.rename(fullPath, new Path(args[0], args[2]));
        System.out.println(ok ? "Rename ok" : "Rename failed");
        fs.close();
    }
}
