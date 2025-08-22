package com.tplink.libtpnetwork.persistence.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.google.gson.Gson;
import com.google.gson.f;
import com.google.gson.i;
import com.google.gson.k;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import md.c;
import td.a;

public class b extends k1.b {

    /* renamed from: d  reason: collision with root package name */
    private static final String f56752d = "AppRoomMigration";

    /* renamed from: e  reason: collision with root package name */
    private static final String f56753e = "tplink_aria.db";

    /* renamed from: f  reason: collision with root package name */
    private static final Gson f56754f = rd.b.a();

    /* renamed from: g  reason: collision with root package name */
    private static final String f56755g = "ACCOUNT_BELONG";

    /* renamed from: h  reason: collision with root package name */
    private static final String f56756h = "STATUS";

    /* renamed from: i  reason: collision with root package name */
    private static final String f56757i = "UP_SPEED";

    /* renamed from: j  reason: collision with root package name */
    private static final String f56758j = "DOWN_SPEED";

    /* renamed from: k  reason: collision with root package name */
    private static final String f56759k = "LAST_SPEED_TEST_TIME";

    /* renamed from: l  reason: collision with root package name */
    private static final String f56760l = "MAC";

    /* renamed from: m  reason: collision with root package name */
    private static final String f56761m = "NETWORK_MODULE_INFO";

    /* renamed from: n  reason: collision with root package name */
    private static final String f56762n = "NETWORK_KEY";

    /* renamed from: o  reason: collision with root package name */
    private static final String f56763o = "MODULE_TAG";

    /* renamed from: p  reason: collision with root package name */
    private static final String f56764p = "EXTRAS_TAG";

    /* renamed from: q  reason: collision with root package name */
    private static final String f56765q = "EXTRAS";

    /* renamed from: r  reason: collision with root package name */
    private static final String f56766r = "NETWORK_GROUP_ID";

    /* renamed from: s  reason: collision with root package name */
    private static final String f56767s = "NETWORK_MASTER_DEVICE_ID";

    /* renamed from: c  reason: collision with root package name */
    private final Context f56768c;

    public b(Context context) {
        super(1, 2);
        this.f56768c = context;
    }

    private String c(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0) {
            return null;
        }
        return cursor.getString(columnIndex);
    }

    private static long d(String str) {
        try {
            return Long.parseLong(str);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean e(File file, String str) {
        return !"deco_model".equals(str);
    }

    private Map<String, f> f(SupportSQLiteDatabase supportSQLiteDatabase) {
        HashMap hashMap = new HashMap();
        Cursor cursor = null;
        try {
            Cursor query = supportSQLiteDatabase.query("SELECT * FROM SPEED_TEST_BEAN");
            while (query.moveToNext()) {
                String c10 = c(query, f56755g);
                if (c10 != null) {
                    String c11 = c(query, f56756h);
                    if (c11 != null) {
                        long d10 = d(c(query, f56759k));
                        if (d10 > 0) {
                            k kVar = new k();
                            kVar.W(NotificationCompat.F0, c11);
                            kVar.V("last_speed_test_time", Long.valueOf(d10));
                            kVar.S("ever_tested", Boolean.TRUE);
                            kVar.W("mac", c(query, f56760l));
                            kVar.V("up_speed", Long.valueOf(d(c(query, f56757i))));
                            kVar.V("down_speed", Long.valueOf(d(c(query, f56758j))));
                            f fVar = (f) hashMap.get(c10);
                            if (fVar == null) {
                                fVar = new f();
                                hashMap.put(c10, fVar);
                            }
                            fVar.Q(kVar);
                        }
                    }
                }
            }
            query.close();
            return hashMap;
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    private List<c> h(String str, File file) {
        if (!file.exists() || !file.isDirectory()) {
            return Collections.emptyList();
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(listFiles.length);
        String name = file.getName();
        for (File file2 : listFiles) {
            Object a10 = com.tplink.libtputility.serialize.b.a(file.getAbsolutePath(), file2.getName());
            if (a10 instanceof String) {
                c cVar = new c();
                cVar.k(str);
                cVar.i(name);
                cVar.h(file2.getName());
                cVar.g((String) a10);
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    private List<c> i(File file) {
        File file2 = new File(file, "com/tplink/model");
        if (!file2.exists() || !file2.isDirectory()) {
            return Collections.emptyList();
        }
        File[] listFiles = file2.listFiles();
        if (listFiles == null) {
            return Collections.emptyList();
        }
        String name = file.getName();
        ArrayList arrayList = new ArrayList();
        for (File h10 : listFiles) {
            arrayList.addAll(h(name, h10));
        }
        return arrayList;
    }

    /* JADX INFO: finally extract failed */
    private void j(SupportSQLiteDatabase supportSQLiteDatabase) {
        File file = new File(this.f56768c.getCacheDir(), "model_cache");
        if (file.exists() && file.isDirectory()) {
            a.e(f56752d, "migrateNetworkModelCache");
            ArrayList<c> arrayList = new ArrayList<>();
            com.tplink.libtputility.serialize.b.g(this.f56768c);
            File[] listFiles = file.listFiles(new a());
            if (listFiles != null) {
                for (File i10 : listFiles) {
                    arrayList.addAll(i(i10));
                }
                if (!arrayList.isEmpty()) {
                    supportSQLiteDatabase.beginTransaction();
                    try {
                        ContentValues contentValues = new ContentValues();
                        for (c cVar : arrayList) {
                            contentValues.put(f56762n, cVar.e());
                            contentValues.put(f56763o, cVar.c());
                            contentValues.put(f56764p, cVar.b());
                            contentValues.put(f56765q, cVar.a());
                            supportSQLiteDatabase.insert(f56761m, 4, contentValues);
                            contentValues.clear();
                        }
                        supportSQLiteDatabase.setTransactionSuccessful();
                        supportSQLiteDatabase.endTransaction();
                        qd.b.d(file);
                        a.e(f56752d, "migrateNetworkModelCache done");
                    } catch (Throwable th2) {
                        supportSQLiteDatabase.endTransaction();
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX INFO: finally extract failed */
    private void k(SupportSQLiteDatabase supportSQLiteDatabase) {
        a.e(f56752d, "migrateObsoleteDatabase");
        supportSQLiteDatabase.beginTransaction();
        try {
            Map<String, f> f10 = f(supportSQLiteDatabase);
            ContentValues contentValues = new ContentValues();
            for (Map.Entry next : f10.entrySet()) {
                String[] split = ((String) next.getKey()).split("_", 2);
                if (split.length == 2 && next.getValue() != null) {
                    if (((f) next.getValue()).size() > 0) {
                        contentValues.put(f56762n, xd.a.r((String) next.getKey()));
                        contentValues.put(f56763o, "SpeedTestModel");
                        contentValues.put(f56764p, "speedTestBeanList");
                        contentValues.put(f56765q, f56754f.y((i) next.getValue()));
                        contentValues.put(f56766r, split[0]);
                        contentValues.put(f56767s, split[1]);
                        supportSQLiteDatabase.insert(f56761m, 4, contentValues);
                        contentValues.clear();
                    }
                }
            }
            supportSQLiteDatabase.setTransactionSuccessful();
            supportSQLiteDatabase.endTransaction();
            a.e(f56752d, "migrateObsoleteDatabase done");
        } catch (Throwable th2) {
            supportSQLiteDatabase.endTransaction();
            throw th2;
        }
    }

    public void a(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
        g(supportSQLiteDatabase, false);
    }

    public void g(@NonNull SupportSQLiteDatabase supportSQLiteDatabase, boolean z10) {
        a.e(f56752d, "Database migrate fromCreated " + z10);
        supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS NETWORK_MODULE_INFO (NETWORK_KEY TEXT NOT NULL, MODULE_TAG TEXT NOT NULL, EXTRAS_TAG TEXT NOT NULL, EXTRAS TEXT, NETWORK_GROUP_ID TEXT, NETWORK_MASTER_DEVICE_ID TEXT, PRIMARY KEY(NETWORK_KEY, MODULE_TAG, EXTRAS_TAG))");
        supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS CLOUD_MODULE_INFO (ACCOUNT_KEY TEXT NOT NULL, MODULE_TAG TEXT NOT NULL, EXTRAS_TAG TEXT NOT NULL, EXTRAS TEXT, PRIMARY KEY(ACCOUNT_KEY, MODULE_TAG, EXTRAS_TAG))");
        if (!z10) {
            supportSQLiteDatabase.execSQL("ALTER TABLE billing RENAME TO billing_temp");
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `billing` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `account_id` TEXT, `package_name` TEXT, `sku` TEXT, `purchase_token` TEXT)");
            supportSQLiteDatabase.execSQL("INSERT INTO billing select * FROM billing_temp;");
        }
        File databasePath = this.f56768c.getDatabasePath(f56753e);
        if (databasePath.exists()) {
            supportSQLiteDatabase.execSQL(String.format("ATTACH DATABASE '%s' AS tplink_aria KEY '';", new Object[]{databasePath.getAbsolutePath()}));
            k(supportSQLiteDatabase);
            try {
                supportSQLiteDatabase.execSQL("DETACH DATABASE tplink_aria;");
            } catch (Exception unused) {
            }
            this.f56768c.deleteDatabase(f56753e);
        }
        j(supportSQLiteDatabase);
    }
}
