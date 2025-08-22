package o7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.internet.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class m implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33953a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f33954b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f33955c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f33956d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f33957e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f33958f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f33959g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f33960h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextField f33961i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextField f33962j;

    private m(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3) {
        this.f33953a = constraintLayout;
        this.f33954b = tPConstraintCardView;
        this.f33955c = tPSingleLineItemView;
        this.f33956d = tPTextField;
        this.f33957e = tPConstraintCardView2;
        this.f33958f = tPConstraintCardView3;
        this.f33959g = tPSingleLineItemView2;
        this.f33960h = tPSingleLineItemView3;
        this.f33961i = tPTextField2;
        this.f33962j = tPTextField3;
    }

    @NonNull
    public static m a(@NonNull View view) {
        int i10 = c.b.mp_wl_advance_mac_clone_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.b.mp_wl_advance_mac_clone_switch;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
            if (tPSingleLineItemView != null) {
                i10 = c.b.mp_wl_advance_mac_clone_tf;
                TPTextField tPTextField = (TPTextField) d.a(view, i10);
                if (tPTextField != null) {
                    i10 = c.b.mp_wl_advance_use_client_mac_cv;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                    if (tPConstraintCardView2 != null) {
                        i10 = c.b.mp_wl_advance_vlan_cv;
                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, i10);
                        if (tPConstraintCardView3 != null) {
                            i10 = c.b.mp_wl_advance_vlan_switch;
                            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, i10);
                            if (tPSingleLineItemView2 != null) {
                                i10 = c.b.mp_wl_use_client_item;
                                TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view, i10);
                                if (tPSingleLineItemView3 != null) {
                                    i10 = c.b.mp_wl_vlan_id_tf;
                                    TPTextField tPTextField2 = (TPTextField) d.a(view, i10);
                                    if (tPTextField2 != null) {
                                        i10 = c.b.mp_wl_vlan_priority_tf;
                                        TPTextField tPTextField3 = (TPTextField) d.a(view, i10);
                                        if (tPTextField3 != null) {
                                            return new m((ConstraintLayout) view, tPConstraintCardView, tPSingleLineItemView, tPTextField, tPConstraintCardView2, tPConstraintCardView3, tPSingleLineItemView2, tPSingleLineItemView3, tPTextField2, tPTextField3);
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
    public static m c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_fragment_multiwan_profile_advanced, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33953a;
    }
}
