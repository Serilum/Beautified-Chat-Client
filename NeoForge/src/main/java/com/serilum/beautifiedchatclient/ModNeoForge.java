package com.serilum.beautifiedchatclient;

import com.serilum.beautifiedchatclient.events.BeautifulChatEvent;
import com.serilum.beautifiedchatclient.neoforge.config.IntegrateNeoForgeConfig;
import com.serilum.beautifiedchatclient.neoforge.events.NeoForgeBeautifulChatEvent;
import com.serilum.beautifiedchatclient.util.Reference;
import com.serilum.collective.check.RegisterMod;
import com.serilum.collective.check.ShouldLoadCheck;
import com.serilum.collective.globalcallbacks.CollectiveChatCallback;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.fml.loading.FMLEnvironment;

@Mod(Reference.MOD_ID)
public class ModNeoForge {
	
	public ModNeoForge(IEventBus modEventBus) {
		if (!ShouldLoadCheck.shouldLoad(Reference.MOD_ID)) {
			return;
		}

		modEventBus.addListener(this::loadComplete);

		setGlobalConstants();
		ModCommon.init();

		IntegrateNeoForgeConfig.registerScreen(ModLoadingContext.get());

		RegisterMod.register(Reference.NAME, Reference.MOD_ID, Reference.VERSION, Reference.ACCEPTED_VERSIONS);
	}

	private void loadComplete(final FMLLoadCompleteEvent event) {
		if (!FMLEnvironment.getDist().equals(Dist.CLIENT)) {
			return;
		}

		CollectiveChatCallback.CLIENT_CHAT_RECEIVED.register(BeautifulChatEvent::onClientChat);
		NeoForge.EVENT_BUS.register(NeoForgeBeautifulChatEvent.class);
	}

	private static void setGlobalConstants() {

	}
}