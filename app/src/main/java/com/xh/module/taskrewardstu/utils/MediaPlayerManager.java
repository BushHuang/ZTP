package com.xh.module.taskrewardstu.utils;

import android.media.MediaPlayer;
import com.xh.logutils.Log;
import java.io.IOException;

public class MediaPlayerManager implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {
    private static final String TAG = MediaPlayerManager.class.getSimpleName();
    private MediaPlayer mMediaPlayer;
    private PreviewObserver mPreviewObserver;
    private String playAudioPath;
    private final Object playingStatusLock = new Object();

    public interface PreviewObserver {
        void onPreviewComplete(String str);

        void onStopByError(String str);
    }

    public MediaPlayerManager(String str, PreviewObserver previewObserver) {
        Log.d(TAG, "MediaPlayerManager: 初始化设置 playAudioPath=" + this.playAudioPath);
        this.playAudioPath = str;
        this.mPreviewObserver = previewObserver;
    }

    public int getCurrentMediaPlayerProgress() {
        int currentPosition;
        try {
            synchronized (this.playingStatusLock) {
                currentPosition = this.mMediaPlayer == null ? 0 : this.mMediaPlayer.getCurrentPosition();
            }
            return currentPosition;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public void initPlayer() {
        synchronized (this.playingStatusLock) {
            stopPlay();
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.mMediaPlayer = mediaPlayer;
            mediaPlayer.setScreenOnWhilePlaying(false);
            this.mMediaPlayer.setOnCompletionListener(this);
            this.mMediaPlayer.setOnErrorListener(this);
            this.mMediaPlayer.setAudioStreamType(3);
            Log.d(TAG, "initPlayer playAudioPath = " + this.playAudioPath);
            try {
                this.mMediaPlayer.setDataSource(this.playAudioPath);
                this.mMediaPlayer.prepare();
                this.mMediaPlayer.setLooping(false);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public boolean isPlaying() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            return mediaPlayer.isPlaying();
        }
        return false;
    }

    public void lambda$onError$1$MediaPlayerManager() {
        PreviewObserver previewObserver = this.mPreviewObserver;
        if (previewObserver != null) {
            previewObserver.onStopByError(this.playAudioPath);
        }
    }

    public void lambda$startPlayer$0$MediaPlayerManager() {
        this.mPreviewObserver.onStopByError(this.playAudioPath);
    }

    @Override
    public void onCompletion(MediaPlayer mediaPlayer) {
        synchronized (this.playingStatusLock) {
            if (this.mPreviewObserver != null) {
                this.mPreviewObserver.onPreviewComplete(this.playAudioPath);
                this.mMediaPlayer.seekTo(0);
            }
        }
    }

    @Override
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        Log.d(TAG, "onError: what=" + i + " extra=" + i2);
        stopPlay();
        ViewHandler.runOnMain(new Runnable() {
            @Override
            public final void run() {
                this.f$0.lambda$onError$1$MediaPlayerManager();
            }
        });
        return false;
    }

    public void pausePlayer() {
        synchronized (this.playingStatusLock) {
            if (this.mMediaPlayer != null) {
                try {
                } catch (IllegalStateException e) {
                    e.printStackTrace();
                    stopPlay();
                }
                if (this.mMediaPlayer.isPlaying()) {
                    this.mMediaPlayer.pause();
                }
            }
        }
    }

    public void resumePlayer() {
        synchronized (this.playingStatusLock) {
            if (this.mMediaPlayer != null) {
                try {
                } catch (IllegalStateException e) {
                    e.printStackTrace();
                    stopPlay();
                }
                if (!this.mMediaPlayer.isPlaying()) {
                    this.mMediaPlayer.start();
                }
            }
        }
    }

    public void setAudioPath(String str) {
        Log.d(TAG, "setAudioPath: 中途设置 playAudioPath=" + this.playAudioPath);
        this.playAudioPath = str;
    }

    public void startPlayer(int i) {
        synchronized (this.playingStatusLock) {
            try {
                this.mMediaPlayer.seekTo(i);
                this.mMediaPlayer.start();
                this.mMediaPlayer.setVolume(1.0f, 1.0f);
            } catch (IllegalStateException e) {
                e.printStackTrace();
                Log.d(TAG, "startPlayer: 播放失败=" + e.getMessage());
                stopPlay();
                ViewHandler.runOnMain(new Runnable() {
                    @Override
                    public final void run() {
                        this.f$0.lambda$startPlayer$0$MediaPlayerManager();
                    }
                });
            }
        }
    }

    public void stopPlay() {
        MediaPlayer mediaPlayer;
        MediaPlayer mediaPlayer2 = this.mMediaPlayer;
        try {
            if (mediaPlayer2 != null) {
                try {
                    mediaPlayer2.stop();
                    this.mMediaPlayer.reset();
                    mediaPlayer = this.mMediaPlayer;
                } catch (IllegalStateException e) {
                    e.printStackTrace();
                    mediaPlayer = this.mMediaPlayer;
                    if (mediaPlayer != null) {
                    }
                }
                if (mediaPlayer != null) {
                    mediaPlayer.release();
                }
            }
        } catch (Throwable th) {
            MediaPlayer mediaPlayer3 = this.mMediaPlayer;
            if (mediaPlayer3 != null) {
                mediaPlayer3.release();
            }
            throw th;
        }
    }
}
