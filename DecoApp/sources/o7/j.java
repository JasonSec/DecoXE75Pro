package o7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.internet.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import t1.c;
import t1.d;

public final class j implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33936a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f33937b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f33938c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f33939d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f33940e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f33941f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f33942g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTopBar f33943h;

    private j(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTopBar tPTopBar) {
        this.f33936a = constraintLayout;
        this.f33937b = button;
        this.f33938c = tPTextField;
        this.f33939d = tPTextField2;
        this.f33940e = tPConstraintCardView;
        this.f33941f = tPConstraintCardView2;
        this.f33942g = tPTwoLineItemView;
        this.f33943h = tPTopBar;
    }

    @NonNull
    public static j a(@NonNull View view) {
        int i10 = c.b.mp_delete_profile_btn;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.b.mp_iptv_vlan_id_tf;
            TPTextField tPTextField = (TPTextField) d.a(view, i10);
            if (tPTextField != null) {
                i10 = c.b.mp_iptv_vlan_priority_tf;
                TPTextField tPTextField2 = (TPTextField) d.a(view, i10);
                if (tPTextField2 != null) {
                    i10 = c.b.mp_profile_iptv_vlan_cv;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                    if (tPConstraintCardView != null) {
                        i10 = c.b.mp_profile_name_cv;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                        if (tPConstraintCardView2 != null) {
                            i10 = c.b.mp_profile_name_item;
                            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
                            if (tPTwoLineItemView != null) {
                                i10 = c.b.mp_top_bar;
                                TPTopBar tPTopBar = (TPTopBar) d.a(view, i10);
                                if (tPTopBar != null) {
                                    return new j((ConstraintLayout) view, button, tPTextField, tPTextField2, tPConstraintCardView, tPConstraintCardView2, tPTwoLineItemView, tPTopBar);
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
    public static j c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_fragment_multiwan_no_dial_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33936a;
    }
}
