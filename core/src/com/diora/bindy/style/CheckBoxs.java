package com.diora.bindy.style;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.BaseDrawable;
import com.diora.bindy.ui.PropValue;
import com.diora.bindy.view.screen.SkinScreen;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import com.diora.core.stage.actor.ChangeValue;

public class CheckBoxs extends Style {

    public CheckBox checkBox;
    private Proprietes proprietes;
    private CheckBox.CheckBoxStyle style;
    private PropValue font,
            checkboxOn, checkboxOff, checkboxOnOver, checkboxOver, checkboxOnDisabled, checkboxOffDisabled,
            up, down, over, focused, checked, checkedOver, checkedFocused, disabled,
            fontColor, downFontColor, overFontColor, checkedFontColor, checkedOverFontColor, disabledFontColor;
    private ChangeValue pressedOffsetX, pressedOffsetY, unpressedOffsetX, unpressedOffsetY, checkedOffsetX, checkedOffsetY;

    public CheckBoxs(SkinScreen skinScreen) {
        super(skinScreen, "checkBox");
        this.nameClassStyle = CheckBox.CheckBoxStyle.class.getName();
    }

    @Override
    public void initListener() {
        checkBox = get(CheckBox.class,"checkBox_test");
        style = checkBox.getStyle();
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
                style.fontColor = null;
            }

            @Override
            public void onStyle() {
                style.fontColor = getColor(proprietes.fontColor);
            }

            @Override
            public void onUi() {
                fontColor.setText(proprietes.fontColor);
            }
        });
        downFontColor = selectColor("downFontColor", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.downFontColor = name;
                style.downFontColor = getColor(name);
            }

            @Override
            public void onDelete() {
                proprietes.downFontColor = null;
                style.downFontColor = null;
            }

            @Override
            public void onStyle() {
                style.downFontColor = getColor(proprietes.downFontColor);
            }

            @Override
            public void onUi() {
                downFontColor.setText(proprietes.downFontColor);
            }
        });
        overFontColor = selectColor("overFontColor", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.overFontColor = name;
                style.overFontColor = getColor(name);
            }

            @Override
            public void onDelete() {
                proprietes.overFontColor = null;
                style.overFontColor = null;
            }

            @Override
            public void onStyle() {
                style.overFontColor = getColor(proprietes.overFontColor);
            }

            @Override
            public void onUi() {
                overFontColor.setText(proprietes.overFontColor);
            }
        });
        checkedFontColor = selectColor("checkedFontColor", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.checkedFontColor = name;
                style.checkedFontColor = getColor(name);
            }

            @Override
            public void onDelete() {
                proprietes.checkedFontColor = null;
                style.checkedFontColor = null;
            }

            @Override
            public void onStyle() {
                style.checkedFontColor = getColor(proprietes.checkedFontColor);
            }

            @Override
            public void onUi() {
                checkedFontColor.setText(proprietes.checkedFontColor);
            }
        });
        checkedOverFontColor = selectColor("checkedOverFontColor", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.checkedOverFontColor = name;
                style.checkedOverFontColor = getColor(name);
            }

            @Override
            public void onDelete() {
                proprietes.checkedOverFontColor = null;
                style.checkedOverFontColor = null;
            }

            @Override
            public void onStyle() {
                style.checkedOverFontColor = getColor(proprietes.checkedOverFontColor);
            }

            @Override
            public void onUi() {
                checkedOverFontColor.setText(proprietes.checkedOverFontColor);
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

        checkboxOn = selectDrawable("checkboxOn", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.checkboxOn = name;
                style.checkboxOn = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.checkboxOn = null;
                style.checkboxOn = null;
            }

            @Override
            public void onStyle() {
                if(proprietes.checkboxOn == null){
                    style.checkboxOn = new BaseDrawable();
                    return;
                }
                style.checkboxOn = getDrawable(proprietes.checkboxOn);
            }

            @Override
            public void onUi() {
                checkboxOn.setText(proprietes.checkboxOn);
            }
        });
        checkboxOff = selectDrawable("checkboxOff", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.checkboxOff = name;
                style.checkboxOff = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.checkboxOff = null;
                style.checkboxOff = null;
            }

            @Override
            public void onStyle() {
                if(proprietes.checkboxOff == null){
                    style.checkboxOff = new BaseDrawable();
                    return;
                }
                style.checkboxOff = getDrawable(proprietes.checkboxOff);
            }

            @Override
            public void onUi() {
                checkboxOff.setText(proprietes.checkboxOff);
            }
        });
        checkboxOnOver = selectDrawable("checkboxOnOver", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.checkboxOnOver = name;
                style.checkboxOnOver = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.checkboxOnOver = null;
                style.checkboxOnOver = null;
            }

            @Override
            public void onStyle() {
                style.checkboxOnOver = getDrawable(proprietes.checkboxOnOver);
            }

            @Override
            public void onUi() {
                checkboxOnOver.setText(proprietes.checkboxOnOver);
            }
        });
        checkboxOver = selectDrawable("checkboxOver", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.checkboxOver = name;
                style.checkboxOver = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.checkboxOver = null;
                style.checkboxOver = null;
            }

            @Override
            public void onStyle() {
                style.checkboxOver = getDrawable(proprietes.checkboxOver);
            }

            @Override
            public void onUi() {
                checkboxOver.setText(proprietes.checkboxOver);
            }
        });
        checkboxOnDisabled = selectDrawable("checkboxOnDisabled", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.checkboxOnDisabled = name;
                style.checkboxOnDisabled = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.checkboxOnDisabled = null;
                style.checkboxOnDisabled = null;
            }

            @Override
            public void onStyle() {
                style.checkboxOnDisabled = getDrawable(proprietes.checkboxOnDisabled);
            }

            @Override
            public void onUi() {
                checkboxOnDisabled.setText(proprietes.checkboxOnDisabled);
            }
        });
        checkboxOffDisabled = selectDrawable("checkboxOffDisabled", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.checkboxOffDisabled = name;
                style.checkboxOffDisabled = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.checkboxOffDisabled = null;
                style.checkboxOffDisabled = null;
            }

            @Override
            public void onStyle() {
                style.checkboxOffDisabled = getDrawable(proprietes.checkboxOffDisabled);
            }

            @Override
            public void onUi() {
                checkboxOffDisabled.setText(proprietes.checkboxOffDisabled);
            }
        });

        up = selectDrawable("up", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.up = name;
                style.up = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.up = null;
                style.up = null;
            }

            @Override
            public void onStyle() {
                style.up = getDrawable(proprietes.up);
            }

            @Override
            public void onUi() {
                up.setText(proprietes.up);
            }
        });
        down = selectDrawable("down", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.down = name;
                style.down = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.down = null;
                style.down = null;
            }

            @Override
            public void onStyle() {
                style.down = getDrawable(proprietes.down);
            }

            @Override
            public void onUi() {
                down.setText(proprietes.down);
            }
        });
        over = selectDrawable("over", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.over = name;
                style.over = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.over = null;
                style.over = null;
            }

            @Override
            public void onStyle() {
                style.over = getDrawable(proprietes.over);
            }

            @Override
            public void onUi() {
                over.setText(proprietes.over);
            }
        });
        focused = selectDrawable("focused", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.focused = name;
                style.focused = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.focused = null;
                style.focused = null;
            }

            @Override
            public void onStyle() {
                style.focused = getDrawable(proprietes.focused);
            }

            @Override
            public void onUi() {
                focused.setText(proprietes.focused);
            }
        });
        checked = selectDrawable("checked", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.checked = name;
                style.checked = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.checked = null;
                style.checked = null;
            }

            @Override
            public void onStyle() {
                style.checked = getDrawable(proprietes.checked);
            }

            @Override
            public void onUi() {
                checked.setText(proprietes.checked);
            }
        });
        checkedOver = selectDrawable("checkedOver", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.checkedOver = name;
                style.checkedOver = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.checkedOver = null;
                style.checkedOver = null;
            }

            @Override
            public void onStyle() {
                style.checkedOver = getDrawable(proprietes.checkedOver);
            }

            @Override
            public void onUi() {
                checkedOver.setText(proprietes.checkedOver);
            }
        });
        checkedFocused = selectDrawable("checkedFocused", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.checkedFocused = name;
                style.checkedFocused = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.checkedFocused = null;
                style.checkedFocused = null;
            }

            @Override
            public void onStyle() {
                style.checkedFocused = getDrawable(proprietes.checkedFocused);
            }

            @Override
            public void onUi() {
                checkedFocused.setText(proprietes.checkedFocused);
            }
        });
        disabled = selectDrawable("disabled", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.disabled = name;
                style.disabled = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.disabled = null;
                style.disabled = null;
            }

            @Override
            public void onStyle() {
                style.disabled = getDrawable(proprietes.disabled);
            }

            @Override
            public void onUi() {
                disabled.setText(proprietes.disabled);
            }
        });

        pressedOffsetX = selectValue("pressedOffsetX", new Change() {
            @Override
            public void onChange(float f) {
                proprietes.pressedOffsetX = f;
                style.pressedOffsetX = f;
            }

            @Override
            public void onDelete() {
                proprietes.pressedOffsetX = null;
                style.pressedOffsetX = 0.0f;
            }

            @Override
            public void onStyle() {
                style.pressedOffsetX = toFloat(proprietes.pressedOffsetX);
            }

            @Override
            public void onUi() {
                pressedOffsetX.setValue(proprietes.pressedOffsetX);
            }
        });
        pressedOffsetY = selectValue("pressedOffsetY", new Change() {
            @Override
            public void onChange(float f) {
                proprietes.pressedOffsetY = f;
                style.pressedOffsetY = f;
            }

            @Override
            public void onDelete() {
                proprietes.pressedOffsetY = null;
                style.pressedOffsetY = 0.0f;
            }

            @Override
            public void onStyle() {
                style.pressedOffsetY = toFloat(proprietes.pressedOffsetY);
            }

            @Override
            public void onUi() {
                pressedOffsetY.setValue(proprietes.pressedOffsetY);
            }
        });
        unpressedOffsetX = selectValue("unpressedOffsetX", new Change() {
            @Override
            public void onChange(float f) {
                proprietes.unpressedOffsetX = f;
                style.unpressedOffsetX = f;
            }

            @Override
            public void onDelete() {
                proprietes.unpressedOffsetX = null;
                style.unpressedOffsetX = 0.0f;
            }

            @Override
            public void onStyle() {
                style.unpressedOffsetX = toFloat(proprietes.unpressedOffsetX);
            }

            @Override
            public void onUi() {
                unpressedOffsetX.setValue(proprietes.unpressedOffsetX);
            }
        });
        unpressedOffsetY = selectValue("unpressedOffsetY", new Change() {
            @Override
            public void onChange(float f) {
                proprietes.unpressedOffsetY = f;
                style.unpressedOffsetY = f;
            }

            @Override
            public void onDelete() {
                proprietes.unpressedOffsetY = null;
                style.unpressedOffsetY = 0.0f;
            }

            @Override
            public void onStyle() {
                style.unpressedOffsetY = toFloat(proprietes.unpressedOffsetY);
            }

            @Override
            public void onUi() {
                unpressedOffsetY.setValue(proprietes.unpressedOffsetY);
            }
        });
        checkedOffsetX = selectValue("checkedOffsetX", new Change() {
            @Override
            public void onChange(float f) {
                proprietes.checkedOffsetX = f;
                style.checkedOffsetX = f;
            }

            @Override
            public void onDelete() {
                proprietes.checkedOffsetX = null;
                style.checkedOffsetX = 0.0f;
            }

            @Override
            public void onStyle() {
                style.checkedOffsetX = toFloat(proprietes.checkedOffsetX);
            }

            @Override
            public void onUi() {
                checkedOffsetX.setValue(proprietes.checkedOffsetX);
            }
        });
        checkedOffsetY = selectValue("checkedOffsetY", new Change() {
            @Override
            public void onChange(float f) {
                proprietes.checkedOffsetY = f;
                style.checkedOffsetY = f;
            }

            @Override
            public void onDelete() {
                proprietes.checkedOffsetY = null;
                style.checkedOffsetY = 0.0f;
            }

            @Override
            public void onStyle() {
                style.checkedOffsetY = toFloat(proprietes.checkedOffsetY);
            }

            @Override
            public void onUi() {
                checkedOffsetY.setValue(proprietes.checkedOffsetY);
            }
        });

    }

    @Override
    public Actor getTestActor() {
        return checkBox;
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
        checkBox.setStyle(style);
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
        String font, //must font
                checkboxOn, checkboxOff, checkboxOnOver, checkboxOver, checkboxOnDisabled, checkboxOffDisabled,
                up, down, over, focused, checked, checkedOver, checkedFocused, disabled, //drawable
                fontColor, downFontColor, overFontColor, checkedFontColor, checkedOverFontColor, disabledFontColor; //color
        Float pressedOffsetX, pressedOffsetY, unpressedOffsetX, unpressedOffsetY, checkedOffsetX, checkedOffsetY;

        public Proprietes() {
        }

        @Override
        public JsonObject toJsonObject(Gson gson) {
            if(font==null || checkboxOn==null || checkboxOff==null) return null;
            return gson.toJsonTree(this).getAsJsonObject();
        }
    }
}
