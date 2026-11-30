package com.shadowclient.module;
public enum Category {
 COMBAT("Combat"), CRYSTAL("Crystal PvP"), MOVEMENT("Movement"), RENDER("Render"), PLAYER("Player"), MISC("Miscellaneous"), SETTINGS("Settings");
 private final String label;
 Category(String label){this.label=label;}
 public String displayName(){return label;}
}
