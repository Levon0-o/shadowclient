package com.shadowclient.module;
import com.shadowclient.module.hud.*; import com.shadowclient.module.movement.SprintModule;
public final class Modules{
 private Modules(){}
 public static void registerAll(ModuleRegistry r){
  r.register(new SprintModule());r.register(new CoordinatesModule());r.register(new FpsModule());r.register(new DirectionModule());r.register(new CrystalCounterModule());
 }
}
