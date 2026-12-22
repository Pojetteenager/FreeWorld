package com.free;

import com.free.client.ResourceUtil;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystemException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LauncherConfig {
    private boolean isV_SYNC;
    private int maxFPS;
    private String title;
    private int defaultWidth;
    private int defaultHeight;

    public LauncherConfig() {
        List<String> strings = ResourceUtil.getFileAsAllString("config/launcher.cfg",false);
        Map<String,String> map = new HashMap<>();
        for (String string : strings) {
            String[] s = string.split("=");
            if (s.length > 2) {
                int p = 0;
                StringBuilder builder = new StringBuilder();
                for (String e : s) {
                    if (p != 0) {
                        builder.append(e).append("=");
                    } else {
                        p++;
                    }
                }
                builder.deleteCharAt(builder.length()-1);
                s[1] = builder.toString();
            }
            map.put(s[0],s[1]);
        }

        isV_SYNC = Boolean.parseBoolean(map.getOrDefault("is_sync", "false"));
        maxFPS = Integer.parseInt(map.getOrDefault("max_fps", "60"));
        title = map.getOrDefault("title","FreeWorld");
        defaultWidth = Integer.parseInt(map.getOrDefault("default_width","800"));
        defaultHeight = Integer.parseInt(map.getOrDefault("default_height","450"));
    }

    public boolean isV_SYNC() {
        return isV_SYNC;
    }

    public void setV_SYNC(boolean v_SYNC) {
        isV_SYNC = v_SYNC;
    }

    public int getDefaultWidth() {
        return defaultWidth;
    }

    public void setDefaultWidth(int defaultWidth) {
        this.defaultWidth = defaultWidth;
    }

    public int getDefaultHeight() {
        return defaultHeight;
    }

    public void setDefaultHeight(int defaultHeight) {
        this.defaultHeight = defaultHeight;
    }

    public int getMaxFPS() {
        return maxFPS;
    }

    public void setMaxFPS(int maxFPS) {
        this.maxFPS = maxFPS;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void stop() {
        File file = new File(ResourceUtil.getJarOrClassDir(Man.class).getParent() + "/config/launcher.cfg");
        try {
            if (file.exists() && file.isFile()) {
                file.delete();
            }

            FileOutputStream outputStream = new FileOutputStream(file);
            OutputStreamWriter writer = new OutputStreamWriter(outputStream, StandardCharsets.UTF_8);

            writer.append("is_sync=").append(String.valueOf(isV_SYNC)).append("\n");
            writer.append("max_fps=").append(String.valueOf(maxFPS)).append("\n");
            writer.append("title=").append(title).append("\n");
            writer.append("default_width=").append(String.valueOf(defaultWidth)).append("\n");
            writer.append("default_height=").append(String.valueOf(defaultHeight));

            writer.close();
            outputStream.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
