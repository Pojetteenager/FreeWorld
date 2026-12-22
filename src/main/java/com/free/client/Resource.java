package com.free.client;

public record Resource(String name, String path) {
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Resource(String name, String path)) {
            return name.equals(this.name) && path.equals(this.path);
        }
        return false;
    }
}
