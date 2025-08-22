package androidx.camera.core;

import android.util.SparseArray;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.e1;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RequiresApi(21)
final class z2 implements e1 {

    /* renamed from: a  reason: collision with root package name */
    final Object f4966a = new Object();
    @GuardedBy("mLock")

    /* renamed from: b  reason: collision with root package name */
    final SparseArray<CallbackToFutureAdapter.a<q1>> f4967b = new SparseArray<>();
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    private final SparseArray<e3.a<q1>> f4968c = new SparseArray<>();
    @GuardedBy("mLock")

    /* renamed from: d  reason: collision with root package name */
    private final List<q1> f4969d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private final List<Integer> f4970e;

    /* renamed from: f  reason: collision with root package name */
    private String f4971f;
    @GuardedBy("mLock")

    /* renamed from: g  reason: collision with root package name */
    private boolean f4972g = false;

    class a implements CallbackToFutureAdapter.b<q1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f4973a;

        a(int i10) {
            this.f4973a = i10;
        }

        public Object a(@NonNull CallbackToFutureAdapter.a<q1> aVar) {
            synchronized (z2.this.f4966a) {
                z2.this.f4967b.put(this.f4973a, aVar);
            }
            return "getImageProxy(id: " + this.f4973a + ")";
        }
    }

    z2(List<Integer> list, String str) {
        this.f4970e = list;
        this.f4971f = str;
        f();
    }

    private void f() {
        synchronized (this.f4966a) {
            for (Integer intValue : this.f4970e) {
                int intValue2 = intValue.intValue();
                this.f4968c.put(intValue2, CallbackToFutureAdapter.a(new a(intValue2)));
            }
        }
    }

    @NonNull
    public List<Integer> a() {
        return Collections.unmodifiableList(this.f4970e);
    }

    @NonNull
    public e3.a<q1> b(int i10) {
        e3.a<q1> aVar;
        synchronized (this.f4966a) {
            if (!this.f4972g) {
                aVar = this.f4968c.get(i10);
                if (aVar == null) {
                    throw new IllegalArgumentException("ImageProxyBundle does not contain this id: " + i10);
                }
            } else {
                throw new IllegalStateException("ImageProxyBundle already closed.");
            }
        }
        return aVar;
    }

    /* access modifiers changed from: package-private */
    public void c(q1 q1Var) {
        synchronized (this.f4966a) {
            if (!this.f4972g) {
                Integer num = (Integer) q1Var.e3().b().d(this.f4971f);
                if (num != null) {
                    CallbackToFutureAdapter.a aVar = this.f4967b.get(num.intValue());
                    if (aVar != null) {
                        this.f4969d.add(q1Var);
                        aVar.c(q1Var);
                        return;
                    }
                    throw new IllegalArgumentException("ImageProxyBundle does not contain this id: " + num);
                }
                throw new IllegalArgumentException("CaptureId is null.");
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void d() {
        synchronized (this.f4966a) {
            if (!this.f4972g) {
                for (q1 close : this.f4969d) {
                    close.close();
                }
                this.f4969d.clear();
                this.f4968c.clear();
                this.f4967b.clear();
                this.f4972g = true;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void e() {
        synchronized (this.f4966a) {
            if (!this.f4972g) {
                for (q1 close : this.f4969d) {
                    close.close();
                }
                this.f4969d.clear();
                this.f4968c.clear();
                this.f4967b.clear();
                f();
            }
        }
    }
}
