package com.real.interview;

import java.util.HashMap;
import java.util.Map;

final class Inode {
    private final boolean isFile;
    private StringBuilder sb; // valid on if isFile is true
    private Map<String, Inode> children; // valid on if isFile is false

    public String getName() {
        return name;
    }

    public Map<String, Inode> getChildren() {
        return children;
    }

    public StringBuilder getSb() {
        return sb;
    }

    public boolean isFile() {
        return isFile;
    }

    private final String name; // Directory name if this is a directory else it is a file name.

    public Inode(String name, boolean isFile) {
        if (isFile) {
            this.isFile = true;
            sb = new StringBuilder();
        } else {
            this.isFile = false;
            children = new HashMap<>();
        }
        this.name = name;
    }
}
