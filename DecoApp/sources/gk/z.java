package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class z implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f86769a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f86770b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86771c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86772d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f86773e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f86774f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f86775g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f86776h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f86777i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f86778j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ek f86779k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f86780l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f86781m;

    private z(@NonNull LinearLayout linearLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TextView textView3, @NonNull ek ekVar, @NonNull ImageView imageView, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f86769a = linearLayout;
        this.f86770b = tPConstraintCardView;
        this.f86771c = textView;
        this.f86772d = textView2;
        this.f86773e = tPSingleLineItemView;
        this.f86774f = tPConstraintCardView2;
        this.f86775g = constraintLayout;
        this.f86776h = tPSingleLineItemView2;
        this.f86777i = tPConstraintCardView3;
        this.f86778j = textView3;
        this.f86779k = ekVar;
        this.f86780l = imageView;
        this.f86781m = tPTwoLineItemView;
    }

    @NonNull
    public static z a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.auto_wan_port_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.auto_wan_port_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.auto_wan_port_hint_tv;
            TextView textView = (TextView) d.a(view2, R.id.auto_wan_port_hint_tv);
            if (textView != null) {
                i10 = R.id.auto_wan_port_notice_tv;
                TextView textView2 = (TextView) d.a(view2, R.id.auto_wan_port_notice_tv);
                if (textView2 != null) {
                    i10 = R.id.auto_wan_port_tw;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.auto_wan_port_tw);
                    if (tPSingleLineItemView != null) {
                        i10 = R.id.change_port_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.change_port_card);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.change_port_cl;
                            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.change_port_cl);
                            if (constraintLayout != null) {
                                i10 = R.id.change_port_tv;
                                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.change_port_tv);
                                if (tPSingleLineItemView2 != null) {
                                    i10 = R.id.device_port_illustration_card;
                                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.device_port_illustration_card);
                                    if (tPConstraintCardView3 != null) {
                                        i10 = R.id.fixed_wan_port_disable_hint;
                                        TextView textView3 = (TextView) d.a(view2, R.id.fixed_wan_port_disable_hint);
                                        if (textView3 != null) {
                                            i10 = R.id.manager_tip_layout;
                                            View a10 = d.a(view2, R.id.manager_tip_layout);
                                            if (a10 != null) {
                                                ek a11 = ek.a(a10);
                                                i10 = R.id.port_iv;
                                                ImageView imageView = (ImageView) d.a(view2, R.id.port_iv);
                                                if (imageView != null) {
                                                    i10 = R.id.port_tv;
                                                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.port_tv);
                                                    if (tPTwoLineItemView != null) {
                                                        return new z((LinearLayout) view2, tPConstraintCardView, textView, textView2, tPSingleLineItemView, tPConstraintCardView2, constraintLayout, tPSingleLineItemView2, tPConstraintCardView3, textView3, a11, imageView, tPTwoLineItemView);
                                                    }
                                                }
                                            }
                                        }
                                    }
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
    public static z c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_auto_wan_port, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f86769a;
    }
}
