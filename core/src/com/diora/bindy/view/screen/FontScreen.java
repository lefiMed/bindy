package com.diora.bindy.view.screen;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Array;
import com.diora.core.Game;
import com.diora.core.view.screens.GameScreen;
import com.diora.bindy.game.utils.TouchDownEvent;
import com.diora.bindy.utils.Globale;

import java.io.File;

public class FontScreen extends GameScreen {

    private Table table;
    String nameProject;
    Array<BitmapFont> bitmapFonts;
    private File fontDir;

    public FontScreen(Game game, String nameProject) {
        super(game, "font");
        this.nameProject = nameProject;
        this.fontDir = new File(Globale.PROJECTS_PATH+nameProject+"/.data."+nameProject.toLowerCase()+"/skin/font");
        bitmapFonts = new Array<>();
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
        File[] listOfFont = fontDir.listFiles((file, s) -> s.endsWith(".fnt"));
        if (listOfFont == null) return;
        for (File file : listOfFont) {
            BitmapFont bitmapFont = new BitmapFont(new FileHandle(file.getPath()));
            bitmapFonts.add(bitmapFont);
            String name = file.getName();

            Label labelName = sc.createActor(Label.class, "font_name");
            labelName.setText(name);
            Label label = sc.createActor(Label.class, "font_cover");
            Label.LabelStyle newStyle = new Label.LabelStyle();
            newStyle.font = bitmapFont;
            newStyle.fontColor = label.getStyle().fontColor;
            newStyle.background = label.getStyle().background;
            label.setStyle(newStyle);

            Group group = new Group();
            group.setBounds(0,0,label.getWidth(),labelName.getHeight()+label.getHeight()+20);
            group.setTransform(false);
            group.addActor(label);
            group.addActor(labelName);
            table.add(group).size(group.getWidth(),group.getHeight());
            table.row();
        }
    }

    @Override
    public void dispose() {
        super.dispose();
        for (BitmapFont bitmapFont : bitmapFonts) {
            bitmapFont.dispose();
        }
    }
}