package com.diora.bindy.ui;

import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.diora.core.stage.StageCreator;

public class PropValue extends Group {

    private TextButton value;

    public PropValue(StageCreator sc, boolean isMust, String name) {
        Label  nameProp = sc.createActor(Label.class,"nameProp","name_"+name,sc.uiMap);
        nameProp.setText(name+" :");
        value = sc.createActor(TextButton.class,isMust?"valuePropMust":"valuePropOptional","value_"+name,sc.uiMap);
        addActor(nameProp);
        addActor(value);
    }

    public void setText(String txt){
        value.setText(txt);
    }
}
