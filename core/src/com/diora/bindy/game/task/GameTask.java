package com.diora.bindy.game.task;

import com.diora.core.Game;
import com.diora.core.android.GameAction;

public class GameTask implements GameAction {

    private Game game;

    public GameTask(Game game) {
        this.game = game;
    }

    @Override
    public void onBackPressed() {

    }

    @Override
    public void onDestroy() {

    }

    @Override
    public void startGameForTow() {

    }

    @Override
    public void reciveMsg(byte[] msg) {

    }

    @Override
    public void reciveInvi(String url) {

    }

    @Override
    public void cancelGame() {

    }

    @Override
    public void onPurchase(String sku, boolean isAcknowledged) {

    }
}
