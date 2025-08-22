package ij;

import android.os.Binder;
import com.tplink.tpm5.component.more.wireless.bean.CaptivePortalPreviewBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean;

public class a extends Binder {

    /* renamed from: a  reason: collision with root package name */
    private CaptivePortalPreviewBean f87000a;

    /* renamed from: b  reason: collision with root package name */
    private CaptivePortalBean.LoginPageBean f87001b;

    /* renamed from: c  reason: collision with root package name */
    private String f87002c;

    /* renamed from: d  reason: collision with root package name */
    private String f87003d;

    /* renamed from: e  reason: collision with root package name */
    private Boolean f87004e;

    public String a() {
        return this.f87002c;
    }

    public String b() {
        return this.f87003d;
    }

    public CaptivePortalBean.LoginPageBean c() {
        return this.f87001b;
    }

    public CaptivePortalPreviewBean d() {
        return this.f87000a;
    }

    public Boolean e() {
        return this.f87004e;
    }

    public void f(String str) {
        this.f87002c = str;
    }

    public void g(String str) {
        this.f87003d = str;
    }

    public void h(CaptivePortalBean.LoginPageBean loginPageBean) {
        this.f87001b = loginPageBean;
    }

    public void i(CaptivePortalPreviewBean captivePortalPreviewBean) {
        this.f87000a = captivePortalPreviewBean;
    }

    public void j(boolean z10) {
        this.f87004e = Boolean.valueOf(z10);
    }
}
