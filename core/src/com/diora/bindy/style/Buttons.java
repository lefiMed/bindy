package com.diora.bindy.style;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.diora.bindy.ui.PropValue;
import com.diora.bindy.view.screen.SkinScreen;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import com.diora.core.stage.actor.ChangeValue;

public class Buttons extends Style {

    public Button button;
    private Proprietes proprietes;
    private Button.ButtonStyle style;
    private PropValue up, down, over, focused, checked, checkedOver, checkedFocused, disabled;
    private ChangeValue pressedOffsetX, pressedOffsetY, unpressedOffsetX, unpressedOffsetY, checkedOffsetX, checkedOffsetY;

    public Buttons(SkinScreen skinScreen) {
        super(skinScreen, "button");
        this.nameClassStyle = Button.ButtonStyle.class.getName();
    }

    @Override
    public void initListener() {
        button = get(Button.class,"button_test");
        style = button.getStyle();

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
                proprietes.pressedOffsetX = f == 0.0f ? null : f;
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
                proprietes.pressedOffsetY = f == 0.0f ? null : f;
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
                proprietes.unpressedOffsetX = f == 0.0f ? null : f;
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
                proprietes.unpressedOffsetY = f == 0.0f ? null : f;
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
                proprietes.checkedOffsetX = f == 0.0f ? null : f;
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
                proprietes.checkedOffsetY = f == 0.0f ? null : f;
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
        return button;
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
        button.setStyle(style);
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
        String  up, down, over, focused, checked, checkedOver, checkedFocused, disabled;
        Float pressedOffsetX, pressedOffsetY, unpressedOffsetX, unpressedOffsetY, checkedOffsetX, checkedOffsetY;

        public Proprietes() {
        }

        @Override
        public JsonObject toJsonObject(Gson gson) {
            return gson.toJsonTree(this).getAsJsonObject();
        }
    }
}
