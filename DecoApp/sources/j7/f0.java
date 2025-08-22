package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class f0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33321a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f33322b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f33323c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f33324d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f33325e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f33326f;

    private f0(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView) {
        this.f33321a = constraintLayout;
        this.f33322b = tPConstraintCardView;
        this.f33323c = tPTwoLineItemView;
        this.f33324d = tPConstraintCardView2;
        this.f33325e = tPTwoLineItemView2;
        this.f33326f = textView;
    }

    @NonNull
    public static f0 a(@NonNull View view) {
        int i10 = c.e.individual_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.e.individual_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
            if (tPTwoLineItemView != null) {
                i10 = c.e.manually_for_all_cv;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView2 != null) {
                    i10 = c.e.manually_for_all_item;
                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, i10);
                    if (tPTwoLineItemView2 != null) {
                        i10 = c.e.select_tip;
                        TextView textView = (TextView) d.a(view, i10);
                        if (textView != null) {
                            return new f0((ConstraintLayout) view, tPConstraintCardView, tPTwoLineItemView, tPConstraintCardView2, tPTwoLineItemView2, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_sheet_eco_control, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33321a;
    }
}
