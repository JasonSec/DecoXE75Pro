package s9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.telephony.c;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class b implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f51907a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f51908b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f51909c;

    private b(@NonNull LinearLayout linearLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView) {
        this.f51907a = linearLayout;
        this.f51908b = tPTwoLineItemView;
        this.f51909c = textView;
    }

    @NonNull
    public static b a(@NonNull View view) {
        int i10 = c.a.mp_feature_item;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
        if (tPTwoLineItemView != null) {
            i10 = c.a.mp_feature_tip_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                return new b((LinearLayout) view, tPTwoLineItemView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.b.mp_dsl_item_telephony_feature, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f51907a;
    }
}
