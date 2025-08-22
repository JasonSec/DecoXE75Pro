package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class e1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47242a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f47243b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f47244c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f47245d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f47246e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final MaterialCardView f47247f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f47248g;

    private e1(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView2) {
        this.f47242a = linearLayout;
        this.f47243b = linearLayout2;
        this.f47244c = tPSingleLineItemView;
        this.f47245d = tPConstraintCardView;
        this.f47246e = tPTwoLineItemView;
        this.f47247f = materialCardView;
        this.f47248g = tPTwoLineItemView2;
    }

    @NonNull
    public static e1 a(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i10 = c.d.item_weekday_set;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
        if (tPSingleLineItemView != null) {
            i10 = c.d.weekday_content_cv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
            if (tPConstraintCardView != null) {
                i10 = c.d.weekday_content_item;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
                if (tPTwoLineItemView != null) {
                    i10 = c.d.weekday_set_cv;
                    MaterialCardView materialCardView = (MaterialCardView) d.a(view, i10);
                    if (materialCardView != null) {
                        i10 = c.d.weekend_content_item;
                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, i10);
                        if (tPTwoLineItemView2 != null) {
                            return new e1(linearLayout, linearLayout, tPSingleLineItemView, tPConstraintCardView, tPTwoLineItemView, materialCardView, tPTwoLineItemView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static e1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.layout_parent_control_time_mode_weekday, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47242a;
    }
}
