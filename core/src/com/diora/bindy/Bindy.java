package com.diora.bindy;

import com.badlogic.gdx.Gdx;
import com.diora.core.Game;
import com.diora.core.tool.Time;
import com.diora.bindy.game.utils.Loader;
import com.diora.bindy.game.task.GameTask;
import com.diora.bindy.view.screen.LoadingScreen;



public class Bindy  extends Game {

	Time time = new Time();

	public void load() {
		Gdx.app.log("game","load");
		super.load(new Loader(), new GameTask(this), "Body_pef_diora", 60.0f);
	}

	@Override
	public void create() {
		time.of("on create");
		super.create();
		screen = new LoadingScreen(this);
		time.of("end create");
	}

	@Override
	public void dispose() {
		super.dispose();
	}
}
