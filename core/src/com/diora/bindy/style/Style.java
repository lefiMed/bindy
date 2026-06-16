package com.diora.bindy.style;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.utils.Array;
import com.diora.core.view.fragment.Fragment;
import com.diora.core.view.screens.GameScreen;
import com.diora.bindy.ui.PropValue;
import com.diora.bindy.view.fragment.ShowMsg;
import com.diora.bindy.view.screen.SkinScreen;
import com.diora.bindy.view.window.WinSelectColor;
import com.diora.bindy.view.window.WinSelectDrawable;
import com.diora.bindy.view.window.WinSelectFont;
import com.diora.bindy.view.window.WinSelectStyle;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.util.Map;

import com.diora.core.stage.StageCreator;
import com.diora.core.stage.actor.ChangeValue;

public abstract class Style {

    public String nameClassStyle;
    public Group gStyle, gPerview;
    public StageCreator sc;
    public SkinScreen skinScreen;
    public String name;

    protected Propriete proprieteStyle;
    public Array<String> nameStyles;
    public Array<Propriete> styles;
    public Array<Action> actions;


    public Style(SkinScreen skinScreen, String nameStyle) {
        this.skinScreen = skinScreen;
        this.name = nameStyle;
        this.sc = skinScreen.sc;
        this.nameStyles = new Array<>();
        this.styles = new Array<>();
        this.actions = new Array<>();
        this.proprieteStyle = createProp();
        this.skinScreen.styles.add(this);
        onProprieteChange();
    }

    public abstract void initListener();
    public abstract void refrech();
    public abstract void onProprieteChange();
    public abstract void testStyle();
    public abstract Propriete createProp();
    public abstract Propriete createProp(JsonObject jsonObject);
    public abstract Actor getTestActor();

    public void initStyleView(){
        if(gStyle==null||gPerview==null) {
            TiledMap map = skinScreen.tmxMapLoader.load("tmx/fragment/styles/" + name + ".tmx");
            sc.mapToActors(map);
            map.dispose();
            this.gStyle = sc.getOut(Group.class, "g_style_" + name);
            this.gPerview = sc.getOut(Group.class, "g_view_" + name);
            initListener();
            Gdx.app.log("init style view",name);
        }
    }

    public void setCurrentStyle(int index) {
        if(index < 0 || index>styles.size-1) return;
        proprieteStyle = styles.get(index);
        onProprieteChange();
        for (Action action : actions) {
            action.onUi();
            action.onStyle();
        }
        testStyle();
    }

    public void clean(){
        for (Action action : actions) {
            action.onDelete();
            action.onUi();
        }
        testStyle();
    }

    public void addStyle(String name) {
        nameStyles.add(name);
        styles.add(createProp());
        skinScreen.refrechListStyle();
        skinScreen.selectEnd();
    }

    public void renameStyle(int index, String newName) {
        nameStyles.set(index, newName);
        skinScreen.refrechListStyle();
    }

    public void duplicateStyle(int index, String name) {
        nameStyles.add(name);
        Propriete propriete = null;
        try {
            propriete = ((Propriete) styles.get(index).clone());
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
        styles.add(propriete);
        skinScreen.refrechListStyle();
        skinScreen.selectEnd();
    }

    public void removeStyle(int index) {
        if(!styles.isEmpty()){
            nameStyles.removeIndex(index);
            styles.removeIndex(index);
            skinScreen.refrechListStyle();
            skinScreen.listStyles.setSelectedIndex(index-1);
            skinScreen.currentStyle.setCurrentStyle(skinScreen.listStyles.getSelectedIndex());
        }
    }


    public <T> T get(Class<T> type, String name){
        return type.cast(get(name));
    }

    public Actor get(String name){
        Actor actor = gStyle.findActor(name);
        if(actor == null) actor = gPerview.findActor(name);
        return actor;
    }

    public BitmapFont getbitmap(String fontName){
        if(!isSet(fontName)) return null;
        int index = skinScreen.fonts.nameStyles.indexOf(fontName,false);
        BitmapFont bitmapFont = null;
        try {
            bitmapFont =  ((Fonts.Proprietes) skinScreen.fonts.styles.get(index)).bitmapFont;
        }catch (Exception e){
            ShowMsg.error(fontName+" : "+e.getMessage());
            bitmapFont = sc.getUtils().bitmapFont;
        }
        return bitmapFont;
    }

    public Drawable getDrawable(String namedrawable){
        if(!isSet(namedrawable)) return null;
        Drawable drawable = null;
        try {
            drawable = skinScreen.skin.getDrawable(namedrawable);
        }catch (Exception e){
            ShowMsg.error(namedrawable+" : "+e.getMessage());
            drawable = sc.getUtils().drawable;
        }
        return drawable;
    }

    public Color getColor(String nameColor){
        if(!isSet(nameColor)) return null;
        int index = skinScreen.colors.nameStyles.indexOf(nameColor,false);
        Color color = null;
        try {
            color = ((Colors.Proprietes) skinScreen.colors.styles.get(index)).color;
        }catch (Exception e){
            ShowMsg.error(nameColor+" : "+e.getMessage());
            color = sc.getUtils().color;
        }
        return color;
    }

    public boolean isSet(String txt){
        return (txt!=null&&(!txt.equals("void")&&!txt.equals("")));
    }

    public float toFloat(Float f){
        return f == null ? 0.0f : f;
    }

    //TODO select color select font

    public void toJson(JsonObject allStyle) {
        if(nameStyles.isEmpty()) return;
        JsonObject jsonObject = new JsonObject();
        for (int i = 0; i < styles.size; i++) {
            jsonObject.add(nameStyles.get(i), styles.get(i).toJsonObject(skinScreen.gson));
        }
        allStyle.add(nameClassStyle, jsonObject);
    }

    public void fromJson(JsonObject allStyle){
        if(allStyle == null)return;
        clearStyle();
        JsonObject jsonObject = allStyle.getAsJsonObject(nameClassStyle);
        if(jsonObject!=null){
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                nameStyles.add(entry.getKey());
                styles.add(createProp(entry.getValue().getAsJsonObject()));
            }
        }
    }

    public void toStyle(Propriete propriete){
        this.proprieteStyle = propriete;
        onProprieteChange();
        initStyleView();
        for (Action action : actions) {
            action.onStyle();
        }
    }

    protected void clearStyle(){
        nameStyles.clear();
        styles.clear();
    }

    public String fromLabel(Label label){
        String s = label.getText().toString();
        if(s.equals("")) return null;
        return s;
    }

    public PropValue selectFont(String nameLabel, Action action){
        PropValue label = get(PropValue.class,nameLabel);
        actions.add(action);
        sc.addListener(label, () -> {
            new WinSelectFont(skinScreen, name -> {
                label.setText(name);
                action.onSet(name);
                action.onStyle();
                testStyle();
            });
        }, () -> {
            label.setText("");
            action.onDelete();
            testStyle();
        });
        return label;
    }

    public PropValue selectColor(String nameLabel, Action action){
        PropValue label = get(PropValue.class,nameLabel);
        actions.add(action);
        sc.addListener(label, () -> {
            new WinSelectColor(skinScreen, name -> {
                label.setText(name);
                action.onSet(name);
                action.onStyle();
                testStyle();
            });
        }, () -> {
            label.setText("");
            action.onDelete();
            testStyle();
        });
        return label;
    }

    public PropValue selectDrawable(String nameLabel, Action action){
        PropValue label = get(PropValue.class,nameLabel);
        actions.add(action);
        sc.addListener(label, () -> {
            new WinSelectDrawable(skinScreen, name -> {
                label.setText(name);
                action.onSet(name);
                action.onStyle();
                testStyle();
            });
        }, () -> {
            label.setText("");
            action.onDelete();
            testStyle();
        });
        return label;
    }

    public ChangeValue selectValue(String nameActor, Change change){
        ChangeValue changeV = get(ChangeValue.class,nameActor);
        actions.add(change);
        changeV.setChange(new ChangeValue.Change() {
            @Override
            public void onChange(float v) {
                change.onChange(v);
                change.onStyle();
                testStyle();
            }
        });
        sc.addListener(changeV.getValueTxt(),()->{},()->{
            changeV.setValue(0.0f);
            change.onDelete();
            testStyle();
        });
        //todo reset on delete
        return changeV;
    }

    public PropValue selectStyle(String nameLabel, Style style, Action action){
        PropValue label = get(PropValue.class,nameLabel);
        actions.add(action);
        sc.addListener(label, () -> {
            new WinSelectStyle(skinScreen,style, name -> {
                label.setText(name);
                action.onSet(name);
                action.onStyle();
                testStyle();
            });
        }, () -> {
            label.setText("");
            action.onDelete();
            testStyle();
        });
        return label;
    }

    public interface Action{
        void onSet(String name);
        void onDelete();
        void onStyle();
        void onUi();
    }
    public abstract class Change implements Action{

        public abstract void onChange(float f);

        @Override
        public void onSet(String name) {

        }

        @Override
        public void onDelete() {

        }

        @Override
        public void onStyle() {

        }

        @Override
        public void onUi() {

        }
    }
    public abstract class Propriete  implements Cloneable{

        public abstract JsonObject toJsonObject(Gson gson);

        @Override
        public Object clone() throws CloneNotSupportedException {
            return super.clone();
        }
    }
}
