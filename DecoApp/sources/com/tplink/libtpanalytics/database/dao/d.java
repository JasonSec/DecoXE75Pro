package com.tplink.libtpanalytics.database.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.g;
import androidx.room.h;
import androidx.room.util.e;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.List;

public final class d implements c {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f55220a;

    /* renamed from: b  reason: collision with root package name */
    private final h<vc.b> f55221b;

    /* renamed from: c  reason: collision with root package name */
    private final g<vc.b> f55222c;

    /* renamed from: d  reason: collision with root package name */
    private final SharedSQLiteStatement f55223d;

    class a extends h<vc.b> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        public String e() {
            return "INSERT OR REPLACE INTO `EVENT` (`EVENT_ID`,`EVENT_NAME`,`USER_ID`,`TIME`,`ENCRYPTED_PARAM`,`PLAINTEXT_PARAM`,`LEN`,`ENCRYPT_VER`,`APP_VER`,`REGION`,`OS_VER`,`LANGUAGE`,`ENCRYPT_VERSION_ID`,`ACCOUNT_ID`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* renamed from: t */
        public void i(SupportSQLiteStatement supportSQLiteStatement, vc.b bVar) {
            if (bVar.f() == null) {
                supportSQLiteStatement.bindNull(1);
            } else {
                supportSQLiteStatement.bindString(1, bVar.f());
            }
            if (bVar.g() == null) {
                supportSQLiteStatement.bindNull(2);
            } else {
                supportSQLiteStatement.bindString(2, bVar.g());
            }
            if (bVar.n() == null) {
                supportSQLiteStatement.bindNull(3);
            } else {
                supportSQLiteStatement.bindString(3, bVar.n());
            }
            supportSQLiteStatement.bindLong(4, bVar.m());
            if (bVar.e() == null) {
                supportSQLiteStatement.bindNull(5);
            } else {
                supportSQLiteStatement.bindString(5, bVar.e());
            }
            if (bVar.k() == null) {
                supportSQLiteStatement.bindNull(6);
            } else {
                supportSQLiteStatement.bindString(6, bVar.k());
            }
            supportSQLiteStatement.bindLong(7, (long) bVar.i());
            supportSQLiteStatement.bindLong(8, (long) bVar.c());
            if (bVar.b() == null) {
                supportSQLiteStatement.bindNull(9);
            } else {
                supportSQLiteStatement.bindString(9, bVar.b());
            }
            if (bVar.l() == null) {
                supportSQLiteStatement.bindNull(10);
            } else {
                supportSQLiteStatement.bindString(10, bVar.l());
            }
            if (bVar.j() == null) {
                supportSQLiteStatement.bindNull(11);
            } else {
                supportSQLiteStatement.bindString(11, bVar.j());
            }
            if (bVar.h() == null) {
                supportSQLiteStatement.bindNull(12);
            } else {
                supportSQLiteStatement.bindString(12, bVar.h());
            }
            if (bVar.d() == null) {
                supportSQLiteStatement.bindNull(13);
            } else {
                supportSQLiteStatement.bindString(13, bVar.d());
            }
            if (bVar.a() == null) {
                supportSQLiteStatement.bindNull(14);
            } else {
                supportSQLiteStatement.bindString(14, bVar.a());
            }
        }
    }

    class b extends g<vc.b> {
        b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        public String e() {
            return "DELETE FROM `EVENT` WHERE `EVENT_ID` = ?";
        }

        /* renamed from: m */
        public void i(SupportSQLiteStatement supportSQLiteStatement, vc.b bVar) {
            if (bVar.f() == null) {
                supportSQLiteStatement.bindNull(1);
            } else {
                supportSQLiteStatement.bindString(1, bVar.f());
            }
        }
    }

    class c extends SharedSQLiteStatement {
        c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        public String e() {
            return "DELETE FROM EVENT";
        }
    }

    public d(RoomDatabase roomDatabase) {
        this.f55220a = roomDatabase;
        this.f55221b = new a(roomDatabase);
        this.f55222c = new b(roomDatabase);
        this.f55223d = new c(roomDatabase);
    }

    public void a() {
        this.f55220a.d();
        SupportSQLiteStatement b10 = this.f55223d.b();
        this.f55220a.e();
        try {
            b10.executeUpdateDelete();
            this.f55220a.O();
        } finally {
            this.f55220a.k();
            this.f55223d.h(b10);
        }
    }

    public List<vc.b> b(int i10) {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g("select * from EVENT limit ?, 500", 1);
        g10.bindLong(1, (long) i10);
        this.f55220a.d();
        Cursor f10 = androidx.room.util.b.f(this.f55220a, g10, false, (CancellationSignal) null);
        try {
            int e10 = androidx.room.util.a.e(f10, "EVENT_ID");
            int e11 = androidx.room.util.a.e(f10, "EVENT_NAME");
            int e12 = androidx.room.util.a.e(f10, "USER_ID");
            int e13 = androidx.room.util.a.e(f10, "TIME");
            int e14 = androidx.room.util.a.e(f10, "ENCRYPTED_PARAM");
            int e15 = androidx.room.util.a.e(f10, "PLAINTEXT_PARAM");
            int e16 = androidx.room.util.a.e(f10, "LEN");
            int e17 = androidx.room.util.a.e(f10, "ENCRYPT_VER");
            int e18 = androidx.room.util.a.e(f10, "APP_VER");
            int e19 = androidx.room.util.a.e(f10, "REGION");
            int e20 = androidx.room.util.a.e(f10, "OS_VER");
            int e21 = androidx.room.util.a.e(f10, "LANGUAGE");
            int e22 = androidx.room.util.a.e(f10, "ENCRYPT_VERSION_ID");
            roomSQLiteQuery = g10;
            try {
                int e23 = androidx.room.util.a.e(f10, "ACCOUNT_ID");
                ArrayList arrayList = new ArrayList(f10.getCount());
                while (f10.moveToNext()) {
                    vc.b bVar = new vc.b();
                    ArrayList arrayList2 = arrayList;
                    bVar.t(f10.getString(e10));
                    bVar.u(f10.getString(e11));
                    bVar.B(f10.getString(e12));
                    int i11 = e11;
                    bVar.A(f10.getLong(e13));
                    bVar.s(f10.getString(e14));
                    bVar.y(f10.getString(e15));
                    bVar.w(f10.getInt(e16));
                    bVar.q(f10.getInt(e17));
                    bVar.p(f10.getString(e18));
                    bVar.z(f10.getString(e19));
                    bVar.x(f10.getString(e20));
                    bVar.v(f10.getString(e21));
                    bVar.r(f10.getString(e22));
                    int i12 = e23;
                    bVar.o(f10.getString(i12));
                    ArrayList arrayList3 = arrayList2;
                    arrayList3.add(bVar);
                    e23 = i12;
                    arrayList = arrayList3;
                    e11 = i11;
                }
                ArrayList arrayList4 = arrayList;
                f10.close();
                roomSQLiteQuery.release();
                return arrayList4;
            } catch (Throwable th2) {
                th = th2;
                f10.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            roomSQLiteQuery = g10;
            f10.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    public List<vc.b> c() {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g("SELECT * FROM EVENT", 0);
        this.f55220a.d();
        Cursor f10 = androidx.room.util.b.f(this.f55220a, g10, false, (CancellationSignal) null);
        try {
            int e10 = androidx.room.util.a.e(f10, "EVENT_ID");
            int e11 = androidx.room.util.a.e(f10, "EVENT_NAME");
            int e12 = androidx.room.util.a.e(f10, "USER_ID");
            int e13 = androidx.room.util.a.e(f10, "TIME");
            int e14 = androidx.room.util.a.e(f10, "ENCRYPTED_PARAM");
            int e15 = androidx.room.util.a.e(f10, "PLAINTEXT_PARAM");
            int e16 = androidx.room.util.a.e(f10, "LEN");
            int e17 = androidx.room.util.a.e(f10, "ENCRYPT_VER");
            int e18 = androidx.room.util.a.e(f10, "APP_VER");
            int e19 = androidx.room.util.a.e(f10, "REGION");
            int e20 = androidx.room.util.a.e(f10, "OS_VER");
            int e21 = androidx.room.util.a.e(f10, "LANGUAGE");
            int e22 = androidx.room.util.a.e(f10, "ENCRYPT_VERSION_ID");
            roomSQLiteQuery = g10;
            try {
                int e23 = androidx.room.util.a.e(f10, "ACCOUNT_ID");
                ArrayList arrayList = new ArrayList(f10.getCount());
                while (f10.moveToNext()) {
                    vc.b bVar = new vc.b();
                    ArrayList arrayList2 = arrayList;
                    bVar.t(f10.getString(e10));
                    bVar.u(f10.getString(e11));
                    bVar.B(f10.getString(e12));
                    int i10 = e11;
                    bVar.A(f10.getLong(e13));
                    bVar.s(f10.getString(e14));
                    bVar.y(f10.getString(e15));
                    bVar.w(f10.getInt(e16));
                    bVar.q(f10.getInt(e17));
                    bVar.p(f10.getString(e18));
                    bVar.z(f10.getString(e19));
                    bVar.x(f10.getString(e20));
                    bVar.v(f10.getString(e21));
                    bVar.r(f10.getString(e22));
                    int i11 = e23;
                    bVar.o(f10.getString(i11));
                    ArrayList arrayList3 = arrayList2;
                    arrayList3.add(bVar);
                    e23 = i11;
                    arrayList = arrayList3;
                    e11 = i10;
                }
                ArrayList arrayList4 = arrayList;
                f10.close();
                roomSQLiteQuery.release();
                return arrayList4;
            } catch (Throwable th2) {
                th = th2;
                f10.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            roomSQLiteQuery = g10;
            f10.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    public int count() {
        int i10 = 0;
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g("SELECT count(*) FROM EVENT", 0);
        this.f55220a.d();
        Cursor f10 = androidx.room.util.b.f(this.f55220a, g10, false, (CancellationSignal) null);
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

    public List<String> d() {
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g("SELECT DISTINCT ACCOUNT_ID FROM EVENT", 0);
        this.f55220a.d();
        Cursor f10 = androidx.room.util.b.f(this.f55220a, g10, false, (CancellationSignal) null);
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

    public void e(vc.b... bVarArr) {
        this.f55220a.d();
        this.f55220a.e();
        try {
            this.f55222c.l(bVarArr);
            this.f55220a.O();
        } finally {
            this.f55220a.k();
        }
    }

    public List<vc.c> f() {
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g("SELECT EVENT_ID, LEN FROM EVENT Order by TIME Desc , EVENT_ID Desc", 0);
        this.f55220a.d();
        Cursor f10 = androidx.room.util.b.f(this.f55220a, g10, false, (CancellationSignal) null);
        try {
            int e10 = androidx.room.util.a.e(f10, "EVENT_ID");
            int e11 = androidx.room.util.a.e(f10, "LEN");
            ArrayList arrayList = new ArrayList(f10.getCount());
            while (f10.moveToNext()) {
                vc.c cVar = new vc.c();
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

    public void g(List<vc.b> list) {
        this.f55220a.d();
        this.f55220a.e();
        try {
            this.f55222c.k(list);
            this.f55220a.O();
        } finally {
            this.f55220a.k();
        }
    }

    public List<vc.b> h() {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g("SELECT * FROM EVENT Order by TIME Desc , EVENT_ID Desc", 0);
        this.f55220a.d();
        Cursor f10 = androidx.room.util.b.f(this.f55220a, g10, false, (CancellationSignal) null);
        try {
            int e10 = androidx.room.util.a.e(f10, "EVENT_ID");
            int e11 = androidx.room.util.a.e(f10, "EVENT_NAME");
            int e12 = androidx.room.util.a.e(f10, "USER_ID");
            int e13 = androidx.room.util.a.e(f10, "TIME");
            int e14 = androidx.room.util.a.e(f10, "ENCRYPTED_PARAM");
            int e15 = androidx.room.util.a.e(f10, "PLAINTEXT_PARAM");
            int e16 = androidx.room.util.a.e(f10, "LEN");
            int e17 = androidx.room.util.a.e(f10, "ENCRYPT_VER");
            int e18 = androidx.room.util.a.e(f10, "APP_VER");
            int e19 = androidx.room.util.a.e(f10, "REGION");
            int e20 = androidx.room.util.a.e(f10, "OS_VER");
            int e21 = androidx.room.util.a.e(f10, "LANGUAGE");
            int e22 = androidx.room.util.a.e(f10, "ENCRYPT_VERSION_ID");
            roomSQLiteQuery = g10;
            try {
                int e23 = androidx.room.util.a.e(f10, "ACCOUNT_ID");
                ArrayList arrayList = new ArrayList(f10.getCount());
                while (f10.moveToNext()) {
                    vc.b bVar = new vc.b();
                    ArrayList arrayList2 = arrayList;
                    bVar.t(f10.getString(e10));
                    bVar.u(f10.getString(e11));
                    bVar.B(f10.getString(e12));
                    int i10 = e11;
                    bVar.A(f10.getLong(e13));
                    bVar.s(f10.getString(e14));
                    bVar.y(f10.getString(e15));
                    bVar.w(f10.getInt(e16));
                    bVar.q(f10.getInt(e17));
                    bVar.p(f10.getString(e18));
                    bVar.z(f10.getString(e19));
                    bVar.x(f10.getString(e20));
                    bVar.v(f10.getString(e21));
                    bVar.r(f10.getString(e22));
                    int i11 = e23;
                    bVar.o(f10.getString(i11));
                    ArrayList arrayList3 = arrayList2;
                    arrayList3.add(bVar);
                    e23 = i11;
                    arrayList = arrayList3;
                    e11 = i10;
                }
                ArrayList arrayList4 = arrayList;
                f10.close();
                roomSQLiteQuery.release();
                return arrayList4;
            } catch (Throwable th2) {
                th = th2;
                f10.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            roomSQLiteQuery = g10;
            f10.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    public List<vc.b> i(List<String> list) {
        RoomSQLiteQuery roomSQLiteQuery;
        StringBuilder d10 = e.d();
        d10.append("SELECT ");
        d10.append("*");
        d10.append(" FROM EVENT WHERE EVENT_ID IN (");
        int size = list.size();
        e.a(d10, size);
        d10.append(")");
        RoomSQLiteQuery g10 = RoomSQLiteQuery.g(d10.toString(), size + 0);
        int i10 = 1;
        for (String next : list) {
            if (next == null) {
                g10.bindNull(i10);
            } else {
                g10.bindString(i10, next);
            }
            i10++;
        }
        this.f55220a.d();
        Cursor f10 = androidx.room.util.b.f(this.f55220a, g10, false, (CancellationSignal) null);
        try {
            int e10 = androidx.room.util.a.e(f10, "EVENT_ID");
            int e11 = androidx.room.util.a.e(f10, "EVENT_NAME");
            int e12 = androidx.room.util.a.e(f10, "USER_ID");
            int e13 = androidx.room.util.a.e(f10, "TIME");
            int e14 = androidx.room.util.a.e(f10, "ENCRYPTED_PARAM");
            int e15 = androidx.room.util.a.e(f10, "PLAINTEXT_PARAM");
            int e16 = androidx.room.util.a.e(f10, "LEN");
            int e17 = androidx.room.util.a.e(f10, "ENCRYPT_VER");
            int e18 = androidx.room.util.a.e(f10, "APP_VER");
            int e19 = androidx.room.util.a.e(f10, "REGION");
            int e20 = androidx.room.util.a.e(f10, "OS_VER");
            int e21 = androidx.room.util.a.e(f10, "LANGUAGE");
            int e22 = androidx.room.util.a.e(f10, "ENCRYPT_VERSION_ID");
            roomSQLiteQuery = g10;
            try {
                int e23 = androidx.room.util.a.e(f10, "ACCOUNT_ID");
                ArrayList arrayList = new ArrayList(f10.getCount());
                while (f10.moveToNext()) {
                    vc.b bVar = new vc.b();
                    ArrayList arrayList2 = arrayList;
                    bVar.t(f10.getString(e10));
                    bVar.u(f10.getString(e11));
                    bVar.B(f10.getString(e12));
                    int i11 = e11;
                    int i12 = e12;
                    bVar.A(f10.getLong(e13));
                    bVar.s(f10.getString(e14));
                    bVar.y(f10.getString(e15));
                    bVar.w(f10.getInt(e16));
                    bVar.q(f10.getInt(e17));
                    bVar.p(f10.getString(e18));
                    bVar.z(f10.getString(e19));
                    bVar.x(f10.getString(e20));
                    bVar.v(f10.getString(e21));
                    bVar.r(f10.getString(e22));
                    int i13 = e23;
                    bVar.o(f10.getString(i13));
                    ArrayList arrayList3 = arrayList2;
                    arrayList3.add(bVar);
                    e23 = i13;
                    e11 = i11;
                    arrayList = arrayList3;
                    e12 = i12;
                }
                ArrayList arrayList4 = arrayList;
                f10.close();
                roomSQLiteQuery.release();
                return arrayList4;
            } catch (Throwable th2) {
                th = th2;
                f10.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            roomSQLiteQuery = g10;
            f10.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    public void j(vc.b... bVarArr) {
        this.f55220a.d();
        this.f55220a.e();
        try {
            this.f55221b.l(bVarArr);
            this.f55220a.O();
        } finally {
            this.f55220a.k();
        }
    }
}
