package com.tplink.tpm5.component.smart.iotonboarding.view.utils;

import android.content.Context;
import com.tplink.tpm5.component.smart.client.repository.bo.compatible.CompatibleBean;
import io.reactivex.z;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import rd.b;

@Deprecated
public class c {

    /* renamed from: a  reason: collision with root package name */
    private Context f79159a;

    /* renamed from: b  reason: collision with root package name */
    private CompatibleBean f79160b = new CompatibleBean();

    private static class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final c f79161a = new c();

        private a() {
        }
    }

    public static c d() {
        return a.f79161a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ CompatibleBean g(Integer num) throws Exception {
        return (CompatibleBean) b.a().l(new BufferedReader(new InputStreamReader(this.f79159a.getAssets().open("list_iot_compatible.json"))), CompatibleBean.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(CompatibleBean compatibleBean) throws Exception {
        this.f79160b = compatibleBean;
    }

    public CompatibleBean c() {
        return this.f79160b;
    }

    public void e(Context context) {
        d().f79159a = context;
    }

    public void f() {
        i().subscribe();
    }

    public z<CompatibleBean> i() {
        return this.f79160b.getVersion() > 0 ? z.just(this.f79160b) : z.just(1).map(new a(this)).doOnNext(new b(this)).subscribeOn(io.reactivex.schedulers.b.d());
    }
}
