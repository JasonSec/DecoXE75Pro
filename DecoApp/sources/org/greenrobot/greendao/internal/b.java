package org.greenrobot.greendao.internal;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;

public final class b implements Cursor {

    /* renamed from: a  reason: collision with root package name */
    private final CursorWindow f102703a;

    /* renamed from: b  reason: collision with root package name */
    private int f102704b;

    /* renamed from: c  reason: collision with root package name */
    private final int f102705c;

    public b(CursorWindow cursorWindow) {
        this.f102703a = cursorWindow;
        this.f102705c = cursorWindow.getNumRows();
    }

    public void close() {
        throw new UnsupportedOperationException();
    }

    public void copyStringToBuffer(int i10, CharArrayBuffer charArrayBuffer) {
        throw new UnsupportedOperationException();
    }

    public void deactivate() {
        throw new UnsupportedOperationException();
    }

    public byte[] getBlob(int i10) {
        return this.f102703a.getBlob(this.f102704b, i10);
    }

    public int getColumnCount() {
        throw new UnsupportedOperationException();
    }

    public int getColumnIndex(String str) {
        throw new UnsupportedOperationException();
    }

    public int getColumnIndexOrThrow(String str) throws IllegalArgumentException {
        throw new UnsupportedOperationException();
    }

    public String getColumnName(int i10) {
        throw new UnsupportedOperationException();
    }

    public String[] getColumnNames() {
        throw new UnsupportedOperationException();
    }

    public int getCount() {
        return this.f102703a.getNumRows();
    }

    public double getDouble(int i10) {
        return this.f102703a.getDouble(this.f102704b, i10);
    }

    public Bundle getExtras() {
        throw new UnsupportedOperationException();
    }

    public float getFloat(int i10) {
        return this.f102703a.getFloat(this.f102704b, i10);
    }

    public int getInt(int i10) {
        return this.f102703a.getInt(this.f102704b, i10);
    }

    public long getLong(int i10) {
        return this.f102703a.getLong(this.f102704b, i10);
    }

    public Uri getNotificationUri() {
        return null;
    }

    public int getPosition() {
        return this.f102704b;
    }

    public short getShort(int i10) {
        return this.f102703a.getShort(this.f102704b, i10);
    }

    public String getString(int i10) {
        return this.f102703a.getString(this.f102704b, i10);
    }

    public int getType(int i10) {
        throw new UnsupportedOperationException();
    }

    public boolean getWantsAllOnMoveCalls() {
        throw new UnsupportedOperationException();
    }

    public boolean isAfterLast() {
        throw new UnsupportedOperationException();
    }

    public boolean isBeforeFirst() {
        throw new UnsupportedOperationException();
    }

    public boolean isClosed() {
        throw new UnsupportedOperationException();
    }

    public boolean isFirst() {
        return this.f102704b == 0;
    }

    public boolean isLast() {
        return this.f102704b == this.f102705c - 1;
    }

    public boolean isNull(int i10) {
        return this.f102703a.isNull(this.f102704b, i10);
    }

    public boolean move(int i10) {
        return moveToPosition(this.f102704b + i10);
    }

    public boolean moveToFirst() {
        this.f102704b = 0;
        return this.f102705c > 0;
    }

    public boolean moveToLast() {
        int i10 = this.f102705c;
        if (i10 <= 0) {
            return false;
        }
        this.f102704b = i10 - 1;
        return true;
    }

    public boolean moveToNext() {
        int i10 = this.f102704b;
        if (i10 >= this.f102705c - 1) {
            return false;
        }
        this.f102704b = i10 + 1;
        return true;
    }

    public boolean moveToPosition(int i10) {
        if (i10 < 0 || i10 >= this.f102705c) {
            return false;
        }
        this.f102704b = i10;
        return true;
    }

    public boolean moveToPrevious() {
        int i10 = this.f102704b;
        if (i10 <= 0) {
            return false;
        }
        this.f102704b = i10 - 1;
        return true;
    }

    public void registerContentObserver(ContentObserver contentObserver) {
        throw new UnsupportedOperationException();
    }

    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        throw new UnsupportedOperationException();
    }

    public boolean requery() {
        throw new UnsupportedOperationException();
    }

    public Bundle respond(Bundle bundle) {
        throw new UnsupportedOperationException();
    }

    public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
        throw new UnsupportedOperationException();
    }

    public void unregisterContentObserver(ContentObserver contentObserver) {
        throw new UnsupportedOperationException();
    }

    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        throw new UnsupportedOperationException();
    }
}
