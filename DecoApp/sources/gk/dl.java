package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class dl implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f81371a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f81372b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f81373c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f81374d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f81375e;

    private dl(@NonNull LinearLayout linearLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPConstraintCardView tPConstraintCardView) {
        this.f81371a = linearLayout;
        this.f81372b = tPSingleLineItemView;
        this.f81373c = tPTextField;
        this.f81374d = tPTextField2;
        this.f81375e = tPConstraintCardView;
    }

    @NonNull
    public static dl a(@NonNull View view) {
        int i10 = R.id.operation_setting_item;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.operation_setting_item);
        if (tPSingleLineItemView != null) {
            i10 = R.id.server_name_tf;
            TPTextField tPTextField = (TPTextField) d.a(view, R.id.server_name_tf);
            if (tPTextField != null) {
                i10 = R.id.service_name_tf;
                TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.service_name_tf);
                if (tPTextField2 != null) {
                    i10 = R.id.setting_cv;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.setting_cv);
                    if (tPConstraintCardView != null) {
                        return new dl((LinearLayout) view, tPSingleLineItemView, tPTextField, tPTextField2, tPConstraintCardView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static dl c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static dl d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_pppoe_options_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f81371a;
    }
}
