package com.edw.config;

import com.edw.listener.InfinispanRemoteListener;
import org.infinispan.client.hotrod.RemoteCache;
import org.infinispan.client.hotrod.RemoteCacheManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * <pre>
 *  com.edw.config.InfinispanInitializer
 * </pre>
 *
 * @author Muhammad Edwin < edwin at redhat dot com >
 * 20 Nov 2025 10:58
 */
@Component
public class InfinispanInitializer implements CommandLineRunner {

    @Autowired
    private RemoteCacheManager cacheManager;

    @Override
    public void run(String...args) throws Exception {
        RemoteCache<String, String> userCache = cacheManager.getCache("temp-user-cache");
        userCache.addClientListener(new InfinispanRemoteListener());
    }

}
