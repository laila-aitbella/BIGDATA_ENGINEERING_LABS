package edu.ensias.bigdata.tp1;

import java.io.*;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class ReadHDFS {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) { System.err.println("Usage: ReadHDFS <chemin_fichier>"); System.exit(1); }
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path p = new Path(args[0]);
        if (!fs.exists(p)) { System.out.println("N'existe pas: " + p); fs.close(); return; }
        FSDataInputStream in = fs.open(p);
        BufferedReader br = new BufferedReader(new InputStreamReader(in, "UTF-8"));
        String line;
        while ((line = br.readLine()) != null) System.out.println(line);
        br.close();
        fs.close();
    }
}
