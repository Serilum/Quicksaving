package com.serilum.quicksaving.forge.events;

import com.serilum.quicksaving.events.QuicksaveEvents;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class ForgeQuicksaveEvents {
	@SubscribeEvent
	public static void onClientTick(TickEvent.ClientTickEvent e) {
		if (e.phase.equals(TickEvent.Phase.START)) {
			QuicksaveEvents.onClientTick();
		}
		else {
			QuicksaveEvents.onHotkeyTick();
		}
	}
}
