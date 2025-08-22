package androidx.navigation;

import android.os.Bundle;
import android.view.View;

public final /* synthetic */ class m0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12703a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bundle f12704b;

    public /* synthetic */ m0(int i10, Bundle bundle) {
        this.f12703a = i10;
        this.f12704b = bundle;
    }

    public final void onClick(View view) {
        Navigation.h(this.f12703a, this.f12704b, view);
    }
}
