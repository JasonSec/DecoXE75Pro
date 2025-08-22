package net.sqlcipher;

import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import java.util.Map;
import net.sqlcipher.AbstractCursor;

public final class BulkCursorToCursorAdaptor extends AbstractWindowedCursor {
    private static final String TAG = "BulkCursor";
    private IBulkCursor mBulkCursor;
    private String[] mColumns;
    private int mCount;
    private AbstractCursor.SelfContentObserver mObserverBridge;
    private boolean mWantsAllOnMoveCalls;

    public static int findRowIdColumnIndex(String[] strArr) {
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (strArr[i10].equals("_id")) {
                return i10;
            }
        }
        return -1;
    }

    public void close() {
        super.close();
        try {
            this.mBulkCursor.close();
        } catch (RemoteException unused) {
            Log.w(TAG, "Remote process exception when closing");
        }
        this.mWindow = null;
    }

    public boolean commitUpdates(Map<? extends Long, ? extends Map<String, Object>> map) {
        if (!supportsUpdates()) {
            Log.e(TAG, "commitUpdates not supported on this cursor, did you include the _id column?");
            return false;
        }
        synchronized (this.mUpdatedRows) {
            if (map != null) {
                this.mUpdatedRows.putAll(map);
            }
            if (this.mUpdatedRows.size() <= 0) {
                return false;
            }
            try {
                boolean updateRows = this.mBulkCursor.updateRows(this.mUpdatedRows);
                if (updateRows) {
                    this.mUpdatedRows.clear();
                    onChange(true);
                }
                return updateRows;
            } catch (RemoteException unused) {
                Log.e(TAG, "Unable to commit updates because the remote process is dead");
                return false;
            }
        }
    }

    public void copyStringToBuffer(int i10, CharArrayBuffer charArrayBuffer) {
    }

    public void deactivate() {
        super.deactivate();
        try {
            this.mBulkCursor.deactivate();
        } catch (RemoteException unused) {
            Log.w(TAG, "Remote process exception when deactivating");
        }
        this.mWindow = null;
    }

    public boolean deleteRow() {
        try {
            boolean deleteRow = this.mBulkCursor.deleteRow(this.mPos);
            if (deleteRow) {
                this.mWindow = null;
                int count = this.mBulkCursor.count();
                this.mCount = count;
                int i10 = this.mPos;
                if (i10 < count) {
                    this.mPos = -1;
                    moveToPosition(i10);
                } else {
                    this.mPos = count;
                }
                onChange(true);
            }
            return deleteRow;
        } catch (RemoteException unused) {
            Log.e(TAG, "Unable to delete row because the remote process is dead");
            return false;
        }
    }

    public String[] getColumnNames() {
        if (this.mColumns == null) {
            try {
                this.mColumns = this.mBulkCursor.getColumnNames();
            } catch (RemoteException unused) {
                Log.e(TAG, "Unable to fetch column names because the remote process is dead");
                return null;
            }
        }
        return this.mColumns;
    }

    public int getCount() {
        return this.mCount;
    }

    public Bundle getExtras() {
        try {
            return this.mBulkCursor.getExtras();
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    public synchronized IContentObserver getObserver() {
        if (this.mObserverBridge == null) {
            this.mObserverBridge = new AbstractCursor.SelfContentObserver(this);
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0035 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0036 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onMove(int r3, int r4) {
        /*
            r2 = this;
            r3 = 0
            net.sqlcipher.CursorWindow r0 = r2.mWindow     // Catch:{ RemoteException -> 0x0038 }
            if (r0 == 0) goto L_0x002e
            int r0 = r0.getStartPosition()     // Catch:{ RemoteException -> 0x0038 }
            if (r4 < r0) goto L_0x0025
            net.sqlcipher.CursorWindow r0 = r2.mWindow     // Catch:{ RemoteException -> 0x0038 }
            int r0 = r0.getStartPosition()     // Catch:{ RemoteException -> 0x0038 }
            net.sqlcipher.CursorWindow r1 = r2.mWindow     // Catch:{ RemoteException -> 0x0038 }
            int r1 = r1.getNumRows()     // Catch:{ RemoteException -> 0x0038 }
            int r0 = r0 + r1
            if (r4 < r0) goto L_0x001b
            goto L_0x0025
        L_0x001b:
            boolean r0 = r2.mWantsAllOnMoveCalls     // Catch:{ RemoteException -> 0x0038 }
            if (r0 == 0) goto L_0x0031
            net.sqlcipher.IBulkCursor r0 = r2.mBulkCursor     // Catch:{ RemoteException -> 0x0038 }
            r0.onMove(r4)     // Catch:{ RemoteException -> 0x0038 }
            goto L_0x0031
        L_0x0025:
            net.sqlcipher.IBulkCursor r0 = r2.mBulkCursor     // Catch:{ RemoteException -> 0x0038 }
        L_0x0027:
            net.sqlcipher.CursorWindow r4 = r0.getWindow(r4)     // Catch:{ RemoteException -> 0x0038 }
            r2.mWindow = r4     // Catch:{ RemoteException -> 0x0038 }
            goto L_0x0031
        L_0x002e:
            net.sqlcipher.IBulkCursor r0 = r2.mBulkCursor     // Catch:{ RemoteException -> 0x0038 }
            goto L_0x0027
        L_0x0031:
            net.sqlcipher.CursorWindow r4 = r2.mWindow
            if (r4 != 0) goto L_0x0036
            return r3
        L_0x0036:
            r3 = 1
            return r3
        L_0x0038:
            java.lang.String r4 = "BulkCursor"
            java.lang.String r0 = "Unable to get window because the remote process is dead"
            android.util.Log.e(r4, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.BulkCursorToCursorAdaptor.onMove(int, int):boolean");
    }

    public void registerContentObserver(ContentObserver contentObserver) {
    }

    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
    }

    public boolean requery() {
        try {
            int requery = this.mBulkCursor.requery(getObserver(), new CursorWindow(false));
            this.mCount = requery;
            if (requery != -1) {
                this.mPos = -1;
                this.mWindow = null;
                super.requery();
                return true;
            }
            deactivate();
            return false;
        } catch (Exception e10) {
            Log.e(TAG, "Unable to requery because the remote process exception " + e10.getMessage());
            deactivate();
            return false;
        }
    }

    public Bundle respond(Bundle bundle) {
        try {
            return this.mBulkCursor.respond(bundle);
        } catch (RemoteException e10) {
            Log.w(TAG, "respond() threw RemoteException, returning an empty bundle.", e10);
            return Bundle.EMPTY;
        }
    }

    public void set(IBulkCursor iBulkCursor) {
        this.mBulkCursor = iBulkCursor;
        try {
            this.mCount = iBulkCursor.count();
            this.mWantsAllOnMoveCalls = this.mBulkCursor.getWantsAllOnMoveCalls();
            String[] columnNames = this.mBulkCursor.getColumnNames();
            this.mColumns = columnNames;
            this.mRowIdColumnIndex = findRowIdColumnIndex(columnNames);
        } catch (RemoteException unused) {
            Log.e(TAG, "Setup failed because the remote process is dead");
        }
    }

    public void set(IBulkCursor iBulkCursor, int i10, int i11) {
        this.mBulkCursor = iBulkCursor;
        this.mColumns = null;
        this.mCount = i10;
        this.mRowIdColumnIndex = i11;
    }

    public void unregisterContentObserver(ContentObserver contentObserver) {
    }

    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
    }
}
