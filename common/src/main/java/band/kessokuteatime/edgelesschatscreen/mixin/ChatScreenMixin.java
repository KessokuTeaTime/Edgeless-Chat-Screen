package band.kessokuteatime.edgelesschatscreen.mixin;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(ChatScreen.class)
public abstract class ChatScreenMixin {
	@ModifyArgs(
			method = "extractRenderState",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(IIIII)V",
					ordinal = 0
			)
	)
	private void edgelessChatScreen$expandBackground(
			Args args, GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick
	) {
		args.set(0, 0);
		args.set(2, graphics.guiWidth());
		args.set(3, graphics.guiHeight());
	}
}
