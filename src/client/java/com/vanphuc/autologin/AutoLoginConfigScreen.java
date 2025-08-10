package com.vanphuc.autologin;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public class AutoLoginConfigScreen extends Screen {
    private final Screen parent;
    private TextFieldWidget passwordField;

    public AutoLoginConfigScreen(Screen parent) {
        super(Text.of("Auto Login LuckyVN Config"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        // Tạo ô nhập mật khẩu
        this.passwordField = new TextFieldWidget(this.textRenderer, this.width / 2 - 100, this.height / 2 - 20, 200, 20, Text.of("Password"));
        this.passwordField.setMaxLength(256);
        this.passwordField.setText(AutoLoginConfig.getPassword());
        this.addDrawableChild(this.passwordField);

        // Nút "Save"
        this.addDrawableChild(ButtonWidget.builder(Text.of("Save"), button -> {
            AutoLoginConfig.setPassword(this.passwordField.getText());
            // Quay lại màn hình trước đó
            this.client.setScreen(this.parent);
        }).position(this.width / 2 - 100, this.height / 2 + 10).size(95, 20).build());

        // Nút "Cancel"
        this.addDrawableChild(ButtonWidget.builder(Text.of("Cancel"), button -> this.client.setScreen(this.parent))
                .position(this.width / 2 + 5, this.height / 2 + 10).size(95, 20).build());
    }

    @Override
    public void close() {
        // Quay lại màn hình cha khi thoát
        this.client.setScreen(this.parent);
    }
}