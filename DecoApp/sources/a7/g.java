package a7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.c;
import com.tplink.design.topbar.TPMaterialToolBar;
import t1.c;

public final class g implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPMaterialToolBar f22377a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPMaterialToolBar f22378b;

    private g(@NonNull TPMaterialToolBar tPMaterialToolBar, @NonNull TPMaterialToolBar tPMaterialToolBar2) {
        this.f22377a = tPMaterialToolBar;
        this.f22378b = tPMaterialToolBar2;
    }

    @NonNull
    public static g a(@NonNull View view) {
        if (view != null) {
            TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) view;
            return new g(tPMaterialToolBar, tPMaterialToolBar);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static g c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.h.mp_toolbar, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPMaterialToolBar getRoot() {
        return this.f22377a;
    }
}
