package u7;

import android.view.View;

public final /* synthetic */ class f implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f35109a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f35110b;

    public /* synthetic */ f(g gVar, int i10) {
        this.f35109a = gVar;
        this.f35110b = i10;
    }

    public final boolean onLongClick(View view) {
        return g.i(this.f35109a, this.f35110b, view);
    }
}
