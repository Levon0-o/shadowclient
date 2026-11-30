package com.shadowclient.module.movement;
import com.shadowclient.module.*;
import com.shadowclient.module.Module; import net.minecraft.client.Minecraft;
public final class SprintModule extends Module{
 public SprintModule(){super("Sprint","Reports current sprint state.",Category.MOVEMENT);}
 @Override public String detail(){var p=Minecraft.getInstance().player;return p==null?"No world":(p.isSprinting()?"Sprinting":"Not sprinting");}
}
