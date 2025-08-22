package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class f5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81793a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f81794b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f81795c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f81796d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f81797e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f81798f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f81799g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f81800h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f81801i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f81802j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextField f81803k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f81804l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTextField f81805m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextField f81806n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTextField f81807o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final g f81808p;

    private f5(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Button button, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPTextField tPTextField, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4, @NonNull g gVar) {
        this.f81793a = constraintLayout;
        this.f81794b = tPConstraintCardView;
        this.f81795c = button;
        this.f81796d = tPTwoLineItemView;
        this.f81797e = tPConstraintCardView2;
        this.f81798f = textView;
        this.f81799g = tPTwoLineItemView2;
        this.f81800h = tPConstraintCardView3;
        this.f81801i = tPTwoLineItemView3;
        this.f81802j = tPConstraintCardView4;
        this.f81803k = tPTextField;
        this.f81804l = tPTwoLineItemView4;
        this.f81805m = tPTextField2;
        this.f81806n = tPTextField3;
        this.f81807o = tPTextField4;
        this.f81808p = gVar;
    }

    @NonNull
    public static f5 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.custom_external_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.custom_external_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.delete_button;
            Button button = (Button) d.a(view2, R.id.delete_button);
            if (button != null) {
                i10 = R.id.port_forwarding_internal;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.port_forwarding_internal);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.port_forwarding_ip_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.port_forwarding_ip_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.port_forwarding_multiple_ports_tip;
                        TextView textView = (TextView) d.a(view2, R.id.port_forwarding_multiple_ports_tip);
                        if (textView != null) {
                            i10 = R.id.port_forwarding_protocol;
                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.port_forwarding_protocol);
                            if (tPTwoLineItemView2 != null) {
                                i10 = R.id.port_forwarding_protocol_card;
                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.port_forwarding_protocol_card);
                                if (tPConstraintCardView3 != null) {
                                    i10 = R.id.port_forwarding_service;
                                    TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.port_forwarding_service);
                                    if (tPTwoLineItemView3 != null) {
                                        i10 = R.id.port_forwarding_service_card;
                                        TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.port_forwarding_service_card);
                                        if (tPConstraintCardView4 != null) {
                                            i10 = R.id.port_forwarding_service_name;
                                            TPTextField tPTextField = (TPTextField) d.a(view2, R.id.port_forwarding_service_name);
                                            if (tPTextField != null) {
                                                i10 = R.id.port_forwarding_service_port_external_ip_custom;
                                                TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, R.id.port_forwarding_service_port_external_ip_custom);
                                                if (tPTwoLineItemView4 != null) {
                                                    i10 = R.id.port_forwarding_service_port_external_port;
                                                    TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.port_forwarding_service_port_external_port);
                                                    if (tPTextField2 != null) {
                                                        i10 = R.id.port_forwarding_service_port_external_port_custom;
                                                        TPTextField tPTextField3 = (TPTextField) d.a(view2, R.id.port_forwarding_service_port_external_port_custom);
                                                        if (tPTextField3 != null) {
                                                            i10 = R.id.port_forwarding_service_port_internal;
                                                            TPTextField tPTextField4 = (TPTextField) d.a(view2, R.id.port_forwarding_service_port_internal);
                                                            if (tPTextField4 != null) {
                                                                i10 = R.id.toolbar;
                                                                View a10 = d.a(view2, R.id.toolbar);
                                                                if (a10 != null) {
                                                                    return new f5((ConstraintLayout) view2, tPConstraintCardView, button, tPTwoLineItemView, tPConstraintCardView2, textView, tPTwoLineItemView2, tPConstraintCardView3, tPTwoLineItemView3, tPConstraintCardView4, tPTextField, tPTwoLineItemView4, tPTextField2, tPTextField3, tPTextField4, g.a(a10));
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
    public static f5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_port_forwarding_edit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81793a;
    }
}
