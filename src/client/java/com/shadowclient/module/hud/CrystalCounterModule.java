package com.shadowclient.module.hud;
import com.shadowclient.module.*; import net.minecraft.client.Minecraft; import net.minecraft.world.entity.Entity; import net.minecraft.world.entity.EntityType;
public final class CrystalCounterModule extends Module{
 public CrystalCounterModule(){super("Crystal Counter","Counts nearby End Crystal entities within 12 blocks; informational only.",Category.CRYSTAL);}
 @Override public String detail(){var level=Minecraft.getInstance().level;var player=Minecraft.getInstance().player;if(level==null||player==null)return "No world";int count=0;for(Entity entity:level.entitiesForRendering())if(entity.getType()==EntityType.END_CRYSTAL&&entity.distanceToSqr(player)<=144.0)count++;return count+" nearby crystals";}
}
