package com.shadowclient.module;
import com.shadowclient.setting.Setting;
import java.util.*;
public abstract class Module {
 private final String name,description; private final Category category; private final List<Setting<?>> settings=new ArrayList<>();
 private boolean enabled; private int keyCode;
 protected Module(String name,String description,Category category){this.name=name;this.description=description;this.category=category;}
 public final String name(){return name;} public final String description(){return description;} public final Category category(){return category;}
 public final boolean enabled(){return enabled;} public final int keyCode(){return keyCode;} public final void setKeyCode(int code){keyCode=Math.max(0,code);}
 public final List<Setting<?>> settings(){return Collections.unmodifiableList(settings);}
 protected final <T extends Setting<?>> T add(T setting){settings.add(setting);return setting;}
 public final void toggle(){setEnabled(!enabled);}
 public final void setEnabled(boolean value){if(enabled==value)return;enabled=value;if(value)onEnable();else onDisable();}
 protected void onEnable(){} protected void onDisable(){}
 public String detail(){return description;}
}
