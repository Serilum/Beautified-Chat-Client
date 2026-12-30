package com.serilum.beautifiedchatclient.forge.events;

import com.serilum.beautifiedchatclient.events.BeautifulChatEvent;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.ClientChatReceivedEvent;
import net.minecraftforge.client.event.SystemMessageReceivedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class ForgeBeautifulChatEvent {
	@OnlyIn(Dist.CLIENT)
	@SubscribeEvent
	public static void onClientChat(ClientChatReceivedEvent e) {
		Component originalMessage = e.getMessage();
		Component newMessage = BeautifulChatEvent.onClientChat(null, e.getMessage(), e.getSender());
		
		if (originalMessage != newMessage) {
			e.setMessage(newMessage);
		}
	}

	@OnlyIn(Dist.CLIENT)
	@SubscribeEvent
	public static void onSystemChat(SystemMessageReceivedEvent e) {
		if (e.isOverlay()) {
			return;
		}

		Component originalMessage = e.getMessage();
		Component newMessage = BeautifulChatEvent.onClientChat(null, e.getMessage(), null);

		if (originalMessage != newMessage) {
			e.setMessage(newMessage);
		}
	}
}
