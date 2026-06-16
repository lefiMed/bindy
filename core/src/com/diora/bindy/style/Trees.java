package com.diora.bindy.style;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.List;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.Tree;
import com.badlogic.gdx.scenes.scene2d.utils.BaseDrawable;
import com.diora.bindy.ui.PropValue;
import com.diora.bindy.view.screen.SkinScreen;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import jdk.nashorn.internal.objects.Global;

public class Trees extends Style {

    public Tree<Node, String> tree;
    public Tree.TreeStyle style;
    public Proprietes proprietes;
    private PropValue plus, minus,
            plusOver, minusOver,
            over, selection, background;

    public Trees(SkinScreen skinScreen) {
        super(skinScreen, "tree");
        this.nameClassStyle = Tree.TreeStyle.class.getName();
    }

    @Override
    public void initListener() {
        this.tree = get(Tree.class, "tree_test");
        this.style = tree.getStyle();
        Node number = new Node("int");
        number.add(new Node("1"));
        number.add(new Node("2"));
        number.add(new Node("3"));
        Node chararcter = new Node("char");
        tree.add(number);
        tree.add(chararcter);

        plus = selectDrawable("plus", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.plus = name;
                style.plus = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.plus = null;
                style.plus = new BaseDrawable();
            }

            @Override
            public void onStyle() {
                if(proprietes.plus == null){
                    style.plus = new BaseDrawable();
                    return;
                }
                style.plus = getDrawable(proprietes.plus);
            }

            @Override
            public void onUi() {
                plus.setText(proprietes.plus);
            }
        });
        minus = selectDrawable("minus", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.minus = name;
                style.minus = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.minus = null;
                style.minus = new BaseDrawable();
            }

            @Override
            public void onStyle() {
                if(proprietes.minus == null){
                    style.minus = new BaseDrawable();
                    return;
                }
                style.minus = getDrawable(proprietes.minus);
            }

            @Override
            public void onUi() {
                minus.setText(proprietes.minus);
            }
        });
        plusOver = selectDrawable("plusOver", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.plusOver = name;
                style.plusOver = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.plusOver = null;
                style.plusOver = new BaseDrawable();
            }

            @Override
            public void onStyle() {
                style.plusOver = getDrawable(proprietes.plusOver);
            }

            @Override
            public void onUi() {
                plusOver.setText(proprietes.plusOver);
            }
        });
        minusOver = selectDrawable("minusOver", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.minusOver = name;
                style.minusOver = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.minusOver = null;
                style.minusOver = new BaseDrawable();
            }

            @Override
            public void onStyle() {
                style.minusOver = getDrawable(proprietes.minusOver);
            }

            @Override
            public void onUi() {
                minusOver.setText(proprietes.minusOver);
            }
        });
        selection = selectDrawable("selection", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.selection = name;
                style.selection = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.selection = null;
                style.selection = new BaseDrawable();
            }

            @Override
            public void onStyle() {
                style.selection = getDrawable(proprietes.selection);
            }

            @Override
            public void onUi() {
                selection.setText(proprietes.selection);
            }
        });
        over = selectDrawable("over", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.over = name;
                style.over = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.over = null;
                style.over = null;
            }

            @Override
            public void onStyle() {
                style.over = getDrawable(proprietes.over);
            }

            @Override
            public void onUi() {
                over.setText(proprietes.over);
            }
        });
        background = selectDrawable("background", new Action() {
            @Override
            public void onSet(String name) {
                proprietes.background = name;
                style.background = getDrawable(name);
            }

            @Override
            public void onDelete() {
                proprietes.background = null;
                style.background = null;
            }

            @Override
            public void onStyle() {
                style.background = getDrawable(proprietes.background);
            }

            @Override
            public void onUi() {
                background.setText(proprietes.background);
            }
        });

    }

    @Override
    public Actor getTestActor() {
        return tree;
    }

    @Override
    public void refrech() {

    }

    @Override
    public void onProprieteChange() {
        proprietes = (Proprietes) proprieteStyle;
    }

    @Override
    public void testStyle() {
        tree.setStyle(style);
    }

    @Override
    public Propriete createProp() {
        return new Proprietes();
    }

    @Override
    public Propriete createProp(JsonObject jsonObject) {
        return skinScreen.gson.fromJson(jsonObject, Proprietes.class);
    }

    public class Proprietes extends Propriete {

        public String plus, minus,
                plusOver, minusOver,
                over, selection, background;

        @Override
        public JsonObject toJsonObject(Gson gson) {
            if (minus == null || plus == null)
                return null;
            return gson.toJsonTree(this).getAsJsonObject();
        }

    }


    class Node extends Tree.Node<Node, String, TextButton> {
        Node (String text) {
            super(new TextButton(text, sc.game.asset.skin));
            setValue(text);
        }
    }
}
