package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

class q {

    /* renamed from: j  reason: collision with root package name */
    static final int f13684j = -1;

    /* renamed from: k  reason: collision with root package name */
    static final int f13685k = 1;

    /* renamed from: l  reason: collision with root package name */
    static final int f13686l = Integer.MIN_VALUE;

    /* renamed from: m  reason: collision with root package name */
    static final int f13687m = -1;

    /* renamed from: n  reason: collision with root package name */
    static final int f13688n = 1;

    /* renamed from: a  reason: collision with root package name */
    boolean f13689a = true;

    /* renamed from: b  reason: collision with root package name */
    int f13690b;

    /* renamed from: c  reason: collision with root package name */
    int f13691c;

    /* renamed from: d  reason: collision with root package name */
    int f13692d;

    /* renamed from: e  reason: collision with root package name */
    int f13693e;

    /* renamed from: f  reason: collision with root package name */
    int f13694f = 0;

    /* renamed from: g  reason: collision with root package name */
    int f13695g = 0;

    /* renamed from: h  reason: collision with root package name */
    boolean f13696h;

    /* renamed from: i  reason: collision with root package name */
    boolean f13697i;

    q() {
    }

    /* access modifiers changed from: package-private */
    public boolean a(RecyclerView.x xVar) {
        int i10 = this.f13691c;
        return i10 >= 0 && i10 < xVar.d();
    }

    /* access modifiers changed from: package-private */
    public View b(RecyclerView.s sVar) {
        View p10 = sVar.p(this.f13691c);
        this.f13691c += this.f13692d;
        return p10;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f13690b + ", mCurrentPosition=" + this.f13691c + ", mItemDirection=" + this.f13692d + ", mLayoutDirection=" + this.f13693e + ", mStartLine=" + this.f13694f + ", mEndLine=" + this.f13695g + '}';
    }
}
