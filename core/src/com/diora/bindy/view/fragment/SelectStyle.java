package com.diora.bindy.view.fragment;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.diora.core.view.fragment.Fragment;
import com.diora.bindy.game.utils.TouchDownEvent;
import com.diora.bindy.view.screen.SkinScreen;

import javax.xml.soap.Text;

public class SelectStyle extends Fragment {

    private Table table;
    private SkinScreen skinScreen;
    public TextButton selected;
    public int selectedIndex;
    private TextButton.TextButtonStyle selectedStyle, unselectedStyle;

    //TODO currentStyle.setCurrentStyle(list.getSelectedIndex());

    public SelectStyle(SkinScreen skinScreen, Vector2 under) {
        super(skinScreen, "select_style", false);
        this.skinScreen = skinScreen;
        this.table = get(Table.class, "tabStyle_list");
        get(ScrollPane.class, "scrollList").setScrollbarsOnTop(false);
        table.align(Align.top);
        group.setPosition(under.x, under.y, Align.topLeft);
        group.setDebug(true);
        unselectedStyle = sc.game.asset.skin.get("unselected_style", TextButton.TextButtonStyle.class);
        selectedStyle = sc.game.asset.skin.get("selected_style", TextButton.TextButtonStyle.class);
    }


    public void clear(){
        table.clearChildren();
        table.clear();
    }

    public void refrech(){
        clear();
        for (int i = 0; i < skinScreen.currentStyle.nameStyles.size; i++) {
            add(skinScreen.currentStyle.nameStyles.get(i));
        }
        autoSelect();
    }

    private void autoSelect(){
        if(table.getChildren().size>0){
            select(0, ((TextButton) table.getChild(0)));
        }
    }

    public void add(String name){
        int index = table.getChildren().size;
        TextButton nameStyle = sc.createActor(TextButton.class,"newStyle","styleN"+index, map);
        nameStyle.setText(name);
        nameStyle.addListener(new ClickListener(){
            @Override
            public void clicked(InputEvent event, float x, float y) {
                select(index, nameStyle);
            }
        });
        table.add(nameStyle).size(nameStyle.getWidth(), nameStyle.getHeight());
        table.row();
    }

    public void rename(int index, String name){
        get(TextButton.class,"styleN"+index).setText(name);
    }

    public void remove(int index){
        table.getChild(index).remove();
    }

    public void removeSelected(){
        table.getChild(selectedIndex).remove();
    }

    public TextButton getSelected() {
        return selected;
    }

    public int getSelectedIndex() {
        return selectedIndex;
    }

    private void select(int index, TextButton textButton){
        selectedIndex = index;
        if(selected!=null){//style_txt_btn
            selected.setStyle(unselectedStyle);
        }
        selected = textButton;
        selected.setStyle(selectedStyle);
        skinScreen.currentStyle.setCurrentStyle(selectedIndex);
    }
}
