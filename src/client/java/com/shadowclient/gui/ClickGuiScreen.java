package com.shadowclient.gui;
import com.shadowclient.ShadowClient;
import com.shadowclient.module.*;
import com.shadowclient.module.Module;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import java.util.List;

public final class ClickGuiScreen extends Screen {
 private Category selected=Category.MOVEMENT;
 private int scroll;
 private static final int W=340,H=258;
 public ClickGuiScreen(){super(Component.literal("ShadowClient"));}
 @Override public void extractRenderState(GuiGraphicsExtractor g,int mouseX,int mouseY,float delta){
  extractBackground(g,mouseX,mouseY,delta);int x=(width-W)/2,y=(height-H)/2;
  g.fill(x,y,x+W,y+H,0xF0101118);g.fill(x,y,x+W,y+3,0xFF9B5CFF);
  g.text(font,"SHADOWCLIENT",x+14,y+12,0xFFEDEAF7,false);g.text(font,"MINECRAFT 26.3 / MODULE CONTROL",x+14,y+27,0xFF85899B,false);
  Category[] cats={Category.MOVEMENT,Category.RENDER,Category.PLAYER,Category.MISC,Category.SETTINGS};int cy=y+52;
  for(Category c:cats){boolean active=selected==c;g.fill(x+10,cy-3,x+112,cy+15,active?0xFF302343:0xFF191B25);g.text(font,c.displayName(),x+16,cy,active?0xFFCEADFF:0xFF9DA2B3,false);cy+=24;}
  int lx=x+128,ly=y+53;g.text(font,selected.displayName().toUpperCase(),lx,ly,0xFF65DCEB,false);ly+=20;List<Module> list=ShadowClient.MODULES.in(selected);
  for(int i=scroll;i<Math.min(list.size(),scroll+7);i++){Module m=list.get(i);int ry=ly+(i-scroll)*25;g.fill(lx-5,ry-4,x+W-12,ry+17,m.enabled()?0xFF302343:0xFF1A1C26);g.text(font,m.name(),lx+2,ry,m.enabled()?0xFFD8B8FF:0xFFE0E2EA,false);g.text(font,m.enabled()?"ON":"OFF",x+W-48,ry,m.enabled()?0xFF70E0D0:0xFF777D8E,false);}
  g.text(font,"Click modules to toggle | ESC closes",x+14,y+H-18,0xFF777D8E,false);
 }
 @Override public boolean mouseClicked(MouseButtonEvent event,boolean doubleClick){
  if(event.buttonInfo().button()!=1)return super.mouseClicked(event,doubleClick);double mx=event.x(),my=event.y();int x=(width-W)/2,y=(height-H)/2;
  Category[] cats={Category.MOVEMENT,Category.RENDER,Category.PLAYER,Category.MISC,Category.SETTINGS};int cy=y+52;
  for(Category c:cats){if(mx>=x+10&&mx<=x+112&&my>=cy-3&&my<=cy+15){selected=c;scroll=0;return true;}cy+=24;}
  int lx=x+123,ly=y+73;if(mx>=lx&&mx<=x+W-10&&my>=ly&&my<=ly+175){int index=scroll+(int)((my-ly)/25);List<Module> list=ShadowClient.MODULES.in(selected);if(index>=0&&index<list.size()){list.get(index).toggle();ShadowClient.saveConfig();return true;}}
  return super.mouseClicked(event,doubleClick);
 }
 @Override public boolean mouseScrolled(double mx,double my,double horizontal,double vertical){int max=Math.max(0,ShadowClient.MODULES.in(selected).size()-7);scroll=Math.max(0,Math.min(max,scroll-(int)Math.signum(vertical)));return true;}
 @Override public void onClose(){ShadowClient.saveConfig();super.onClose();}
 @Override public boolean isPauseScreen(){return false;}
}
