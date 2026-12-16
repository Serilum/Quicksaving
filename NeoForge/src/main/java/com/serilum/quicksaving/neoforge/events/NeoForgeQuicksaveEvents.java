package com.serilum.quicksaving.neoforge.events;

import com.serilum.quicksaving.events.QuicksaveEvents;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;

public class NeoForgeQuicksaveEvents {
	@SubscribeEvent
	public static void onClientTick(ClientTickEvent.Pre e) {
		QuicksaveEvents.onClientTick();
	}

	@SubscribeEvent
	public static void onClientTickEnd(ClientTickEvent.Post e) {
		QuicksaveEvents.onHotkeyTick();
	}
}
