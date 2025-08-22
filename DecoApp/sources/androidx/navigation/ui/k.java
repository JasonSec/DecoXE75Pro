package androidx.navigation.ui;

import android.view.View;
import androidx.navigation.NavController;

public final /* synthetic */ class k implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NavController f12764a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f12765b;

    public /* synthetic */ k(NavController navController, d dVar) {
        this.f12764a = navController;
        this.f12765b = dVar;
    }

    public final void onClick(View view) {
        p.E(this.f12764a, this.f12765b, view);
    }
}
