package androidx.room;

import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

final class QueryInterceptorStatement implements SupportSQLiteStatement {
    private final List<Object> mBindArgsCache = new ArrayList();
    private final SupportSQLiteStatement mDelegate;
    private final RoomDatabase.QueryCallback mQueryCallback;
    private final Executor mQueryCallbackExecutor;
    private final String mSqlStatement;

    QueryInterceptorStatement(SupportSQLiteStatement supportSQLiteStatement, RoomDatabase.QueryCallback queryCallback, String str, Executor executor) {
        this.mDelegate = supportSQLiteStatement;
        this.mQueryCallback = queryCallback;
        this.mSqlStatement = str;
        this.mQueryCallbackExecutor = executor;
    }

    private void saveArgsToCache(int i, Object obj) {
        int i2 = i - 1;
        if (i2 >= this.mBindArgsCache.size()) {
            for (int size = this.mBindArgsCache.size(); size <= i2; size++) {
                this.mBindArgsCache.add(null);
            }
        }
        this.mBindArgsCache.set(i2, obj);
    }

    @Override
    public void bindBlob(int i, byte[] bArr) {
        saveArgsToCache(i, bArr);
        this.mDelegate.bindBlob(i, bArr);
    }

    @Override
    public void bindDouble(int i, double d) {
        saveArgsToCache(i, Double.valueOf(d));
        this.mDelegate.bindDouble(i, d);
    }

    @Override
    public void bindLong(int i, long j) {
        saveArgsToCache(i, Long.valueOf(j));
        this.mDelegate.bindLong(i, j);
    }

    @Override
    public void bindNull(int i) {
        saveArgsToCache(i, this.mBindArgsCache.toArray());
        this.mDelegate.bindNull(i);
    }

    @Override
    public void bindString(int i, String str) {
        saveArgsToCache(i, str);
        this.mDelegate.bindString(i, str);
    }

    @Override
    public void clearBindings() {
        this.mBindArgsCache.clear();
        this.mDelegate.clearBindings();
    }

    @Override
    public void close() throws IOException {
        this.mDelegate.close();
    }

    @Override
    public void execute() {
        this.mQueryCallbackExecutor.execute(new Runnable() {
            @Override
            public final void run() {
                this.f$0.lambda$execute$0$QueryInterceptorStatement();
            }
        });
        this.mDelegate.execute();
    }

    @Override
    public long executeInsert() {
        this.mQueryCallbackExecutor.execute(new Runnable() {
            @Override
            public final void run() {
                this.f$0.lambda$executeInsert$2$QueryInterceptorStatement();
            }
        });
        return this.mDelegate.executeInsert();
    }

    @Override
    public int executeUpdateDelete() {
        this.mQueryCallbackExecutor.execute(new Runnable() {
            @Override
            public final void run() {
                this.f$0.lambda$executeUpdateDelete$1$QueryInterceptorStatement();
            }
        });
        return this.mDelegate.executeUpdateDelete();
    }

    public void lambda$execute$0$QueryInterceptorStatement() {
        this.mQueryCallback.onQuery(this.mSqlStatement, this.mBindArgsCache);
    }

    public void lambda$executeInsert$2$QueryInterceptorStatement() {
        this.mQueryCallback.onQuery(this.mSqlStatement, this.mBindArgsCache);
    }

    public void lambda$executeUpdateDelete$1$QueryInterceptorStatement() {
        this.mQueryCallback.onQuery(this.mSqlStatement, this.mBindArgsCache);
    }

    public void lambda$simpleQueryForLong$3$QueryInterceptorStatement() {
        this.mQueryCallback.onQuery(this.mSqlStatement, this.mBindArgsCache);
    }

    public void lambda$simpleQueryForString$4$QueryInterceptorStatement() {
        this.mQueryCallback.onQuery(this.mSqlStatement, this.mBindArgsCache);
    }

    @Override
    public long simpleQueryForLong() {
        this.mQueryCallbackExecutor.execute(new Runnable() {
            @Override
            public final void run() {
                this.f$0.lambda$simpleQueryForLong$3$QueryInterceptorStatement();
            }
        });
        return this.mDelegate.simpleQueryForLong();
    }

    @Override
    public String simpleQueryForString() {
        this.mQueryCallbackExecutor.execute(new Runnable() {
            @Override
            public final void run() {
                this.f$0.lambda$simpleQueryForString$4$QueryInterceptorStatement();
            }
        });
        return this.mDelegate.simpleQueryForString();
    }
}
