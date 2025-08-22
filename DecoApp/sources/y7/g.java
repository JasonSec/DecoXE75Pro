package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class g implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35340a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f35341b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f35342c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f35343d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f35344e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f35345f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f35346g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f35347h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f35348i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f35349j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f35350k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextField f35351l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTextField f35352m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextField f35353n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTextField f35354o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTwoLineItemView f35355p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPTwoLineItemView f35356q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPTwoLineItemView f35357r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPTwoLineItemView f35358s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPTwoLineItemView f35359t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f35360u;

    private g(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull TPTwoLineItemView tPTwoLineItemView7, @NonNull TPTwoLineItemView tPTwoLineItemView8, @NonNull TPTwoLineItemView tPTwoLineItemView9, @NonNull TextView textView) {
        this.f35340a = constraintLayout;
        this.f35341b = button;
        this.f35342c = tPConstraintCardView;
        this.f35343d = tPConstraintCardView2;
        this.f35344e = tPConstraintCardView3;
        this.f35345f = tPConstraintCardView4;
        this.f35346g = tPConstraintCardView5;
        this.f35347h = tPTwoLineItemView;
        this.f35348i = tPTwoLineItemView2;
        this.f35349j = tPTwoLineItemView3;
        this.f35350k = tPTwoLineItemView4;
        this.f35351l = tPTextField;
        this.f35352m = tPTextField2;
        this.f35353n = tPTextField3;
        this.f35354o = tPTextField4;
        this.f35355p = tPTwoLineItemView5;
        this.f35356q = tPTwoLineItemView6;
        this.f35357r = tPTwoLineItemView7;
        this.f35358s = tPTwoLineItemView8;
        this.f35359t = tPTwoLineItemView9;
        this.f35360u = textView;
    }

    @NonNull
    public static g a(@NonNull View view) {
        View view2 = view;
        int i10 = c.b.btn_delete;
        Button button = (Button) d.a(view2, i10);
        if (button != null) {
            i10 = c.b.cv_custom_external;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
            if (tPConstraintCardView != null) {
                i10 = c.b.cv_internal_ip;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                if (tPConstraintCardView2 != null) {
                    i10 = c.b.cv_protocol;
                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, i10);
                    if (tPConstraintCardView3 != null) {
                        i10 = c.b.cv_service;
                        TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, i10);
                        if (tPConstraintCardView4 != null) {
                            i10 = c.b.cv_status;
                            TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, i10);
                            if (tPConstraintCardView5 != null) {
                                i10 = c.b.external_port_readonly_item;
                                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
                                if (tPTwoLineItemView != null) {
                                    i10 = c.b.internal_port_readonly_item;
                                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
                                    if (tPTwoLineItemView2 != null) {
                                        i10 = c.b.service_name_readonly_item;
                                        TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, i10);
                                        if (tPTwoLineItemView3 != null) {
                                            i10 = c.b.sl_status;
                                            TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, i10);
                                            if (tPTwoLineItemView4 != null) {
                                                i10 = c.b.tf_custom_external_port;
                                                TPTextField tPTextField = (TPTextField) d.a(view2, i10);
                                                if (tPTextField != null) {
                                                    i10 = c.b.tf_external_port;
                                                    TPTextField tPTextField2 = (TPTextField) d.a(view2, i10);
                                                    if (tPTextField2 != null) {
                                                        i10 = c.b.tf_internal_port;
                                                        TPTextField tPTextField3 = (TPTextField) d.a(view2, i10);
                                                        if (tPTextField3 != null) {
                                                            i10 = c.b.tf_service_name;
                                                            TPTextField tPTextField4 = (TPTextField) d.a(view2, i10);
                                                            if (tPTextField4 != null) {
                                                                i10 = c.b.tl_address_type;
                                                                TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, i10);
                                                                if (tPTwoLineItemView5 != null) {
                                                                    i10 = c.b.tl_custom_external_port;
                                                                    TPTwoLineItemView tPTwoLineItemView6 = (TPTwoLineItemView) d.a(view2, i10);
                                                                    if (tPTwoLineItemView6 != null) {
                                                                        i10 = c.b.tl_internal_ip;
                                                                        TPTwoLineItemView tPTwoLineItemView7 = (TPTwoLineItemView) d.a(view2, i10);
                                                                        if (tPTwoLineItemView7 != null) {
                                                                            i10 = c.b.tl_protocol;
                                                                            TPTwoLineItemView tPTwoLineItemView8 = (TPTwoLineItemView) d.a(view2, i10);
                                                                            if (tPTwoLineItemView8 != null) {
                                                                                i10 = c.b.tl_service;
                                                                                TPTwoLineItemView tPTwoLineItemView9 = (TPTwoLineItemView) d.a(view2, i10);
                                                                                if (tPTwoLineItemView9 != null) {
                                                                                    i10 = c.b.tv_multiple_ports_tip;
                                                                                    TextView textView = (TextView) d.a(view2, i10);
                                                                                    if (textView != null) {
                                                                                        return new g((ConstraintLayout) view2, button, tPConstraintCardView, tPConstraintCardView2, tPConstraintCardView3, tPConstraintCardView4, tPConstraintCardView5, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPTwoLineItemView4, tPTextField, tPTextField2, tPTextField3, tPTextField4, tPTwoLineItemView5, tPTwoLineItemView6, tPTwoLineItemView7, tPTwoLineItemView8, tPTwoLineItemView9, textView);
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
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_activity_port_forwarding_edit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35340a;
    }
}
