package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class vt implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f86057a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f86058b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f86059c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f86060d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f86061e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final dl f86062f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f86063g;

    private vt(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull dl dlVar, @NonNull TPTwoLineItemView tPTwoLineItemView3) {
        this.f86057a = nestedScrollView;
        this.f86058b = tPConstraintCardView;
        this.f86059c = tPConstraintCardView2;
        this.f86060d = tPTwoLineItemView;
        this.f86061e = tPTwoLineItemView2;
        this.f86062f = dlVar;
        this.f86063g = tPTwoLineItemView3;
    }

    @NonNull
    public static vt a(@NonNull View view) {
        int i10 = R.id.function_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.function_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.ipv6_card;
            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.ipv6_card);
            if (tPConstraintCardView2 != null) {
                i10 = R.id.ipv6_item;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.ipv6_item);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.mac_clone_item;
                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.mac_clone_item);
                    if (tPTwoLineItemView2 != null) {
                        i10 = R.id.pppoe_options_layout;
                        View a10 = d.a(view, R.id.pppoe_options_layout);
                        if (a10 != null) {
                            dl a11 = dl.a(a10);
                            i10 = R.id.vlan_item;
                            TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.vlan_item);
                            if (tPTwoLineItemView3 != null) {
                                return new vt((NestedScrollView) view, tPConstraintCardView, tPConstraintCardView2, tPTwoLineItemView, tPTwoLineItemView2, a11, tPTwoLineItemView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static vt c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static vt d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_wan_advanced_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f86057a;
    }
}
