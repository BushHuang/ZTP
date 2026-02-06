package com.befovy.fijkplayer;

import android.view.KeyEvent;

public class FijkVolume {

    public interface CanListenVolumeKey {
        void setVolumeKeyListener(VolumeKeyListener volumeKeyListener);
    }

    public interface VolumeKeyListener {
        boolean onVolumeKeyDown(int i, KeyEvent keyEvent);
    }
}
