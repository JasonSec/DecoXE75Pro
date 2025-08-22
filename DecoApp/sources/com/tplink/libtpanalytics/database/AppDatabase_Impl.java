package com.tplink.libtpanalytics.database;

import androidx.room.RoomDatabase;
import androidx.room.o;
import androidx.room.r0;
import androidx.room.s0;
import androidx.room.util.TableInfo;
import androidx.room.util.b;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.tplink.libtpanalytics.database.dao.c;
import com.tplink.libtpanalytics.database.dao.d;
import com.tplink.libtpanalytics.database.dao.e;
import com.tplink.libtpanalytics.database.dao.f;
import java.util.HashMap;
import java.util.HashSet;

public final class AppDatabase_Impl extends AppDatabase {

    /* renamed from: q  reason: collision with root package name */
    private volatile c f55198q;

    /* renamed from: r  reason: collision with root package name */
    private volatile e f55199r;

    /* renamed from: s  reason: collision with root package name */
    private volatile com.tplink.libtpanalytics.database.dao.a f55200s;

    class a extends s0.b {
        a(int i10) {
            super(i10);
        }

        public void a(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `EVENT` (`EVENT_ID` TEXT NOT NULL, `EVENT_NAME` TEXT NOT NULL, `USER_ID` TEXT, `TIME` INTEGER NOT NULL, `ENCRYPTED_PARAM` TEXT, `PLAINTEXT_PARAM` TEXT, `LEN` INTEGER NOT NULL, `ENCRYPT_VER` INTEGER NOT NULL, `APP_VER` TEXT, `REGION` TEXT, `OS_VER` TEXT, `LANGUAGE` TEXT, `ENCRYPT_VERSION_ID` TEXT NOT NULL, `ACCOUNT_ID` TEXT NOT NULL, PRIMARY KEY(`EVENT_ID`))");
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `TEMP_EVENT` (`EVENT_ID` TEXT NOT NULL, `LEN` INTEGER NOT NULL, PRIMARY KEY(`EVENT_ID`))");
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `ENCRYPT` (`ENCRYPT_VERSION_ID` TEXT NOT NULL, `TRANSFORMATION` TEXT NOT NULL, `KEY` TEXT NOT NULL, `KEY_SIZE` INTEGER NOT NULL, PRIMARY KEY(`ENCRYPT_VERSION_ID`))");
            supportSQLiteDatabase.execSQL(r0.f14067g);
            supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '27232f3147ebeb56f62a5247de27ec88')");
        }

        public void b(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `EVENT`");
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `TEMP_EVENT`");
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `ENCRYPT`");
            if (AppDatabase_Impl.this.f13849h != null) {
                int size = AppDatabase_Impl.this.f13849h.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((RoomDatabase.b) AppDatabase_Impl.this.f13849h.get(i10)).b(supportSQLiteDatabase);
                }
            }
        }

        /* access modifiers changed from: protected */
        public void c(SupportSQLiteDatabase supportSQLiteDatabase) {
            if (AppDatabase_Impl.this.f13849h != null) {
                int size = AppDatabase_Impl.this.f13849h.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((RoomDatabase.b) AppDatabase_Impl.this.f13849h.get(i10)).a(supportSQLiteDatabase);
                }
            }
        }

        public void d(SupportSQLiteDatabase supportSQLiteDatabase) {
            SupportSQLiteDatabase unused = AppDatabase_Impl.this.f13842a = supportSQLiteDatabase;
            AppDatabase_Impl.this.D(supportSQLiteDatabase);
            if (AppDatabase_Impl.this.f13849h != null) {
                int size = AppDatabase_Impl.this.f13849h.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((RoomDatabase.b) AppDatabase_Impl.this.f13849h.get(i10)).c(supportSQLiteDatabase);
                }
            }
        }

        public void e(SupportSQLiteDatabase supportSQLiteDatabase) {
        }

        public void f(SupportSQLiteDatabase supportSQLiteDatabase) {
            b.b(supportSQLiteDatabase);
        }

        /* access modifiers changed from: protected */
        public s0.c g(SupportSQLiteDatabase supportSQLiteDatabase) {
            SupportSQLiteDatabase supportSQLiteDatabase2 = supportSQLiteDatabase;
            HashMap hashMap = new HashMap(14);
            hashMap.put("EVENT_ID", new TableInfo.a("EVENT_ID", "TEXT", true, 1, (String) null, 1));
            hashMap.put("EVENT_NAME", new TableInfo.a("EVENT_NAME", "TEXT", true, 0, (String) null, 1));
            hashMap.put("USER_ID", new TableInfo.a("USER_ID", "TEXT", false, 0, (String) null, 1));
            hashMap.put("TIME", new TableInfo.a("TIME", "INTEGER", true, 0, (String) null, 1));
            hashMap.put("ENCRYPTED_PARAM", new TableInfo.a("ENCRYPTED_PARAM", "TEXT", false, 0, (String) null, 1));
            hashMap.put("PLAINTEXT_PARAM", new TableInfo.a("PLAINTEXT_PARAM", "TEXT", false, 0, (String) null, 1));
            hashMap.put("LEN", new TableInfo.a("LEN", "INTEGER", true, 0, (String) null, 1));
            hashMap.put("ENCRYPT_VER", new TableInfo.a("ENCRYPT_VER", "INTEGER", true, 0, (String) null, 1));
            hashMap.put("APP_VER", new TableInfo.a("APP_VER", "TEXT", false, 0, (String) null, 1));
            hashMap.put("REGION", new TableInfo.a("REGION", "TEXT", false, 0, (String) null, 1));
            hashMap.put("OS_VER", new TableInfo.a("OS_VER", "TEXT", false, 0, (String) null, 1));
            hashMap.put("LANGUAGE", new TableInfo.a("LANGUAGE", "TEXT", false, 0, (String) null, 1));
            hashMap.put("ENCRYPT_VERSION_ID", new TableInfo.a("ENCRYPT_VERSION_ID", "TEXT", true, 0, (String) null, 1));
            hashMap.put("ACCOUNT_ID", new TableInfo.a("ACCOUNT_ID", "TEXT", true, 0, (String) null, 1));
            TableInfo tableInfo = new TableInfo("EVENT", hashMap, new HashSet(0), new HashSet(0));
            TableInfo a10 = TableInfo.a(supportSQLiteDatabase2, "EVENT");
            if (!tableInfo.equals(a10)) {
                return new s0.c(false, "EVENT(com.tplink.libtpanalytics.database.bean.Event).\n Expected:\n" + tableInfo + "\n Found:\n" + a10);
            }
            HashMap hashMap2 = new HashMap(2);
            hashMap2.put("EVENT_ID", new TableInfo.a("EVENT_ID", "TEXT", true, 1, (String) null, 1));
            hashMap2.put("LEN", new TableInfo.a("LEN", "INTEGER", true, 0, (String) null, 1));
            TableInfo tableInfo2 = new TableInfo("TEMP_EVENT", hashMap2, new HashSet(0), new HashSet(0));
            TableInfo a11 = TableInfo.a(supportSQLiteDatabase2, "TEMP_EVENT");
            if (!tableInfo2.equals(a11)) {
                return new s0.c(false, "TEMP_EVENT(com.tplink.libtpanalytics.database.bean.TempEvent).\n Expected:\n" + tableInfo2 + "\n Found:\n" + a11);
            }
            HashMap hashMap3 = new HashMap(4);
            hashMap3.put("ENCRYPT_VERSION_ID", new TableInfo.a("ENCRYPT_VERSION_ID", "TEXT", true, 1, (String) null, 1));
            hashMap3.put("TRANSFORMATION", new TableInfo.a("TRANSFORMATION", "TEXT", true, 0, (String) null, 1));
            hashMap3.put("KEY", new TableInfo.a("KEY", "TEXT", true, 0, (String) null, 1));
            hashMap3.put("KEY_SIZE", new TableInfo.a("KEY_SIZE", "INTEGER", true, 0, (String) null, 1));
            TableInfo tableInfo3 = new TableInfo("ENCRYPT", hashMap3, new HashSet(0), new HashSet(0));
            TableInfo a12 = TableInfo.a(supportSQLiteDatabase2, "ENCRYPT");
            if (tableInfo3.equals(a12)) {
                return new s0.c(true, (String) null);
            }
            return new s0.c(false, "ENCRYPT(com.tplink.libtpanalytics.database.bean.EncryptInfo).\n Expected:\n" + tableInfo3 + "\n Found:\n" + a12);
        }
    }

    public com.tplink.libtpanalytics.database.dao.a Q() {
        com.tplink.libtpanalytics.database.dao.a aVar;
        if (this.f55200s != null) {
            return this.f55200s;
        }
        synchronized (this) {
            if (this.f55200s == null) {
                this.f55200s = new com.tplink.libtpanalytics.database.dao.b(this);
            }
            aVar = this.f55200s;
        }
        return aVar;
    }

    public c R() {
        c cVar;
        if (this.f55198q != null) {
            return this.f55198q;
        }
        synchronized (this) {
            if (this.f55198q == null) {
                this.f55198q = new d(this);
            }
            cVar = this.f55198q;
        }
        return cVar;
    }

    public e S() {
        e eVar;
        if (this.f55199r != null) {
            return this.f55199r;
        }
        synchronized (this) {
            if (this.f55199r == null) {
                this.f55199r = new f(this);
            }
            eVar = this.f55199r;
        }
        return eVar;
    }

    public void f() {
        super.c();
        SupportSQLiteDatabase writableDatabase = super.s().getWritableDatabase();
        try {
            super.e();
            writableDatabase.execSQL("DELETE FROM `EVENT`");
            writableDatabase.execSQL("DELETE FROM `TEMP_EVENT`");
            writableDatabase.execSQL("DELETE FROM `ENCRYPT`");
            super.O();
        } finally {
            super.k();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    /* access modifiers changed from: protected */
    public o i() {
        return new o(this, new HashMap(0), new HashMap(0), "EVENT", "TEMP_EVENT", "ENCRYPT");
    }

    /* access modifiers changed from: protected */
    public SupportSQLiteOpenHelper j(androidx.room.e eVar) {
        return eVar.f13936c.create(SupportSQLiteOpenHelper.Configuration.a(eVar.f13934a).d(eVar.f13935b).c(new s0(eVar, new a(4), "27232f3147ebeb56f62a5247de27ec88", "098efe27ac38031329ed34b5d0433f1d")).b());
    }
}
