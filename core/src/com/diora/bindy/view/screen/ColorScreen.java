package com.diora.bindy.view.screen;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Array;
import com.diora.core.Game;
import com.diora.core.stage.actor.ButtonImage;
import com.diora.core.view.screens.GameScreen;
import com.diora.bindy.game.utils.TouchDownEvent;
import com.diora.bindy.style.Colors;
import com.diora.bindy.utils.Globale;

import java.io.File;
import java.util.Iterator;

public class ColorScreen extends GameScreen {

    private Table table;
    String nameProject;
    private File colorTmxPath;

    public ColorScreen(Game game, String nameProject) {
        super(game, "color");
        this.nameProject = nameProject;
        this.colorTmxPath = new File(Globale.PROJECTS_PATH+nameProject+"/.data."+nameProject.toLowerCase()+"/skin/color/colors.tmx");
        sc.get(ScrollPane.class, "scroll").fire(new TouchDownEvent());
        table = sc.get(Table.class, "tab");
        sc.addListener("home", () -> game.setScreen(new MenuScreen(game)));
        sc.addListener("refrech", this::refrech);
        sc.get(Label.class,"nameProject").setText(nameProject);
    }

    @Override
    public void show() {
        super.show();
        refrech();
    }

    private void refrech() {
        table.clear();

        TiledMap map = new TmxMapLoader().load(colorTmxPath.getPath());
        Iterator<String> keys = map.getProperties().getKeys();
        Iterator<Object> values = map.getProperties().getValues();
        while (values.hasNext()) {
            Object object = values.next();
            String name = keys.next();
            if (object instanceof com.badlogic.gdx.graphics.Color) {
                ButtonImage button = sc.createActor(ButtonImage.class,"color_cover");
                button.setColor(((Color) object));
                Label labelName = sc.createActor(Label.class,"color_name");
                labelName.setText(name);

                Group group = new Group();
                group.setBounds(0,0,button.getWidth()+20,labelName.getHeight()+button.getHeight()+20);
                group.setTransform(false);
                group.addActor(button);
                group.addActor(labelName);
                table.add(group).size(group.getWidth(),group.getHeight());
                if(table.getChildren().size % 6 == 0)
                    table.row();
            }
        }
        map.dispose();
    }

    @Override
    public void dispose() {
        super.dispose();
    }
}