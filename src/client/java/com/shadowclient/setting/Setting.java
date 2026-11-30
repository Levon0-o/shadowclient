package com.shadowclient.setting;
import com.google.gson.JsonElement;
public abstract class Setting<T> {
 private final String name,description; private T value;
 protected Setting(String name,String description,T initial){this.name=name;this.description=description;this.value=initial;}
 public String name(){return name;} public String description(){return description;} public T get(){return value;}
 public void set(T value){this.value=validate(value);}
 protected abstract T validate(T value);
 public abstract JsonElement toJson();
 public abstract void fromJson(JsonElement json);
}
