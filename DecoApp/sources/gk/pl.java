package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class pl implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f84489a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f84490b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f84491c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f84492d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f84493e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f84494f;

    private pl(@NonNull LinearLayout linearLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView) {
        this.f84489a = linearLayout;
        this.f84490b = tPConstraintCardView;
        this.f84491c = tPTextField;
        this.f84492d = tPConstraintCardView2;
        this.f84493e = tPTwoLineItemView;
        this.f84494f = textView;
    }

    @NonNull
    public static pl a(@NonNull View view) {
        int i10 = R.id.ds_lite_aftp_name_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.ds_lite_aftp_name_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.ds_lite_aftp_name_input;
            TPTextField tPTextField = (TPTextField) d.a(view, R.id.ds_lite_aftp_name_input);
            if (tPTextField != null) {
                i10 = R.id.ds_lite_aftp_type_card;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.ds_lite_aftp_type_card);
                if (tPConstraintCardView2 != null) {
                    i10 = R.id.ds_lite_aftp_type_item;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.ds_lite_aftp_type_item);
                    if (tPTwoLineItemView != null) {
                        i10 = R.id.ds_lite_tip_tv;
                        TextView textView = (TextView) d.a(view, R.id.ds_lite_tip_tv);
                        if (textView != null) {
                            return new pl((LinearLayout) view, tPConstraintCardView, tPTextField, tPConstraintCardView2, tPTwoLineItemView, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static pl c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static pl d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_wan_setting_ds_lite, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f84489a;
    }
}
