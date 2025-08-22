package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import t1.d;

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35289a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f35290b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f35291c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f35292d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f35293e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPLoadingIndicator f35294f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f35295g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextField f35296h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f35297i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f35298j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f35299k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f35300l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPSingleLineItemView f35301m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f35302n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f35303o;

    private c(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTextField tPTextField, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView4, @NonNull TextView textView5) {
        this.f35289a = constraintLayout;
        this.f35290b = tPConstraintCardView;
        this.f35291c = tPConstraintCardView2;
        this.f35292d = tPConstraintCardView3;
        this.f35293e = tPConstraintCardView4;
        this.f35294f = tPLoadingIndicator;
        this.f35295g = tPTwoLineItemView;
        this.f35296h = tPTextField;
        this.f35297i = textView;
        this.f35298j = tPTwoLineItemView2;
        this.f35299k = textView2;
        this.f35300l = textView3;
        this.f35301m = tPSingleLineItemView;
        this.f35302n = textView4;
        this.f35303o = textView5;
    }

    @NonNull
    public static c a(@NonNull View view) {
        View view2 = view;
        int i10 = c.b.cv_dmz_setting_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
        if (tPConstraintCardView != null) {
            i10 = c.b.cv_ip_address_card;
            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
            if (tPConstraintCardView2 != null) {
                i10 = c.b.cv_ip_address_client_card;
                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, i10);
                if (tPConstraintCardView3 != null) {
                    i10 = c.b.cv_ip_address_et_card;
                    TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, i10);
                    if (tPConstraintCardView4 != null) {
                        i10 = c.b.li_loading_indicator;
                        TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view2, i10);
                        if (tPLoadingIndicator != null) {
                            i10 = c.b.sl_dmz_setting;
                            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
                            if (tPTwoLineItemView != null) {
                                i10 = c.b.tf_dmz_ip_address;
                                TPTextField tPTextField = (TPTextField) d.a(view2, i10);
                                if (tPTextField != null) {
                                    i10 = c.b.tv_dmz_address_reservation;
                                    TextView textView = (TextView) d.a(view2, i10);
                                    if (textView != null) {
                                        i10 = c.b.tv_dmz_ip_address;
                                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
                                        if (tPTwoLineItemView2 != null) {
                                            i10 = c.b.tv_dmz_setting_note_1;
                                            TextView textView2 = (TextView) d.a(view2, i10);
                                            if (textView2 != null) {
                                                i10 = c.b.tv_dmz_setting_note_2;
                                                TextView textView3 = (TextView) d.a(view2, i10);
                                                if (textView3 != null) {
                                                    i10 = c.b.tv_dmz_use_client;
                                                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, i10);
                                                    if (tPSingleLineItemView != null) {
                                                        i10 = c.b.tv_nat_tips1;
                                                        TextView textView4 = (TextView) d.a(view2, i10);
                                                        if (textView4 != null) {
                                                            i10 = c.b.tv_nat_tips2;
                                                            TextView textView5 = (TextView) d.a(view2, i10);
                                                            if (textView5 != null) {
                                                                return new c((ConstraintLayout) view2, tPConstraintCardView, tPConstraintCardView2, tPConstraintCardView3, tPConstraintCardView4, tPLoadingIndicator, tPTwoLineItemView, tPTextField, textView, tPTwoLineItemView2, textView2, textView3, tPSingleLineItemView, textView4, textView5);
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
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_activity_dmz_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35289a;
    }
}
