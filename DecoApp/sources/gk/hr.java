package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class hr implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f82509a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f82510b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f82511c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f82512d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82513e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f82514f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f82515g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f82516h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextField f82517i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f82518j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextField f82519k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextField f82520l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTextField f82521m;

    private hr(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTextField tPTextField, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4) {
        this.f82509a = nestedScrollView;
        this.f82510b = tPConstraintCardView;
        this.f82511c = tPTwoLineItemView;
        this.f82512d = tPConstraintCardView2;
        this.f82513e = textView;
        this.f82514f = tPTwoLineItemView2;
        this.f82515g = tPTwoLineItemView3;
        this.f82516h = tPConstraintCardView3;
        this.f82517i = tPTextField;
        this.f82518j = tPTwoLineItemView4;
        this.f82519k = tPTextField2;
        this.f82520l = tPTextField3;
        this.f82521m = tPTextField4;
    }

    @NonNull
    public static hr a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.custom_external_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.custom_external_card);
        if (tPConstraintCardView != null) {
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
                            i10 = R.id.port_forwarding_service;
                            TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.port_forwarding_service);
                            if (tPTwoLineItemView3 != null) {
                                i10 = R.id.port_forwarding_service_card;
                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.port_forwarding_service_card);
                                if (tPConstraintCardView3 != null) {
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
                                                        return new hr((NestedScrollView) view2, tPConstraintCardView, tPTwoLineItemView, tPConstraintCardView2, textView, tPTwoLineItemView2, tPTwoLineItemView3, tPConstraintCardView3, tPTextField, tPTwoLineItemView4, tPTextField2, tPTextField3, tPTextField4);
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
    public static hr c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static hr d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_port_forwarding_add, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f82509a;
    }
}
