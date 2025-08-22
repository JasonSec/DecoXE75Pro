package com.tplink.libtpanalytics.database.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.h;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.List;

public final class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f55215a;

    /* renamed from: b  reason: collision with root package name */
    private final h<vc.a> f55216b;

    /* renamed from: c  reason: collision with root package name */
    private final SharedSQLiteStatement f55217c;

    class a extends h<vc.a> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `ENCRYPT` (`ENCRYPT_VERSION_ID`,`TRANSFORMATION`,`KEY`,`KEY_SIZE`) VALUES (?,?,?,?)";
        }

        /* renamed from: t */
        public void i(SupportSQLiteStatement supportSQLiteStatement, vc.a aVar) {
            if (aVar.a() == null) {
                supportSQLiteStatement.bindNull(1);
            } else {
                supportSQLiteStatement.bindString(1, aVar.a());
            }
            if (aVar.d() == null) {
                supportSQLiteStatement.bindNull(2);
            } else {
                supportSQLiteStatement.bindString(2, aVar.d());
            }
            if (aVar.b() == null) {
                supportSQLiteStatement.bindNull(3);
            } else {
                supportSQLiteStatement.bindString(3, aVar.b());
            }
            supportSQLiteStatement.bindLong(4, (long) aVar.c());
        }
    }

    /* renamed from: com.tplink.libtpanalytics.database.dao.b$b  reason: collision with other inner class name */
    class C0440b extends SharedSQLiteStatement {
        C0440b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        public String e() {
            return "DELETE FROM ENCRYPT";
        }
    }

    public b(RoomDatabase roomDatabase) {
        this.f55215a = roomDatabase;
        this.f55216b = new a(roomDatabase);
        this.f55217c = new C0440b(roomDatabase);
    }

    public void a() {
        this.f55215a.d();
        SupportSQLiteStatement b10 = this.f55217c.b();
        this.f55215a.e();
        try {
            b10.executeUpdateDelete();
            this.f55215a.O();
        } finally {
            this.f55215a.k();
            this.f55217c.h(b10);
        }
    }

    public List<vc.a> c() {
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g("SELECT * FROM ENCRYPT", 0);
        this.f55215a.d();
        Cursor f10 = androidx.room.util.b.f(this.f55215a, g10, false, (CancellationSignal) null);
        try {
            int e10 = androidx.room.util.a.e(f10, "ENCRYPT_VERSION_ID");
            int e11 = androidx.room.util.a.e(f10, "TRANSFORMATION");
            int e12 = androidx.room.util.a.e(f10, "KEY");
            int e13 = androidx.room.util.a.e(f10, "KEY_SIZE");
            ArrayList arrayList = new ArrayList(f10.getCount());
            while (f10.moveToNext()) {
                vc.a aVar = new vc.a();
                aVar.e(f10.getString(e10));
                aVar.h(f10.getString(e11));
                aVar.f(f10.getString(e12));
                aVar.g(f10.getInt(e13));
                arrayList.add(aVar);
            }
            return arrayList;
        } finally {
            f10.close();
            g10.release();
        }
    }

    public void d(vc.a... aVarArr) {
        this.f55215a.d();
        this.f55215a.e();
        try {
            this.f55216b.l(aVarArr);
            this.f55215a.O();
        } finally {
            this.f55215a.k();
        }
    }
}
