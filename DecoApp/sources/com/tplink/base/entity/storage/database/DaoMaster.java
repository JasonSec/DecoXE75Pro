package com.tplink.base.entity.storage.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import org.greenrobot.greendao.b;
import org.greenrobot.greendao.database.a;
import org.greenrobot.greendao.database.f;
import org.greenrobot.greendao.identityscope.IdentityScopeType;

public class DaoMaster extends b {
    public static final int SCHEMA_VERSION = 1;

    public static class DevOpenHelper extends OpenHelper {
        public DevOpenHelper(Context context, String str) {
            super(context, str);
        }

        public DevOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
            super(context, str, cursorFactory);
        }

        public void onUpgrade(a aVar, int i10, int i11) {
            Log.i("greenDAO", "Upgrading schema from version " + i10 + " to " + i11 + " by dropping all tables");
            DaoMaster.dropAllTables(aVar, true);
            onCreate(aVar);
        }
    }

    public static abstract class OpenHelper extends org.greenrobot.greendao.database.b {
        public OpenHelper(Context context, String str) {
            super(context, str, 1);
        }

        public OpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
            super(context, str, cursorFactory, 1);
        }

        public void onCreate(a aVar) {
            Log.i("greenDAO", "Creating tables for schema version 1");
            DaoMaster.createAllTables(aVar, false);
        }
    }

    public DaoMaster(SQLiteDatabase sQLiteDatabase) {
        this((a) new f(sQLiteDatabase));
    }

    public DaoMaster(a aVar) {
        super(aVar, 1);
        registerDaoClass(CustomCommandEntityDao.class);
        registerDaoClass(DrawEntityDao.class);
        registerDaoClass(ImageCacheEntityDao.class);
        registerDaoClass(PointEntityDao.class);
        registerDaoClass(RecordEntityDao.class);
    }

    public static void createAllTables(a aVar, boolean z10) {
        CustomCommandEntityDao.createTable(aVar, z10);
        DrawEntityDao.createTable(aVar, z10);
        ImageCacheEntityDao.createTable(aVar, z10);
        PointEntityDao.createTable(aVar, z10);
        RecordEntityDao.createTable(aVar, z10);
    }

    public static void dropAllTables(a aVar, boolean z10) {
        CustomCommandEntityDao.dropTable(aVar, z10);
        DrawEntityDao.dropTable(aVar, z10);
        ImageCacheEntityDao.dropTable(aVar, z10);
        PointEntityDao.dropTable(aVar, z10);
        RecordEntityDao.dropTable(aVar, z10);
    }

    public static DaoSession newDevSession(Context context, String str) {
        return new DaoMaster(new DevOpenHelper(context, str).getWritableDb()).newSession();
    }

    public DaoSession newSession() {
        return new DaoSession(this.f102673db, IdentityScopeType.Session, this.daoConfigMap);
    }

    public DaoSession newSession(IdentityScopeType identityScopeType) {
        return new DaoSession(this.f102673db, identityScopeType, this.daoConfigMap);
    }
}
