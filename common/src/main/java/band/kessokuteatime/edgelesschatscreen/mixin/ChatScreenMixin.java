package band.kessokuteatime.edgelesschatscreen.mixin;

import net.minecraft.client.gui.screens.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(ChatScreen.class)
public abstract class ChatScreenMixin {
	@Unique
	private static final int EDGE_INSET = 2;

	@ModifyArgs(
			method = "extractRenderState",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(IIIII)V"
			)
	)
	private void edgelessChatScreen$expandBackground(Args args) {
		args.set(0, (int) args.get(0) - EDGE_INSET);
		args.set(2, (int) args.get(2) + EDGE_INSET);
		args.set(3, (int) args.get(3) + EDGE_INSET);
	}
}
