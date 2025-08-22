package net.sqlcipher;

import android.database.CharArrayBuffer;

public abstract class AbstractWindowedCursor extends AbstractCursor {
    protected CursorWindow mWindow;

    /* access modifiers changed from: protected */
    public void checkPosition() {
        super.checkPosition();
        if (this.mWindow == null) {
            throw new StaleDataException("Access closed cursor");
        }
    }

    public void copyStringToBuffer(int i10, CharArrayBuffer charArrayBuffer) {
        checkPosition();
        synchronized (this.mUpdatedRows) {
            if (isFieldUpdated(i10)) {
                super.copyStringToBuffer(i10, charArrayBuffer);
            }
        }
        this.mWindow.copyStringToBuffer(this.mPos, i10, charArrayBuffer);
    }

    public byte[] getBlob(int i10) {
        checkPosition();
        synchronized (this.mUpdatedRows) {
            if (!isFieldUpdated(i10)) {
                return this.mWindow.getBlob(this.mPos, i10);
            }
            byte[] bArr = (byte[]) getUpdatedField(i10);
            return bArr;
        }
    }

    public double getDouble(int i10) {
        checkPosition();
        synchronized (this.mUpdatedRows) {
            if (!isFieldUpdated(i10)) {
                return this.mWindow.getDouble(this.mPos, i10);
            }
            double doubleValue = ((Number) getUpdatedField(i10)).doubleValue();
            return doubleValue;
        }
    }

    public float getFloat(int i10) {
        checkPosition();
        synchronized (this.mUpdatedRows) {
            if (!isFieldUpdated(i10)) {
                return this.mWindow.getFloat(this.mPos, i10);
            }
            float floatValue = ((Number) getUpdatedField(i10)).floatValue();
            return floatValue;
        }
    }

    public int getInt(int i10) {
        checkPosition();
        synchronized (this.mUpdatedRows) {
            if (!isFieldUpdated(i10)) {
                return this.mWindow.getInt(this.mPos, i10);
            }
            int intValue = ((Number) getUpdatedField(i10)).intValue();
            return intValue;
        }
    }

    public long getLong(int i10) {
        checkPosition();
        synchronized (this.mUpdatedRows) {
            if (!isFieldUpdated(i10)) {
                return this.mWindow.getLong(this.mPos, i10);
            }
            long longValue = ((Number) getUpdatedField(i10)).longValue();
            return longValue;
        }
    }

    public short getShort(int i10) {
        checkPosition();
        synchronized (this.mUpdatedRows) {
            if (!isFieldUpdated(i10)) {
                return this.mWindow.getShort(this.mPos, i10);
            }
            short shortValue = ((Number) getUpdatedField(i10)).shortValue();
            return shortValue;
        }
    }

    public String getString(int i10) {
        checkPosition();
        synchronized (this.mUpdatedRows) {
            if (!isFieldUpdated(i10)) {
                return this.mWindow.getString(this.mPos, i10);
            }
            String str = (String) getUpdatedField(i10);
            return str;
        }
    }

    public int getType(int i10) {
        checkPosition();
        return this.mWindow.getType(this.mPos, i10);
    }

    public CursorWindow getWindow() {
        return this.mWindow;
    }

    public boolean hasWindow() {
        return this.mWindow != null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001b, code lost:
        return r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isBlob(int r3) {
        /*
            r2 = this;
            r2.checkPosition()
            java.util.HashMap<java.lang.Long, java.util.Map<java.lang.String, java.lang.Object>> r0 = r2.mUpdatedRows
            monitor-enter(r0)
            boolean r1 = r2.isFieldUpdated(r3)     // Catch:{ all -> 0x0026 }
            if (r1 == 0) goto L_0x001c
            java.lang.Object r3 = r2.getUpdatedField(r3)     // Catch:{ all -> 0x0026 }
            if (r3 == 0) goto L_0x0019
            boolean r3 = r3 instanceof byte[]     // Catch:{ all -> 0x0026 }
            if (r3 == 0) goto L_0x0017
            goto L_0x0019
        L_0x0017:
            r3 = 0
            goto L_0x001a
        L_0x0019:
            r3 = 1
        L_0x001a:
            monitor-exit(r0)     // Catch:{ all -> 0x0026 }
            return r3
        L_0x001c:
            monitor-exit(r0)     // Catch:{ all -> 0x0026 }
            net.sqlcipher.CursorWindow r0 = r2.mWindow
            int r1 = r2.mPos
            boolean r3 = r0.isBlob(r1, r3)
            return r3
        L_0x0026:
            r3 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0026 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.AbstractWindowedCursor.isBlob(int):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001e, code lost:
        return r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isFloat(int r3) {
        /*
            r2 = this;
            r2.checkPosition()
            java.util.HashMap<java.lang.Long, java.util.Map<java.lang.String, java.lang.Object>> r0 = r2.mUpdatedRows
            monitor-enter(r0)
            boolean r1 = r2.isFieldUpdated(r3)     // Catch:{ all -> 0x0029 }
            if (r1 == 0) goto L_0x001f
            java.lang.Object r3 = r2.getUpdatedField(r3)     // Catch:{ all -> 0x0029 }
            if (r3 == 0) goto L_0x001c
            boolean r1 = r3 instanceof java.lang.Float     // Catch:{ all -> 0x0029 }
            if (r1 != 0) goto L_0x001a
            boolean r3 = r3 instanceof java.lang.Double     // Catch:{ all -> 0x0029 }
            if (r3 == 0) goto L_0x001c
        L_0x001a:
            r3 = 1
            goto L_0x001d
        L_0x001c:
            r3 = 0
        L_0x001d:
            monitor-exit(r0)     // Catch:{ all -> 0x0029 }
            return r3
        L_0x001f:
            monitor-exit(r0)     // Catch:{ all -> 0x0029 }
            net.sqlcipher.CursorWindow r0 = r2.mWindow
            int r1 = r2.mPos
            boolean r3 = r0.isFloat(r1, r3)
            return r3
        L_0x0029:
            r3 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0029 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.AbstractWindowedCursor.isFloat(int):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001e, code lost:
        return r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isLong(int r3) {
        /*
            r2 = this;
            r2.checkPosition()
            java.util.HashMap<java.lang.Long, java.util.Map<java.lang.String, java.lang.Object>> r0 = r2.mUpdatedRows
            monitor-enter(r0)
            boolean r1 = r2.isFieldUpdated(r3)     // Catch:{ all -> 0x0029 }
            if (r1 == 0) goto L_0x001f
            java.lang.Object r3 = r2.getUpdatedField(r3)     // Catch:{ all -> 0x0029 }
            if (r3 == 0) goto L_0x001c
            boolean r1 = r3 instanceof java.lang.Integer     // Catch:{ all -> 0x0029 }
            if (r1 != 0) goto L_0x001a
            boolean r3 = r3 instanceof java.lang.Long     // Catch:{ all -> 0x0029 }
            if (r3 == 0) goto L_0x001c
        L_0x001a:
            r3 = 1
            goto L_0x001d
        L_0x001c:
            r3 = 0
        L_0x001d:
            monitor-exit(r0)     // Catch:{ all -> 0x0029 }
            return r3
        L_0x001f:
            monitor-exit(r0)     // Catch:{ all -> 0x0029 }
            net.sqlcipher.CursorWindow r0 = r2.mWindow
            int r1 = r2.mPos
            boolean r3 = r0.isLong(r1, r3)
            return r3
        L_0x0029:
            r3 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0029 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.AbstractWindowedCursor.isLong(int):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0016, code lost:
        return r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isNull(int r3) {
        /*
            r2 = this;
            r2.checkPosition()
            java.util.HashMap<java.lang.Long, java.util.Map<java.lang.String, java.lang.Object>> r0 = r2.mUpdatedRows
            monitor-enter(r0)
            boolean r1 = r2.isFieldUpdated(r3)     // Catch:{ all -> 0x0021 }
            if (r1 == 0) goto L_0x0017
            java.lang.Object r3 = r2.getUpdatedField(r3)     // Catch:{ all -> 0x0021 }
            if (r3 != 0) goto L_0x0014
            r3 = 1
            goto L_0x0015
        L_0x0014:
            r3 = 0
        L_0x0015:
            monitor-exit(r0)     // Catch:{ all -> 0x0021 }
            return r3
        L_0x0017:
            monitor-exit(r0)     // Catch:{ all -> 0x0021 }
            net.sqlcipher.CursorWindow r0 = r2.mWindow
            int r1 = r2.mPos
            boolean r3 = r0.isNull(r1, r3)
            return r3
        L_0x0021:
            r3 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0021 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.AbstractWindowedCursor.isNull(int):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001b, code lost:
        return r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isString(int r3) {
        /*
            r2 = this;
            r2.checkPosition()
            java.util.HashMap<java.lang.Long, java.util.Map<java.lang.String, java.lang.Object>> r0 = r2.mUpdatedRows
            monitor-enter(r0)
            boolean r1 = r2.isFieldUpdated(r3)     // Catch:{ all -> 0x0026 }
            if (r1 == 0) goto L_0x001c
            java.lang.Object r3 = r2.getUpdatedField(r3)     // Catch:{ all -> 0x0026 }
            if (r3 == 0) goto L_0x0019
            boolean r3 = r3 instanceof java.lang.String     // Catch:{ all -> 0x0026 }
            if (r3 == 0) goto L_0x0017
            goto L_0x0019
        L_0x0017:
            r3 = 0
            goto L_0x001a
        L_0x0019:
            r3 = 1
        L_0x001a:
            monitor-exit(r0)     // Catch:{ all -> 0x0026 }
            return r3
        L_0x001c:
            monitor-exit(r0)     // Catch:{ all -> 0x0026 }
            net.sqlcipher.CursorWindow r0 = r2.mWindow
            int r1 = r2.mPos
            boolean r3 = r0.isString(r1, r3)
            return r3
        L_0x0026:
            r3 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0026 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.AbstractWindowedCursor.isString(int):boolean");
    }

    public void setWindow(CursorWindow cursorWindow) {
        CursorWindow cursorWindow2 = this.mWindow;
        if (cursorWindow2 != null) {
            cursorWindow2.close();
        }
        this.mWindow = cursorWindow;
    }
}
