package com.dev.wildycraft.client;

import java.io.IOException;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufInputStream;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import wildycraft.ExtendedPlayerRS;
import wildycraft.ServerPacketHandler;


public class ClientPacketHandler extends ServerPacketHandler {
	@SubscribeEvent
	public void onClientPacket(FMLNetworkEvent.ClientCustomPacketEvent event) {
		ByteBufInputStream dis = new ByteBufInputStream(event.getPacket().payload());
		ByteBuf buf = event.getPacket().payload();
		EntityPlayer p;
		try {
			p = Minecraft.getMinecraft().player.world.getPlayerEntityByName(dis.readUTF());
			if(p != null){
				World world = p.world;

				int x = (int) p.posX;
				int y = (int) p.posY;
				int z = (int) p.posZ;
			
				for (int i = 0; i < ExtendedPlayerRS.get(p).inventory.getSizeInventory(); i++) {
					ExtendedPlayerRS.get(p).inventory.setInventorySlotContents(i, ByteBufUtils.readItemStack(buf));
				}
			}
		} catch (IOException e) {
			
		}

	}
}
