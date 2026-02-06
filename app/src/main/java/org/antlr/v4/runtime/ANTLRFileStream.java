package org.antlr.v4.runtime;

import java.io.IOException;
import org.antlr.v4.runtime.misc.Utils;

public class ANTLRFileStream extends ANTLRInputStream {
    protected String fileName;

    public ANTLRFileStream(String str) throws IOException {
        this(str, null);
    }

    public ANTLRFileStream(String str, String str2) throws IOException {
        this.fileName = str;
        load(str, str2);
    }

    @Override
    public String getSourceName() {
        return this.fileName;
    }

    public void load(String str, String str2) throws IOException {
        this.data = Utils.readFile(str, str2);
        this.n = this.data.length;
    }
}
