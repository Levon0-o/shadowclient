package com.shadowclient.module.hud;
import com.shadowclient.module.*;
import com.shadowclient.module.Module; import net.minecraft.client.Minecraft;
public final class DirectionModule extends Module{
 public DirectionModule(){super("Direction","Reports horizontal facing direction.",Category.RENDER);}
 @Override public String detail(){var p=Minecraft.getInstance().player;return p==null?"No world":p.getDirection().getName().toUpperCase();}
}
