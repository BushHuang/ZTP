package org.antlr.v4.runtime.tree.pattern;

class TagChunk extends Chunk {
    private final String label;
    private final String tag;

    public TagChunk(String str) {
        this(null, str);
    }

    public TagChunk(String str, String str2) {
        if (str2 == null || str2.isEmpty()) {
            throw new IllegalArgumentException("tag cannot be null or empty");
        }
        this.label = str;
        this.tag = str2;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getTag() {
        return this.tag;
    }

    public String toString() {
        if (this.label == null) {
            return this.tag;
        }
        return this.label + ":" + this.tag;
    }
}
