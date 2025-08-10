package com.vanphuc.autologin;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

public class AutoLoginLuckyVNClient implements ClientModInitializer {
    public static final String MOD_ID = "auto-login-luckyvn";
    private AutoClickLogin autoClickLogin;

    private boolean isLoginPromptReceived = false;

    // Tọa độ nơi người chơi cần đăng nhập
    private final BlockPos LOGIN_POS = new BlockPos(0, 65, 0);

    @Override
    public void onInitializeClient() {
        this.autoClickLogin = new AutoClickLogin();

        // Đăng ký sự kiện tick cuối mỗi client tick
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.world == null) return;

            // Nếu người chơi ở khu vực đăng nhập và chưa nhận được thông báo
            if (!isLoginPromptReceived && isInLoginArea(client)) {
                sendLoginCommand();
            }
        });

        // Đăng ký sự kiện nhận tin nhắn từ game
        ClientReceiveMessageEvents.GAME.register((message, overlay) -> {
            String messageText = message.getString();

            if (messageText.contains("Vui lòng đăng nhập")) {
                sendLoginCommand();
                isLoginPromptReceived = true;
            }

            // Nếu tin nhắn chứa "Đăng nhập thành công!", bật AutoClickLogin
            if (messageText.contains("Đăng nhập thành công!")) {
                autoClickLogin.enable();
                isLoginPromptReceived = false; // Đặt lại cờ để chuẩn bị cho lần đăng nhập tiếp theo
                ChatUtils.addModMessage("Đã đăng nhập thành công và kích hoạt AutoClickLogin.");
            }
        });
    }

    private void sendLoginCommand() {
        String password = AutoLoginConfig.getPassword();
        if (password != null && !password.isEmpty()) {
            ChatUtils.sendPlayerMsg("/login " + password);
            ChatUtils.addModMessage("Đã tự động gửi lệnh đăng nhập.");
        }
    }

    private boolean isInLoginArea(MinecraftClient client) {
        if (client.player == null) return false;
        BlockPos pos = client.player.getBlockPos();
        return pos.equals(LOGIN_POS);
    }
}