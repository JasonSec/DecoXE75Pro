package jc;

import android.widget.CompoundButton;

public final /* synthetic */ class a implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f67054a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f67055b;

    public /* synthetic */ a(b bVar, int i10) {
        this.f67054a = bVar;
        this.f67055b = i10;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        b.g(this.f67054a, this.f67055b, compoundButton, z10);
    }
}
