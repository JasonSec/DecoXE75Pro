package z9;

import android.view.View;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f53374a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InternetMultiWanProfile f53375b;

    public /* synthetic */ c(d dVar, InternetMultiWanProfile internetMultiWanProfile) {
        this.f53374a = dVar;
        this.f53375b = internetMultiWanProfile;
    }

    public final void onClick(View view) {
        d.j(this.f53374a, this.f53375b, view);
    }
}
