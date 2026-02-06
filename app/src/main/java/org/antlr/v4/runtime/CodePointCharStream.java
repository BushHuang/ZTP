package org.antlr.v4.runtime;

import java.nio.charset.Charset;
import org.antlr.v4.runtime.CodePointBuffer;
import org.antlr.v4.runtime.misc.Interval;

public abstract class CodePointCharStream implements CharStream {
    static final boolean $assertionsDisabled = false;
    protected final String name;
    protected int position;
    protected final int size;

    static class AnonymousClass1 {
        static final int[] $SwitchMap$org$antlr$v4$runtime$CodePointBuffer$Type;

        static {
            int[] iArr = new int[CodePointBuffer.Type.values().length];
            $SwitchMap$org$antlr$v4$runtime$CodePointBuffer$Type = iArr;
            try {
                iArr[CodePointBuffer.Type.BYTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$antlr$v4$runtime$CodePointBuffer$Type[CodePointBuffer.Type.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$antlr$v4$runtime$CodePointBuffer$Type[CodePointBuffer.Type.INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static final class CodePoint16BitCharStream extends CodePointCharStream {
        static final boolean $assertionsDisabled = false;
        private final char[] charArray;

        private CodePoint16BitCharStream(int i, int i2, String str, char[] cArr, int i3) {
            super(i, i2, str, null);
            this.charArray = cArr;
        }

        CodePoint16BitCharStream(int i, int i2, String str, char[] cArr, int i3, AnonymousClass1 anonymousClass1) {
            this(i, i2, str, cArr, i3);
        }

        @Override
        public int LA(int i) {
            char c;
            int iSignum = Integer.signum(i);
            if (iSignum == -1) {
                int i2 = this.position + i;
                if (i2 < 0) {
                    return -1;
                }
                c = this.charArray[i2];
            } else {
                if (iSignum == 0) {
                    return 0;
                }
                if (iSignum != 1) {
                    throw new UnsupportedOperationException("Not reached");
                }
                int i3 = (this.position + i) - 1;
                if (i3 >= this.size) {
                    return -1;
                }
                c = this.charArray[i3];
            }
            return c & 65535;
        }

        @Override
        Object getInternalStorage() {
            return this.charArray;
        }

        @Override
        public String getText(Interval interval) {
            return new String(this.charArray, Math.min(interval.a, this.size - 1), Math.min((interval.b - interval.a) + 1, this.size));
        }
    }

    private static final class CodePoint32BitCharStream extends CodePointCharStream {
        static final boolean $assertionsDisabled = false;
        private final int[] intArray;

        private CodePoint32BitCharStream(int i, int i2, String str, int[] iArr, int i3) {
            super(i, i2, str, null);
            this.intArray = iArr;
        }

        CodePoint32BitCharStream(int i, int i2, String str, int[] iArr, int i3, AnonymousClass1 anonymousClass1) {
            this(i, i2, str, iArr, i3);
        }

        @Override
        public int LA(int i) {
            int iSignum = Integer.signum(i);
            if (iSignum == -1) {
                int i2 = this.position + i;
                if (i2 < 0) {
                    return -1;
                }
                return this.intArray[i2];
            }
            if (iSignum == 0) {
                return 0;
            }
            if (iSignum != 1) {
                throw new UnsupportedOperationException("Not reached");
            }
            int i3 = (this.position + i) - 1;
            if (i3 >= this.size) {
                return -1;
            }
            return this.intArray[i3];
        }

        @Override
        Object getInternalStorage() {
            return this.intArray;
        }

        @Override
        public String getText(Interval interval) {
            return new String(this.intArray, Math.min(interval.a, this.size - 1), Math.min((interval.b - interval.a) + 1, this.size));
        }
    }

    private static final class CodePoint8BitCharStream extends CodePointCharStream {
        static final boolean $assertionsDisabled = false;
        private final byte[] byteArray;

        private CodePoint8BitCharStream(int i, int i2, String str, byte[] bArr, int i3) {
            super(i, i2, str, null);
            this.byteArray = bArr;
        }

        CodePoint8BitCharStream(int i, int i2, String str, byte[] bArr, int i3, AnonymousClass1 anonymousClass1) {
            this(i, i2, str, bArr, i3);
        }

        @Override
        public int LA(int i) {
            byte b;
            int iSignum = Integer.signum(i);
            if (iSignum == -1) {
                int i2 = this.position + i;
                if (i2 < 0) {
                    return -1;
                }
                b = this.byteArray[i2];
            } else {
                if (iSignum == 0) {
                    return 0;
                }
                if (iSignum != 1) {
                    throw new UnsupportedOperationException("Not reached");
                }
                int i3 = (this.position + i) - 1;
                if (i3 >= this.size) {
                    return -1;
                }
                b = this.byteArray[i3];
            }
            return b & 255;
        }

        @Override
        Object getInternalStorage() {
            return this.byteArray;
        }

        @Override
        public String getText(Interval interval) {
            return new String(this.byteArray, Math.min(interval.a, this.size - 1), Math.min((interval.b - interval.a) + 1, this.size), Charset.forName("ISO-8859-1"));
        }
    }

    private CodePointCharStream(int i, int i2, String str) {
        this.size = i2;
        this.name = str;
        this.position = 0;
    }

    CodePointCharStream(int i, int i2, String str, AnonymousClass1 anonymousClass1) {
        this(i, i2, str);
    }

    public static CodePointCharStream fromBuffer(CodePointBuffer codePointBuffer) {
        return fromBuffer(codePointBuffer, "<unknown>");
    }

    public static CodePointCharStream fromBuffer(CodePointBuffer codePointBuffer, String str) {
        int i = AnonymousClass1.$SwitchMap$org$antlr$v4$runtime$CodePointBuffer$Type[codePointBuffer.getType().ordinal()];
        if (i == 1) {
            return new CodePoint8BitCharStream(codePointBuffer.position(), codePointBuffer.remaining(), str, codePointBuffer.byteArray(), codePointBuffer.arrayOffset(), null);
        }
        if (i == 2) {
            return new CodePoint16BitCharStream(codePointBuffer.position(), codePointBuffer.remaining(), str, codePointBuffer.charArray(), codePointBuffer.arrayOffset(), null);
        }
        if (i == 3) {
            return new CodePoint32BitCharStream(codePointBuffer.position(), codePointBuffer.remaining(), str, codePointBuffer.intArray(), codePointBuffer.arrayOffset(), null);
        }
        throw new UnsupportedOperationException("Not reached");
    }

    @Override
    public final void consume() {
        int i = this.size;
        int i2 = this.position;
        if (i - i2 == 0) {
            throw new IllegalStateException("cannot consume EOF");
        }
        this.position = i2 + 1;
    }

    abstract Object getInternalStorage();

    @Override
    public final String getSourceName() {
        String str = this.name;
        return (str == null || str.isEmpty()) ? "<unknown>" : this.name;
    }

    @Override
    public final int index() {
        return this.position;
    }

    @Override
    public final int mark() {
        return -1;
    }

    @Override
    public final void release(int i) {
    }

    @Override
    public final void seek(int i) {
        this.position = i;
    }

    @Override
    public final int size() {
        return this.size;
    }

    public final String toString() {
        return getText(Interval.of(0, this.size - 1));
    }
}
