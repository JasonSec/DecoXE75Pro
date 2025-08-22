package org.greenrobot.greendao;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import org.greenrobot.greendao.annotation.apihint.Experimental;
import org.greenrobot.greendao.database.a;
import org.greenrobot.greendao.query.k;
import org.greenrobot.greendao.rx.d;
import rx.schedulers.Schedulers;

public class c {

    /* renamed from: db  reason: collision with root package name */
    private final a f102674db;
    private final Map<Class<?>, a<?, ?>> entityToDao = new HashMap();
    private volatile d rxTxIo;
    private volatile d rxTxPlain;

    public c(a aVar) {
        this.f102674db = aVar;
    }

    public <V> V callInTx(Callable<V> callable) throws Exception {
        this.f102674db.beginTransaction();
        try {
            V call = callable.call();
            this.f102674db.setTransactionSuccessful();
            return call;
        } finally {
            this.f102674db.endTransaction();
        }
    }

    public <V> V callInTxNoException(Callable<V> callable) {
        this.f102674db.beginTransaction();
        try {
            V call = callable.call();
            this.f102674db.setTransactionSuccessful();
            this.f102674db.endTransaction();
            return call;
        } catch (Exception e10) {
            throw new DaoException("Callable failed", e10);
        } catch (Throwable th2) {
            this.f102674db.endTransaction();
            throw th2;
        }
    }

    public <T> void delete(T t10) {
        getDao(t10.getClass()).delete(t10);
    }

    public <T> void deleteAll(Class<T> cls) {
        getDao(cls).deleteAll();
    }

    public Collection<a<?, ?>> getAllDaos() {
        return Collections.unmodifiableCollection(this.entityToDao.values());
    }

    public a<?, ?> getDao(Class<? extends Object> cls) {
        a<?, ?> aVar = this.entityToDao.get(cls);
        if (aVar != null) {
            return aVar;
        }
        throw new DaoException("No DAO registered for " + cls);
    }

    public a getDatabase() {
        return this.f102674db;
    }

    public <T> long insert(T t10) {
        return getDao(t10.getClass()).insert(t10);
    }

    public <T> long insertOrReplace(T t10) {
        return getDao(t10.getClass()).insertOrReplace(t10);
    }

    public <T, K> T load(Class<T> cls, K k10) {
        return getDao(cls).load(k10);
    }

    public <T, K> List<T> loadAll(Class<T> cls) {
        return getDao(cls).loadAll();
    }

    public <T> k<T> queryBuilder(Class<T> cls) {
        return getDao(cls).queryBuilder();
    }

    public <T, K> List<T> queryRaw(Class<T> cls, String str, String... strArr) {
        return getDao(cls).queryRaw(str, strArr);
    }

    public <T> void refresh(T t10) {
        getDao(t10.getClass()).refresh(t10);
    }

    /* access modifiers changed from: protected */
    public <T> void registerDao(Class<T> cls, a<T, ?> aVar) {
        this.entityToDao.put(cls, aVar);
    }

    public void runInTx(Runnable runnable) {
        this.f102674db.beginTransaction();
        try {
            runnable.run();
            this.f102674db.setTransactionSuccessful();
        } finally {
            this.f102674db.endTransaction();
        }
    }

    @Experimental
    public d rxTx() {
        if (this.rxTxIo == null) {
            this.rxTxIo = new d(this, Schedulers.io());
        }
        return this.rxTxIo;
    }

    @Experimental
    public d rxTxPlain() {
        if (this.rxTxPlain == null) {
            this.rxTxPlain = new d(this);
        }
        return this.rxTxPlain;
    }

    public org.greenrobot.greendao.async.c startAsyncSession() {
        return new org.greenrobot.greendao.async.c(this);
    }

    public <T> void update(T t10) {
        getDao(t10.getClass()).update(t10);
    }
}
