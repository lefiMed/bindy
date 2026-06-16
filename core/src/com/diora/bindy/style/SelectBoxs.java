package com.diora.bindy.style;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.List;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.SelectBox;
import com.badlogic.gdx.scenes.scene2d.utils.BaseDrawable;
import com.diora.bindy.ui.PropValue;
import com.diora.bindy.view.screen.SkinScreen;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

public class SelectBoxs extends Style {

    public SelectBox selectBox;
    public SelectBox.SelectBoxStyle style;
    public Proprietes proprietes;
    private PropValue font, fontColor, disabledFontColor, background, scrollStyle, listStyle,
            backgroundOver, backgroundOpen, backgroundDisabled;

    public SelectBoxs(SkinScreen skinScreen) {
        super(skinScreen, "selectBox");
        this.nameClassStyle = SelectBox.SelectBoxStyle.class.getName();
    }

    @Override
    public void initListener() {
        this.selectBox = sc.get(SelectBox.class,"selectBox_test");
        this.style = selectBox.getStyle();
        selectBox.setItems("1","2","3","4","5");

        testStyle();
        font = selectFont("font", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.font = name;
            }

            @Override
            public void onDelete() {
                proprietes.font = null;
                style.font = sc.getUtils().bitmapFont;
            }

            @Override
            public void onStyle() {
                if(proprietes.font == null) {
                    style.font = sc.getUtils().bitmapFont;
                    return;
                }
                style.font = getbitmap(proprietes.font);
            }

            @Override
            public void onUi() {
                font.setText(proprietes.font);
            }
        });
        fontColor = selectColor("fontColor", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.fontColor = name;
                style.fontColor = getColor(name);
            }

            @Override
            public void onDelete() {
                proprietes.fontColor = null;
                style.fontColor = Color.BLACK;
            }

            @Override
            public void onStyle() {
                if(proprietes.fontColor == null){
                    style.fontColor = Color.BLACK;
                    return;
                }
                style.fontColor = getColor(proprietes.fontColor);
            }

            @Override
            public void onUi() {
                fontColor.setText(proprietes.fontColor);
            }
        });
        disabledFontColor = selectColor("disabledFontColor", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.disabledFontColor = name;
                style.disabledFontColor = getColor(name);
            }

            @Override
            public void onDelete() {
                proprietes.disabledFontColor = null;
                style.disabledFontColor = null;
            }

            @Override
            public void onStyle() {
                style.disabledFontColor = getColor(proprietes.disabledFontColor);
            }

            @Override
            public void onUi() {
                disabledFontColor.setText(proprietes.disabledFontColor);
            }
        });
        background = selectDrawable("background", new Style.Action() {
            @Override
            public void onSet(String name) {
                proprietes.background = name;
                style.background = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.background = null;
                style.background = null;
            }

            @Override
            public void onStyle() {
                style.background = getDrawable(proprietes.background);
            }

            @Override
            public void onUi() {
                background.setText(proprietes.background);
            }
        });
        backgroundOver = selectDrawable("backgroundOver", new Style.Action() {
            @Override
            public void onSet(String name) {
                proprietes.backgroundOver = name;
                style.backgroundOver = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.backgroundOver = null;
                style.backgroundOver = null;
            }

            @Override
            public void onStyle() {
                style.backgroundOver = getDrawable(proprietes.backgroundOver);
            }

            @Override
            public void onUi() {
                backgroundOver.setText(proprietes.backgroundOver);
            }
        });
        backgroundOpen = selectDrawable("backgroundOpen", new Style.Action() {
            @Override
            public void onSet(String name) {
                proprietes.backgroundOpen = name;
                style.backgroundOpen = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.backgroundOpen = null;
                style.backgroundOpen = null;
            }

            @Override
            public void onStyle() {
                style.backgroundOpen = getDrawable(proprietes.backgroundOpen);
            }

            @Override
            public void onUi() {
                backgroundOpen.setText(proprietes.backgroundOpen);
            }
        });
        backgroundDisabled = selectDrawable("backgroundDisabled", new Style.Action() {
            @Override
            public void onSet(String name) {
                proprietes.backgroundDisabled = name;
                style.backgroundDisabled = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.backgroundDisabled = null;
                style.backgroundDisabled = null;
            }

            @Override
            public void onStyle() {
                style.backgroundDisabled = getDrawable(proprietes.backgroundDisabled);
            }

            @Override
            public void onUi() {
                backgroundDisabled.setText(proprietes.backgroundDisabled);
            }
        });

        scrollStyle = selectStyle("scrollStyle",skinScreen.scrollPanes, new Style.Action() {
            @Override
            public void onSet(String name) {
                proprietes.scrollStyle = name;
                int index = skinScreen.scrollPanes.nameStyles.indexOf(name, true);
                skinScreen.scrollPanes.toStyle(skinScreen.scrollPanes.styles.get(index));
                style.scrollStyle = skinScreen.scrollPanes.style;
            }

            @Override
            public void onDelete() {
                proprietes.scrollStyle = null;
                style.scrollStyle = new ScrollPane.ScrollPaneStyle();
            }

            @Override
            public void onStyle() {
                int index = skinScreen.scrollPanes.nameStyles.indexOf(proprietes.scrollStyle, true);
                if(proprietes.scrollStyle == null || index == -1) {
                    style.scrollStyle = new ScrollPane.ScrollPaneStyle();
                    return;
                }
                skinScreen.scrollPanes.toStyle(skinScreen.scrollPanes.styles.get(index));
                style.scrollStyle = skinScreen.scrollPanes.style;
            }

            @Override
            public void onUi() {
                scrollStyle.setText(proprietes.scrollStyle);
            }
        });
        listStyle = selectStyle("listStyle",skinScreen.lists, new Action() {
            @Override
            public void onSet(String name) {
                proprietes.listStyle = name;
                int index = skinScreen.lists.nameStyles.indexOf(name, true);
                skinScreen.lists.toStyle(skinScreen.lists.styles.get(index));
                style.listStyle = skinScreen.lists.style;
            }

            @Override
            public void onDelete() {
                proprietes.listStyle = null;
                style.listStyle = new List.ListStyle(sc.getUtils().bitmapFont, Color.BLACK, Color.WHITE, new BaseDrawable());
            }

            @Override
            public void onStyle() {
                int index = skinScreen.lists.nameStyles.indexOf(proprietes.listStyle, true);
                if(proprietes.listStyle == null || index == -1) {
                    style.listStyle = new List.ListStyle(sc.getUtils().bitmapFont, Color.BLACK, Color.WHITE, new BaseDrawable());
                    return;
                }
                skinScreen.lists.toStyle(skinScreen.lists.styles.get(index));
                style.listStyle = skinScreen.lists.style;
            }

            @Override
            public void onUi() {
                listStyle.setText(proprietes.listStyle);
            }
        });

    }

    @Override
    public Actor getTestActor() {
        return selectBox;
    }

    @Override
    public void refrech() {

    }

    @Override
    public void onProprieteChange() {
        proprietes = (Proprietes) proprieteStyle;
    }

    @Override
    public void testStyle() {
        selectBox.setStyle(style);
    }

    @Override
    public Style.Propriete createProp() {
        return new Proprietes();
    }

    @Override
    public Style.Propriete createProp(JsonObject jsonObject) {
        return skinScreen.gson.fromJson(jsonObject, Proprietes.class);
    }

    public class Proprietes extends Style.Propriete {
        public String font, fontColor, disabledFontColor, background, scrollStyle, listStyle,
                backgroundOver, backgroundOpen, backgroundDisabled;

        @Override
        public JsonObject toJsonObject(Gson gson) {
            if (font == null || fontColor == null || scrollStyle == null || listStyle == null) return null;
            return gson.toJsonTree(this).getAsJsonObject();
        }

    }
}
