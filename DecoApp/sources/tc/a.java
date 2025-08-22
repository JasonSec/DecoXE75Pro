package tc;

import android.text.TextUtils;
import com.tplink.libtpanalytics.bean.ScreenViewParams;
import com.tplink.libtpanalytics.core.f;
import qc.e;
import rc.b;

public class a extends com.tplink.libtpanalytics.core.a {

    /* renamed from: b  reason: collision with root package name */
    private b f68048b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f68049c = true;

    public a(e eVar, b bVar) {
        super(eVar);
        this.f68048b = bVar;
    }

    public void b(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            wc.b bVar = new wc.b(f.f55179k, this.f55134a);
            ScreenViewParams screenViewParams = new ScreenViewParams();
            screenViewParams.setScreenClass(str3);
            screenViewParams.setScreenName(str4);
            if (!TextUtils.isEmpty(str)) {
                screenViewParams.setLastScreenClass(str);
            }
            if (!TextUtils.isEmpty(str2)) {
                screenViewParams.setLastScreenName(str2);
            }
            this.f68048b.i(wc.a.a(bVar));
            if (!this.f68049c) {
                uc.f.n().d();
            }
        }
    }

    public void c() {
        this.f68049c = true;
    }

    public void d(String str) {
        wc.b bVar = new wc.b(f.f55179k, this.f55134a);
        bVar.e(new ScreenViewParams(str));
        vc.b b10 = wc.a.b(bVar);
        if (b10 != null) {
            this.f68048b.i(b10);
            if (!this.f68049c) {
                uc.f.n().d();
            }
        }
    }

    public void e(String str, String str2) {
        wc.b bVar = new wc.b(f.f55179k, this.f55134a);
        ScreenViewParams screenViewParams = new ScreenViewParams(str2);
        screenViewParams.setScreenClass(str);
        bVar.e(screenViewParams);
        vc.b b10 = wc.a.b(bVar);
        if (b10 != null) {
            this.f68048b.i(b10);
            if (!this.f68049c) {
                uc.f.n().d();
            }
        }
    }

    public void f() {
        this.f68049c = false;
    }
}
