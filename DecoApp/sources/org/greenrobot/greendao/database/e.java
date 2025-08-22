package org.greenrobot.greendao.database;

import net.sqlcipher.database.SQLiteStatement;

public class e implements c {

    /* renamed from: a  reason: collision with root package name */
    private final SQLiteStatement f102683a;

    public e(SQLiteStatement sQLiteStatement) {
        this.f102683a = sQLiteStatement;
    }

    public Object a() {
        return this.f102683a;
    }

    public void bindBlob(int i10, byte[] bArr) {
        this.f102683a.bindBlob(i10, bArr);
    }

    public void bindDouble(int i10, double d10) {
        this.f102683a.bindDouble(i10, d10);
    }

    public void bindLong(int i10, long j10) {
        this.f102683a.bindLong(i10, j10);
    }

    public void bindNull(int i10) {
        this.f102683a.bindNull(i10);
    }

    public void bindString(int i10, String str) {
        this.f102683a.bindString(i10, str);
    }

    public void clearBindings() {
        this.f102683a.clearBindings();
    }

    public void close() {
        this.f102683a.close();
    }

    public void execute() {
        this.f102683a.execute();
    }

    public long executeInsert() {
        return this.f102683a.executeInsert();
    }

    public long simpleQueryForLong() {
        return this.f102683a.simpleQueryForLong();
    }
}
