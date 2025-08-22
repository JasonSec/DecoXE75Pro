package androidx.webkit.internal;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

public class e0 {

    /* renamed from: a  reason: collision with root package name */
    private WebSettingsBoundaryInterface f15222a;

    public e0(WebSettingsBoundaryInterface webSettingsBoundaryInterface) {
        this.f15222a = webSettingsBoundaryInterface;
    }

    public int a() {
        return this.f15222a.getDisabledActionModeMenuItems();
    }

    public int b() {
        return this.f15222a.getForceDark();
    }

    public int c() {
        return this.f15222a.getForceDarkBehavior();
    }

    public boolean d() {
        return this.f15222a.getOffscreenPreRaster();
    }

    public boolean e() {
        return this.f15222a.getSafeBrowsingEnabled();
    }

    public void f(int i10) {
        this.f15222a.setDisabledActionModeMenuItems(i10);
    }

    public void g(int i10) {
        this.f15222a.setForceDark(i10);
    }

    public void h(int i10) {
        this.f15222a.setForceDarkBehavior(i10);
    }

    public void i(boolean z10) {
        this.f15222a.setOffscreenPreRaster(z10);
    }

    public void j(boolean z10) {
        this.f15222a.setSafeBrowsingEnabled(z10);
    }

    public void k(boolean z10) {
        this.f15222a.setWillSuppressErrorPage(z10);
    }

    public boolean l() {
        return this.f15222a.getWillSuppressErrorPage();
    }
}
