package com.diora.bindy.view.fragment;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.diora.core.view.fragment.Fragment;
import com.diora.core.view.screens.GameScreen;

public class FragLog extends Fragment {

    private Label logLabel;
    private ScrollPane scrollPane;
    private boolean isHiding = true;

    public FragLog(GameScreen gameScreen) {
        super(gameScreen, "frag_log", false);
        hide();
        logLabel = get(Label.class,"log");
        scrollPane = get(ScrollPane.class,"scroll");
        addListener("close", ()->{
            if(isHiding) {
               show();
            } else {
                hide();
            }
        });

        addListener("clean", ()->{
            logLabel.setText("");
        });
    }

    private void hide(){
        group.setPosition(0,-group.getHeight()+8.0f);
        isHiding = true;
    }

    private void show(){
        group.setPosition(0, 0);
        isHiding = false;
    }

    public void print(String s){
        String log  = logLabel.getText().toString().concat(s);
        logLabel.setText(log);
        Gdx.app.postRunnable(()->{
            scrollPane.setScrollPercentY(1.0f);
            scrollPane.updateVisualScroll();
        });
    }
    public void println(String s){
        print("\n"+s);
    }
}
