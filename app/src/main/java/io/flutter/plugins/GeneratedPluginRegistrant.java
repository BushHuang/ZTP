package io.flutter.plugins;

import com.befovy.fijkplayer.FijkPlugin;
import creativemaybeno.wakelock.WakelockPlugin;
import io.flutter.Log;
import io.flutter.embedding.engine.FlutterEngine;
import io.github.ponnamkarthik.toast.fluttertoast.FlutterToastPlugin;

public final class GeneratedPluginRegistrant {
    private static final String TAG = "GeneratedPluginRegistrant";

    public static void registerWith(FlutterEngine flutterEngine) {
        try {
            flutterEngine.getPlugins().add(new FijkPlugin());
        } catch (Exception e) {
            Log.e("GeneratedPluginRegistrant", "Error registering plugin fijkplayer, com.befovy.fijkplayer.FijkPlugin", e);
        }
        try {
            flutterEngine.getPlugins().add(new FlutterToastPlugin());
        } catch (Exception e2) {
            Log.e("GeneratedPluginRegistrant", "Error registering plugin fluttertoast, io.github.ponnamkarthik.toast.fluttertoast.FlutterToastPlugin", e2);
        }
        try {
            flutterEngine.getPlugins().add(new WakelockPlugin());
        } catch (Exception e3) {
            Log.e("GeneratedPluginRegistrant", "Error registering plugin wakelock, creativemaybeno.wakelock.WakelockPlugin", e3);
        }
    }
}
