package edu.supmti.hadoop;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class HadoopFileStatus {
    public static void main(String[] args) throws IOException {
        if (args.length < 3) {
            System.out.println("Usage: HadoopFileStatus <path> <oldname> <newname>");
            System.exit(1);
        }

        String folder = args[0];
        String oldName = args[1];
        String newName = args[2];

        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);

        Path filepath = new Path(folder + "/" + oldName);

        if (!fs.exists(filepath)) {
            System.out.println("File does not exist: " + filepath);
            System.exit(1);
        }

        FileStatus status = fs.getFileStatus(filepath);
        System.out.println("File Name: " + status.getPath().getName());
        System.out.println("File Size: " + status.getLen() + " bytes");
        System.out.println("Owner: " + status.getOwner());
        System.out.println("Permission: " + status.getPermission());
        System.out.println("Replication: " + status.getReplication());
        System.out.println("Block Size: " + status.getBlockSize());

        BlockLocation[] blockLocations = fs.getFileBlockLocations(status, 0, status.getLen());
        for (BlockLocation blockLocation : blockLocations) {
            System.out.println("Block offset: " + blockLocation.getOffset());
            System.out.println("Block length: " + blockLocation.getLength());
            System.out.print("Block hosts: ");
            for (String host : blockLocation.getHosts()) {
                System.out.print(host + " ");
            }
            System.out.println();
        }

        Path newPath = new Path(folder + "/" + newName);
        fs.rename(filepath, newPath);
        System.out.println("✅ File renamed to: " + newPath.getName());

        fs.close();
    }
}
