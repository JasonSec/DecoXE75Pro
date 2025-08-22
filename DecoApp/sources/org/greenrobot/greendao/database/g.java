package org.greenrobot.greendao.database;

import android.database.sqlite.SQLiteStatement;

public class g implements c {

    /* renamed from: a  reason: collision with root package name */
    private final SQLiteStatement f102685a;

    public g(SQLiteStatement sQLiteStatement) {
        this.f102685a = sQLiteStatement;
    }

    public Object a() {
        return this.f102685a;
    }

    public void bindBlob(int i10, byte[] bArr) {
        this.f102685a.bindBlob(i10, bArr);
    }

    public void bindDouble(int i10, double d10) {
        this.f102685a.bindDouble(i10, d10);
    }

    public void bindLong(int i10, long j10) {
        this.f102685a.bindLong(i10, j10);
    }

    public void bindNull(int i10) {
        this.f102685a.bindNull(i10);
    }

    public void bindString(int i10, String str) {
        this.f102685a.bindString(i10, str);
    }

    public void clearBindings() {
        this.f102685a.clearBindings();
    }

    public void close() {
        this.f102685a.close();
    }

    public void execute() {
        this.f102685a.execute();
    }

    public long executeInsert() {
        return this.f102685a.executeInsert();
    }

    public long simpleQueryForLong() {
        return this.f102685a.simpleQueryForLong();
    }
}
