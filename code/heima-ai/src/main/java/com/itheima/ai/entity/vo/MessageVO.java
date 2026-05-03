package com.itheima.ai.entity.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.ai.chat.messages.Message;

import java.io.Serializable;

/**
 * @version 1.0
 * @author: K
 * @date: 2026/5/4 3:17
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MessageVO implements Serializable {

    private String role;
    private String content;

    public MessageVO(Message message) {
        switch (message.getMessageType()) {
            case USER -> role = "user";
            case ASSISTANT -> role = "assistant";
            default -> role = "";
        }
        this.content = message.getText();
    }
}
