package com.free.client;

import com.free.Man;
import com.sun.tools.javac.Main;

import java.io.*;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystemException;
import java.util.ArrayList;
import java.util.List;

public class ResourceUtil {
    public static Resource of(String path) {
        return of("freeworld",path);
    }

    public static Resource of(String name, String path) {
        return new Resource(name, path);
    }

    public static List<String> getFileAsAllString(String path) {
        return getFileAsAllString(path,true);
    }
    /**
     *
     * @param path e.g : ss/h.json
     * @return {The path of the Jar file(For example,jar is in "c:/xxx/xxx")} + {path} -> c:/xxx/xxx/ss/h.json -> List of string read from h.json
     */
    public static List<String> getFileAsAllString(String path,boolean throwException) {
        try {
            File file = new File(getJarOrClassDir(Man.class).getParent() + "/" + path);

            if (!throwException) {
                if (((!file.exists() || !file.isFile()) || !file.canRead())) {
                    return new ArrayList<>();
                }
            } else if (!file.canRead()) {
                throw new FileSystemException("Failed to read the file. Cause of the file is 'can not read'.");
            }

            FileReader reader = new FileReader(file);
            return reader.readAllLines();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     *
     * @param path The path of file in the jar
     * @return String//R
     */
    public static List<String> getFileInJarAsAllString(String path) {
        return List.of(getFileInJarAsString(path).split("//R", -1));
    }
    /**
     *
     * @param path The path of file in the jar
     * @return File to String
     */
    public static String getFileInJarAsString(String path) {
        try {
            InputStream stream = ResourceUtil.class.getResourceAsStream("/" + path);
            if (stream != null) {
                return new String(stream.readAllBytes(),StandardCharsets.UTF_8);
            }
            throw new NullPointerException("Failed to get the file from {path : " + path + "}");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static <T> File getJarOrClassDir(Class<T> cls) {
        try {
            URL url = cls.getProtectionDomain().getCodeSource().getLocation();
            String s = url.toString();
            if (s.startsWith("jar:")) {
                s = s.substring(4);
            }
            int bang = s.indexOf("!/");
            if (bang != -1) {
                s = s.substring(0, bang);
            }
            return new File(new URI(s));
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     *
     * @return File to bytes
     */
    public static byte[] getFileInJarAsBytes(Resource resource) {
        try {
            InputStream stream = ResourceUtil.class.getResourceAsStream("/assets/" + resource.name() + "/" + resource.path());
            if (stream != null) {
                return stream.readAllBytes();
            }
            throw new NullPointerException("Failed to get the file from {path : " + resource + "}");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
