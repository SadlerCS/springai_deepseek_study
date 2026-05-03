package com.itheima.ai.repository;

import java.util.List;

/**
 * @version 1.0
 * @author: K
 * @date: 2026/5/4 2:45
 */
public interface ChatHistoryRepository {

    /**
     * 保存会话记录
     * @param type 业务类型: 如 chat, service, pdf
     * @param chatId 会话id
     */
    void save(String type, String chatId);

    /**
     * 获取会话id列表
     * @param type  业务类型
     * @return 会话id列表
     *
     */
    List<String> getChatIds(String type);


}
