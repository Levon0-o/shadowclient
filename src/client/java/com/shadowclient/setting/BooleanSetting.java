package com.shadowclient.setting;
import com.google.gson.JsonElement; import com.google.gson.JsonPrimitive;
public final class BooleanSetting extends Setting<Boolean>{
 public BooleanSetting(String name,String description,boolean initial){super(name,description,initial);}
 @Override protected Boolean validate(Boolean value){return Boolean.TRUE.equals(value);}
 @Override public JsonElement toJson(){return new JsonPrimitive(get());}
 @Override public void fromJson(JsonElement json){if(json!=null&&json.isJsonPrimitive())set(json.getAsBoolean());}
}
