package com.diora.bindy.view.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.List;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Slider;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Scaling;
import com.diora.core.stage.ActorRef;
import com.diora.core.ui.Skin;
import com.diora.bindy.style.Buttons;
import com.diora.bindy.style.CheckBoxs;
import com.diora.bindy.style.Colors;
import com.diora.bindy.style.Fonts;
import com.diora.bindy.style.ImageButtons;
import com.diora.bindy.style.ImageTextButtons;
import com.diora.bindy.style.Labels;
import com.diora.bindy.style.Lists;
import com.diora.bindy.style.ProgressBars;
import com.diora.bindy.style.ScrollPanes;
import com.diora.bindy.style.SelectBoxs;
import com.diora.bindy.style.Sliders;
import com.diora.bindy.style.SplitPanes;
import com.diora.bindy.style.Style;
import com.diora.bindy.style.TextButtons;
import com.diora.bindy.style.TextFields;
import com.diora.bindy.style.TextTooltips;
import com.diora.bindy.style.Touchpads;
import com.diora.bindy.style.Trees;
import com.diora.bindy.style.Windows;
import com.diora.bindy.ui.TilePropVaue;
import com.diora.bindy.utils.Globale;
import com.diora.bindy.utils.NameCallBack;
import com.diora.bindy.utils.PackUiThread;
import com.diora.bindy.view.fragment.FragLog;
import com.diora.bindy.view.fragment.MenuFrag;
import com.diora.bindy.view.fragment.SelectStyle;
import com.diora.bindy.view.fragment.ShowMsg;
import com.diora.bindy.view.window.WinName;
import com.diora.bindy.view.window.WinWait;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.io.File;

import com.diora.core.Game;
import com.diora.core.view.screens.GameScreen;

public class SkinScreen  extends GameScreen {

    public Gson gson;
    private Label fps,nbr,call;
    private ScrollPane styleView, perviewView;

    public Style currentStyle;

    public Fonts fonts;
    public Colors colors;
    public Labels labels;
    public Buttons buttons;
    public TextButtons textButtons;
    public ImageButtons imageButtons;
    public ImageTextButtons imageTextButtons;
    public Lists lists;
    public Trees trees;
    public CheckBoxs checkBoxs;
    public ProgressBars progressBars;
    public Sliders sliders;
    public ScrollPanes scrollPanes;
    public SplitPanes splitPanes;
    public TextFields textFields;
    public TextTooltips textTooltips;
    public Touchpads touchpads;
    public Windows windows;
    public SelectBoxs selectBoxs;

    public Array<Style> styles;
    public TmxMapLoader  tmxMapLoader;
    public String nameProject;
    private FileHandle skinFile;
    public File fontDir, colorTmxPath, assetDir;
    public Skin skin;
    public TextureAtlas atlas;
    //private TextButton.TextButtonStyle selectedActor, unselectedActor;
    public List<String> listActors, listStyles;
    public float scrollDrawablePercent,scrollFontPercent,scrollColorPercent;
    private TextField actorWidth,actorHeight;
    public Actor testActor;

   // public SelectStyle listStyle;

    public SkinScreen(Game game, String nameProject) {
        super(game, "skin");
        this.nameProject = nameProject;
        this.tmxMapLoader = new TmxMapLoader();
        this.fontDir = new File(Globale.PROJECTS_PATH+nameProject+"/.data."+nameProject.toLowerCase()+"/skin/font");
        this.colorTmxPath = new File(Globale.PROJECTS_PATH+nameProject+"/.data."+nameProject.toLowerCase()+"/skin/color/colors.tmx");
        this.assetDir = new File(Globale.PROJECTS_PATH+nameProject+"/android/assets/");
        this.skinFile = Gdx.files.absolute(assetDir.getAbsolutePath()+"/ui/ui.json");
        this.gson = new GsonBuilder().disableHtmlEscaping().setPrettyPrinting().create();
        sc.addActorDef(new ActorRef.ActorDef("propValue", TilePropVaue.class));
        sc.intiUiMap();
        Globale.fragLog.dispose();
        Globale.fragLog = new FragLog(this);
        //unselectedActor = sc.game.asset.skin.get("unselected_actor", TextButton.TextButtonStyle.class);
        //selectedActor = sc.game.asset.skin.get("selected_actor", TextButton.TextButtonStyle.class);

        styleView = sc.get(ScrollPane.class, "scrollStyle");
        perviewView = sc.get(ScrollPane.class, "scrollView");
        actorWidth = sc.get(TextField.class,"actor_w");
        actorHeight= sc.get(TextField.class,"actor_h");

        Texture backView = new Texture(Gdx.files.internal("ui/texture/grid_back.png"));
        backView.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        backView.setWrap(Texture.TextureWrap.Repeat, Texture.TextureWrap.Repeat);
        Image image = sc.get(Image.class, "backView");
        TextureRegion region = new TextureRegion(backView, 0, 0, image.getWidth(), image.getHeight());

        image.setDrawable(new TextureRegionDrawable(region));
        image.setScaling(Scaling.fit);
       // image.setBounds(perviewView.getX(),perviewView.getY(),perviewView.getWidth(),perviewView.getHeight());
        //sc.stage.addActor(image);
        Slider sliderColor = sc.get(Slider.class, "slider");
        float v  = sliderColor.getValue();
        image.setColor(v,v,v,1);
        sliderColor.addListener(new InputListener(){
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                return true;
            }

            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
            }

            @Override
            public void touchDragged(InputEvent event, float x, float y, int pointer) {
                float v  = sliderColor.getValue();
                image.setColor(v,v,v,1);
            }
        });

        sc.addListener("apply",()->{
            testActor.setWidth(Float.valueOf(actorWidth.getText()));
            testActor.setHeight(Float.valueOf(actorHeight.getText()));
            testActor.setPosition(perviewView.getWidth()/2.0f,perviewView.getHeight()/2.0f,Align.center);
            perviewView.pack();
        });

        sc.addListener("add", () -> new WinName(this, new NameCallBack() {
            @Override
            public String titleName() {
                return "Name New Style";
            }

            @Override
            public String inputName() {
                return currentStyle.nameStyles.isEmpty()?"default":"new_style";
            }

            @Override
            public void onName(String name) {
                currentStyle.addStyle(name);
            }
        }));
        sc.addListener("addAll", () -> new WinName(this, new NameCallBack() {
            @Override
            public String titleName() {
                return "Name New Style To All";
            }

            @Override
            public String inputName() {
                return currentStyle.nameStyles.isEmpty()?"default":"new_style";
            }

            @Override
            public void onName(String name) {
                for (Style style : styles) {
                    if(style instanceof Fonts || style instanceof Colors)
                        continue;
                    style.addStyle(name);
                }
            }
        }));
        sc.addListener("rename", () -> new WinName(this, new NameCallBack() {
            @Override
            public String titleName() {
                return "Rename This Style";
            }

            @Override
            public String inputName() {
                return listStyles.getSelected();
            }

            @Override
            public void onName(String name) {
                currentStyle.renameStyle(listStyles.getSelectedIndex(), name);
            }
        }));
        sc.addListener("dupli", () -> new WinName(this, new NameCallBack() {
            @Override
            public String titleName() {
                return "Name Duplicate Style";
            }

            @Override
            public String inputName() {
                return listStyles.getSelected()+"_dup";
            }

            @Override
            public void onName(String name) {
                currentStyle.duplicateStyle(listStyles.getSelectedIndex(), name);
            }
        }));
        sc.addListener("remove", () ->{
            this.currentStyle.removeStyle(this.listStyles.getSelectedIndex());
            //skinScreen.refrechListStyle();
        });
        sc.addListener("clean", () -> this.currentStyle.clean());

        sc.addListener("skin", this::createSkin);
        sc.addListener("copyfont", this::copyFont);
        sc.addListener("pack", () ->{
            if(!Globale.isUiPacking){
                WinWait winWait = new WinWait(this,null);
                new PackUiThread(nameProject, ()->{
                    createSkin();
                    winWait.hide();
                }).start();
            }
        });


       // listStyle = new SelectStyle(this, sc.getPoint("listPos"));

        //listStyle.group.setVisible(true);

        sc.addListener("home", () -> game.setScreen(new MenuScreen(game)));
        sc.get(Label.class,"projectName").setText(nameProject);

        fps = sc.get(Label.class,"fps");
        nbr = sc.get(Label.class,"nbr");
        call = sc.get(Label.class,"call");

        initStyles();
        /*
        Group gActors = sc.get(Group.class, "gActors");
        for (int i = 0; i < gActors.getChildren().size; i++) {
            final int index = i;
            TextButton textButton = ((TextButton) gActors.getChild(index));
            textButton.setText(styles.get(i).name);
            textButton.addListener(new ClickListener(){
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    setStyleView(styles.get(index));
                    textButton.setStyle(selectedActor);
                }
            });
        }
        */

       // sc.stage.setDebugAll(true);
        sc.addListener("update_skin", ()->{
            game.asset.skin = new Skin(Gdx.files.internal("ui/ui.json"), game.asset.getAtlas("ui"));
        });
        setStyleView(colors);
    }

    public void copyFont(){
        new FileHandle(fontDir).copyTo(new FileHandle(assetDir));
    }

    public void createSkin(){
        try {
            if(skin!=null)
                skin.dispose();
            skin = new Skin(skinFile, atlas);
            ShowMsg.msg("Skin Created successfully");
        }catch (Exception e){
            e.printStackTrace();
            ShowMsg.msg(e.getLocalizedMessage());
        }
    }

    private void createAtlas(){
        FileHandle atlasFile = Gdx.files.absolute(Globale.PROJECTS_PATH+nameProject+"/android/assets/ui/ui.atlas");
        if (atlasFile.exists()) {
            atlas = new TextureAtlas(atlasFile);
        }else {
            ShowMsg.error("No ui atlas found");
        }
    }

    private void initStyles(){
        styles = new Array<>();

        colors = new Colors(this);
        fonts = new Fonts(this);
        labels = new Labels(this);
        buttons = new Buttons(this);
        textButtons = new TextButtons(this);
        textFields = new TextFields(this);
        textTooltips = new TextTooltips(this);
        imageButtons = new ImageButtons(this);
        imageTextButtons = new ImageTextButtons(this);
        lists = new Lists(this);
        scrollPanes = new ScrollPanes(this);
        splitPanes = new SplitPanes(this);
        checkBoxs = new CheckBoxs(this);
        selectBoxs = new SelectBoxs(this);
        progressBars = new ProgressBars(this);
        sliders = new Sliders(this);
        trees = new Trees(this);
        touchpads = new Touchpads(this);
        windows = new Windows(this);

        Array<String> names = new Array<>();
        for (Style style : styles) {
            names.add(style.name);
        }
        listActors = sc.get(List.class, "listActors");
        listStyles = sc.get(List.class, "listStyles");
        listActors.setItems(names);
        listActors.addListener(new ClickListener(){
            @Override
            public void clicked(InputEvent event, float x, float y) {
                setStyleView(styles.get(listActors.getSelectedIndex()));
            }
        });
        listStyles.setAlignment(Align.center);

        listStyles.addListener(new InputListener(){
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                return true;
            }

            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                if(button == 1){
                    String s = listStyles.getItemAt(y);
                    StringSelection stringSelection = new StringSelection(s);
                    Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
                    clipboard.setContents(stringSelection,null);
                    ShowMsg.info(listStyles.getItemAt(y)+" copied to clipboard");
                }
            }
        });
        listStyles.addListener(new ClickListener(){
            @Override
            public void clicked(InputEvent event, float x, float y) {
                currentStyle.setCurrentStyle(listStyles.getSelectedIndex());
            }
        });

        sc.addListener("refrech", ()->{
            fonts.refrech();
            colors.refrech();
            refrechListStyle();
            //listStyle.refrech();
            ShowMsg.msg("refreched successfully");
        });

        sc.addListener("export", this::exportSkinToJason);
        sc.addListener("save", this::exportSkinToJason);
        sc.addListener("import", this::importSkinFromJson);

    }

    @Override
    public void show() {
        super.show();
        //currentStyle = colors;
        createAtlas();
        createSkin();
        importSkinFromJson();
    }

    private void exportSkinToJason(){
        JsonObject allStyles = new JsonObject();
        for (Style style : styles) {
            style.toJson(allStyles);
        }

        String jsonSkin = gson.toJson(allStyles);
        System.out.println(jsonSkin);
        Globale.println(jsonSkin);
        skinFile.writeString(jsonSkin, false);
        ShowMsg.msg("exported to ui json successfully for : "+nameProject);
    }

    private void importSkinFromJson(){
        if(!this.skinFile.exists()){
            JsonObject allStyles = new JsonObject();
            fonts.toJson(allStyles);
            colors.toJson(allStyles);
            String jsonSkin = gson.toJson(allStyles);
            System.out.println(jsonSkin);
            Globale.println(jsonSkin);
            skinFile.writeString(jsonSkin, false);
            ShowMsg.info("create new ui json for : "+nameProject);
        }

        JsonObject allStyles = gson.fromJson(skinFile.reader(),JsonObject.class);
        for (Style style : styles) {
            style.fromJson(allStyles);
        }
        ShowMsg.msg("imported from ui json successfully for : "+nameProject);
        //listStyle.refrech();
        refrechListStyle();
    }

    public void setStyleView(Style style){
        if(currentStyle == style) return;
        currentStyle = style;
        currentStyle.initStyleView();

        //selectActor.setText(style.name);
        styleView.setActor(currentStyle.gStyle);
        perviewView.setActor(currentStyle.gPerview);
        testActor = currentStyle.getTestActor();

       // listStyle.refrech();
        refrechListStyle();
        selectEnd();
    }

    public void refrechListStyle(){
        listStyles.setItems(currentStyle.nameStyles);
        currentStyle.setCurrentStyle(listStyles.getSelectedIndex());
    }
    public void selectEnd(){
        if(!listStyles.getItems().isEmpty()){
            listStyles.setSelectedIndex(listStyles.getItems().size-1);
            currentStyle.setCurrentStyle(listStyles.getSelectedIndex());
        }

    }

    @Override
    public void update(float dt) {
        super.update(dt);
        fps.setText(Gdx.graphics.getFramesPerSecond());
        nbr.setText(sc.stage.getRoot().getChildren().size+sc.screenStage.getRoot().getChildren().size);
        call.setText(game.batch.renderCalls);
    }


    @Override
    public void dispose() {
        super.dispose();
        if(skin!=null)
            skin.dispose();
        for (Style.Propriete style : fonts.styles) {
            Fonts.Proprietes propStyle = ((Fonts.Proprietes) style);
            propStyle.bitmapFont.dispose();
        }
        if(atlas!=null)
            atlas.dispose();
    }
}

