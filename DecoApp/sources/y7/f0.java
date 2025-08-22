package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class f0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f35327a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Layer f35328b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f35329c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f35330d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f35331e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f35332f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f35333g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextField f35334h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextField f35335i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f35336j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f35337k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f35338l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f35339m;

    private f0(@NonNull NestedScrollView nestedScrollView, @NonNull Layer layer, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull ImageView imageView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TextView textView) {
        this.f35327a = nestedScrollView;
        this.f35328b = layer;
        this.f35329c = tPConstraintCardView;
        this.f35330d = tPConstraintCardView2;
        this.f35331e = tPConstraintCardView3;
        this.f35332f = imageView;
        this.f35333g = tPTextField;
        this.f35334h = tPTextField2;
        this.f35335i = tPTextField3;
        this.f35336j = tPTwoLineItemView;
        this.f35337k = tPTwoLineItemView2;
        this.f35338l = tPTwoLineItemView3;
        this.f35339m = textView;
    }

    @NonNull
    public static f0 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.b.cl_multiple_ports_tip;
        Layer layer = (Layer) d.a(view2, i10);
        if (layer != null) {
            i10 = c.b.cv_external;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
            if (tPConstraintCardView != null) {
                i10 = c.b.cv_service;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                if (tPConstraintCardView2 != null) {
                    i10 = c.b.cv_triggering;
                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, i10);
                    if (tPConstraintCardView3 != null) {
                        i10 = c.b.icon_multiple_ports_tip;
                        ImageView imageView = (ImageView) d.a(view2, i10);
                        if (imageView != null) {
                            i10 = c.b.tf_external_port;
                            TPTextField tPTextField = (TPTextField) d.a(view2, i10);
                            if (tPTextField != null) {
                                i10 = c.b.tf_service_name;
                                TPTextField tPTextField2 = (TPTextField) d.a(view2, i10);
                                if (tPTextField2 != null) {
                                    i10 = c.b.tf_triggering_port;
                                    TPTextField tPTextField3 = (TPTextField) d.a(view2, i10);
                                    if (tPTextField3 != null) {
                                        i10 = c.b.tl_external_protocol;
                                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
                                        if (tPTwoLineItemView != null) {
                                            i10 = c.b.tl_service;
                                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
                                            if (tPTwoLineItemView2 != null) {
                                                i10 = c.b.tl_triggering_protocol;
                                                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, i10);
                                                if (tPTwoLineItemView3 != null) {
                                                    i10 = c.b.tv_multiple_ports_tip;
                                                    TextView textView = (TextView) d.a(view2, i10);
                                                    if (textView != null) {
                                                        return new f0((NestedScrollView) view2, layer, tPConstraintCardView, tPConstraintCardView2, tPConstraintCardView3, imageView, tPTextField, tPTextField2, tPTextField3, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, textView);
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
    public static f0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_sheet_port_triggering_add, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f35327a;
    }
}
