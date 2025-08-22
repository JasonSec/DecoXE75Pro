package s7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.ip.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class m implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f34925a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f34926b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f34927c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f34928d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f34929e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f34930f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f34931g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f34932h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f34933i;

    private m(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTextField tPTextField, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull TPSingleLineItemView tPSingleLineItemView5, @NonNull TPConstraintCardView tPConstraintCardView2) {
        this.f34925a = constraintLayout;
        this.f34926b = tPConstraintCardView;
        this.f34927c = tPSingleLineItemView;
        this.f34928d = tPTextField;
        this.f34929e = tPSingleLineItemView2;
        this.f34930f = tPSingleLineItemView3;
        this.f34931g = tPSingleLineItemView4;
        this.f34932h = tPSingleLineItemView5;
        this.f34933i = tPConstraintCardView2;
    }

    @NonNull
    public static m a(@NonNull View view) {
        int i10 = c.b.custom_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.b.custom_item;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
            if (tPSingleLineItemView != null) {
                i10 = c.b.custom_tf;
                TPTextField tPTextField = (TPTextField) d.a(view, i10);
                if (tPTextField != null) {
                    i10 = c.b.subnet_mask1_item;
                    TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, i10);
                    if (tPSingleLineItemView2 != null) {
                        i10 = c.b.subnet_mask2_item;
                        TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view, i10);
                        if (tPSingleLineItemView3 != null) {
                            i10 = c.b.subnet_mask3_item;
                            TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) d.a(view, i10);
                            if (tPSingleLineItemView4 != null) {
                                i10 = c.b.subnet_mask4_item;
                                TPSingleLineItemView tPSingleLineItemView5 = (TPSingleLineItemView) d.a(view, i10);
                                if (tPSingleLineItemView5 != null) {
                                    i10 = c.b.subnet_mask_card;
                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                                    if (tPConstraintCardView2 != null) {
                                        return new m((ConstraintLayout) view, tPConstraintCardView, tPSingleLineItemView, tPTextField, tPSingleLineItemView2, tPSingleLineItemView3, tPSingleLineItemView4, tPSingleLineItemView5, tPConstraintCardView2);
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
    public static m c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0297c.mp_wl_fragment_subnet_mask, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f34925a;
    }
}
