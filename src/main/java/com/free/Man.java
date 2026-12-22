package com.free;

import com.free.client.Client;
import com.free.client.ResourceUtil;
import com.free.client.Window;

public class Man {
    private static Client client;

    static void main() {
        client = new Client();
        client.run();
    }

    /**
     *
     * @return 客户端实例
     */
    public static Client whatCanIsay() {
        return client;
    }
}
