package com.xuehai.launcher.db.room;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.db.room.dao.AppEditionDao;
import com.xuehai.launcher.db.room.dao.ControlModeDao;
import com.xuehai.launcher.db.room.dao.CountingDao;
import com.xuehai.launcher.db.room.dao.DataVersionDao;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/db/room/UserRoomDatabase;", "Landroidx/room/RoomDatabase;", "()V", "appEditionDao", "Lcom/xuehai/launcher/db/room/dao/AppEditionDao;", "controlModeDao", "Lcom/xuehai/launcher/db/room/dao/ControlModeDao;", "countingDao", "Lcom/xuehai/launcher/db/room/dao/CountingDao;", "dataVersionDao", "Lcom/xuehai/launcher/db/room/dao/DataVersionDao;", "Companion", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class UserRoomDatabase extends RoomDatabase {

    public static final Companion INSTANCE = new Companion(null);
    public static final String DB_NAME = "user_data.db";
    public static final String TAG = "[Lc]::Db-UserData";

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/xuehai/launcher/db/room/UserRoomDatabase$Companion;", "", "()V", "DB_NAME", "", "TAG", "createDatabase", "Lcom/xuehai/launcher/db/room/UserRoomDatabase;", "context", "Landroid/content/Context;", "module-db-room_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UserRoomDatabase createDatabase(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            RoomDatabase roomDatabaseBuild = Room.databaseBuilder(context, UserRoomDatabase.class, "user_data.db").addCallback(new RoomDatabase.Callback() {
                @Override
                public void onCreate(SupportSQLiteDatabase db) {
                    Intrinsics.checkNotNullParameter(db, "db");
                    super.onCreate(db);
                    MyLog.i("[Lc]::Db-UserData", "onCreate: " + db.getPath());
                }

                @Override
                public void onDestructiveMigration(SupportSQLiteDatabase db) {
                    Intrinsics.checkNotNullParameter(db, "db");
                    super.onDestructiveMigration(db);
                    MyLog.i("[Lc]::Db-UserData", "onDestructiveMigration: " + db.getPath());
                }

                @Override
                public void onOpen(SupportSQLiteDatabase db) {
                    Intrinsics.checkNotNullParameter(db, "db");
                    super.onOpen(db);
                    MyLog.i("[Lc]::Db-UserData", "onOpen: " + db.getPath());
                }
            }).allowMainThreadQueries().fallbackToDestructiveMigration().build();
            Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "databaseBuilder(\n       …\n                .build()");
            return (UserRoomDatabase) roomDatabaseBuild;
        }
    }

    public abstract AppEditionDao appEditionDao();

    public abstract ControlModeDao controlModeDao();

    public abstract CountingDao countingDao();

    public abstract DataVersionDao dataVersionDao();
}
