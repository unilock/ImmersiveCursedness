package nl.theepicblock.immersive_cursedness.mixin;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.s2c.play.EntityPositionS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(EntityPositionS2CPacket.class)
public interface EntityPositionS2CPacketAccessor {
	@Invoker("<init>")
	static EntityPositionS2CPacket ic$init(PacketByteBuf buf) {
		throw new AssertionError();
	}
}
