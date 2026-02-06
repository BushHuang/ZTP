package com.xh.module.taskrewardstu.utils;

import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ImageView;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.http.response.BarrierResult;
import com.xh.module.taskrewardstu.utils.MediaPlayerManager;
import com.xh.response.libcommon.helper.ToastHelper;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0006\u0010\u001a\u001a\u00020\u0015J\u0018\u0010\u001b\u001a\u00020\u00152\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001c\u001a\u00020\rR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/xh/module/taskrewardstu/utils/AudioPlayerAnimHelper;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "()V", "audioPlayAnim", "Landroid/graphics/drawable/AnimationDrawable;", "getAudioPlayAnim", "()Landroid/graphics/drawable/AnimationDrawable;", "setAudioPlayAnim", "(Landroid/graphics/drawable/AnimationDrawable;)V", "barrierResult", "Lcom/xh/module/taskrewardstu/http/response/BarrierResult;", "lastPlayData", "Lkotlin/Pair;", "Landroid/widget/ImageView;", "getLastPlayData", "()Lkotlin/Pair;", "setLastPlayData", "(Lkotlin/Pair;)V", "mediaPlayerManager", "Lcom/xh/module/taskrewardstu/utils/MediaPlayerManager;", "onDestroy", "", "owner", "Landroidx/lifecycle/LifecycleOwner;", "onPause", "onResume", "releasePlayer", "startPlayAudio", "view", "PlayStatus", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AudioPlayerAnimHelper implements DefaultLifecycleObserver {
    private AnimationDrawable audioPlayAnim;
    private BarrierResult barrierResult;
    private Pair<BarrierResult, ? extends ImageView> lastPlayData;
    private MediaPlayerManager mediaPlayerManager;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/xh/module/taskrewardstu/utils/AudioPlayerAnimHelper$PlayStatus;", "", "i", "", "(Ljava/lang/String;II)V", "NORMAL", "PLAYING", "PAUSE", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public enum PlayStatus {
        NORMAL(0),
        PLAYING(1),
        PAUSE(2);

        PlayStatus(int i) {
        }
    }

    public final AnimationDrawable getAudioPlayAnim() {
        return this.audioPlayAnim;
    }

    public final Pair<BarrierResult, ImageView> getLastPlayData() {
        return this.lastPlayData;
    }

    @Override
    public void onCreate(LifecycleOwner lifecycleOwner) {
        DefaultLifecycleObserver.CC.$default$onCreate(this, lifecycleOwner);
    }

    @Override
    public void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        DefaultLifecycleObserver.CC.$default$onDestroy(this, owner);
        releasePlayer();
    }

    @Override
    public void onPause(LifecycleOwner owner) {
        MediaPlayerManager mediaPlayerManager;
        Intrinsics.checkNotNullParameter(owner, "owner");
        DefaultLifecycleObserver.CC.$default$onPause(this, owner);
        MediaPlayerManager mediaPlayerManager2 = this.mediaPlayerManager;
        boolean z = false;
        if (mediaPlayerManager2 != null && mediaPlayerManager2.isPlaying()) {
            z = true;
        }
        if (!z || (mediaPlayerManager = this.mediaPlayerManager) == null) {
            return;
        }
        mediaPlayerManager.pausePlayer();
    }

    @Override
    public void onResume(LifecycleOwner owner) {
        MediaPlayerManager mediaPlayerManager;
        Intrinsics.checkNotNullParameter(owner, "owner");
        DefaultLifecycleObserver.CC.$default$onResume(this, owner);
        BarrierResult barrierResult = this.barrierResult;
        if ((barrierResult == null ? 0 : barrierResult.getPlayStatus()) != PlayStatus.PLAYING.ordinal() || (mediaPlayerManager = this.mediaPlayerManager) == null) {
            return;
        }
        mediaPlayerManager.resumePlayer();
    }

    @Override
    public void onStart(LifecycleOwner lifecycleOwner) {
        DefaultLifecycleObserver.CC.$default$onStart(this, lifecycleOwner);
    }

    @Override
    public void onStop(LifecycleOwner lifecycleOwner) {
        DefaultLifecycleObserver.CC.$default$onStop(this, lifecycleOwner);
    }

    public final void releasePlayer() {
        MediaPlayerManager mediaPlayerManager = this.mediaPlayerManager;
        if (mediaPlayerManager != null) {
            mediaPlayerManager.stopPlay();
        }
        this.mediaPlayerManager = null;
    }

    public final void setAudioPlayAnim(AnimationDrawable animationDrawable) {
        this.audioPlayAnim = animationDrawable;
    }

    public final void setLastPlayData(Pair<BarrierResult, ? extends ImageView> pair) {
        this.lastPlayData = pair;
    }

    public final void startPlayAudio(final BarrierResult barrierResult, ImageView view) {
        ImageView second;
        Intrinsics.checkNotNullParameter(view, "view");
        this.barrierResult = barrierResult;
        Integer numValueOf = barrierResult == null ? null : Integer.valueOf(barrierResult.getPlayStatus());
        String url = barrierResult == null ? null : barrierResult.getUrl();
        int iOrdinal = PlayStatus.NORMAL.ordinal();
        if (numValueOf != null && numValueOf.intValue() == iOrdinal) {
            Pair<BarrierResult, ? extends ImageView> pair = this.lastPlayData;
            BarrierResult first = pair == null ? null : pair.getFirst();
            if (first != null) {
                first.setPlayStatus(PlayStatus.NORMAL.ordinal());
            }
            Pair<BarrierResult, ? extends ImageView> pair2 = this.lastPlayData;
            if (pair2 != null && (second = pair2.getSecond()) != null) {
                second.setImageResource(R.drawable.taskrewardstu_audio_play_anim);
            }
            AnimationDrawable animationDrawable = this.audioPlayAnim;
            if (animationDrawable != null) {
                animationDrawable.selectDrawable(0);
            }
            AnimationDrawable animationDrawable2 = this.audioPlayAnim;
            if (animationDrawable2 != null) {
                animationDrawable2.stop();
            }
            barrierResult.setPlayStatus(PlayStatus.PLAYING.ordinal());
            Drawable drawable = view.getDrawable();
            if (drawable == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
            }
            this.audioPlayAnim = (AnimationDrawable) drawable;
            if (!(url != null && StringsKt.startsWith$default(url, "http", false, 2, (Object) null))) {
                if (!(url != null && StringsKt.startsWith$default(url, "https", false, 2, (Object) null))) {
                    ToastHelper.showToast$default("音频不存在...", false, 2, null);
                    return;
                }
            }
            if (this.mediaPlayerManager == null) {
                this.mediaPlayerManager = new MediaPlayerManager(url, new MediaPlayerManager.PreviewObserver() {
                    @Override
                    public void onPreviewComplete(String playAudioPath) {
                        Log.d("startPlayAudio", "onPreviewComplete: ");
                        barrierResult.setPlayStatus(PlayStatus.NORMAL.ordinal());
                        AnimationDrawable audioPlayAnim = this.getAudioPlayAnim();
                        if (audioPlayAnim != null) {
                            audioPlayAnim.selectDrawable(0);
                        }
                        AnimationDrawable audioPlayAnim2 = this.getAudioPlayAnim();
                        if (audioPlayAnim2 == null) {
                            return;
                        }
                        audioPlayAnim2.stop();
                    }

                    @Override
                    public void onStopByError(String playAudioPath) {
                        Log.d("startPlayAudio", "onStopByError: ");
                        ToastHelper.showToast$default("播放失败", false, 2, null);
                        barrierResult.setPlayStatus(PlayStatus.NORMAL.ordinal());
                        AnimationDrawable audioPlayAnim = this.getAudioPlayAnim();
                        if (audioPlayAnim != null) {
                            audioPlayAnim.selectDrawable(0);
                        }
                        AnimationDrawable audioPlayAnim2 = this.getAudioPlayAnim();
                        if (audioPlayAnim2 == null) {
                            return;
                        }
                        audioPlayAnim2.stop();
                    }
                });
            }
            MediaPlayerManager mediaPlayerManager = this.mediaPlayerManager;
            if (mediaPlayerManager != null) {
                mediaPlayerManager.setAudioPath(url);
            }
            MediaPlayerManager mediaPlayerManager2 = this.mediaPlayerManager;
            if (mediaPlayerManager2 != null) {
                mediaPlayerManager2.initPlayer();
            }
            MediaPlayerManager mediaPlayerManager3 = this.mediaPlayerManager;
            if (mediaPlayerManager3 != null) {
                mediaPlayerManager3.startPlayer(0);
            }
            AnimationDrawable animationDrawable3 = this.audioPlayAnim;
            if (animationDrawable3 != null) {
                animationDrawable3.start();
            }
        } else {
            int iOrdinal2 = PlayStatus.PLAYING.ordinal();
            if (numValueOf != null && numValueOf.intValue() == iOrdinal2) {
                AnimationDrawable animationDrawable4 = this.audioPlayAnim;
                if (animationDrawable4 != null) {
                    animationDrawable4.stop();
                }
                AnimationDrawable animationDrawable5 = this.audioPlayAnim;
                if (animationDrawable5 != null) {
                    animationDrawable5.selectDrawable(0);
                }
                view.setImageResource(R.mipmap.taskrewardstu_ic_32_voice_zan);
                barrierResult.setPlayStatus(PlayStatus.PAUSE.ordinal());
                MediaPlayerManager mediaPlayerManager4 = this.mediaPlayerManager;
                if (mediaPlayerManager4 != null) {
                    mediaPlayerManager4.pausePlayer();
                }
            } else {
                int iOrdinal3 = PlayStatus.PAUSE.ordinal();
                if (numValueOf != null && numValueOf.intValue() == iOrdinal3) {
                    view.setImageResource(R.drawable.taskrewardstu_audio_play_anim);
                    Drawable drawable2 = view.getDrawable();
                    if (drawable2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
                    }
                    AnimationDrawable animationDrawable6 = (AnimationDrawable) drawable2;
                    this.audioPlayAnim = animationDrawable6;
                    if (animationDrawable6 != null) {
                        animationDrawable6.selectDrawable(0);
                    }
                    AnimationDrawable animationDrawable7 = this.audioPlayAnim;
                    if (animationDrawable7 != null) {
                        animationDrawable7.start();
                    }
                    barrierResult.setPlayStatus(PlayStatus.PLAYING.ordinal());
                    MediaPlayerManager mediaPlayerManager5 = this.mediaPlayerManager;
                    if (mediaPlayerManager5 != null) {
                        mediaPlayerManager5.resumePlayer();
                    }
                }
            }
        }
        this.lastPlayData = new Pair<>(barrierResult, view);
    }
}
