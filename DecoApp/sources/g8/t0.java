package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.blank.TPBlankView;
import t1.c;

public final class t0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPBlankView f47624a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f47625b;

    private t0(@NonNull TPBlankView tPBlankView, @NonNull TPBlankView tPBlankView2) {
        this.f47624a = tPBlankView;
        this.f47625b = tPBlankView2;
    }

    @NonNull
    public static t0 a(@NonNull View view) {
        if (view != null) {
            TPBlankView tPBlankView = (TPBlankView) view;
            return new t0(tPBlankView, tPBlankView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static t0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.layout_family_care_empty, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPBlankView getRoot() {
        return this.f47624a;
    }
}
