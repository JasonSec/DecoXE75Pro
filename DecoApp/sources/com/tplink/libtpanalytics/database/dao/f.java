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
import vc.c;

public final class f implements e {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f55227a;

    /* renamed from: b  reason: collision with root package name */
    private final h<c> f55228b;

    /* renamed from: c  reason: collision with root package name */
    private final SharedSQLiteStatement f55229c;

    class a extends h<c> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `TEMP_EVENT` (`EVENT_ID`,`LEN`) VALUES (?,?)";
        }

        /* renamed from: t */
        public void i(SupportSQLiteStatement supportSQLiteStatement, c cVar) {
            if (cVar.a() == null) {
                supportSQLiteStatement.bindNull(1);
            } else {
                supportSQLiteStatement.bindString(1, cVar.a());
            }
            supportSQLiteStatement.bindLong(2, (long) cVar.b());
        }
    }

    class b extends SharedSQLiteStatement {
        b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        public String e() {
            return "DELETE FROM TEMP_EVENT";
        }
    }

    public f(RoomDatabase roomDatabase) {
        this.f55227a = roomDatabase;
        this.f55228b = new a(roomDatabase);
        this.f55229c = new b(roomDatabase);
    }

    public void a() {
        this.f55227a.d();
        SupportSQLiteStatement b10 = this.f55229c.b();
        this.f55227a.e();
        try {
            b10.executeUpdateDelete();
            this.f55227a.O();
        } finally {
            this.f55227a.k();
            this.f55229c.h(b10);
        }
    }

    public List<String> b(int i10) {
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g("select EVENT_ID from TEMP_EVENT limit ?, 300", 1);
        g10.bindLong(1, (long) i10);
        this.f55227a.d();
        Cursor f10 = androidx.room.util.b.f(this.f55227a, g10, false, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(f10.getCount());
            while (f10.moveToNext()) {
                arrayList.add(f10.getString(0));
            }
            return arrayList;
        } finally {
            f10.close();
            g10.release();
        }
    }

    public List<c> c() {
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g("SELECT * FROM TEMP_EVENT", 0);
        this.f55227a.d();
        Cursor f10 = androidx.room.util.b.f(this.f55227a, g10, false, (CancellationSignal) null);
        try {
            int e10 = androidx.room.util.a.e(f10, "EVENT_ID");
            int e11 = androidx.room.util.a.e(f10, "LEN");
            ArrayList arrayList = new ArrayList(f10.getCount());
            while (f10.moveToNext()) {
                c cVar = new c();
                cVar.c(f10.getString(e10));
                cVar.d(f10.getInt(e11));
                arrayList.add(cVar);
            }
            return arrayList;
        } finally {
            f10.close();
            g10.release();
        }
    }

    public int count() {
        int i10 = 0;
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g("SELECT count(*) FROM TEMP_EVENT", 0);
        this.f55227a.d();
        Cursor f10 = androidx.room.util.b.f(this.f55227a, g10, false, (CancellationSignal) null);
        try {
            if (f10.moveToFirst()) {
                i10 = f10.getInt(0);
            }
            return i10;
        } finally {
            f10.close();
            g10.release();
        }
    }

    public void d(List<c> list) {
        this.f55227a.d();
        this.f55227a.e();
        try {
            this.f55228b.j(list);
            this.f55227a.O();
        } finally {
            this.f55227a.k();
        }
    }
}
