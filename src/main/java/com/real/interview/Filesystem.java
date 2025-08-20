package com.real.interview;

import java.util.ArrayList;
import java.util.List;

public class Filesystem {
    Inode root;
    Inode currentNode;

    public Filesystem() {
        root = new Inode("", false);
        currentNode = root;
    }

    public List<String> ls(String path) {
        Inode node;
        if (!path.startsWith("/")) {
            // Relative path
            node = getNodeAtPath(path, currentNode);
        } else {
            // Absolute path
            node = getNodeAtPath(path, root);
        }

        if (node == null) {
            return new ArrayList<>();
        }
        if (node.isFile()) {
            return List.of(node.getName());
        } else {
            return node.getChildren().entrySet().stream().map(inode -> inode.getValue().getName())
                    .sorted()
                    .toList();
        }
    }

    public void chdir(String path) {
        Inode node;
        if (!path.startsWith("/")) {
            // Relative path
            node = getNodeAtPath(path, currentNode);
        } else {
            // Absolute path
            node = getNodeAtPath(path, root);
        }
        if (node == null || node.isFile()) {
            throw new IllegalArgumentException("Directory does not exist: " + path);
        }
        currentNode = node;
    }

    public void mkdir(String path) {
        Inode current;
        if (!path.startsWith("/")) {
            // Relative path
            current = currentNode;
        } else {
            // Absolute path
            current = root;
        }
        String[] parts = path.split("/");
        for (String part : parts) {
            if (!current.getChildren().containsKey(part)) {
                current.getChildren().put(part, new Inode(part, false));
            }
            current = current.getChildren().get(part);
        }
    }

    public void addContentToFile(String filePath, String content) {
        String enclosingDirPath = filePath.substring(0, filePath.lastIndexOf('/'));
        String fileName = filePath.substring(filePath.lastIndexOf('/') + 1);
        Inode current;
        if (!filePath.startsWith("/")) {
            // Relative path
            current = currentNode;
        } else {
            // Absolute path
            current = root;
        }
        Inode enclosingDir = getDirectoryForFile(enclosingDirPath, current);
        // Create the file if it does not exist
        if (enclosingDir.getChildren().containsKey(fileName)) {
            Inode fileNode = enclosingDir.getChildren().get(fileName);
            fileNode.getSb().append(content);
        } else {
            Inode fileNode = new Inode(fileName, true);
            fileNode.getSb().append(content);
            enclosingDir.getChildren().put(fileName, fileNode);
        }
    }

    public StringBuilder readContent(String filePath) {
        Inode current;
        if (!filePath.startsWith("/")) {
            // Relative path
            current = currentNode;
        } else {
            // Absolute path
            current = root;
        }
        Inode fileNode = getNodeAtPath(filePath, current);
        if (fileNode == null || !fileNode.isFile()) {
            throw new IllegalArgumentException("File does not exist or is not a file: " + filePath);
        }
        return fileNode.getSb();
    }

    private Inode getNodeAtPath(String path, Inode current) {
        // /var/lib/file.txt
        String[] parts = path.split("/");

        for (String part : parts) {
            current = current.getChildren().get(part);
            if (current == null) {
                return null; // Path does not exist
            }
        }
        return current;
    }

    private Inode getDirectoryForFile(String path, Inode current) {
        String[] parts = path.split("/");
        for (String part : parts) {
            if (!current.getChildren().containsKey(part) || current.getChildren().get(part).isFile()) {
                current.getChildren().put(part, new Inode(part, false));
            }
            current = current.getChildren().get(part);
        }
        return current;
    }
}
