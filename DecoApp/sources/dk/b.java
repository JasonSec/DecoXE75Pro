package dk;

import com.tplink.tpm5.component.smart.smartaction.base.bean.BaseHistoryBean;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private int f80297a;

    /* renamed from: b  reason: collision with root package name */
    private BaseHistoryBean f80298b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f80299c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f80300d;

    public b() {
    }

    public b(int i10) {
        this.f80297a = i10;
    }

    public b(BaseHistoryBean baseHistoryBean, boolean z10, boolean z11) {
        this.f80298b = baseHistoryBean;
        this.f80299c = z10;
        this.f80300d = z11;
    }

    public BaseHistoryBean a() {
        return this.f80298b;
    }

    public int b() {
        return this.f80297a;
    }

    public boolean c() {
        return this.f80300d;
    }

    public boolean d() {
        return this.f80299c;
    }

    public boolean e() {
        return this.f80298b == null;
    }

    public void f(boolean z10) {
        this.f80300d = z10;
    }

    public void g(BaseHistoryBean baseHistoryBean) {
        this.f80298b = baseHistoryBean;
    }

    public void h(boolean z10) {
        this.f80299c = z10;
    }

    public void i(int i10) {
        this.f80297a = i10;
    }
}
