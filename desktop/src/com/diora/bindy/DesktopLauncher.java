package com.diora.bindy;

import com.badlogic.gdx.Files;
import com.badlogic.gdx.backends.lwjgl.LwjglApplication;
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration;

public class DesktopLauncher {
	public static void main (String[] arg) {
		LwjglApplicationConfiguration config = new LwjglApplicationConfiguration();
		config.title = "Bindy";
		config.addIcon("ui/texture/desk_icon.png", Files.FileType.Internal);
		config.width = 608;
		config.height = 428;
		new LwjglApplication(new Bindy(), config);
	}
}
