package com.shadowclient;
import com.shadowclient.config.ConfigManager;
import com.shadowclient.gui.ClickGuiScreen;
import com.shadowclient.module.ModuleRegistry;
import com.shadowclient.module.Modules;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.client.Minecraft;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal;

public final class ShadowClient implements ClientModInitializer {
 public static final ModuleRegistry MODULES=new ModuleRegistry();
 public static final ConfigManager CONFIG=new ConfigManager();
 @Override public void onInitializeClient(){
  Modules.registerAll(MODULES); CONFIG.load(MODULES);
  ClientCommandRegistrationCallback.EVENT.register((dispatcher,registryAccess)->
   dispatcher.register(literal("shadow").executes(context->{Minecraft.getInstance().gui.setScreen(new ClickGuiScreen());return 1;})));
 }
 public static void saveConfig(){CONFIG.save(MODULES);}
}
