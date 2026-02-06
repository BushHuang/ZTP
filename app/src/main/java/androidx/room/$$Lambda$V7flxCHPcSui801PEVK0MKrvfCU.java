package androidx.room;

import androidx.arch.core.util.Function;
import androidx.sqlite.db.SupportSQLiteDatabase;

public final class $$Lambda$V7flxCHPcSui801PEVK0MKrvfCU implements Function {
    public static final $$Lambda$V7flxCHPcSui801PEVK0MKrvfCU INSTANCE = new $$Lambda$V7flxCHPcSui801PEVK0MKrvfCU();

    private $$Lambda$V7flxCHPcSui801PEVK0MKrvfCU() {
    }

    @Override
    public final Object apply(Object obj) {
        return Boolean.valueOf(((SupportSQLiteDatabase) obj).yieldIfContendedSafely());
    }
}
