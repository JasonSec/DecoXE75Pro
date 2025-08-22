package yf;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;

public class b extends com.tplink.tpm5.component.dashboard.view.tip.base.b {

    /* renamed from: f  reason: collision with root package name */
    private static volatile b f68359f;

    /* renamed from: e  reason: collision with root package name */
    private final f0<a<?>> f68360e = new f0<>();

    public static b m() {
        if (f68359f == null) {
            synchronized (b.class) {
                if (f68359f == null) {
                    f68359f = new b();
                }
            }
        }
        return f68359f;
    }

    public void k(a<?> aVar, int i10) {
        if (aVar != null) {
            b(new c(aVar, this.f68360e, i10));
        }
    }

    public LiveData<a<?>> l() {
        return this.f68360e;
    }

    public void n(a<?> aVar, int i10) {
        if (aVar != null) {
            j(new c(aVar, this.f68360e, i10));
        }
    }
}
