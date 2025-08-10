package com.vanphuc.autologin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

public class ChatUtils {
    private static final MinecraftClient mc = MinecraftClient.getInstance();

    public static void sendPlayerMsg(String message) {
        if (mc.player == null || mc.inGameHud == null) {
            return;
        }

        // Kiểm tra xem tin nhắn có bắt đầu bằng "/" hay không
        if (message.startsWith("/")) {
            // Gửi lệnh chat
            mc.player.networkHandler.sendChatCommand(message.substring(1));
        } else {
            // Gửi tin nhắn chat thông thường
            mc.player.networkHandler.sendChatMessage(message);
        }
    }

    public static void addModMessage(String message) {
        if (mc.inGameHud != null) {
            mc.inGameHud.getChatHud().addMessage(Text.of("§b[Auto Login] §a" + message));
        }
    }
}