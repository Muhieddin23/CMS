package com.cms.service;

import java.util.List;
import java.util.Optional;

import com.cms.model.ChatLog;

public interface ChatLogService {

    List<ChatLog> getAllChatLogs();

    Optional<ChatLog> getChatLogById(Long id);

    ChatLog saveChatLog(ChatLog chatLog);

    void deleteChatLog(Long id);
}
