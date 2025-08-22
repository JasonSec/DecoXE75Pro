package com.tplink.libtpanalytics.database;

import androidx.annotation.NonNull;
import androidx.sqlite.db.SupportSQLiteDatabase;

public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final k1.b f55202a = new C0439a(1, 2);

    /* renamed from: b  reason: collision with root package name */
    public static final k1.b f55203b = new b(2, 3);

    /* renamed from: c  reason: collision with root package name */
    public static final k1.b f55204c = new c(1, 3);

    /* renamed from: d  reason: collision with root package name */
    public static final k1.b f55205d = new d(3, 4);

    /* renamed from: com.tplink.libtpanalytics.database.a$a  reason: collision with other inner class name */
    class C0439a extends k1.b {
        C0439a(int i10, int i11) {
            super(i10, i11);
        }

        public void a(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.execSQL("ALTER TABLE EVENT ADD COLUMN ENCRYPT_VERSION_ID TEXT NOT NULL DEFAULT ''");
            supportSQLiteDatabase.execSQL("ALTER TABLE TEMP_EVENT ADD COLUMN ENCRYPT_VERSION_ID TEXT NOT NULL DEFAULT ''");
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `ENCRYPT` (`ENCRYPT_VERSION_ID` TEXT NOT NULL, `TRANSFORMATION` TEXT NOT NULL, `KEY` TEXT NOT NULL, `KEY_SIZE` INTEGER NOT NULL, PRIMARY KEY(`ENCRYPT_VERSION_ID`))");
        }
    }

    class b extends k1.b {
        b(int i10, int i11) {
            super(i10, i11);
        }

        public void a(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.execSQL("DROP TABLE TEMP_EVENT");
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `TEMP_EVENT` (`EVENT_ID` TEXT NOT NULL, `LEN` INTEGER NOT NULL, PRIMARY KEY(`EVENT_ID`))");
        }
    }

    class c extends k1.b {
        c(int i10, int i11) {
            super(i10, i11);
        }

        public void a(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.execSQL("ALTER TABLE EVENT ADD COLUMN ENCRYPT_VERSION_ID TEXT NOT NULL DEFAULT ''");
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `ENCRYPT` (`ENCRYPT_VERSION_ID` TEXT NOT NULL, `TRANSFORMATION` TEXT NOT NULL, `KEY` TEXT NOT NULL, `KEY_SIZE` INTEGER NOT NULL, PRIMARY KEY(`ENCRYPT_VERSION_ID`))");
            supportSQLiteDatabase.execSQL("DROP TABLE TEMP_EVENT");
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `TEMP_EVENT` (`EVENT_ID` TEXT NOT NULL, `LEN` INTEGER NOT NULL, PRIMARY KEY(`EVENT_ID`))");
        }
    }

    class d extends k1.b {
        d(int i10, int i11) {
            super(i10, i11);
        }

        public void a(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
            supportSQLiteDatabase.execSQL("ALTER TABLE EVENT ADD COLUMN ACCOUNT_ID TEXT NOT NULL DEFAULT ''");
        }
    }
}
