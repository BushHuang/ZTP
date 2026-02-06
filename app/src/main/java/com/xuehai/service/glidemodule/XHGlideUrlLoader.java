package com.xuehai.service.glidemodule;

import android.content.Context;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.GenericLoaderFactory;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.xuehai.service.box.BoxServer;
import com.xuehai.service.file.AbsFileService;
import java.io.InputStream;

public class XHGlideUrlLoader implements ModelLoader<GlideUrl, InputStream> {
    private final AbsFileService fileService;
    private long timeout;

    public static class XHGlideFactory implements ModelLoaderFactory<GlideUrl, InputStream> {
        private static volatile AbsFileService innerService;
        private long timeout;

        public XHGlideFactory() {
            this(0L);
        }

        public XHGlideFactory(long j) {
            this.timeout = j;
        }

        private static AbsFileService getInnerService() {
            if (innerService == null) {
                synchronized (XHGlideFactory.class) {
                    if (innerService == null) {
                        innerService = BoxServer.getInstance().getFileService();
                    }
                }
            }
            return innerService;
        }

        @Override
        public ModelLoader<GlideUrl, InputStream> build(Context context, GenericLoaderFactory genericLoaderFactory) {
            return new XHGlideUrlLoader(getInnerService(), this.timeout);
        }

        @Override
        public void teardown() {
        }
    }

    private XHGlideUrlLoader(AbsFileService absFileService, long j) {
        this.fileService = absFileService;
        this.timeout = j;
    }

    @Override
    public DataFetcher<InputStream> getResourceFetcher(GlideUrl glideUrl, int i, int i2) {
        return new XHStreamFetcher(this.fileService, glideUrl, this.timeout);
    }
}
