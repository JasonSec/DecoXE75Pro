package s7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.ip.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class g implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f34858a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f34859b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f34860c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f34861d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f34862e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f34863f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f34864g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f34865h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f34866i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextField f34867j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f34868k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f34869l;

    private g(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTextField tPTextField2, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5) {
        this.f34858a = constraintLayout;
        this.f34859b = constraintLayout2;
        this.f34860c = tPConstraintCardView;
        this.f34861d = tPTwoLineItemView;
        this.f34862e = tPTextField;
        this.f34863f = tPConstraintCardView2;
        this.f34864g = tPTwoLineItemView2;
        this.f34865h = tPConstraintCardView3;
        this.f34866i = tPTwoLineItemView3;
        this.f34867j = tPTextField2;
        this.f34868k = tPTwoLineItemView4;
        this.f34869l = tPTwoLineItemView5;
    }

    @NonNull
    public static g a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = c.b.lan_ip_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.b.lan_ip_read_only_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
            if (tPTwoLineItemView != null) {
                i10 = c.b.lan_ip_tf;
                TPTextField tPTextField = (TPTextField) d.a(view, i10);
                if (tPTextField != null) {
                    i10 = c.b.lan_mac_addr_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                    if (tPConstraintCardView2 != null) {
                        i10 = c.b.lan_mac_addr_item;
                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, i10);
                        if (tPTwoLineItemView2 != null) {
                            i10 = c.b.second_ip_card;
                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, i10);
                            if (tPConstraintCardView3 != null) {
                                i10 = c.b.second_ip_item;
                                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, i10);
                                if (tPTwoLineItemView3 != null) {
                                    i10 = c.b.second_lan_ip_tf;
                                    TPTextField tPTextField2 = (TPTextField) d.a(view, i10);
                                    if (tPTextField2 != null) {
                                        i10 = c.b.second_submet_mask;
                                        TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view, i10);
                                        if (tPTwoLineItemView4 != null) {
                                            i10 = c.b.subnet_mask_item;
                                            TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view, i10);
                                            if (tPTwoLineItemView5 != null) {
                                                return new g(constraintLayout, constraintLayout, tPConstraintCardView, tPTwoLineItemView, tPTextField, tPConstraintCardView2, tPTwoLineItemView2, tPConstraintCardView3, tPTwoLineItemView3, tPTextField2, tPTwoLineItemView4, tPTwoLineItemView5);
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
    public static g c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0297c.mp_wl_fragment_lan_ip_ipv4, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f34858a;
    }
}
