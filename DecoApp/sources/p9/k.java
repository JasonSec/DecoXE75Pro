package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;

public final class k implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPTwoLineItemView f51472a;

    private k(@NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f51472a = tPTwoLineItemView;
    }

    @NonNull
    public static k a(@NonNull View view) {
        if (view != null) {
            return new k((TPTwoLineItemView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static k c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_item_smart_history_content, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPTwoLineItemView getRoot() {
        return this.f51472a;
    }
}
