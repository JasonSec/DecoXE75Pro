package jg;

import android.content.Context;
import com.tplink.design.list.e;
import com.tplink.tpm5.R;
import gm.a;

public final /* synthetic */ class g implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f67083a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f67084b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f67085c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f67086d;

    public /* synthetic */ g(e eVar, Context context, String str, String str2) {
        this.f67083a = eVar;
        this.f67084b = context;
        this.f67085c = str;
        this.f67086d = str2;
    }

    public final Object invoke() {
        return com.tplink.design.util.accessibility.g.s(this.f67083a.T().getTitle().getText().toString(), this.f67084b.getString(R.string.easy_mesh_device_mac, new Object[]{this.f67083a.T().getContent().getText().toString().replace("-", "")}), this.f67085c, this.f67086d);
    }
}
