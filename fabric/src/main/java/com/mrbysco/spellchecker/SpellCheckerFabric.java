package com.mrbysco.spellchecker;

import com.mrbysco.spellchecker.config.SpellCheckerConfig;
import fuzs.forgeconfigapiport.fabric.api.v6.ConfigRegistry;
import fuzs.forgeconfigapiport.fabric.api.v6.client.ConfigScreenFactoryRegistry;
import fuzs.forgeconfigapiport.fabric.fml.config.ModConfig;
import net.fabricmc.api.ClientModInitializer;

public class SpellCheckerFabric implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ConfigRegistry.INSTANCE.register(Constants.MOD_ID, ModConfig.Type.CLIENT, SpellCheckerConfig.clientSpec);
		ConfigScreenFactoryRegistry.INSTANCE.register(Constants.MOD_ID);

		CommonClass.init();
	}
}
