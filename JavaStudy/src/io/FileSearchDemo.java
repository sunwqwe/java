package io;

import java.io.File;

public class FileSearchDemo {
    static void search(File directory, String suffix) {
        File[] entries = directory.listFiles();
        if (entries == null) {
            return;
        }

        for (File entry : entries) {
            if (entry.isDirectory()) {
                search(entry, suffix);
            } else if (entry.getName().endsWith(suffix)) {
                System.out.println(entry.getAbsolutePath());
            }
        }
    }

    public static void main(String[] args) {
        File current = new File(".");
        System.out.println("搜索当前目录下所有 .java 文件：");
        search(current, ".java");
    }
}
