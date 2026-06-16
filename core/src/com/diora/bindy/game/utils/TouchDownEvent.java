package com.diora.bindy.game.utils;


import com.badlogic.gdx.scenes.scene2d.InputEvent;

public class TouchDownEvent extends InputEvent {

    public TouchDownEvent() {
        setType(Type.touchDown);
    }
}
