package com.befovy.fijkplayer;

import android.app.Activity;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.WindowManager;
import com.befovy.fijkplayer.FijkVolume;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import io.flutter.view.TextureRegistry;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

public class FijkPlugin implements MethodChannel.MethodCallHandler, FlutterPlugin, ActivityAware, FijkEngine, FijkVolume.VolumeKeyListener, AudioManager.OnAudioFocusChangeListener {
    private static final int ALWAYS_SHOW_UI = 3;
    private static final int NEVER_SHOW_UI = 2;
    private static final int NO_UI_IF_PLAYABLE = 0;
    private static final int NO_UI_IF_PLAYING = 1;
    private WeakReference<Activity> mActivity;
    private Object mAudioFocusRequest;
    private FlutterPlugin.FlutterPluginBinding mBinding;
    private WeakReference<Context> mContext;
    private EventChannel mEventChannel;
    private PluginRegistry.Registrar mRegistrar;
    private final SparseArray<FijkPlayer> fijkPlayers = new SparseArray<>();
    private final QueuingEventSink mEventSink = new QueuingEventSink();
    private int playableCnt = 0;
    private int playingCnt = 0;
    private int volumeUIMode = 3;
    private float volStep = 0.0625f;
    private boolean eventListening = false;
    private boolean mAudioFocusRequested = false;

    private void abandonAudioFocus() {
        AudioManager audioManager = audioManager();
        if (audioManager == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Object obj = this.mAudioFocusRequest;
            if (obj != null) {
                audioManager.abandonAudioFocusRequest((AudioFocusRequest) obj);
                this.mAudioFocusRequest = null;
            }
        } else {
            audioManager.abandonAudioFocus(this);
        }
        this.mAudioFocusRequested = false;
    }

    private Activity activity() {
        PluginRegistry.Registrar registrar = this.mRegistrar;
        if (registrar != null) {
            return registrar.activity();
        }
        WeakReference<Activity> weakReference = this.mActivity;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private AudioManager audioManager() {
        Context context = context();
        if (context != null) {
            return (AudioManager) context.getSystemService("audio");
        }
        Log.e("FIJKPLAYER", "context null, can't get AudioManager");
        return null;
    }

    private float getScreenBrightness() {
        Activity activity = activity();
        if (activity == null || activity.getWindow() == null) {
            return 0.0f;
        }
        float f = activity.getWindow().getAttributes().screenBrightness;
        if (f >= 0.0f) {
            return f;
        }
        Context context = context();
        Log.w("FIJKPLAYER", "window attribute brightness less than 0");
        if (context == null) {
            return f;
        }
        try {
            return Settings.System.getInt(context.getContentResolver(), "screen_brightness") / 255.0f;
        } catch (Settings.SettingNotFoundException unused) {
            Log.e("FIJKPLAYER", "System brightness settings not found");
            return 1.0f;
        }
    }

    private int getVolumeChangeFlag() {
        int i = this.volumeUIMode;
        if (i == 3) {
            return 1;
        }
        if (i == 1 && this.playingCnt == 0) {
            return 1;
        }
        return (this.volumeUIMode == 0 && this.playableCnt == 0) ? 1 : 0;
    }

    private void init(BinaryMessenger binaryMessenger) {
        EventChannel eventChannel = this.mEventChannel;
        if (eventChannel != null) {
            eventChannel.setStreamHandler(null);
            this.mEventSink.setDelegate(null);
        }
        EventChannel eventChannel2 = new EventChannel(binaryMessenger, "befovy.com/fijk/event");
        this.mEventChannel = eventChannel2;
        eventChannel2.setStreamHandler(new EventChannel.StreamHandler() {
            @Override
            public void onCancel(Object obj) {
                FijkPlugin.this.mEventSink.setDelegate(null);
            }

            @Override
            public void onListen(Object obj, EventChannel.EventSink eventSink) {
                FijkPlugin.this.mEventSink.setDelegate(eventSink);
            }
        });
        if (audioManager() != null) {
            this.volStep = Math.max(1.0f / r3.getStreamMaxVolume(3), this.volStep);
        }
    }

    private void initWithBinding(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.mBinding = flutterPluginBinding;
        this.mContext = new WeakReference<>(flutterPluginBinding.getApplicationContext());
        init(flutterPluginBinding.getBinaryMessenger());
    }

    private void initWithRegistrar(PluginRegistry.Registrar registrar) {
        this.mRegistrar = registrar;
        this.mContext = new WeakReference<>(registrar.activeContext());
        init(registrar.messenger());
    }

    private boolean isScreenKeptOn() {
        Activity activity = activity();
        return (activity == null || activity.getWindow() == null || (activity.getWindow().getAttributes().flags & 128) == 0) ? false : true;
    }

    public static void registerWith(PluginRegistry.Registrar registrar) {
        MethodChannel methodChannel = new MethodChannel(registrar.messenger(), "befovy.com/fijk");
        FijkPlugin fijkPlugin = new FijkPlugin();
        fijkPlugin.initWithRegistrar(registrar);
        methodChannel.setMethodCallHandler(fijkPlugin);
        FijkPlayer fijkPlayer = new FijkPlayer(fijkPlugin, true);
        fijkPlayer.setupSurface();
        fijkPlayer.release();
    }

    private void requestAudioFocus() {
        AudioManager audioManager = audioManager();
        if (audioManager == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build()).setAcceptsDelayedFocusGain(true).setOnAudioFocusChangeListener(this).build();
            this.mAudioFocusRequest = audioFocusRequestBuild;
            audioManager.requestAudioFocus(audioFocusRequestBuild);
        } else {
            audioManager.requestAudioFocus(this, 3, 1);
        }
        this.mAudioFocusRequested = true;
    }

    private void sendVolumeEvent() {
        if (this.eventListening) {
            boolean z = (getVolumeChangeFlag() & 1) > 0;
            HashMap map = new HashMap();
            map.put("event", "volume");
            map.put("sui", Boolean.valueOf(z));
            map.put("vol", Float.valueOf(systemVolume()));
            this.mEventSink.success(map);
        }
    }

    private void setScreenBrightness(float f) {
        Activity activity = activity();
        if (activity == null || activity.getWindow() == null) {
            return;
        }
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.screenBrightness = f;
        activity.getWindow().setAttributes(attributes);
    }

    private float setSystemVolume(float f) {
        int volumeChangeFlag = getVolumeChangeFlag();
        AudioManager audioManager = audioManager();
        if (audioManager == null) {
            return f;
        }
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        float f2 = streamMaxVolume;
        int iMax = Math.max(Math.min((int) (f * f2), streamMaxVolume), 0);
        audioManager.setStreamVolume(3, iMax, volumeChangeFlag);
        sendVolumeEvent();
        return iMax / f2;
    }

    private float systemVolume() {
        if (audioManager() == null) {
            return 0.0f;
        }
        return r0.getStreamVolume(3) / r0.getStreamMaxVolume(3);
    }

    private float volumeDown(float f) {
        return setSystemVolume(systemVolume() - f);
    }

    private float volumeMute() {
        setSystemVolume(0.0f);
        return 0.0f;
    }

    private float volumeUp(float f) {
        return setSystemVolume(systemVolume() + f);
    }

    @Override
    public void audioFocus(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("audioFocus ");
        sb.append(z ? "request" : "release");
        sb.append(" state:");
        sb.append(this.mAudioFocusRequested);
        Log.i("FIJKPLAYER", sb.toString());
        if (z && !this.mAudioFocusRequested) {
            requestAudioFocus();
        } else if (this.mAudioFocusRequested) {
            abandonAudioFocus();
        }
    }

    @Override
    public Context context() {
        WeakReference<Context> weakReference = this.mContext;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override
    public TextureRegistry.SurfaceTextureEntry createSurfaceEntry() {
        FlutterPlugin.FlutterPluginBinding flutterPluginBinding = this.mBinding;
        if (flutterPluginBinding != null) {
            return flutterPluginBinding.getTextureRegistry().createSurfaceTexture();
        }
        PluginRegistry.Registrar registrar = this.mRegistrar;
        if (registrar != null) {
            return registrar.textures().createSurfaceTexture();
        }
        return null;
    }

    @Override
    public String lookupKeyForAsset(String str, String str2) {
        if (this.mBinding != null) {
            return TextUtils.isEmpty(str2) ? this.mBinding.getFlutterAssets().getAssetFilePathByName(str) : this.mBinding.getFlutterAssets().getAssetFilePathByName(str, str2);
        }
        if (this.mRegistrar != null) {
            return TextUtils.isEmpty(str2) ? this.mRegistrar.lookupKeyForAsset(str) : this.mRegistrar.lookupKeyForAsset(str, str2);
        }
        return null;
    }

    @Override
    public BinaryMessenger messenger() {
        FlutterPlugin.FlutterPluginBinding flutterPluginBinding = this.mBinding;
        if (flutterPluginBinding != null) {
            return flutterPluginBinding.getBinaryMessenger();
        }
        PluginRegistry.Registrar registrar = this.mRegistrar;
        if (registrar != null) {
            return registrar.messenger();
        }
        return null;
    }

    @Override
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        WeakReference<Activity> weakReference = new WeakReference<>(activityPluginBinding.getActivity());
        this.mActivity = weakReference;
        if (weakReference.get() instanceof FijkVolume.CanListenVolumeKey) {
            ((FijkVolume.CanListenVolumeKey) this.mActivity.get()).setVolumeKeyListener(this);
        }
    }

    @Override
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "befovy.com/fijk");
        initWithBinding(flutterPluginBinding);
        methodChannel.setMethodCallHandler(this);
        FijkPlayer fijkPlayer = new FijkPlayer(this, true);
        fijkPlayer.setupSurface();
        fijkPlayer.release();
        if (audioManager() != null) {
            this.volStep = Math.max(1.0f / r4.getStreamMaxVolume(3), this.volStep);
        }
    }

    @Override
    public void onAudioFocusChange(int i) {
        if (i == -2 || i == -1) {
            this.mAudioFocusRequested = false;
            this.mAudioFocusRequest = null;
        }
        Log.i("FIJKPLAYER", "onAudioFocusChange: " + i);
    }

    @Override
    public void onDetachedFromActivity() {
        this.mActivity = null;
    }

    @Override
    public void onDetachedFromActivityForConfigChanges() {
        this.mActivity = null;
    }

    @Override
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.mContext = null;
    }

    @Override
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        boolean z;
        boolean zBooleanValue;
        Boolean bool;
        Double d;
        Double d2;
        Double d3;
        z = true;
        zBooleanValue = false;
        switch (methodCall.method) {
            case "getPlatformVersion":
                result.success("Android " + Build.VERSION.RELEASE);
                break;
            case "init":
                Log.i("FLUTTER", "call init:" + methodCall.arguments.toString());
                result.success(null);
                break;
            case "createPlayer":
                FijkPlayer fijkPlayer = new FijkPlayer(this, false);
                int playerId = fijkPlayer.getPlayerId();
                this.fijkPlayers.append(playerId, fijkPlayer);
                result.success(Integer.valueOf(playerId));
                break;
            case "releasePlayer":
                Integer num = (Integer) methodCall.argument("pid");
                int iIntValue = num != null ? num.intValue() : -1;
                FijkPlayer fijkPlayer2 = this.fijkPlayers.get(iIntValue);
                if (fijkPlayer2 != null) {
                    fijkPlayer2.release();
                    this.fijkPlayers.delete(iIntValue);
                }
                result.success(null);
                break;
            case "logLevel":
                Integer num2 = (Integer) methodCall.argument("level");
                int iMin = Math.min(Math.max((num2 != null ? num2.intValue() : 500) / 100, 0), 8);
                IjkMediaPlayer.loadLibrariesOnce(null);
                IjkMediaPlayer.setLogLevel(iMin);
                result.success(null);
                break;
            case "setOrientationPortrait":
                Activity activity = activity();
                if (activity == null || activity.getResources().getConfiguration().orientation != 2) {
                    z = false;
                } else if (Build.VERSION.SDK_INT >= 18) {
                    activity.setRequestedOrientation(12);
                } else {
                    activity.setRequestedOrientation(7);
                }
                result.success(Boolean.valueOf(z));
                break;
            case "setOrientationLandscape":
                Activity activity2 = activity();
                if (activity2 == null || activity2.getResources().getConfiguration().orientation != 1) {
                    z = false;
                } else if (Build.VERSION.SDK_INT >= 18) {
                    activity2.setRequestedOrientation(11);
                } else {
                    activity2.setRequestedOrientation(6);
                }
                result.success(Boolean.valueOf(z));
                break;
            case "setOrientationAuto":
                Activity activity3 = activity();
                if (activity3 != null) {
                    if (Build.VERSION.SDK_INT >= 18) {
                        activity3.setRequestedOrientation(13);
                    } else {
                        activity3.setRequestedOrientation(10);
                    }
                }
                result.success(null);
                break;
            case "setScreenOn":
                if (methodCall.hasArgument("on") && (bool = (Boolean) methodCall.argument("on")) != null) {
                    zBooleanValue = bool.booleanValue();
                }
                setScreenOn(zBooleanValue);
                result.success(null);
                break;
            case "isScreenKeptOn":
                result.success(Boolean.valueOf(isScreenKeptOn()));
                break;
            case "brightness":
                result.success(Float.valueOf(getScreenBrightness()));
                break;
            case "setBrightness":
                if (methodCall.hasArgument("brightness") && (d = (Double) methodCall.argument("brightness")) != null) {
                    setScreenBrightness(d.floatValue());
                    break;
                }
                break;
            case "requestAudioFocus":
                audioFocus(true);
                result.success(null);
                break;
            case "releaseAudioFocus":
                audioFocus(false);
                result.success(null);
                break;
            case "volumeDown":
                float fFloatValue = this.volStep;
                if (methodCall.hasArgument("step") && (d2 = (Double) methodCall.argument("step")) != null) {
                    fFloatValue = d2.floatValue();
                }
                result.success(Float.valueOf(volumeDown(fFloatValue)));
                break;
            case "volumeUp":
                float fFloatValue2 = this.volStep;
                if (methodCall.hasArgument("step") && (d3 = (Double) methodCall.argument("step")) != null) {
                    fFloatValue2 = d3.floatValue();
                }
                result.success(Float.valueOf(volumeUp(fFloatValue2)));
                break;
            case "volumeMute":
                result.success(Float.valueOf(volumeMute()));
                break;
            case "systemVolume":
                result.success(Float.valueOf(systemVolume()));
                break;
            case "volumeSet":
                float fSystemVolume = systemVolume();
                Double d4 = (Double) methodCall.argument("vol");
                if (d4 != null) {
                    fSystemVolume = setSystemVolume(d4.floatValue());
                }
                result.success(Float.valueOf(fSystemVolume));
                break;
            case "volUiMode":
                Integer num3 = (Integer) methodCall.argument("mode");
                if (num3 != null) {
                    this.volumeUIMode = num3.intValue();
                }
                result.success(null);
                break;
            case "onLoad":
                this.eventListening = true;
                result.success(null);
                break;
            case "onUnload":
                this.eventListening = false;
                result.success(null);
                break;
            default:
                Log.w("FLUTTER", "onMethod Call, name: " + methodCall.method);
                result.notImplemented();
                break;
        }
    }

    @Override
    public void onPlayableChange(int i) {
        this.playableCnt += i;
    }

    @Override
    public void onPlayingChange(int i) {
        this.playingCnt += i;
    }

    @Override
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        WeakReference<Activity> weakReference = new WeakReference<>(activityPluginBinding.getActivity());
        this.mActivity = weakReference;
        if (weakReference.get() instanceof FijkVolume.CanListenVolumeKey) {
            ((FijkVolume.CanListenVolumeKey) this.mActivity.get()).setVolumeKeyListener(this);
        }
    }

    @Override
    public boolean onVolumeKeyDown(int i, KeyEvent keyEvent) {
        if (i == 24) {
            volumeUp(this.volStep);
            return true;
        }
        if (i == 25) {
            volumeDown(this.volStep);
            return true;
        }
        if (i != 164) {
            return false;
        }
        volumeMute();
        return true;
    }

    @Override
    public void setScreenOn(boolean z) {
        Activity activity = activity();
        if (activity == null || activity.getWindow() == null) {
            return;
        }
        if (z) {
            activity.getWindow().addFlags(128);
        } else {
            activity.getWindow().clearFlags(128);
        }
    }
}
