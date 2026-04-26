package com.fw.biz.system.config;

import com.fw.biz.chat.listener.ReceiveListener;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;


@Configuration
public class ReceiveListenerConfig {

    @Resource
    private RedisConnectionFactory factory;

    @Bean
    public RedisMessageListenerContainer container(ReceiveListener listener) {
        RedisMessageListenerContainer container = new RedisMessageListenerContainer();
        container.setConnectionFactory(factory);
        //订阅频道  这个container 可以添加多个 messageListener
        //聊天室
        container.addMessageListener(listener, new ChannelTopic("chatGroup"));
        //单聊
        container.addMessageListener(listener, new ChannelTopic("userChat"));
        ThreadPoolTaskExecutor taskExecutor = new ThreadPoolTaskExecutor();
        taskExecutor.setThreadNamePrefix("RedisMessageListenerContainerExecutor-");
        taskExecutor.initialize();
        container.setTaskExecutor(taskExecutor);
        return container;
    }

    @Bean
    public StringRedisSerializer stringRedisSerializer() {
        return new StringRedisSerializer();
    }

}

