package com.cms.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cms.model.ChatLog;
import com.cms.repository.ChatLogRepository;
import com.cms.service.ChatLogService;

@Service
public class ChatLogServiceImpl implements ChatLogService {

    private final ChatLogRepository chatLogRepository;

    public ChatLogServiceImpl(ChatLogRepository chatLogRepository) {
        this.chatLogRepository = chatLogRepository;
    }

    @Override
    public List<ChatLog> getAllChatLogs() {
        return chatLogRepository.findAll();
    }

    @Override
    public Optional<ChatLog> getChatLogById(Long id) {
        return chatLogRepository.findById(id);
    }

    @Override
    public ChatLog saveChatLog(ChatLog chatLog) {
        return chatLogRepository.save(chatLog);
    }

    @Override
    public void deleteChatLog(Long id) {
        if (!chatLogRepository.existsById(id)) {
            throw new RuntimeException("ChatLog not found with id " + id);
        }
        chatLogRepository.deleteById(id);
    }
}
