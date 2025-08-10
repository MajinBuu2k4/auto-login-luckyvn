package com.vanphuc.autologin;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;

public class AutoClickLogin {
    private static final MinecraftClient mc = MinecraftClient.getInstance();
    private static boolean isRegistered = false; // Biến cờ để đảm bảo chỉ đăng ký một lần
    private boolean isEnabled = false;
    private long lastRun = 0;
    private final long delay = 2_000; // 2 giây delay
    private boolean clickedFirstGui = false;
    private boolean clickedSecondGui = false;

    // Tích hợp các giá trị mặc định từ code cũ của bạn
    private final int firstSlot = 22;
    private final int secondSlot = 30;

    public AutoClickLogin() {
        if (!isRegistered) {
            // Đăng ký sự kiện tick một lần duy nhất khi class được tạo
            ClientTickEvents.END_CLIENT_TICK.register(this::onTick);
            isRegistered = true;
        }
    }

    public void enable() {
        if (!isEnabled) {
            isEnabled = true;
            lastRun = System.currentTimeMillis() - delay; // Cho chạy lần đầu ngay
            ChatUtils.addModMessage("Bắt đầu AutoClickLogin...");
        }
    }

    public void disable() {
        if (isEnabled) {
            isEnabled = false;
            ChatUtils.addModMessage("Đã hoàn tất AutoClickLogin.");
        }
    }

    private void onTick(MinecraftClient client) {
        if (!isEnabled || mc.player == null) {
            return;
        }

        // --- Xử lý phần dùng đồng hồ ---
        long now = System.currentTimeMillis();
        if (now - lastRun >= delay) {
            if (mc.player.getInventory().getStack(4).getItem() == Items.CLOCK) {
                mc.player.getInventory().selectedSlot = 4;
                mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);

                clickedFirstGui = false;
                clickedSecondGui = false;
            }
            lastRun = now;
        }

        // --- Xử lý phần click GUI ---
        if (!(mc.currentScreen instanceof GenericContainerScreen)) {
            return;
        }

        ScreenHandler handler = ((GenericContainerScreen) mc.currentScreen).getScreenHandler();

        if (!clickedFirstGui && isClickable(handler, firstSlot)) {
            mc.interactionManager.clickSlot(handler.syncId, firstSlot, 0, SlotActionType.PICKUP, mc.player);
            clickedFirstGui = true;
            return;
        }

        if (clickedFirstGui && !clickedSecondGui && isClickable(handler, secondSlot)) {
            mc.interactionManager.clickSlot(handler.syncId, secondSlot, 0, SlotActionType.PICKUP, mc.player);
            clickedSecondGui = true;

            disable(); // Tắt chức năng tự động click sau khi hoàn tất
        }
    }

    private boolean isClickable(ScreenHandler handler, int slotIndex) {
        if (handler == null || slotIndex < 0 || slotIndex >= handler.slots.size()) return false;
        Slot slot = handler.getSlot(slotIndex);
        return slot != null && slot.hasStack();
    }
}