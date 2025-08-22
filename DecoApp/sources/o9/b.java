package o9;

import com.tplink.apps.feature.smart.smartaction.base.bean.BaseHistoryBean;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private int f49489a;

    /* renamed from: b  reason: collision with root package name */
    private BaseHistoryBean f49490b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f49491c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f49492d;

    public b() {
    }

    public b(int i10) {
        this.f49489a = i10;
    }

    public b(BaseHistoryBean baseHistoryBean, boolean z10, boolean z11) {
        this.f49490b = baseHistoryBean;
        this.f49491c = z10;
        this.f49492d = z11;
    }

    public BaseHistoryBean a() {
        return this.f49490b;
    }

    public int b() {
        return this.f49489a;
    }

    public boolean c() {
        return this.f49492d;
    }

    public boolean d() {
        return this.f49491c;
    }

    public boolean e() {
        return this.f49490b == null;
    }

    public void f(boolean z10) {
        this.f49492d = z10;
    }

    public void g(BaseHistoryBean baseHistoryBean) {
        this.f49490b = baseHistoryBean;
    }

    public void h(boolean z10) {
        this.f49491c = z10;
    }

    public void i(int i10) {
        this.f49489a = i10;
    }
}
