package com.shadowclient.module.hud;
import com.shadowclient.module.*;
import com.shadowclient.module.Module; import net.minecraft.client.Minecraft;
public final class CoordinatesModule extends Module{
 public CoordinatesModule(){super("Coordinates","Reports current player coordinates.",Category.RENDER);}
 @Override public String detail(){var p=Minecraft.getInstance().player;return p==null?"No world":String.format("X %.1f  Y %.1f  Z %.1f",p.getX(),p.getY(),p.getZ());}
}
