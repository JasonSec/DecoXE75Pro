package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;
import t1.d;

public final class j implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f33383a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f33384b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f33385c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f33386d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f33387e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f33388f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f33389g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f33390h;

    private j(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPSingleLineItemView tPSingleLineItemView4) {
        this.f33383a = nestedScrollView;
        this.f33384b = tPConstraintCardView;
        this.f33385c = tPSingleLineItemView;
        this.f33386d = textView;
        this.f33387e = textView2;
        this.f33388f = tPSingleLineItemView2;
        this.f33389g = tPSingleLineItemView3;
        this.f33390h = tPSingleLineItemView4;
    }

    @NonNull
    public static j a(@NonNull View view) {
        int i10 = c.e.cv_effective_time;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.e.period_item;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
            if (tPSingleLineItemView != null) {
                i10 = c.e.tv_effective_tip1;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.e.tv_effective_tip2;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.e.tw_always_on;
                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, i10);
                        if (tPSingleLineItemView2 != null) {
                            i10 = c.e.tw_effective_auto;
                            TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view, i10);
                            if (tPSingleLineItemView3 != null) {
                                i10 = c.e.tw_effective_off;
                                TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) d.a(view, i10);
                                if (tPSingleLineItemView4 != null) {
                                    return new j((NestedScrollView) view, tPConstraintCardView, tPSingleLineItemView, textView, textView2, tPSingleLineItemView2, tPSingleLineItemView3, tPSingleLineItemView4);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_fragment_eco_guide_effective_time, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f33383a;
    }
}
