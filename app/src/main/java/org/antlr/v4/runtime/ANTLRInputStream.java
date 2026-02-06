package org.antlr.v4.runtime;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Arrays;
import org.antlr.v4.runtime.misc.Interval;

public class ANTLRInputStream implements CharStream {
    static final boolean $assertionsDisabled = false;
    public static final int INITIAL_BUFFER_SIZE = 1024;
    public static final int READ_BUFFER_SIZE = 1024;
    protected char[] data;
    protected int n;
    public String name;
    protected int p;

    public ANTLRInputStream() {
        this.p = 0;
    }

    public ANTLRInputStream(InputStream inputStream) throws IOException {
        this(new InputStreamReader(inputStream), 1024);
    }

    public ANTLRInputStream(InputStream inputStream, int i) throws IOException {
        this(new InputStreamReader(inputStream), i);
    }

    public ANTLRInputStream(InputStream inputStream, int i, int i2) throws IOException {
        this(new InputStreamReader(inputStream), i, i2);
    }

    public ANTLRInputStream(Reader reader) throws IOException {
        this(reader, 1024, 1024);
    }

    public ANTLRInputStream(Reader reader, int i) throws IOException {
        this(reader, i, 1024);
    }

    public ANTLRInputStream(Reader reader, int i, int i2) throws IOException {
        this.p = 0;
        load(reader, i, i2);
    }

    public ANTLRInputStream(String str) {
        this.p = 0;
        this.data = str.toCharArray();
        this.n = str.length();
    }

    public ANTLRInputStream(char[] cArr, int i) {
        this.p = 0;
        this.data = cArr;
        this.n = i;
    }

    @Override
    public int LA(int i) {
        if (i == 0) {
            return 0;
        }
        if (i < 0) {
            i++;
            if ((this.p + i) - 1 < 0) {
                return -1;
            }
        }
        int i2 = this.p;
        if ((i2 + i) - 1 >= this.n) {
            return -1;
        }
        return this.data[(i2 + i) - 1];
    }

    public int LT(int i) {
        return LA(i);
    }

    @Override
    public void consume() {
        int i = this.p;
        int i2 = this.n;
        if (i >= i2) {
            throw new IllegalStateException("cannot consume EOF");
        }
        if (i < i2) {
            this.p = i + 1;
        }
    }

    @Override
    public String getSourceName() {
        String str = this.name;
        return (str == null || str.isEmpty()) ? "<unknown>" : this.name;
    }

    @Override
    public String getText(Interval interval) {
        int i = interval.a;
        int i2 = interval.b;
        int i3 = this.n;
        if (i2 >= i3) {
            i2 = i3 - 1;
        }
        return i >= this.n ? "" : new String(this.data, i, (i2 - i) + 1);
    }

    @Override
    public int index() {
        return this.p;
    }

    public void load(Reader reader, int i, int i2) throws IOException {
        int i3;
        if (reader == null) {
            return;
        }
        if (i <= 0) {
            i = 1024;
        }
        if (i2 <= 0) {
            i2 = 1024;
        }
        try {
            this.data = new char[i];
            int i4 = 0;
            do {
                if (i4 + i2 > this.data.length) {
                    this.data = Arrays.copyOf(this.data, this.data.length * 2);
                }
                i3 = reader.read(this.data, i4, i2);
                i4 += i3;
            } while (i3 != -1);
            this.n = i4 + 1;
        } finally {
            reader.close();
        }
    }

    @Override
    public int mark() {
        return -1;
    }

    @Override
    public void release(int i) {
    }

    public void reset() {
        this.p = 0;
    }

    @Override
    public void seek(int i) {
        if (i <= this.p) {
            this.p = i;
            return;
        }
        int iMin = Math.min(i, this.n);
        while (this.p < iMin) {
            consume();
        }
    }

    @Override
    public int size() {
        return this.n;
    }

    public String toString() {
        return new String(this.data);
    }
}
