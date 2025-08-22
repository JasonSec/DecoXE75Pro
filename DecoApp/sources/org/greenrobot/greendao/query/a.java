package org.greenrobot.greendao.query;

import java.util.Date;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.f;

abstract class a<T> {

    /* renamed from: a  reason: collision with root package name */
    protected final org.greenrobot.greendao.a<T, ?> f102727a;

    /* renamed from: b  reason: collision with root package name */
    protected final f<T> f102728b;

    /* renamed from: c  reason: collision with root package name */
    protected final String f102729c;

    /* renamed from: d  reason: collision with root package name */
    protected final String[] f102730d;

    /* renamed from: e  reason: collision with root package name */
    protected final Thread f102731e = Thread.currentThread();

    protected a(org.greenrobot.greendao.a<T, ?> aVar, String str, String[] strArr) {
        this.f102727a = aVar;
        this.f102728b = new f<>(aVar);
        this.f102729c = str;
        this.f102730d = strArr;
    }

    protected static String[] e(Object[] objArr) {
        int length = objArr.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            Object obj = objArr[i10];
            if (obj != null) {
                strArr[i10] = obj.toString();
            } else {
                strArr[i10] = null;
            }
        }
        return strArr;
    }

    /* access modifiers changed from: protected */
    public void a() {
        if (Thread.currentThread() != this.f102731e) {
            throw new DaoException("Method may be called only in owner thread, use forCurrentThread to get an instance for this thread");
        }
    }

    public a<T> b(int i10, Boolean bool) {
        return c(i10, bool != null ? Integer.valueOf(bool.booleanValue() ? 1 : 0) : null);
    }

    public a<T> c(int i10, Object obj) {
        a();
        if (obj != null) {
            this.f102730d[i10] = obj.toString();
        } else {
            this.f102730d[i10] = null;
        }
        return this;
    }

    public a<T> d(int i10, Date date) {
        return c(i10, date != null ? Long.valueOf(date.getTime()) : null);
    }
}
