package com.diora.bindy.ui;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.diora.core.stage.StageCreator;
import com.diora.core.stage.object.TileActor;

public class TilePropVaue extends TileActor {

    public TilePropVaue(StageCreator stageCreator, MapObject object, String actorId, Group parent) {
        super(stageCreator, object, actorId, parent);
    }

    @Override
    protected void defActor() {
        //isMust
        PropValue propValue = new PropValue(sc,isSelect("must"), getActorName());
        setStyle(propValue);
    }
}
