package com.xuehai.launcher.db.room;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.db.room.dao.AppHistoryDao;
import com.xuehai.launcher.db.room.dao.AppUsageSamplingDao;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/db/room/KeepRoomDatabase;", "Landroidx/room/RoomDatabase;", "()V", "appHistoryDao", "Lcom/xuehai/launcher/db/room/dao/AppHistoryDao;", "appUsageSamplingDao", "Lcom/xuehai/launcher/db/room/dao/AppUsageSamplingDao;", "Companion", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class KeepRoomDatabase extends RoomDatabase {

    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "[Lc]::Db-KeepData";

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/db/room/KeepRoomDatabase$Companion;", "", "()V", "TAG", "", "createDatabase", "Lcom/xuehai/launcher/db/room/KeepRoomDatabase;", "context", "Landroid/content/Context;", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KeepRoomDatabase createDatabase(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            RoomDatabase roomDatabaseBuild = Room.databaseBuilder(context, KeepRoomDatabase.class, "keep_data.db").addCallback(new RoomDatabase.Callback() {
                @Override
                public void onCreate(SupportSQLiteDatabase db) {
                    Intrinsics.checkNotNullParameter(db, "db");
                    super.onCreate(db);
                    MyLog.i("[Lc]::Db-KeepData", "onCreate: " + db.getPath());
                }

                @Override
                public void onDestructiveMigration(SupportSQLiteDatabase db) {
                    Intrinsics.checkNotNullParameter(db, "db");
                    super.onDestructiveMigration(db);
                    MyLog.i("[Lc]::Db-KeepData", "onDestructiveMigration: " + db.getPath());
                }

                @Override
                public void onOpen(SupportSQLiteDatabase db) {
                    Intrinsics.checkNotNullParameter(db, "db");
                    super.onOpen(db);
                    MyLog.i("[Lc]::Db-KeepData", "onOpen: " + db.getPath());
                }
            }).allowMainThreadQueries().fallbackToDestructiveMigration().build();
            Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "databaseBuilder(\n       …\n                .build()");
            return (KeepRoomDatabase) roomDatabaseBuild;
        }
    }

    public abstract AppHistoryDao appHistoryDao();

    public abstract AppUsageSamplingDao appUsageSamplingDao();
}
