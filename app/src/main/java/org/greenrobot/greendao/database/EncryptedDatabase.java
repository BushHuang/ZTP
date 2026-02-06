package org.greenrobot.greendao.database;

import android.database.Cursor;
import android.database.SQLException;
import net.sqlcipher.database.SQLiteDatabase;

public class EncryptedDatabase implements Database {
    private final SQLiteDatabase delegate;

    public EncryptedDatabase(SQLiteDatabase sQLiteDatabase) {
        this.delegate = sQLiteDatabase;
    }

    @Override
    public void beginTransaction() {
        this.delegate.beginTransaction();
    }

    @Override
    public void close() {
        this.delegate.close();
    }

    @Override
    public DatabaseStatement compileStatement(String str) {
        return new EncryptedDatabaseStatement(this.delegate.compileStatement(str));
    }

    @Override
    public void endTransaction() {
        this.delegate.endTransaction();
    }

    @Override
    public void execSQL(String str) throws SQLException {
        this.delegate.execSQL(str);
    }

    @Override
    public void execSQL(String str, Object[] objArr) throws SQLException {
        this.delegate.execSQL(str, objArr);
    }

    @Override
    public Object getRawDatabase() {
        return this.delegate;
    }

    public SQLiteDatabase getSQLiteDatabase() {
        return this.delegate;
    }

    @Override
    public boolean inTransaction() {
        return this.delegate.inTransaction();
    }

    @Override
    public boolean isDbLockedByCurrentThread() {
        return this.delegate.isDbLockedByCurrentThread();
    }

    @Override
    public boolean isOpen() {
        return this.delegate.isOpen();
    }

    @Override
    public Cursor rawQuery(String str, String[] strArr) {
        return this.delegate.rawQuery(str, strArr);
    }

    @Override
    public void setTransactionSuccessful() {
        this.delegate.setTransactionSuccessful();
    }
}
