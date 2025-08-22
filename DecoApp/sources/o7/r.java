package o7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.internet.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class r implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f33980a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f33981b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f33982c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f33983d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f33984e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f33985f;

    private r(@NonNull LinearLayout linearLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView) {
        this.f33980a = linearLayout;
        this.f33981b = tPConstraintCardView;
        this.f33982c = tPTextField;
        this.f33983d = tPConstraintCardView2;
        this.f33984e = tPTwoLineItemView;
        this.f33985f = textView;
    }

    @NonNull
    public static r a(@NonNull View view) {
        int i10 = c.b.ds_lite_aftp_name_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.b.ds_lite_aftp_name_input;
            TPTextField tPTextField = (TPTextField) d.a(view, i10);
            if (tPTextField != null) {
                i10 = c.b.ds_lite_aftp_type_card;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView2 != null) {
                    i10 = c.b.ds_lite_aftp_type_item;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
                    if (tPTwoLineItemView != null) {
                        i10 = c.b.ds_lite_tip_tv;
                        TextView textView = (TextView) d.a(view, i10);
                        if (textView != null) {
                            return new r((LinearLayout) view, tPConstraintCardView, tPTextField, tPConstraintCardView2, tPTwoLineItemView, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static r c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_layout_wan_setting_ds_lite, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f33980a;
    }
}
