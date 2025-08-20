package com.real.interview;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FilesystemTest {

    @Test
    public void testCreateDirectory() {
        Filesystem fs = new Filesystem();
        fs.mkdir("/abc/pqr");
    }

    @Test
    public void testCreateFileWithMissingParentDirectory() {
        Filesystem fs = new Filesystem();
        fs.addContentToFile("/abc/pqr/file.txt", "Hello, World!");
    }

    @Test
    public void testLsDirectory() {
        Filesystem fs = new Filesystem();
        fs.addContentToFile("/abc/pqr/file.txt", "Hello, World!");
        List<String> list = fs.ls("/abc/pqr/");
        assertEquals(list.size(), 1, "Expected one entry");
    }

    @Test
    public void testChdirToExistingDirectory() {
        Filesystem fs = new Filesystem();
        fs.mkdir("/abc/pqr");
        fs.chdir("/abc/pqr");
        assertEquals(fs.currentNode.getName(), "pqr", "Expected current node to be 'pqr'");
    }

    @Test
    public void readContentFromNonExistentFile() {
        Filesystem fs = new Filesystem();
        IllegalArgumentException thrown = assertThrows(
                IllegalArgumentException.class,
                () -> fs.readContent("/abc/pqr/file.txt"),
                "Expected doThing() to throw, but it didn't"
        );
        assertEquals("File does not exist or is not a file: /abc/pqr/file.txt", thrown.getMessage());
    }

    @Test
    public void testCreateAndReadContent() {
        Filesystem fs = new Filesystem();
        fs.mkdir("/abc/pqr");
        fs.addContentToFile("/abc/pqr/file.txt", "Hello, World!");
        assertEquals(fs.readContent("/abc/pqr/file.txt").toString(), "Hello, World!");
    }

    @Test
    public void testCreateAndReadContentAtRoot() {
        Filesystem fs = new Filesystem();
        fs.addContentToFile("/file.txt", "Hello, World!");
        assertEquals(fs.readContent("/file.txt").toString(), "Hello, World!");
    }

    // Commented as relative paths are not supported in the current implementation.
//    @Test
    public void testCreateAndReadContentAtRootWithNoSlash() {
        Filesystem fs = new Filesystem();
        fs.addContentToFile("file.txt", "Hello, World!");
        assertEquals(fs.readContent("file.txt").toString(), "Hello, World!");
    }

    @Test
    public void testAppendAndReadContent() {
        Filesystem fs = new Filesystem();
        fs.mkdir("/abc/pqr");
        fs.addContentToFile("/abc/pqr/file.txt", "Hello, World!");
        assertEquals(fs.readContent("/abc/pqr/file.txt").toString(), "Hello, World!");
        fs.addContentToFile("/abc/pqr/file.txt", "\nWelcome to Filesystem!");
        String actualValue = fs.readContent("/abc/pqr/file.txt").toString();
        String expectedValue = "Hello, World!\nWelcome to Filesystem!";
        assertEquals(expectedValue, actualValue);
    }
}