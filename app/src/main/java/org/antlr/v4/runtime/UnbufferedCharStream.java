package org.antlr.v4.runtime;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import org.antlr.v4.runtime.misc.Interval;

public class UnbufferedCharStream implements CharStream {
    protected int currentCharIndex;
    protected int[] data;
    protected Reader input;
    protected int lastChar;
    protected int lastCharBufferStart;
    protected int n;
    public String name;
    protected int numMarkers;
    protected int p;

    public UnbufferedCharStream() {
        this(256);
    }

    public UnbufferedCharStream(int i) {
        this.p = 0;
        this.numMarkers = 0;
        this.lastChar = -1;
        this.currentCharIndex = 0;
        this.n = 0;
        this.data = new int[i];
    }

    public UnbufferedCharStream(InputStream inputStream) {
        this(inputStream, 256);
    }

    public UnbufferedCharStream(InputStream inputStream, int i) {
        this(inputStream, i, StandardCharsets.UTF_8);
    }

    public UnbufferedCharStream(InputStream inputStream, int i, Charset charset) {
        this(i);
        this.input = new InputStreamReader(inputStream, charset);
        fill(1);
    }

    public UnbufferedCharStream(Reader reader) {
        this(reader, 256);
    }

    public UnbufferedCharStream(Reader reader, int i) {
        this(i);
        this.input = reader;
        fill(1);
    }

    @Override
    public int LA(int i) {
        if (i == -1) {
            return this.lastChar;
        }
        sync(i);
        int i2 = (this.p + i) - 1;
        if (i2 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 >= this.n) {
            return -1;
        }
        return this.data[i2];
    }

    protected void add(int i) {
        int i2 = this.n;
        int[] iArr = this.data;
        if (i2 >= iArr.length) {
            this.data = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.data;
        int i3 = this.n;
        this.n = i3 + 1;
        iArr2[i3] = i;
    }

    @Override
    public void consume() {
        if (LA(1) == -1) {
            throw new IllegalStateException("cannot consume EOF");
        }
        int[] iArr = this.data;
        int i = this.p;
        int i2 = iArr[i];
        this.lastChar = i2;
        if (i == this.n - 1 && this.numMarkers == 0) {
            this.n = 0;
            this.p = -1;
            this.lastCharBufferStart = i2;
        }
        this.p++;
        this.currentCharIndex++;
        sync(1);
    }

    protected int fill(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.n;
            if (i3 > 0 && this.data[i3 - 1] == -1) {
                return i2;
            }
            try {
                int iNextChar = nextChar();
                if (iNextChar > 65535 || iNextChar == -1) {
                    add(iNextChar);
                } else {
                    char c = (char) iNextChar;
                    if (Character.isLowSurrogate(c)) {
                        throw new RuntimeException("Invalid UTF-16 (low surrogate with no preceding high surrogate)");
                    }
                    if (Character.isHighSurrogate(c)) {
                        int iNextChar2 = nextChar();
                        if (iNextChar2 > 65535) {
                            throw new RuntimeException("Invalid UTF-16 (high surrogate followed by code point > U+FFFF");
                        }
                        if (iNextChar2 == -1) {
                            throw new RuntimeException("Invalid UTF-16 (dangling high surrogate at end of file)");
                        }
                        char c2 = (char) iNextChar2;
                        if (!Character.isLowSurrogate(c2)) {
                            throw new RuntimeException("Invalid UTF-16 (dangling high surrogate");
                        }
                        add(Character.toCodePoint(c, c2));
                    } else {
                        add(iNextChar);
                    }
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return i;
    }

    protected final int getBufferStartIndex() {
        return this.currentCharIndex - this.p;
    }

    @Override
    public String getSourceName() {
        String str = this.name;
        return (str == null || str.isEmpty()) ? "<unknown>" : this.name;
    }

    @Override
    public String getText(Interval interval) {
        if (interval.a < 0 || interval.b < interval.a - 1) {
            throw new IllegalArgumentException("invalid interval");
        }
        int bufferStartIndex = getBufferStartIndex();
        int i = this.n;
        if (i > 0 && this.data[i - 1] == 65535 && interval.a + interval.length() > this.n + bufferStartIndex) {
            throw new IllegalArgumentException("the interval extends past the end of the stream");
        }
        if (interval.a >= bufferStartIndex && interval.b < this.n + bufferStartIndex) {
            return new String(this.data, interval.a - bufferStartIndex, interval.length());
        }
        StringBuilder sb = new StringBuilder();
        sb.append("interval ");
        sb.append(interval);
        sb.append(" outside buffer: ");
        sb.append(bufferStartIndex);
        sb.append("..");
        sb.append((bufferStartIndex + this.n) - 1);
        throw new UnsupportedOperationException(sb.toString());
    }

    @Override
    public int index() {
        return this.currentCharIndex;
    }

    @Override
    public int mark() {
        if (this.numMarkers == 0) {
            this.lastCharBufferStart = this.lastChar;
        }
        int i = this.numMarkers;
        int i2 = (-i) - 1;
        this.numMarkers = i + 1;
        return i2;
    }

    protected int nextChar() throws IOException {
        return this.input.read();
    }

    @Override
    public void release(int i) {
        int i2;
        int i3 = this.numMarkers;
        if (i != (-i3)) {
            throw new IllegalStateException("release() called with an invalid marker.");
        }
        int i4 = i3 - 1;
        this.numMarkers = i4;
        if (i4 != 0 || (i2 = this.p) <= 0) {
            return;
        }
        int[] iArr = this.data;
        System.arraycopy(iArr, i2, iArr, 0, this.n - i2);
        this.n -= this.p;
        this.p = 0;
        this.lastCharBufferStart = this.lastChar;
    }

    @Override
    public void seek(int i) {
        int i2 = this.currentCharIndex;
        if (i == i2) {
            return;
        }
        if (i > i2) {
            sync(i - i2);
            i = Math.min(i, (getBufferStartIndex() + this.n) - 1);
        }
        int bufferStartIndex = i - getBufferStartIndex();
        if (bufferStartIndex < 0) {
            throw new IllegalArgumentException("cannot seek to negative index " + i);
        }
        if (bufferStartIndex < this.n) {
            this.p = bufferStartIndex;
            this.currentCharIndex = i;
            if (bufferStartIndex == 0) {
                this.lastChar = this.lastCharBufferStart;
                return;
            } else {
                this.lastChar = this.data[bufferStartIndex - 1];
                return;
            }
        }
        throw new UnsupportedOperationException("seek to index outside buffer: " + i + " not in " + getBufferStartIndex() + ".." + (getBufferStartIndex() + this.n));
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("Unbuffered stream cannot know its size");
    }

    protected void sync(int i) {
        int i2 = (((this.p + i) - 1) - this.n) + 1;
        if (i2 > 0) {
            fill(i2);
        }
    }
}
