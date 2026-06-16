package com.diora.bindy.style;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.diora.bindy.ui.PropValue;
import com.diora.bindy.view.screen.SkinScreen;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.io.File;

public class Fonts extends Style {

    public Label label;
    public Proprietes proprietes;

    public PropValue file;

    public Fonts(SkinScreen skinScreen) {
        super(skinScreen, "font");
        this.nameClassStyle = BitmapFont.class.getName();
        //refrech();
    }

    @Override
    public void initListener() {
        this.label = get(Label.class,"label_test");
        file = get(PropValue.class,"file");
    }

    @Override
    public Actor getTestActor() {
        return label;
    }

    @Override
    public void refrech() {
        clearStyle();
        File[] listOfFont = skinScreen.fontDir.listFiles((file, s) -> s.endsWith(".fnt"));
        if(listOfFont == null) return;
        for (File file : listOfFont) {
            BitmapFont bitmapFont = new BitmapFont(new FileHandle(file.getPath()));
            String name =  new FileHandle(file).nameWithoutExtension();
            nameStyles.add(name);
            Gdx.app.log("font ",name);
            styles.add(new Proprietes(file.getName(), bitmapFont));
        }
    }

    @Override
    public void onProprieteChange() {
        proprietes = ((Proprietes) proprieteStyle);
    }

    public void testStyle() {
        label.setStyle(proprietes.style());
        file.setText(proprietes.file);
    }

    @Override
    public Propriete createProp() {
        return new Proprietes();
    }

    @Override
    public Propriete createProp(JsonObject jsonObject) {
        return new Proprietes(jsonObject);
    }


    public class Proprietes extends Propriete {

        String file;
        public BitmapFont bitmapFont;

        public Proprietes() {
        }

        public Proprietes(String file, BitmapFont bitmapFont) {
            this.file = file;
            this.bitmapFont = bitmapFont;
        }

        public Proprietes(JsonObject jsonObject) {
            if(jsonObject.has("file")) {
                this.file = jsonObject.get("file").getAsString();
                FileHandle fileHandle;
                try {
                    fileHandle = new FileHandle(new File(skinScreen.fontDir, file));
                    this.bitmapFont = new BitmapFont(fileHandle);
                }catch (GdxRuntimeException e){
                    this.file = "FixIt_fileNotFoud";
                    this.bitmapFont = sc.getUtils().bitmapFont;
                }
            }
        }

        @Override
        public JsonObject toJsonObject(Gson gson) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("file", file);
            return jsonObject;
        }

        public Label.LabelStyle style(){
            Label.LabelStyle newStyle = new Label.LabelStyle();
            newStyle.font = bitmapFont;
            newStyle.fontColor = label.getStyle().fontColor;
            newStyle.background = label.getStyle().background;
            return newStyle;
        }
    }
}
