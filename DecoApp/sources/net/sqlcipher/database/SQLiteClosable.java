package net.sqlcipher.database;

public abstract class SQLiteClosable {
    private Object mLock = new Object();
    private int mReferenceCount = 1;

    private String getObjInfo() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getName());
        sb2.append(" (");
        if (this instanceof SQLiteDatabase) {
            sb2.append("database = ");
            str = ((SQLiteDatabase) this).getPath();
        } else {
            if ((this instanceof SQLiteProgram) || (this instanceof SQLiteStatement) || (this instanceof SQLiteQuery)) {
                sb2.append("mSql = ");
                str = ((SQLiteProgram) this).mSql;
            }
            sb2.append(") ");
            return sb2.toString();
        }
        sb2.append(str);
        sb2.append(") ");
        return sb2.toString();
    }

    public void acquireReference() {
        synchronized (this.mLock) {
            int i10 = this.mReferenceCount;
            if (i10 > 0) {
                this.mReferenceCount = i10 + 1;
            } else {
                throw new IllegalStateException("attempt to re-open an already-closed object: " + getObjInfo());
            }
        }
    }

    /* access modifiers changed from: protected */
    public abstract void onAllReferencesReleased();

    /* access modifiers changed from: protected */
    public void onAllReferencesReleasedFromContainer() {
    }

    public void releaseReference() {
        synchronized (this.mLock) {
            int i10 = this.mReferenceCount - 1;
            this.mReferenceCount = i10;
            if (i10 == 0) {
                onAllReferencesReleased();
            }
        }
    }

    public void releaseReferenceFromContainer() {
        synchronized (this.mLock) {
            int i10 = this.mReferenceCount - 1;
            this.mReferenceCount = i10;
            if (i10 == 0) {
                onAllReferencesReleasedFromContainer();
            }
        }
    }
}
