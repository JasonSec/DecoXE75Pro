package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class k implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33405a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f33406b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f33407c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f33408d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f33409e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f33410f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f33411g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f33412h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f33413i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f33414j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPIndeterminateProgressButton f33415k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f33416l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTextView f33417m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f33418n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f33419o;

    private k(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull TPTwoLineItemView tPTwoLineItemView7, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f33405a = constraintLayout;
        this.f33406b = tPConstraintCardView;
        this.f33407c = tPConstraintCardView2;
        this.f33408d = tPTwoLineItemView;
        this.f33409e = tPTwoLineItemView2;
        this.f33410f = tPTwoLineItemView3;
        this.f33411g = tPTwoLineItemView4;
        this.f33412h = tPTwoLineItemView5;
        this.f33413i = tPTwoLineItemView6;
        this.f33414j = tPTwoLineItemView7;
        this.f33415k = tPIndeterminateProgressButton;
        this.f33416l = textView;
        this.f33417m = tPTextView;
        this.f33418n = textView2;
        this.f33419o = textView3;
    }

    @NonNull
    public static k a(@NonNull View view) {
        View view2 = view;
        int i10 = c.e.cv_feature1;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
        if (tPConstraintCardView != null) {
            i10 = c.e.cv_feature2;
            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
            if (tPConstraintCardView2 != null) {
                i10 = c.e.item_56g_network;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
                if (tPTwoLineItemView != null) {
                    i10 = c.e.item_lan_port;
                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
                    if (tPTwoLineItemView2 != null) {
                        i10 = c.e.item_led;
                        TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, i10);
                        if (tPTwoLineItemView3 != null) {
                            i10 = c.e.item_usb;
                            TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, i10);
                            if (tPTwoLineItemView4 != null) {
                                i10 = c.e.item_voip;
                                TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, i10);
                                if (tPTwoLineItemView5 != null) {
                                    i10 = c.e.item_wan_port;
                                    TPTwoLineItemView tPTwoLineItemView6 = (TPTwoLineItemView) d.a(view2, i10);
                                    if (tPTwoLineItemView6 != null) {
                                        i10 = c.e.item_wifi_performance;
                                        TPTwoLineItemView tPTwoLineItemView7 = (TPTwoLineItemView) d.a(view2, i10);
                                        if (tPTwoLineItemView7 != null) {
                                            i10 = c.e.next_btn;
                                            TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view2, i10);
                                            if (tPIndeterminateProgressButton != null) {
                                                i10 = c.e.tv_adv;
                                                TextView textView = (TextView) d.a(view2, i10);
                                                if (textView != null) {
                                                    i10 = c.e.tv_maintain_performance_tip1;
                                                    TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                                                    if (tPTextView != null) {
                                                        i10 = c.e.tv_maintain_performance_tip2;
                                                        TextView textView2 = (TextView) d.a(view2, i10);
                                                        if (textView2 != null) {
                                                            i10 = c.e.tv_tips;
                                                            TextView textView3 = (TextView) d.a(view2, i10);
                                                            if (textView3 != null) {
                                                                return new k((ConstraintLayout) view2, tPConstraintCardView, tPConstraintCardView2, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPTwoLineItemView4, tPTwoLineItemView5, tPTwoLineItemView6, tPTwoLineItemView7, tPIndeterminateProgressButton, textView, tPTextView, textView2, textView3);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_fragment_eco_guide_feature, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33405a;
    }
}
