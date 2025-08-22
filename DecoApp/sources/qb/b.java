package qb;

import android.os.Bundle;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Bundle f51832a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f51833b;

    public /* synthetic */ b(Bundle bundle, BottomSheetBehavior bottomSheetBehavior) {
        this.f51832a = bundle;
        this.f51833b = bottomSheetBehavior;
    }

    public final void run() {
        c.f(this.f51832a, this.f51833b);
    }
}
