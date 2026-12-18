package com.critshift.mixin;

import com.critshift.CritShiftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.util.PlayerInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin extends Input {
    // Шифт на 1 тик: флаг сбрасывается сразу после применения
    @Inject(method = "tick", at = @At("TAIL"))
    private void critshift$tick(CallbackInfo ci) {
        if (!CritShiftClient.sneakNextTick) return;
        CritShiftClient.sneakNextTick = false;

        PlayerInput in = this.playerInput;
        this.playerInput = new PlayerInput(
                in.forward(), in.backward(), in.left(), in.right(),
                in.jump(), true, in.sprint());
    }
}
