package edu.ensias.bigdata.tp1;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class HDFSInfo {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) { System.err.println("Usage: HDFSInfo <chemin_fichier>"); System.exit(1); }
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path p = new Path(args[0]);
        if (!fs.exists(p)) { System.out.println("N'existe pas: " + p); fs.close(); return; }
        FileStatus st = fs.getFileStatus(p);
        System.out.println("Taille: " + st.getLen() + " octets");
        BlockLocation[] blocs = fs.getFileBlockLocations(st, 0, st.getLen());
        for (int i = 0; i < blocs.length; i++) {
            System.out.println("Bloc " + i + ": offset=" + blocs[i].getOffset() + " length=" + blocs[i].getLength()
                                + " hosts=" + String.join(",", blocs[i].getHosts()));
        }
        fs.close();
    }
}
