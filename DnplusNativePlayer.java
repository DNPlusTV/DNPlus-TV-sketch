package com.dnplus.tv;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.media3.common.MediaItem;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.ui.PlayerView;
import java.util.regex.Pattern;

public class MainActivity extends AppCompatActivity {

    private ExoPlayer player;
    private static final String HOST = "http://31.43.191.125:8080";
    private static final String USER = "vip7151790513216";
    private static final String PASS = "8ae600c643bf";
    private static final Pattern ENGLISH_RE = Pattern.compile(
        "\\b(en|eng|english|usa|uk|us/uk|uk/us|hbo\\s*us|sky\\s*uk|abc|cbs|nbc|fox\\s*us|bbc)\\b",
        Pattern.CASE_INSENSITIVE
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        PlayerView playerView = findViewById(R.id.player_view);

        DefaultHttpDataSource.Factory httpFactory = new DefaultHttpDataSource.Factory()
            .setUserAgent("DNPlusTV/1.0")
            .setAllowCrossProtocolRedirects(true)
            .setConnectTimeoutMs(15000)
            .setReadTimeoutMs(20000);

        player = new ExoPlayer.Builder(this)
            .setMediaSourceFactory(new DefaultMediaSourceFactory(httpFactory))
            .build();

        playerView.setPlayer(player);
        playStream(HOST + "/live/" + USER + "/" + PASS + "/1.m3u8");
    }

    public void playStream(String url) {
        player.setMediaItem(MediaItem.fromUri(Uri.parse(url)));
        player.prepare();
        player.play();
    }

    public boolean isEnglish(String text) {
        return text != null && ENGLISH_RE.matcher(text).find();
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (player != null) player.pause();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (player != null) {
            player.release();
            player = null;
        }
    }
}
