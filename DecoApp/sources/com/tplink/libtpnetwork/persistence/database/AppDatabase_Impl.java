package com.tplink.libtpnetwork.persistence.database;

import androidx.annotation.NonNull;
import androidx.room.RoomDatabase;
import androidx.room.o;
import androidx.room.r0;
import androidx.room.s0;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.tplink.libtpnetwork.persistence.database.dao.b;
import com.tplink.libtpnetwork.persistence.database.dao.c;
import com.tplink.libtpnetwork.persistence.database.dao.d;
import com.tplink.libtpnetwork.persistence.database.dao.e;
import com.tplink.libtpnetwork.persistence.database.dao.f;
import com.tplink.libtpnetwork.persistence.database.dao.g;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class AppDatabase_Impl extends AppDatabase {

    /* renamed from: r  reason: collision with root package name */
    private volatile b f56748r;

    /* renamed from: s  reason: collision with root package name */
    private volatile d f56749s;

    /* renamed from: t  reason: collision with root package name */
    private volatile f f56750t;

    class a extends s0.b {
        a(int i10) {
            super(i10);
        }

        public void a(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `billing` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `account_id` TEXT, `package_name` TEXT, `sku` TEXT, `purchase_token` TEXT)");
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `CLOUD_MODULE_INFO` (`ACCOUNT_KEY` TEXT NOT NULL, `MODULE_TAG` TEXT NOT NULL, `EXTRAS_TAG` TEXT NOT NULL, `EXTRAS` TEXT, PRIMARY KEY(`ACCOUNT_KEY`, `MODULE_TAG`, `EXTRAS_TAG`))");
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `NETWORK_MODULE_INFO` (`NETWORK_KEY` TEXT NOT NULL, `MODULE_TAG` TEXT NOT NULL, `EXTRAS_TAG` TEXT NOT NULL, `EXTRAS` TEXT, `NETWORK_GROUP_ID` TEXT, `NETWORK_MASTER_DEVICE_ID` TEXT, PRIMARY KEY(`NETWORK_KEY`, `MODULE_TAG`, `EXTRAS_TAG`))");
            supportSQLiteDatabase.execSQL(r0.f14067g);
            supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '87d8c8007a9edfd5c62d6c4642a88660')");
        }

        public void b(SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `billing`");
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `CLOUD_MODULE_INFO`");
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `NETWORK_MODULE_INFO`");
            if (AppDatabase_Impl.this.f13849h != null) {
                int size = AppDatabase_Impl.this.f13849h.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((RoomDatabase.b) AppDatabase_Impl.this.f13849h.get(i10)).b(supportSQLiteDatabase);
                }
            }
        }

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
            androidx.room.util.b.b(supportSQLiteDatabase);
        }

        public s0.c g(SupportSQLiteDatabase supportSQLiteDatabase) {
            SupportSQLiteDatabase supportSQLiteDatabase2 = supportSQLiteDatabase;
            HashMap hashMap = new HashMap(5);
            hashMap.put("id", new TableInfo.a("id", "INTEGER", true, 1, (String) null, 1));
            hashMap.put("account_id", new TableInfo.a("account_id", "TEXT", false, 0, (String) null, 1));
            hashMap.put("package_name", new TableInfo.a("package_name", "TEXT", false, 0, (String) null, 1));
            hashMap.put("sku", new TableInfo.a("sku", "TEXT", false, 0, (String) null, 1));
            hashMap.put("purchase_token", new TableInfo.a("purchase_token", "TEXT", false, 0, (String) null, 1));
            TableInfo tableInfo = new TableInfo("billing", hashMap, new HashSet(0), new HashSet(0));
            TableInfo a10 = TableInfo.a(supportSQLiteDatabase2, "billing");
            if (!tableInfo.equals(a10)) {
                return new s0.c(false, "billing(com.tplink.libtpnetwork.persistence.database.po.BillingEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + a10);
            }
            HashMap hashMap2 = new HashMap(4);
            hashMap2.put("ACCOUNT_KEY", new TableInfo.a("ACCOUNT_KEY", "TEXT", true, 1, (String) null, 1));
            hashMap2.put("MODULE_TAG", new TableInfo.a("MODULE_TAG", "TEXT", true, 2, (String) null, 1));
            hashMap2.put("EXTRAS_TAG", new TableInfo.a("EXTRAS_TAG", "TEXT", true, 3, (String) null, 1));
            hashMap2.put("EXTRAS", new TableInfo.a("EXTRAS", "TEXT", false, 0, (String) null, 1));
            TableInfo tableInfo2 = new TableInfo("CLOUD_MODULE_INFO", hashMap2, new HashSet(0), new HashSet(0));
            TableInfo a11 = TableInfo.a(supportSQLiteDatabase2, "CLOUD_MODULE_INFO");
            if (!tableInfo2.equals(a11)) {
                return new s0.c(false, "CLOUD_MODULE_INFO(com.tplink.libtpnetwork.persistence.database.po.CloudModuleEntity).\n Expected:\n" + tableInfo2 + "\n Found:\n" + a11);
            }
            HashMap hashMap3 = new HashMap(6);
            hashMap3.put("NETWORK_KEY", new TableInfo.a("NETWORK_KEY", "TEXT", true, 1, (String) null, 1));
            hashMap3.put("MODULE_TAG", new TableInfo.a("MODULE_TAG", "TEXT", true, 2, (String) null, 1));
            hashMap3.put("EXTRAS_TAG", new TableInfo.a("EXTRAS_TAG", "TEXT", true, 3, (String) null, 1));
            hashMap3.put("EXTRAS", new TableInfo.a("EXTRAS", "TEXT", false, 0, (String) null, 1));
            hashMap3.put("NETWORK_GROUP_ID", new TableInfo.a("NETWORK_GROUP_ID", "TEXT", false, 0, (String) null, 1));
            hashMap3.put("NETWORK_MASTER_DEVICE_ID", new TableInfo.a("NETWORK_MASTER_DEVICE_ID", "TEXT", false, 0, (String) null, 1));
            TableInfo tableInfo3 = new TableInfo("NETWORK_MODULE_INFO", hashMap3, new HashSet(0), new HashSet(0));
            TableInfo a12 = TableInfo.a(supportSQLiteDatabase2, "NETWORK_MODULE_INFO");
            if (tableInfo3.equals(a12)) {
                return new s0.c(true, (String) null);
            }
            return new s0.c(false, "NETWORK_MODULE_INFO(com.tplink.libtpnetwork.persistence.database.po.NetworkModuleEntity).\n Expected:\n" + tableInfo3 + "\n Found:\n" + a12);
        }
    }

    public b Q() {
        b bVar;
        if (this.f56748r != null) {
            return this.f56748r;
        }
        synchronized (this) {
            if (this.f56748r == null) {
                this.f56748r = new c(this);
            }
            bVar = this.f56748r;
        }
        return bVar;
    }

    public d R() {
        d dVar;
        if (this.f56749s != null) {
            return this.f56749s;
        }
        synchronized (this) {
            if (this.f56749s == null) {
                this.f56749s = new e(this);
            }
            dVar = this.f56749s;
        }
        return dVar;
    }

    public f S() {
        f fVar;
        if (this.f56750t != null) {
            return this.f56750t;
        }
        synchronized (this) {
            if (this.f56750t == null) {
                this.f56750t = new g(this);
            }
            fVar = this.f56750t;
        }
        return fVar;
    }

    public void f() {
        super.c();
        SupportSQLiteDatabase writableDatabase = super.s().getWritableDatabase();
        try {
            super.e();
            writableDatabase.execSQL("DELETE FROM `billing`");
            writableDatabase.execSQL("DELETE FROM `CLOUD_MODULE_INFO`");
            writableDatabase.execSQL("DELETE FROM `NETWORK_MODULE_INFO`");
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
        return new o(this, new HashMap(0), new HashMap(0), "billing", "CLOUD_MODULE_INFO", "NETWORK_MODULE_INFO");
    }

    /* access modifiers changed from: protected */
    public SupportSQLiteOpenHelper j(androidx.room.e eVar) {
        return eVar.f13936c.create(SupportSQLiteOpenHelper.Configuration.a(eVar.f13934a).d(eVar.f13935b).c(new s0(eVar, new a(2), "87d8c8007a9edfd5c62d6c4642a88660", "7fb20e32d59236564c37303feb2cff0f")).b());
    }

    public List<k1.b> m(@NonNull Map<Class<? extends k1.a>, k1.a> map) {
        return Arrays.asList(new k1.b[0]);
    }

    public Set<Class<? extends k1.a>> u() {
        return new HashSet();
    }

    /* access modifiers changed from: protected */
    public Map<Class<?>, List<Class<?>>> v() {
        HashMap hashMap = new HashMap();
        hashMap.put(b.class, c.m());
        hashMap.put(d.class, e.o());
        hashMap.put(f.class, g.o());
        return hashMap;
    }
}
