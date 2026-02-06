package com.analysys;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

public class d {
    private c a;
    private SQLiteDatabase b;

    static class a {
        private static final d a = new d();
    }

    private d() {
    }

    public static d a(Context context) {
        a.a.d(context);
        return a.a;
    }

    private void c(Context context) {
        c cVar;
        if (this.a == null && context != null) {
            this.a = new c(context);
        }
        if (this.b != null || (cVar = this.a) == null) {
            return;
        }
        this.b = cVar.getWritableDatabase();
    }

    private void d(Context context) {
        c(context);
    }

    public void a() {
        this.a = null;
        SQLiteDatabase sQLiteDatabase = this.b;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
        }
        this.b = null;
    }

    public SQLiteDatabase b(Context context) {
        c(context);
        return this.b;
    }
}
