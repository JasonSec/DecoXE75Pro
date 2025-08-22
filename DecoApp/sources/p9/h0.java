package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class h0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f51447a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f51448b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f51449c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f51450d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f51451e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f51452f;

    private h0(@NonNull LinearLayout linearLayout, @NonNull MaterialCardView materialCardView, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2) {
        this.f51447a = linearLayout;
        this.f51448b = materialCardView;
        this.f51449c = textView;
        this.f51450d = tPTwoLineItemView;
        this.f51451e = tPSingleLineItemView;
        this.f51452f = tPSingleLineItemView2;
    }

    @NonNull
    public static h0 a(@NonNull View view) {
        int i10 = c.C0358c.custom_cv;
        MaterialCardView materialCardView = (MaterialCardView) d.a(view, i10);
        if (materialCardView != null) {
            i10 = c.C0358c.custom_describe_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0358c.custom_item_view;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
                if (tPTwoLineItemView != null) {
                    i10 = c.C0358c.disable_item_view;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
                    if (tPSingleLineItemView != null) {
                        i10 = c.C0358c.enable_item_view;
                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, i10);
                        if (tPSingleLineItemView2 != null) {
                            return new h0((LinearLayout) view, materialCardView, textView, tPTwoLineItemView, tPSingleLineItemView, tPSingleLineItemView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_viewstub_smart_action_light_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f51447a;
    }
}
