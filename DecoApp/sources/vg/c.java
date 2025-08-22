package vg;

import android.content.Context;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gm.a;

public final /* synthetic */ class c implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f68191a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f68192b;

    public /* synthetic */ c(Context context, e eVar) {
        this.f68191a = context;
        this.f68192b = eVar;
    }

    public final Object invoke() {
        return g.t(new String[]{this.f68191a.getString(R.string.mp_qos_dpi_reorder), this.f68192b.T().getTitle().getText().toString()}, Boolean.TRUE);
    }
}
