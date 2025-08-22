package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class a0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f35255a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f35256b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f35257c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f35258d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f35259e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f35260f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f35261g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextField f35262h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f35263i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f35264j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f35265k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f35266l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f35267m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f35268n;

    private a0(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TextView textView) {
        this.f35255a = nestedScrollView;
        this.f35256b = tPConstraintCardView;
        this.f35257c = tPConstraintCardView2;
        this.f35258d = tPConstraintCardView3;
        this.f35259e = tPTextField;
        this.f35260f = tPTextField2;
        this.f35261g = tPTextField3;
        this.f35262h = tPTextField4;
        this.f35263i = tPTwoLineItemView;
        this.f35264j = tPTwoLineItemView2;
        this.f35265k = tPTwoLineItemView3;
        this.f35266l = tPTwoLineItemView4;
        this.f35267m = tPTwoLineItemView5;
        this.f35268n = textView;
    }

    @NonNull
    public static a0 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.b.cv_custom_external;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
        if (tPConstraintCardView != null) {
            i10 = c.b.cv_internal_ip;
            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
            if (tPConstraintCardView2 != null) {
                i10 = c.b.cv_service;
                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, i10);
                if (tPConstraintCardView3 != null) {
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
                                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
                                    if (tPTwoLineItemView != null) {
                                        i10 = c.b.tl_custom_external_port;
                                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
                                        if (tPTwoLineItemView2 != null) {
                                            i10 = c.b.tl_internal_ip;
                                            TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, i10);
                                            if (tPTwoLineItemView3 != null) {
                                                i10 = c.b.tl_protocol;
                                                TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, i10);
                                                if (tPTwoLineItemView4 != null) {
                                                    i10 = c.b.tl_service;
                                                    TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, i10);
                                                    if (tPTwoLineItemView5 != null) {
                                                        i10 = c.b.tv_multiple_ports_tip;
                                                        TextView textView = (TextView) d.a(view2, i10);
                                                        if (textView != null) {
                                                            return new a0((NestedScrollView) view2, tPConstraintCardView, tPConstraintCardView2, tPConstraintCardView3, tPTextField, tPTextField2, tPTextField3, tPTextField4, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPTwoLineItemView4, tPTwoLineItemView5, textView);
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
    public static a0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_sheet_port_forwarding_add, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f35255a;
    }
}
