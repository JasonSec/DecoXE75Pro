package androidx.navigation.ui;

import android.view.View;
import androidx.navigation.NavController;

public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NavController f12769a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f12770b;

    public /* synthetic */ n(NavController navController, d dVar) {
        this.f12769a = navController;
        this.f12770b = dVar;
    }

    public final void onClick(View view) {
        p.D(this.f12769a, this.f12770b, view);
    }
}
