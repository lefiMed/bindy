package com.diora.bindy.view.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Array;

import com.diora.core.Game;
import com.diora.core.view.screens.GameScreen;
import com.diora.core.stage.actor.ButtonImage;
import com.diora.bindy.game.utils.TouchDownEvent;
import com.diora.bindy.utils.Globale;
import com.diora.bindy.view.fragment.ShowMsg;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;

public class DrawableScreen extends GameScreen {

    private Table table;
    private Label label;
    private TextureAtlas atlas;
    String nameProject;

    public DrawableScreen(Game game, String nameProject) {
        super(game, "drawable");
        this.nameProject = nameProject;
        sc.get(ScrollPane.class, "scroll").fire(new TouchDownEvent());
        table = sc.get(Table.class,"tab");
        label = sc.get(Label.class,"atlas");
        sc.addListener("home", () -> game.setScreen(new MenuScreen(game)));
        sc.addListener("refrech", this::refrech);
        sc.addListener("spriteatlas", this::showSprite);
        sc.addListener("uiatlas", this::showUi);
        sc.get(Label.class,"nameProject").setText(nameProject);
    }

    private void showUi(){
        createAtlas("ui.atlas");
    }

    private void showSprite(){
        createAtlas("sprite.atlas");
    }

    @Override
    public void show() {
        super.show();
        createAtlas("ui.atlas");
    }

    private void createAtlas(String name){
        FileHandle atlasFile = Gdx.files.absolute(Globale.PROJECTS_PATH+nameProject+"/android/assets/ui/"+name);
        if (atlasFile.exists()) {
            if(atlas!=null){
                atlas.dispose();
            }
            atlas = new TextureAtlas(atlasFile);
        }else {
            ShowMsg.error("No ui atlas found");
        }
        refrech();
    }

    private void refrech (){
        table.clear();
        if(atlas!=null) {
            Array<TextureAtlas.AtlasRegion> regions = atlas.getRegions();
            for (int i = 0; i < regions.size; i++) {
                ButtonImage button = sc.createActor(ButtonImage.class, "drawable_cover");
                button.setRegion(regions.get(i));
                Label name = sc.createActor(Label.class, "drawable_name");
                String nameRegion = regions.get(i).name;
                name.setText(nameRegion);
                Table groupe = new Table();
                groupe.addListener(new ClickListener(){
                    @Override
                    public void clicked(InputEvent event, float x, float y) {
                        StringSelection stringSelection = new StringSelection(nameRegion);
                        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
                        clipboard.setContents(stringSelection,null);
                        ShowMsg.info(nameRegion+" copied to clipboard");
                    }
                });
                groupe.setSize(button.getWidth(), button.getHeight());
                groupe.add(button).size(button.getWidth(), button.getHeight());
                groupe.row();
                groupe.add(name).size(name.getWidth(), name.getHeight());
                table.add(groupe).size(groupe.getWidth(), groupe.getHeight()).pad(20);
                if ((i + 1) % 6 == 0) table.row();
            }
        }else {
            Label label = new Label("No Drawable",sc.game.asset.skin);
            label.setFontScale(2);
            table.add(label);
        }
    }

    @Override
    public void dispose() {
        super.dispose();
        if(atlas!=null)
            atlas.dispose();
    }
}
