package com.diora.bindy.world;

import com.badlogic.gdx.physics.box2d.Contact;
import com.diora.bindy.game.utils.Final;

import com.diora.core.world.WorldContactListener;

public class WorldListener extends WorldContactListener {

    @Override
    public void beginContact(Contact contact) {
        super.beginContact(contact);
        switch (mask) {

        }
    }
}
