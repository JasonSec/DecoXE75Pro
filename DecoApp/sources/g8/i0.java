package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;

public final class i0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPTwoLineItemView f47327a;

    private i0(@NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f47327a = tPTwoLineItemView;
    }

    @NonNull
    public static i0 a(@NonNull View view) {
        if (view != null) {
            return new i0((TPTwoLineItemView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static i0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.item_parent_control_search_app, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPTwoLineItemView getRoot() {
        return this.f47327a;
    }
}
