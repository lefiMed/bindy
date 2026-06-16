package com.diora.bindy.style;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.diora.core.stage.actor.ChangeValue;
import com.diora.bindy.ui.PropValue;
import com.diora.bindy.view.screen.SkinScreen;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

public class TextFields extends Style {

    public TextField textField;
    private Proprietes proprietes;
    private TextField.TextFieldStyle style;
    private PropValue font, fontColor,
            focusedFontColor, disabledFontColor,
            background, focusedBackground, disabledBackground, cursor, selection,
            messageFont,
            messageFontColor;

    public TextFields(SkinScreen skinScreen) {
        super(skinScreen, "textField");
        this.nameClassStyle = TextField.TextFieldStyle.class.getName();
    }

    @Override
    public void initListener() {
        textField = get(TextField.class,"textField_test");
        style = textField.getStyle();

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
        focusedFontColor = selectColor("focusedFontColor", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.focusedFontColor = name;
                style.focusedFontColor = getColor(name);
            }

            @Override
            public void onDelete() {
                proprietes.focusedFontColor = null;
                style.focusedFontColor = null;
            }

            @Override
            public void onStyle() {
                style.focusedFontColor = getColor(proprietes.focusedFontColor);
            }

            @Override
            public void onUi() {
                focusedFontColor.setText(proprietes.focusedFontColor);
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

        background = selectDrawable("background", new Action() {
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
        focusedBackground = selectDrawable("focusedBackground", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.focusedBackground = name;
                style.focusedBackground = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.focusedBackground = null;
                style.focusedBackground = null;
            }

            @Override
            public void onStyle() {
                style.focusedBackground = getDrawable(proprietes.focusedBackground);
            }

            @Override
            public void onUi() {
                focusedBackground.setText(proprietes.focusedBackground);
            }
        });
        disabledBackground = selectDrawable("disabledBackground", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.disabledBackground = name;
                style.disabledBackground = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.disabledBackground = null;
                style.disabledBackground = null;
            }

            @Override
            public void onStyle() {
                style.disabledBackground = getDrawable(proprietes.disabledBackground);
            }

            @Override
            public void onUi() {
                disabledBackground.setText(proprietes.disabledBackground);
            }
        });
        cursor = selectDrawable("cursor", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.cursor = name;
                style.cursor = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.cursor = null;
                style.cursor = null;
            }

            @Override
            public void onStyle() {
                style.cursor = getDrawable(proprietes.cursor);
            }

            @Override
            public void onUi() {
                cursor.setText(proprietes.cursor);
            }
        });
        selection = selectDrawable("selection", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.selection = name;
                style.selection = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.selection = null;
                style.selection = null;
            }

            @Override
            public void onStyle() {
                style.selection = getDrawable(proprietes.selection);
            }

            @Override
            public void onUi() {
                selection.setText(proprietes.selection);
            }
        });

        messageFont = selectFont("messageFont", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.messageFont = name;
            }

            @Override
            public void onDelete() {
                proprietes.messageFont = null;
                style.messageFont = null;
            }

            @Override
            public void onStyle() {
                style.messageFont = getbitmap(proprietes.messageFont);
            }

            @Override
            public void onUi() {
                messageFont.setText(proprietes.messageFont);
            }
        });
        messageFontColor = selectColor("messageFontColor", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.messageFontColor = name;
                style.messageFontColor = getColor(name);
            }

            @Override
            public void onDelete() {
                proprietes.messageFontColor = null;
                style.messageFontColor = null;
            }

            @Override
            public void onStyle() {
                style.messageFontColor = getColor(proprietes.messageFontColor);
            }

            @Override
            public void onUi() {
                messageFontColor.setText(proprietes.messageFontColor);
            }
        });
    }

    @Override
    public Actor getTestActor() {
        return textField;
    }

    @Override
    public void refrech() {

    }

    @Override
    public void onProprieteChange() {
        proprietes = ((Proprietes) proprieteStyle);
    }

    @Override
    public void testStyle() {
        textField.setStyle(style);
    }

    @Override
    public Propriete createProp() {
        return new Proprietes();
    }

    @Override
    public Propriete createProp(JsonObject jsonObject) {
        return skinScreen.gson.fromJson(jsonObject, Proprietes.class);
    }


    public class Proprietes extends Propriete {
        String font, fontColor,
        focusedFontColor, disabledFontColor,
        background, focusedBackground, disabledBackground, cursor, selection,
        messageFont,
        messageFontColor;

        public Proprietes() {
        }

        @Override
        public JsonObject toJsonObject(Gson gson) {
            if(font == null ||fontColor == null) return null;
            return gson.toJsonTree(this).getAsJsonObject();
        }
    }

}
