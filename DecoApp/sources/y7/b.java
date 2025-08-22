package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class b implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35269a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f35270b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPLoadingIndicator f35271c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final NestedScrollView f35272d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f35273e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f35274f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f35275g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f35276h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f35277i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f35278j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f35279k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f35280l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f35281m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f35282n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f35283o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f35284p;

    private b(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull NestedScrollView nestedScrollView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull TPTwoLineItemView tPTwoLineItemView7, @NonNull TPTwoLineItemView tPTwoLineItemView8, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f35269a = constraintLayout;
        this.f35270b = tPConstraintCardView;
        this.f35271c = tPLoadingIndicator;
        this.f35272d = nestedScrollView;
        this.f35273e = tPTwoLineItemView;
        this.f35274f = tPTwoLineItemView2;
        this.f35275g = tPTwoLineItemView3;
        this.f35276h = tPTwoLineItemView4;
        this.f35277i = tPConstraintCardView2;
        this.f35278j = tPTwoLineItemView5;
        this.f35279k = tPTwoLineItemView6;
        this.f35280l = tPTwoLineItemView7;
        this.f35281m = tPTwoLineItemView8;
        this.f35282n = textView;
        this.f35283o = textView2;
        this.f35284p = textView3;
    }

    @NonNull
    public static b a(@NonNull View view) {
        View view2 = view;
        int i10 = c.b.alg_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
        if (tPConstraintCardView != null) {
            i10 = c.b.alg_loading;
            TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view2, i10);
            if (tPLoadingIndicator != null) {
                i10 = c.b.alg_nsv;
                NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, i10);
                if (nestedScrollView != null) {
                    i10 = c.b.ftp_item;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
                    if (tPTwoLineItemView != null) {
                        i10 = c.b.h_323_item;
                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
                        if (tPTwoLineItemView2 != null) {
                            i10 = c.b.ipsec_item;
                            TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, i10);
                            if (tPTwoLineItemView3 != null) {
                                i10 = c.b.l2tp_item;
                                TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, i10);
                                if (tPTwoLineItemView4 != null) {
                                    i10 = c.b.pass_through_card;
                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                                    if (tPConstraintCardView2 != null) {
                                        i10 = c.b.pptp_item;
                                        TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, i10);
                                        if (tPTwoLineItemView5 != null) {
                                            i10 = c.b.rtsp_item;
                                            TPTwoLineItemView tPTwoLineItemView6 = (TPTwoLineItemView) d.a(view2, i10);
                                            if (tPTwoLineItemView6 != null) {
                                                i10 = c.b.sip_item;
                                                TPTwoLineItemView tPTwoLineItemView7 = (TPTwoLineItemView) d.a(view2, i10);
                                                if (tPTwoLineItemView7 != null) {
                                                    i10 = c.b.tftp_item;
                                                    TPTwoLineItemView tPTwoLineItemView8 = (TPTwoLineItemView) d.a(view2, i10);
                                                    if (tPTwoLineItemView8 != null) {
                                                        i10 = c.b.tv_alg_tips;
                                                        TextView textView = (TextView) d.a(view2, i10);
                                                        if (textView != null) {
                                                            i10 = c.b.tv_nat_tips1;
                                                            TextView textView2 = (TextView) d.a(view2, i10);
                                                            if (textView2 != null) {
                                                                i10 = c.b.tv_nat_tips2;
                                                                TextView textView3 = (TextView) d.a(view2, i10);
                                                                if (textView3 != null) {
                                                                    return new b((ConstraintLayout) view2, tPConstraintCardView, tPLoadingIndicator, nestedScrollView, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPTwoLineItemView4, tPConstraintCardView2, tPTwoLineItemView5, tPTwoLineItemView6, tPTwoLineItemView7, tPTwoLineItemView8, textView, textView2, textView3);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_activity_alg, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35269a;
    }
}
