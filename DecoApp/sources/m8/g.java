package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.report.c;
import com.tplink.design.blank.TPBlankView;
import t1.c;

public final class g implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPBlankView f48709a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f48710b;

    private g(@NonNull TPBlankView tPBlankView, @NonNull TPBlankView tPBlankView2) {
        this.f48709a = tPBlankView;
        this.f48710b = tPBlankView2;
    }

    @NonNull
    public static g a(@NonNull View view) {
        if (view != null) {
            TPBlankView tPBlankView = (TPBlankView) view;
            return new g(tPBlankView, tPBlankView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static g c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.item_family_care_empty_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPBlankView getRoot() {
        return this.f48709a;
    }
}
