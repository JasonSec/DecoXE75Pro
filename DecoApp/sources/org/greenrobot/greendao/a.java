package org.greenrobot.greendao;

import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import hp.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.greenrobot.greendao.annotation.apihint.Experimental;
import org.greenrobot.greendao.database.c;
import org.greenrobot.greendao.internal.e;
import org.greenrobot.greendao.query.j;
import org.greenrobot.greendao.query.k;
import rx.schedulers.Schedulers;

public abstract class a<T, K> {
    protected final org.greenrobot.greendao.internal.a config;

    /* renamed from: db  reason: collision with root package name */
    protected final org.greenrobot.greendao.database.a f102641db;
    protected final hp.a<K, T> identityScope;
    protected final b<T> identityScopeLong;
    protected final boolean isStandardSQLite;
    protected final int pkOrdinal;
    private volatile org.greenrobot.greendao.rx.b<T, K> rxDao;
    private volatile org.greenrobot.greendao.rx.b<T, K> rxDaoPlain;
    protected final c session;
    protected final e statements;

    public a(org.greenrobot.greendao.internal.a aVar) {
        this(aVar, (c) null);
    }

    public a(org.greenrobot.greendao.internal.a aVar, c cVar) {
        this.config = aVar;
        this.session = cVar;
        org.greenrobot.greendao.database.a aVar2 = aVar.f102693a;
        this.f102641db = aVar2;
        this.isStandardSQLite = aVar2.a() instanceof SQLiteDatabase;
        hp.a<?, ?> d10 = aVar.d();
        this.identityScope = d10;
        this.identityScopeLong = d10 instanceof b ? (b) d10 : null;
        this.statements = aVar.f102701i;
        h hVar = aVar.f102699g;
        this.pkOrdinal = hVar != null ? hVar.f102688a : -1;
    }

    private void deleteByKeyInsideSynchronized(K k10, c cVar) {
        if (k10 instanceof Long) {
            cVar.bindLong(1, ((Long) k10).longValue());
        } else if (k10 != null) {
            cVar.bindString(1, k10.toString());
        } else {
            throw new DaoException("Cannot delete entity, key is null");
        }
        cVar.execute();
    }

    private void deleteInTxInternal(Iterable<T> iterable, Iterable<K> iterable2) {
        ArrayList arrayList;
        hp.a<K, T> aVar;
        assertSinglePk();
        c b10 = this.statements.b();
        this.f102641db.beginTransaction();
        try {
            synchronized (b10) {
                hp.a<K, T> aVar2 = this.identityScope;
                if (aVar2 != null) {
                    aVar2.lock();
                    arrayList = new ArrayList();
                } else {
                    arrayList = null;
                }
                if (iterable != null) {
                    try {
                        for (T keyVerified : iterable) {
                            Object keyVerified2 = getKeyVerified(keyVerified);
                            deleteByKeyInsideSynchronized(keyVerified2, b10);
                            if (arrayList != null) {
                                arrayList.add(keyVerified2);
                            }
                        }
                    } finally {
                        hp.a<K, T> aVar3 = this.identityScope;
                        if (aVar3 != null) {
                            aVar3.unlock();
                        }
                    }
                }
                if (iterable2 != null) {
                    for (K next : iterable2) {
                        deleteByKeyInsideSynchronized(next, b10);
                        if (arrayList != null) {
                            arrayList.add(next);
                        }
                    }
                }
                hp.a<K, T> aVar4 = this.identityScope;
                if (aVar4 != null) {
                    aVar4.unlock();
                }
            }
            this.f102641db.setTransactionSuccessful();
            if (!(arrayList == null || (aVar = this.identityScope) == null)) {
                aVar.a(arrayList);
            }
        } finally {
            this.f102641db.endTransaction();
        }
    }

    private long executeInsert(T t10, c cVar, boolean z10) {
        long j10;
        if (this.f102641db.isDbLockedByCurrentThread()) {
            j10 = insertInsideTx(t10, cVar);
        } else {
            this.f102641db.beginTransaction();
            try {
                j10 = insertInsideTx(t10, cVar);
                this.f102641db.setTransactionSuccessful();
            } finally {
                this.f102641db.endTransaction();
            }
        }
        if (z10) {
            updateKeyAfterInsertAndAttach(t10, j10, true);
        }
        return j10;
    }

    private void executeInsertInTx(c cVar, Iterable<T> iterable, boolean z10) {
        this.f102641db.beginTransaction();
        try {
            synchronized (cVar) {
                hp.a<K, T> aVar = this.identityScope;
                if (aVar != null) {
                    aVar.lock();
                }
                try {
                    if (this.isStandardSQLite) {
                        SQLiteStatement sQLiteStatement = (SQLiteStatement) cVar.a();
                        for (T next : iterable) {
                            bindValues(sQLiteStatement, next);
                            if (z10) {
                                updateKeyAfterInsertAndAttach(next, sQLiteStatement.executeInsert(), false);
                            } else {
                                sQLiteStatement.execute();
                            }
                        }
                    } else {
                        for (T next2 : iterable) {
                            bindValues(cVar, next2);
                            if (z10) {
                                updateKeyAfterInsertAndAttach(next2, cVar.executeInsert(), false);
                            } else {
                                cVar.execute();
                            }
                        }
                    }
                } finally {
                    hp.a<K, T> aVar2 = this.identityScope;
                    if (aVar2 != null) {
                        aVar2.unlock();
                    }
                }
            }
            this.f102641db.setTransactionSuccessful();
        } finally {
            this.f102641db.endTransaction();
        }
    }

    private long insertInsideTx(T t10, c cVar) {
        synchronized (cVar) {
            if (this.isStandardSQLite) {
                SQLiteStatement sQLiteStatement = (SQLiteStatement) cVar.a();
                bindValues(sQLiteStatement, t10);
                long executeInsert = sQLiteStatement.executeInsert();
                return executeInsert;
            }
            bindValues(cVar, t10);
            long executeInsert2 = cVar.executeInsert();
            return executeInsert2;
        }
    }

    private void loadAllUnlockOnWindowBounds(Cursor cursor, CursorWindow cursorWindow, List<T> list) {
        int startPosition = cursorWindow.getStartPosition() + cursorWindow.getNumRows();
        int i10 = 0;
        while (true) {
            list.add(loadCurrent(cursor, 0, false));
            int i11 = i10 + 1;
            if (i11 >= startPosition) {
                CursorWindow moveToNextUnlocked = moveToNextUnlocked(cursor);
                if (moveToNextUnlocked != null) {
                    startPosition = moveToNextUnlocked.getStartPosition() + moveToNextUnlocked.getNumRows();
                } else {
                    return;
                }
            } else if (!cursor.moveToNext()) {
                return;
            }
            i10 = i11 + 1;
        }
    }

    private CursorWindow moveToNextUnlocked(Cursor cursor) {
        this.identityScope.unlock();
        try {
            if (cursor.moveToNext()) {
                return ((CrossProcessCursor) cursor).getWindow();
            }
            this.identityScope.lock();
            return null;
        } finally {
            this.identityScope.lock();
        }
    }

    /* access modifiers changed from: protected */
    public void assertSinglePk() {
        if (this.config.f102697e.length != 1) {
            throw new DaoException(this + " (" + this.config.f102694b + ") does not have a single-column primary key");
        }
    }

    /* access modifiers changed from: protected */
    public void attachEntity(T t10) {
    }

    /* access modifiers changed from: protected */
    public final void attachEntity(K k10, T t10, boolean z10) {
        attachEntity(t10);
        hp.a<K, T> aVar = this.identityScope;
        if (aVar != null && k10 != null) {
            if (z10) {
                aVar.put(k10, t10);
            } else {
                aVar.b(k10, t10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public abstract void bindValues(SQLiteStatement sQLiteStatement, T t10);

    /* access modifiers changed from: protected */
    public abstract void bindValues(c cVar, T t10);

    public long count() {
        return this.statements.a().simpleQueryForLong();
    }

    public void delete(T t10) {
        assertSinglePk();
        deleteByKey(getKeyVerified(t10));
    }

    public void deleteAll() {
        org.greenrobot.greendao.database.a aVar = this.f102641db;
        aVar.execSQL("DELETE FROM '" + this.config.f102694b + "'");
        hp.a<K, T> aVar2 = this.identityScope;
        if (aVar2 != null) {
            aVar2.clear();
        }
    }

    public void deleteByKey(K k10) {
        assertSinglePk();
        c b10 = this.statements.b();
        if (this.f102641db.isDbLockedByCurrentThread()) {
            synchronized (b10) {
                deleteByKeyInsideSynchronized(k10, b10);
            }
        } else {
            this.f102641db.beginTransaction();
            try {
                synchronized (b10) {
                    deleteByKeyInsideSynchronized(k10, b10);
                }
                this.f102641db.setTransactionSuccessful();
                this.f102641db.endTransaction();
            } catch (Throwable th2) {
                this.f102641db.endTransaction();
                throw th2;
            }
        }
        hp.a<K, T> aVar = this.identityScope;
        if (aVar != null) {
            aVar.remove(k10);
        }
    }

    public void deleteByKeyInTx(Iterable<K> iterable) {
        deleteInTxInternal((Iterable) null, iterable);
    }

    public void deleteByKeyInTx(K... kArr) {
        deleteInTxInternal((Iterable) null, Arrays.asList(kArr));
    }

    public void deleteInTx(Iterable<T> iterable) {
        deleteInTxInternal(iterable, (Iterable) null);
    }

    public void deleteInTx(T... tArr) {
        deleteInTxInternal(Arrays.asList(tArr), (Iterable) null);
    }

    public boolean detach(T t10) {
        if (this.identityScope == null) {
            return false;
        }
        return this.identityScope.e(getKeyVerified(t10), t10);
    }

    public void detachAll() {
        hp.a<K, T> aVar = this.identityScope;
        if (aVar != null) {
            aVar.clear();
        }
    }

    public String[] getAllColumns() {
        return this.config.f102696d;
    }

    public org.greenrobot.greendao.database.a getDatabase() {
        return this.f102641db;
    }

    /* access modifiers changed from: protected */
    public abstract K getKey(T t10);

    /* access modifiers changed from: protected */
    public K getKeyVerified(T t10) {
        K key = getKey(t10);
        if (key != null) {
            return key;
        }
        if (t10 == null) {
            throw new NullPointerException("Entity may not be null");
        }
        throw new DaoException("Entity has no key");
    }

    public String[] getNonPkColumns() {
        return this.config.f102698f;
    }

    public String[] getPkColumns() {
        return this.config.f102697e;
    }

    public h getPkProperty() {
        return this.config.f102699g;
    }

    public h[] getProperties() {
        return this.config.f102695c;
    }

    public c getSession() {
        return this.session;
    }

    /* access modifiers changed from: package-private */
    public e getStatements() {
        return this.config.f102701i;
    }

    public String getTablename() {
        return this.config.f102694b;
    }

    /* access modifiers changed from: protected */
    public abstract boolean hasKey(T t10);

    public long insert(T t10) {
        return executeInsert(t10, this.statements.d(), true);
    }

    public void insertInTx(Iterable<T> iterable) {
        insertInTx(iterable, isEntityUpdateable());
    }

    public void insertInTx(Iterable<T> iterable, boolean z10) {
        executeInsertInTx(this.statements.d(), iterable, z10);
    }

    public void insertInTx(T... tArr) {
        insertInTx(Arrays.asList(tArr), isEntityUpdateable());
    }

    public long insertOrReplace(T t10) {
        return executeInsert(t10, this.statements.c(), true);
    }

    public void insertOrReplaceInTx(Iterable<T> iterable) {
        insertOrReplaceInTx(iterable, isEntityUpdateable());
    }

    public void insertOrReplaceInTx(Iterable<T> iterable, boolean z10) {
        executeInsertInTx(this.statements.c(), iterable, z10);
    }

    public void insertOrReplaceInTx(T... tArr) {
        insertOrReplaceInTx(Arrays.asList(tArr), isEntityUpdateable());
    }

    public long insertWithoutSettingPk(T t10) {
        return executeInsert(t10, this.statements.c(), false);
    }

    /* access modifiers changed from: protected */
    public abstract boolean isEntityUpdateable();

    public T load(K k10) {
        T t10;
        assertSinglePk();
        if (k10 == null) {
            return null;
        }
        hp.a<K, T> aVar = this.identityScope;
        if (aVar != null && (t10 = aVar.get(k10)) != null) {
            return t10;
        }
        return loadUniqueAndCloseCursor(this.f102641db.b(this.statements.f(), new String[]{k10.toString()}));
    }

    public List<T> loadAll() {
        return loadAllAndCloseCursor(this.f102641db.b(this.statements.e(), (String[]) null));
    }

    /* access modifiers changed from: protected */
    public List<T> loadAllAndCloseCursor(Cursor cursor) {
        try {
            return loadAllFromCursor(cursor);
        } finally {
            cursor.close();
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x007e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<T> loadAllFromCursor(android.database.Cursor r7) {
        /*
            r6 = this;
            int r0 = r7.getCount()
            if (r0 != 0) goto L_0x000c
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            return r7
        L_0x000c:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            boolean r2 = r7 instanceof android.database.CrossProcessCursor
            r3 = 0
            if (r2 == 0) goto L_0x004d
            r2 = r7
            android.database.CrossProcessCursor r2 = (android.database.CrossProcessCursor) r2
            android.database.CursorWindow r2 = r2.getWindow()
            if (r2 == 0) goto L_0x004e
            int r4 = r2.getNumRows()
            if (r4 != r0) goto L_0x002c
            org.greenrobot.greendao.internal.b r7 = new org.greenrobot.greendao.internal.b
            r7.<init>(r2)
            r4 = 1
            goto L_0x004f
        L_0x002c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Window vs. result size: "
            r4.append(r5)
            int r5 = r2.getNumRows()
            r4.append(r5)
            java.lang.String r5 = "/"
            r4.append(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            org.greenrobot.greendao.d.a(r4)
            goto L_0x004e
        L_0x004d:
            r2 = 0
        L_0x004e:
            r4 = r3
        L_0x004f:
            boolean r5 = r7.moveToFirst()
            if (r5 == 0) goto L_0x008b
            hp.a<K, T> r5 = r6.identityScope
            if (r5 == 0) goto L_0x0061
            r5.lock()
            hp.a<K, T> r5 = r6.identityScope
            r5.d(r0)
        L_0x0061:
            if (r4 != 0) goto L_0x006d
            if (r2 == 0) goto L_0x006d
            hp.a<K, T> r0 = r6.identityScope     // Catch:{ all -> 0x0082 }
            if (r0 == 0) goto L_0x006d
            r6.loadAllUnlockOnWindowBounds(r7, r2, r1)     // Catch:{ all -> 0x0082 }
            goto L_0x007a
        L_0x006d:
            java.lang.Object r0 = r6.loadCurrent(r7, r3, r3)     // Catch:{ all -> 0x0082 }
            r1.add(r0)     // Catch:{ all -> 0x0082 }
            boolean r0 = r7.moveToNext()     // Catch:{ all -> 0x0082 }
            if (r0 != 0) goto L_0x006d
        L_0x007a:
            hp.a<K, T> r7 = r6.identityScope
            if (r7 == 0) goto L_0x008b
            r7.unlock()
            goto L_0x008b
        L_0x0082:
            r7 = move-exception
            hp.a<K, T> r0 = r6.identityScope
            if (r0 == 0) goto L_0x008a
            r0.unlock()
        L_0x008a:
            throw r7
        L_0x008b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.a.loadAllFromCursor(android.database.Cursor):java.util.List");
    }

    public T loadByRowId(long j10) {
        return loadUniqueAndCloseCursor(this.f102641db.b(this.statements.g(), new String[]{Long.toString(j10)}));
    }

    /* access modifiers changed from: protected */
    public final T loadCurrent(Cursor cursor, int i10, boolean z10) {
        if (this.identityScopeLong != null) {
            if (i10 != 0 && cursor.isNull(this.pkOrdinal + i10)) {
                return null;
            }
            long j10 = cursor.getLong(this.pkOrdinal + i10);
            b<T> bVar = this.identityScopeLong;
            T h10 = z10 ? bVar.h(j10) : bVar.i(j10);
            if (h10 != null) {
                return h10;
            }
            T readEntity = readEntity(cursor, i10);
            attachEntity(readEntity);
            b<T> bVar2 = this.identityScopeLong;
            if (z10) {
                bVar2.l(j10, readEntity);
            } else {
                bVar2.m(j10, readEntity);
            }
            return readEntity;
        } else if (this.identityScope != null) {
            Object readKey = readKey(cursor, i10);
            if (i10 != 0 && readKey == null) {
                return null;
            }
            hp.a<K, T> aVar = this.identityScope;
            T c10 = z10 ? aVar.get(readKey) : aVar.c(readKey);
            if (c10 != null) {
                return c10;
            }
            T readEntity2 = readEntity(cursor, i10);
            attachEntity(readKey, readEntity2, z10);
            return readEntity2;
        } else if (i10 != 0 && readKey(cursor, i10) == null) {
            return null;
        } else {
            T readEntity3 = readEntity(cursor, i10);
            attachEntity(readEntity3);
            return readEntity3;
        }
    }

    /* access modifiers changed from: protected */
    public final <O> O loadCurrentOther(a<O, ?> aVar, Cursor cursor, int i10) {
        return aVar.loadCurrent(cursor, i10, true);
    }

    /* access modifiers changed from: protected */
    public T loadUnique(Cursor cursor) {
        if (!cursor.moveToFirst()) {
            return null;
        }
        if (cursor.isLast()) {
            return loadCurrent(cursor, 0, true);
        }
        throw new DaoException("Expected unique result, but count was " + cursor.getCount());
    }

    /* access modifiers changed from: protected */
    public T loadUniqueAndCloseCursor(Cursor cursor) {
        try {
            return loadUnique(cursor);
        } finally {
            cursor.close();
        }
    }

    public k<T> queryBuilder() {
        return k.p(this);
    }

    public List<T> queryRaw(String str, String... strArr) {
        org.greenrobot.greendao.database.a aVar = this.f102641db;
        return loadAllAndCloseCursor(aVar.b(this.statements.e() + str, strArr));
    }

    public j<T> queryRawCreate(String str, Object... objArr) {
        return queryRawCreateListArgs(str, Arrays.asList(objArr));
    }

    public j<T> queryRawCreateListArgs(String str, Collection<Object> collection) {
        return j.m(this, this.statements.e() + str, collection.toArray());
    }

    /* access modifiers changed from: protected */
    public abstract T readEntity(Cursor cursor, int i10);

    /* access modifiers changed from: protected */
    public abstract void readEntity(Cursor cursor, T t10, int i10);

    /* access modifiers changed from: protected */
    public abstract K readKey(Cursor cursor, int i10);

    public void refresh(T t10) {
        assertSinglePk();
        Object keyVerified = getKeyVerified(t10);
        Cursor b10 = this.f102641db.b(this.statements.f(), new String[]{keyVerified.toString()});
        try {
            if (!b10.moveToFirst()) {
                throw new DaoException("Entity does not exist in the database anymore: " + t10.getClass() + " with key " + keyVerified);
            } else if (b10.isLast()) {
                readEntity(b10, t10, 0);
                attachEntity(keyVerified, t10, true);
            } else {
                throw new DaoException("Expected unique result, but count was " + b10.getCount());
            }
        } finally {
            b10.close();
        }
    }

    @Experimental
    public org.greenrobot.greendao.rx.b<T, K> rx() {
        if (this.rxDao == null) {
            this.rxDao = new org.greenrobot.greendao.rx.b<>(this, Schedulers.io());
        }
        return this.rxDao;
    }

    @Experimental
    public org.greenrobot.greendao.rx.b<T, K> rxPlain() {
        if (this.rxDaoPlain == null) {
            this.rxDaoPlain = new org.greenrobot.greendao.rx.b<>(this);
        }
        return this.rxDaoPlain;
    }

    public void save(T t10) {
        if (hasKey(t10)) {
            update(t10);
        } else {
            insert(t10);
        }
    }

    public void saveInTx(Iterable<T> iterable) {
        int i10 = 0;
        int i11 = 0;
        for (T hasKey : iterable) {
            if (hasKey(hasKey)) {
                i10++;
            } else {
                i11++;
            }
        }
        if (i10 > 0 && i11 > 0) {
            ArrayList arrayList = new ArrayList(i10);
            ArrayList arrayList2 = new ArrayList(i11);
            for (T next : iterable) {
                if (hasKey(next)) {
                    arrayList.add(next);
                } else {
                    arrayList2.add(next);
                }
            }
            this.f102641db.beginTransaction();
            try {
                updateInTx(arrayList);
                insertInTx(arrayList2);
                this.f102641db.setTransactionSuccessful();
            } finally {
                this.f102641db.endTransaction();
            }
        } else if (i11 > 0) {
            insertInTx(iterable);
        } else if (i10 > 0) {
            updateInTx(iterable);
        }
    }

    public void saveInTx(T... tArr) {
        saveInTx(Arrays.asList(tArr));
    }

    public void update(T t10) {
        assertSinglePk();
        c i10 = this.statements.i();
        if (this.f102641db.isDbLockedByCurrentThread()) {
            synchronized (i10) {
                if (this.isStandardSQLite) {
                    updateInsideSynchronized(t10, (SQLiteStatement) i10.a(), true);
                } else {
                    updateInsideSynchronized(t10, i10, true);
                }
            }
            return;
        }
        this.f102641db.beginTransaction();
        try {
            synchronized (i10) {
                updateInsideSynchronized(t10, i10, true);
            }
            this.f102641db.setTransactionSuccessful();
            this.f102641db.endTransaction();
        } catch (Throwable th2) {
            this.f102641db.endTransaction();
            throw th2;
        }
    }

    public void updateInTx(Iterable<T> iterable) {
        c i10 = this.statements.i();
        this.f102641db.beginTransaction();
        try {
            synchronized (i10) {
                hp.a<K, T> aVar = this.identityScope;
                if (aVar != null) {
                    aVar.lock();
                }
                try {
                    if (this.isStandardSQLite) {
                        SQLiteStatement sQLiteStatement = (SQLiteStatement) i10.a();
                        for (T updateInsideSynchronized : iterable) {
                            updateInsideSynchronized(updateInsideSynchronized, sQLiteStatement, false);
                        }
                    } else {
                        for (T updateInsideSynchronized2 : iterable) {
                            updateInsideSynchronized(updateInsideSynchronized2, i10, false);
                        }
                    }
                } finally {
                    hp.a<K, T> aVar2 = this.identityScope;
                    if (aVar2 != null) {
                        aVar2.unlock();
                    }
                }
            }
            this.f102641db.setTransactionSuccessful();
            try {
                this.f102641db.endTransaction();
                e = null;
            } catch (RuntimeException e10) {
                throw e10;
            }
        } catch (RuntimeException e11) {
            e = e11;
            try {
                this.f102641db.endTransaction();
            } catch (RuntimeException e12) {
                d.m("Could not end transaction (rethrowing initial exception)", e12);
                throw e;
            }
        } catch (Throwable th2) {
            try {
                this.f102641db.endTransaction();
                throw th2;
            } catch (RuntimeException e13) {
                throw e13;
            }
        }
        if (e != null) {
            throw e;
        }
    }

    public void updateInTx(T... tArr) {
        updateInTx(Arrays.asList(tArr));
    }

    /* access modifiers changed from: protected */
    public void updateInsideSynchronized(T t10, SQLiteStatement sQLiteStatement, boolean z10) {
        bindValues(sQLiteStatement, t10);
        int length = this.config.f102696d.length + 1;
        Object key = getKey(t10);
        if (key instanceof Long) {
            sQLiteStatement.bindLong(length, ((Long) key).longValue());
        } else if (key != null) {
            sQLiteStatement.bindString(length, key.toString());
        } else {
            throw new DaoException("Cannot update entity without key - was it inserted before?");
        }
        sQLiteStatement.execute();
        attachEntity(key, t10, z10);
    }

    /* access modifiers changed from: protected */
    public void updateInsideSynchronized(T t10, c cVar, boolean z10) {
        bindValues(cVar, t10);
        int length = this.config.f102696d.length + 1;
        Object key = getKey(t10);
        if (key instanceof Long) {
            cVar.bindLong(length, ((Long) key).longValue());
        } else if (key != null) {
            cVar.bindString(length, key.toString());
        } else {
            throw new DaoException("Cannot update entity without key - was it inserted before?");
        }
        cVar.execute();
        attachEntity(key, t10, z10);
    }

    /* access modifiers changed from: protected */
    public abstract K updateKeyAfterInsert(T t10, long j10);

    /* access modifiers changed from: protected */
    public void updateKeyAfterInsertAndAttach(T t10, long j10, boolean z10) {
        if (j10 != -1) {
            attachEntity(updateKeyAfterInsert(t10, j10), t10, z10);
        } else {
            d.l("Could not insert row (executeInsert returned -1)");
        }
    }
}
