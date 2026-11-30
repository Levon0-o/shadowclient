package com.shadowclient.config;
import com.google.gson.*; import com.shadowclient.module.*;
import com.shadowclient.module.Module; import java.io.IOException; import java.nio.file.*;
public final class ConfigManager{
 private static final Gson GSON=new GsonBuilder().setPrettyPrinting().create();
 private final Path file=Path.of("config","shadowclient.json");
 public void load(ModuleRegistry registry){
  if(!Files.isRegularFile(file))return;
  try{
   JsonObject root=GSON.fromJson(Files.readString(file),JsonObject.class);
   if(root==null||!root.has("modules")||!root.get("modules").isJsonObject())return;
   JsonObject modules=root.getAsJsonObject("modules");
   for(Module module:registry.all()){
    if(!modules.has(module.name())||!modules.get(module.name()).isJsonObject())continue;
    JsonObject data=modules.getAsJsonObject(module.name());
    try{if(data.has("enabled"))module.setEnabled(data.get("enabled").getAsBoolean());if(data.has("keyCode"))module.setKeyCode(data.get("keyCode").getAsInt());}catch(RuntimeException ignored){}
    if(data.has("settings")&&data.get("settings").isJsonObject()){
     JsonObject settings=data.getAsJsonObject("settings");
     module.settings().forEach(s->{try{if(settings.has(s.name()))s.fromJson(settings.get(s.name()));}catch(RuntimeException ignored){}});
    }
   }
  }catch(IOException|RuntimeException ignored){System.err.println("[ShadowClient] Ignoring invalid config file.");}
 }
 public void save(ModuleRegistry registry){
  JsonObject root=new JsonObject(),modules=new JsonObject();
  for(Module module:registry.all()){
   JsonObject data=new JsonObject(),settings=new JsonObject();
   data.addProperty("enabled",module.enabled());data.addProperty("keyCode",module.keyCode());
   module.settings().forEach(s->settings.add(s.name(),s.toJson()));data.add("settings",settings);modules.add(module.name(),data);
  }
  root.add("modules",modules);
  try{Files.createDirectories(file.getParent());Files.writeString(file,GSON.toJson(root));}
  catch(IOException e){System.err.println("[ShadowClient] Config save failed: "+e.getMessage());}
 }
}
