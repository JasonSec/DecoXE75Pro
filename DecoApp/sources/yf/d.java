package yf;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.tpm5.component.dashboard.view.tip.base.b;

public class d extends b {

    /* renamed from: f  reason: collision with root package name */
    private static volatile d f68364f;

    /* renamed from: e  reason: collision with root package name */
    private final f0<a<?>> f68365e = new f0<>();

    public static d l() {
        if (f68364f == null) {
            synchronized (d.class) {
                if (f68364f == null) {
                    f68364f = new d();
                }
            }
        }
        return f68364f;
    }

    public void k(a<?> aVar, int i10) {
        b(new c(aVar, this.f68365e, i10));
    }

    public LiveData<a<?>> m() {
        return this.f68365e;
    }

    public void n(a<?> aVar, int i10) {
        j(new c(aVar, this.f68365e, i10));
    }
}
