package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ft implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81969a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f81970b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81971c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f81972d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f81973e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f81974f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f81975g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f81976h;

    private ft(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView3) {
        this.f81969a = constraintLayout;
        this.f81970b = tPConstraintCardView;
        this.f81971c = textView;
        this.f81972d = tPTwoLineItemView;
        this.f81973e = tPConstraintCardView2;
        this.f81974f = textView2;
        this.f81975g = tPTwoLineItemView2;
        this.f81976h = textView3;
    }

    @NonNull
    public static ft a(@NonNull View view) {
        int i10 = R.id.device_settings_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.device_settings_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.device_settings_tip_tv;
            TextView textView = (TextView) d.a(view, R.id.device_settings_tip_tv);
            if (textView != null) {
                i10 = R.id.device_settings_tw;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.device_settings_tw);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.homeshield_features_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.homeshield_features_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.homeshield_features_tip_tv;
                        TextView textView2 = (TextView) d.a(view, R.id.homeshield_features_tip_tv);
                        if (textView2 != null) {
                            i10 = R.id.homeshield_features_tw;
                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.homeshield_features_tw);
                            if (tPTwoLineItemView2 != null) {
                                i10 = R.id.permission_info_tv;
                                TextView textView3 = (TextView) d.a(view, R.id.permission_info_tv);
                                if (textView3 != null) {
                                    return new ft((ConstraintLayout) view, tPConstraintCardView, textView, tPTwoLineItemView, tPConstraintCardView2, textView2, tPTwoLineItemView2, textView3);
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
    public static ft c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ft d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_view_permissions, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81969a;
    }
}
