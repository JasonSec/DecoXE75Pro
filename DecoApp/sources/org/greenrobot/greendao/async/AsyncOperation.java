package org.greenrobot.greendao.async;

import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.a;

public class AsyncOperation {

    /* renamed from: n  reason: collision with root package name */
    public static final int f102642n = 1;

    /* renamed from: o  reason: collision with root package name */
    public static final int f102643o = 2;

    /* renamed from: p  reason: collision with root package name */
    public static final int f102644p = 4;

    /* renamed from: a  reason: collision with root package name */
    final OperationType f102645a;

    /* renamed from: b  reason: collision with root package name */
    final a<Object, Object> f102646b;

    /* renamed from: c  reason: collision with root package name */
    private final org.greenrobot.greendao.database.a f102647c;

    /* renamed from: d  reason: collision with root package name */
    final Object f102648d;

    /* renamed from: e  reason: collision with root package name */
    final int f102649e;

    /* renamed from: f  reason: collision with root package name */
    volatile long f102650f;

    /* renamed from: g  reason: collision with root package name */
    volatile long f102651g;

    /* renamed from: h  reason: collision with root package name */
    private volatile boolean f102652h;

    /* renamed from: i  reason: collision with root package name */
    volatile Throwable f102653i;

    /* renamed from: j  reason: collision with root package name */
    final Exception f102654j;

    /* renamed from: k  reason: collision with root package name */
    volatile Object f102655k;

    /* renamed from: l  reason: collision with root package name */
    volatile int f102656l;

    /* renamed from: m  reason: collision with root package name */
    int f102657m;

    public enum OperationType {
        Insert,
        InsertInTxIterable,
        InsertInTxArray,
        InsertOrReplace,
        InsertOrReplaceInTxIterable,
        InsertOrReplaceInTxArray,
        Update,
        UpdateInTxIterable,
        UpdateInTxArray,
        Delete,
        DeleteInTxIterable,
        DeleteInTxArray,
        DeleteByKey,
        DeleteAll,
        TransactionRunnable,
        TransactionCallable,
        QueryList,
        QueryUnique,
        Load,
        LoadAll,
        Count,
        Refresh
    }

    AsyncOperation(OperationType operationType, a<?, ?> aVar, org.greenrobot.greendao.database.a aVar2, Object obj, int i10) {
        this.f102645a = operationType;
        this.f102649e = i10;
        this.f102646b = aVar;
        this.f102647c = aVar2;
        this.f102648d = obj;
        this.f102654j = (i10 & 4) != 0 ? new Exception("AsyncOperation was created here") : null;
    }

    public Exception a() {
        return this.f102654j;
    }

    /* access modifiers changed from: package-private */
    public org.greenrobot.greendao.database.a b() {
        org.greenrobot.greendao.database.a aVar = this.f102647c;
        return aVar != null ? aVar : this.f102646b.getDatabase();
    }

    public long c() {
        if (this.f102651g != 0) {
            return this.f102651g - this.f102650f;
        }
        throw new DaoException("This operation did not yet complete");
    }

    public int d() {
        return this.f102656l;
    }

    public Object e() {
        return this.f102648d;
    }

    public synchronized Object f() {
        if (!this.f102652h) {
            t();
        }
        if (this.f102653i == null) {
        } else {
            throw new AsyncDaoException(this, this.f102653i);
        }
        return this.f102655k;
    }

    public int g() {
        return this.f102657m;
    }

    public Throwable h() {
        return this.f102653i;
    }

    public long i() {
        return this.f102651g;
    }

    public long j() {
        return this.f102650f;
    }

    public OperationType k() {
        return this.f102645a;
    }

    public boolean l() {
        return this.f102652h;
    }

    public boolean m() {
        return this.f102652h && this.f102653i == null;
    }

    public boolean n() {
        return this.f102653i != null;
    }

    public boolean o() {
        return (this.f102649e & 1) != 0;
    }

    /* access modifiers changed from: package-private */
    public boolean p(AsyncOperation asyncOperation) {
        return asyncOperation != null && o() && asyncOperation.o() && b() == asyncOperation.b();
    }

    /* access modifiers changed from: package-private */
    public void q() {
        this.f102650f = 0;
        this.f102651g = 0;
        this.f102652h = false;
        this.f102653i = null;
        this.f102655k = null;
        this.f102656l = 0;
    }

    /* access modifiers changed from: package-private */
    public synchronized void r() {
        this.f102652h = true;
        notifyAll();
    }

    public void s(Throwable th2) {
        this.f102653i = th2;
    }

    public synchronized Object t() {
        while (!this.f102652h) {
            try {
                wait();
            } catch (InterruptedException e10) {
                throw new DaoException("Interrupted while waiting for operation to complete", e10);
            }
        }
        return this.f102655k;
    }

    public synchronized boolean u(int i10) {
        if (!this.f102652h) {
            try {
                wait((long) i10);
            } catch (InterruptedException e10) {
                throw new DaoException("Interrupted while waiting for operation to complete", e10);
            }
        }
        return this.f102652h;
    }
}
