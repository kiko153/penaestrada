package com.passapobrebr;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.ui.PlayerView;

public class StreamActivity extends Activity {

    private ExoPlayer player;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);

        PlayerView view = new PlayerView(this);
        setContentView(view);

        player = new ExoPlayer.Builder(this).build();
        view.setPlayer(player);

        // EXEMPLO: stream de jogo (xCloud / servidor próprio)
        MediaItem item = MediaItem.fromUri(
            "https://SEU_SERVIDOR_STREAM/jogo.m3u8"
        );

        player.setMediaItem(item);
        player.prepare();
        player.play();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if(player != null) player.release();
    }
}