package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class h implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35365a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f35366b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f35367c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f35368d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f35369e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f35370f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f35371g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextField f35372h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextField f35373i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f35374j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f35375k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f35376l;

    private h(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3) {
        this.f35365a = constraintLayout;
        this.f35366b = button;
        this.f35367c = tPConstraintCardView;
        this.f35368d = tPConstraintCardView2;
        this.f35369e = tPConstraintCardView3;
        this.f35370f = tPSingleLineItemView;
        this.f35371g = tPTextField;
        this.f35372h = tPTextField2;
        this.f35373i = tPTextField3;
        this.f35374j = tPTwoLineItemView;
        this.f35375k = tPTwoLineItemView2;
        this.f35376l = tPTwoLineItemView3;
    }

    @NonNull
    public static h a(@NonNull View view) {
        int i10 = c.b.card_delete;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.b.cv_external;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
            if (tPConstraintCardView != null) {
                i10 = c.b.cv_service;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView2 != null) {
                    i10 = c.b.cv_triggering;
                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, i10);
                    if (tPConstraintCardView3 != null) {
                        i10 = c.b.sl_status;
                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
                        if (tPSingleLineItemView != null) {
                            i10 = c.b.tf_external_port;
                            TPTextField tPTextField = (TPTextField) d.a(view, i10);
                            if (tPTextField != null) {
                                i10 = c.b.tf_service_name;
                                TPTextField tPTextField2 = (TPTextField) d.a(view, i10);
                                if (tPTextField2 != null) {
                                    i10 = c.b.tf_triggering_port;
                                    TPTextField tPTextField3 = (TPTextField) d.a(view, i10);
                                    if (tPTextField3 != null) {
                                        i10 = c.b.tl_external_protocol;
                                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
                                        if (tPTwoLineItemView != null) {
                                            i10 = c.b.tl_service;
                                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, i10);
                                            if (tPTwoLineItemView2 != null) {
                                                i10 = c.b.tl_triggering_protocol;
                                                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, i10);
                                                if (tPTwoLineItemView3 != null) {
                                                    return new h((ConstraintLayout) view, button, tPConstraintCardView, tPConstraintCardView2, tPConstraintCardView3, tPSingleLineItemView, tPTextField, tPTextField2, tPTextField3, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3);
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
    public static h c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_activity_port_triggering_edit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35365a;
    }
}
