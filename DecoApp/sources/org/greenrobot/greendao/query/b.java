package org.greenrobot.greendao.query;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.greenrobot.greendao.query.a;

abstract class b<T, Q extends a<T>> {

    /* renamed from: a  reason: collision with root package name */
    final String f102732a;

    /* renamed from: b  reason: collision with root package name */
    final org.greenrobot.greendao.a<T, ?> f102733b;

    /* renamed from: c  reason: collision with root package name */
    final String[] f102734c;

    /* renamed from: d  reason: collision with root package name */
    final Map<Long, WeakReference<Q>> f102735d = new HashMap();

    b(org.greenrobot.greendao.a<T, ?> aVar, String str, String[] strArr) {
        this.f102733b = aVar;
        this.f102732a = str;
        this.f102734c = strArr;
    }

    /* access modifiers changed from: protected */
    public abstract Q a();

    /* access modifiers changed from: package-private */
    public Q b() {
        Q q10;
        long id2 = Thread.currentThread().getId();
        synchronized (this.f102735d) {
            WeakReference weakReference = this.f102735d.get(Long.valueOf(id2));
            q10 = weakReference != null ? (a) weakReference.get() : null;
            if (q10 == null) {
                d();
                q10 = a();
                this.f102735d.put(Long.valueOf(id2), new WeakReference(q10));
            } else {
                String[] strArr = this.f102734c;
                System.arraycopy(strArr, 0, q10.f102730d, 0, strArr.length);
            }
        }
        return q10;
    }

    /* access modifiers changed from: package-private */
    public Q c(Q q10) {
        if (Thread.currentThread() != q10.f102731e) {
            return b();
        }
        String[] strArr = this.f102734c;
        System.arraycopy(strArr, 0, q10.f102730d, 0, strArr.length);
        return q10;
    }

    /* access modifiers changed from: package-private */
    public void d() {
        synchronized (this.f102735d) {
            Iterator<Map.Entry<Long, WeakReference<Q>>> it2 = this.f102735d.entrySet().iterator();
            while (it2.hasNext()) {
                if (((WeakReference) it2.next().getValue()).get() == null) {
                    it2.remove();
                }
            }
        }
    }
}
