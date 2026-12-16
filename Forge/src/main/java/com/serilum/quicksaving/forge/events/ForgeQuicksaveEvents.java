package com.serilum.quicksaving.forge.events;

import com.serilum.quicksaving.events.QuicksaveEvents;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;

import java.lang.invoke.MethodHandles;

public class ForgeQuicksaveEvents {
	public static void registerEventsInBus() {
		BusGroup.DEFAULT.register(MethodHandles.lookup(), ForgeQuicksaveEvents.class);
	}

	@SubscribeEvent
	public static void onClientTick(TickEvent.ClientTickEvent.Pre e) {
		QuicksaveEvents.onClientTick();
	}

	@SubscribeEvent
	public static void onClientTickEnd(TickEvent.ClientTickEvent.Post e) {
		QuicksaveEvents.onHotkeyTick();
	}
}
