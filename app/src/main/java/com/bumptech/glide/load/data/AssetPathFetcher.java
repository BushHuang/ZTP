package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.Priority;
import java.io.IOException;

public abstract class AssetPathFetcher<T> implements DataFetcher<T> {
    private static final String TAG = "AssetUriFetcher";
    private final AssetManager assetManager;
    private final String assetPath;
    private T data;

    public AssetPathFetcher(AssetManager assetManager, String str) {
        this.assetManager = assetManager;
        this.assetPath = str;
    }

    @Override
    public void cancel() {
    }

    @Override
    public void cleanup() {
        T t = this.data;
        if (t == null) {
            return;
        }
        try {
            close(t);
        } catch (IOException e) {
            if (Log.isLoggable("AssetUriFetcher", 2)) {
                Log.v("AssetUriFetcher", "Failed to close data", e);
            }
        }
    }

    protected abstract void close(T t) throws IOException;

    @Override
    public String getId() {
        return this.assetPath;
    }

    @Override
    public T loadData(Priority priority) throws Exception {
        T tLoadResource = loadResource(this.assetManager, this.assetPath);
        this.data = tLoadResource;
        return tLoadResource;
    }

    protected abstract T loadResource(AssetManager assetManager, String str) throws IOException;
}
