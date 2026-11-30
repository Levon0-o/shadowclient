package com.shadowclient.module.hud;
import com.shadowclient.module.*;
import com.shadowclient.module.Module; import net.minecraft.client.Minecraft;
public final class FpsModule extends Module{
 public FpsModule(){super("FPS Display","Reports current client frame rate.",Category.RENDER);}
 @Override public String detail(){return Minecraft.getInstance().getFps()+" FPS";}
}
