package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class eq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f81710a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f81711b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f81712c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81713d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f81714e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f81715f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f81716g;

    private eq(@NonNull NestedScrollView nestedScrollView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTextField tPTextField, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TextView textView2) {
        this.f81710a = nestedScrollView;
        this.f81711b = tPSingleLineItemView;
        this.f81712c = tPTextField;
        this.f81713d = textView;
        this.f81714e = tPConstraintCardView;
        this.f81715f = tPSingleLineItemView2;
        this.f81716g = textView2;
    }

    @NonNull
    public static eq a(@NonNull View view) {
        int i10 = R.id.default_address_item;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.default_address_item);
        if (tPSingleLineItemView != null) {
            i10 = R.id.set_mac_tf;
            TPTextField tPTextField = (TPTextField) d.a(view, R.id.set_mac_tf);
            if (tPTextField != null) {
                i10 = R.id.set_mac_tips;
                TextView textView = (TextView) d.a(view, R.id.set_mac_tips);
                if (textView != null) {
                    i10 = R.id.setting_cv;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.setting_cv);
                    if (tPConstraintCardView != null) {
                        i10 = R.id.specific_address_item;
                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.specific_address_item);
                        if (tPSingleLineItemView2 != null) {
                            i10 = R.id.title_tv;
                            TextView textView2 = (TextView) d.a(view, R.id.title_tv);
                            if (textView2 != null) {
                                return new eq((NestedScrollView) view, tPSingleLineItemView, tPTextField, textView, tPConstraintCardView, tPSingleLineItemView2, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static eq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static eq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_mesh_ap_onboarding_mac_clone, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f81710a;
    }
}
