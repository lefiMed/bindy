package com.diora.bindy.view.fragment;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Align;
import com.diora.core.view.fragment.Fragment;
import com.diora.bindy.style.Colors;
import com.diora.bindy.style.Fonts;
import com.diora.bindy.style.Style;
import com.diora.bindy.utils.Globale;
import com.diora.bindy.utils.NameCallBack;
import com.diora.bindy.utils.PackUiThread;
import com.diora.bindy.view.screen.SkinScreen;
import com.diora.bindy.view.window.WinName;
import com.diora.bindy.view.window.WinWait;

public class MenuFrag  extends Fragment {

    public MenuFrag(SkinScreen skinScreen, Vector2 under) {
        super(skinScreen, "menu", true);
        group.setPosition(under.x, under.y, Align.topLeft);

    }
}
