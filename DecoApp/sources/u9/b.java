package u9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class b implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51962a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f51963b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f51964c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f51965d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f51966e;

    private b(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f51962a = constraintLayout;
        this.f51963b = tPConstraintCardView;
        this.f51964c = textView;
        this.f51965d = textView2;
        this.f51966e = tPTwoLineItemView;
    }

    @NonNull
    public static b a(@NonNull View view) {
        int i10 = c.C0364c.traffic_setting_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.C0364c.traffic_setting_tip1;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0364c.traffic_setting_tip2;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.C0364c.traffic_usage_switch;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
                    if (tPTwoLineItemView != null) {
                        return new b((ConstraintLayout) view, tPConstraintCardView, textView, textView2, tPTwoLineItemView);
                    }
                }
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
        View inflate = layoutInflater.inflate(c.d.mp_gc_activity_traffic_usage_settings, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51962a;
    }
}
