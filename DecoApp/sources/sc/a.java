package sc;

import android.os.Bundle;
import android.text.TextUtils;
import com.tplink.libtpanalytics.bean.GAParams;
import com.tplink.libtpanalytics.core.define.TAException;
import com.tplink.libtpanalytics.core.f;
import java.util.ArrayList;
import java.util.List;
import qc.e;
import rc.b;

public class a extends com.tplink.libtpanalytics.core.a {

    /* renamed from: b  reason: collision with root package name */
    private b f67978b;

    /* renamed from: c  reason: collision with root package name */
    private List<String> f67979c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private boolean f67980d = true;

    public a(e eVar, b bVar) {
        super(eVar);
        this.f67978b = bVar;
    }

    public void b(String str, Bundle bundle) {
        String string = bundle.getString(f.f55184p);
        String string2 = bundle.getString(f.f55185q);
        String string3 = bundle.getString(f.f55186r);
        if (TextUtils.isEmpty(str)) {
            throw new TAException("categoryName required");
        } else if (!TextUtils.isEmpty(string)) {
            GAParams gAParams = new GAParams(str, string);
            if (!TextUtils.isEmpty(string2)) {
                gAParams.setLabel(string2);
            }
            if (!TextUtils.isEmpty(string3)) {
                gAParams.setValue(string3);
            }
            wc.b bVar = new wc.b(f.f55180l, this.f55134a);
            bVar.e(gAParams);
            vc.b b10 = wc.a.b(bVar);
            if (b10 != null) {
                this.f67978b.g(b10);
            }
            if (!this.f67980d) {
                uc.f.n().d();
            }
        } else {
            throw new TAException("action required");
        }
    }

    public void c(String str, Bundle bundle) {
        d(str, bundle, "V1");
    }

    public void d(String str, Bundle bundle, String str2) {
        if (!this.f67979c.contains(str2)) {
            b(str, bundle);
        }
    }

    public void e() {
        this.f67980d = true;
    }

    public void f(List<String> list) {
        this.f67979c.clear();
        this.f67979c.addAll(list);
    }

    public void g() {
        this.f67980d = false;
    }
}
