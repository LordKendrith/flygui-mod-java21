package com.example.flygui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class FlyScreen extends Screen {
    private boolean flyAllowed = false;
    private float flySpeed = 0.05f;

    protected FlyScreen() {
        super(Text.of("Fly GUI"));
    }

    @Override
    protected void init() {
        int midX = this.width / 2;
        int midY = this.height / 2;

        this.addDrawableChild(ButtonWidget.builder(Text.of(flyAllowed ? "Disable Flight" : "Enable Flight"), (button) -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player != null) {
                mc.player.getAbilities().allowFlying = !mc.player.getAbilities().allowFlying;
                if (!mc.player.getAbilities().allowFlying) {
                    mc.player.getAbilities().flying = false;
                }
                mc.player.sendAbilitiesUpdate();
                flyAllowed = mc.player.getAbilities().allowFlying;
            }
        }).dimensions(midX - 100, midY - 10, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.of("Increase Speed"), (b) -> {
            flySpeed += 0.01f;
            applySpeed();
        }).dimensions(midX - 100, midY + 20, 95, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.of("Decrease Speed"), (b) -> {
            flySpeed = Math.max(0.01f, flySpeed - 0.01f);
            applySpeed();
        }).dimensions(midX + 5, midY + 20, 95, 20).build());

        super.init();
    }

    private void applySpeed() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null) {
            mc.player.getAbilities().setFlySpeed(flySpeed);
            mc.player.sendAbilitiesUpdate();
        }
    }

    @Override
    public void render(net.minecraft.client.util.math.MatrixStack matrices, int mouseX, int mouseY, float delta) {
        this.renderBackground(matrices);
        drawCenteredText(matrices, this.textRenderer, this.title, this.width / 2, 50, 0xFFFFFF);
        super.render(matrices, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
