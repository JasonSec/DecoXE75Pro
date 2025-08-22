package bg;

import android.content.Context;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gm.a;

public final /* synthetic */ class b implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f53672a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f53673b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f53674c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f53675d;

    public /* synthetic */ b(e eVar, Context context, String str, String str2) {
        this.f53672a = eVar;
        this.f53673b = context;
        this.f53674c = str;
        this.f53675d = str2;
    }

    public final Object invoke() {
        return g.s(this.f53672a.T().getTitle().getText().toString(), this.f53672a.T().getLabel().getText().toString(), this.f53673b.getString(R.string.easy_mesh_device_mac, new Object[]{this.f53672a.T().getContent().getText().toString().replace("-", "")}), this.f53674c, this.f53675d);
    }
}
