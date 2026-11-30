package com.shadowclient.setting;
import com.google.gson.JsonElement; import com.google.gson.JsonPrimitive;
public final class NumberSetting extends Setting<Double>{
 private final double min,max,step;
 public NumberSetting(String name,String description,double initial,double min,double max,double step){super(name,description,initial);if(min>max||step<=0)throw new IllegalArgumentException("Invalid bounds");this.min=min;this.max=max;this.step=step;set(initial);}
 @Override protected Double validate(Double value){double v=Math.max(min,Math.min(max,value==null?min:value));return min+Math.round((v-min)/step)*step;}
 public double min(){return min;} public double max(){return max;}
 @Override public JsonElement toJson(){return new JsonPrimitive(get());}
 @Override public void fromJson(JsonElement json){if(json!=null&&json.isJsonPrimitive())set(json.getAsDouble());}
}
