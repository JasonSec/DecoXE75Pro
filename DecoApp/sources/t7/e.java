package t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.iptv.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class e implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35016a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f35017b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f35018c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f35019d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f35020e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f35021f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f35022g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f35023h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RecyclerView f35024i;

    private e(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull RecyclerView recyclerView2) {
        this.f35016a = constraintLayout;
        this.f35017b = tPConstraintCardView;
        this.f35018c = tPSingleLineItemView;
        this.f35019d = tPConstraintCardView2;
        this.f35020e = recyclerView;
        this.f35021f = textView;
        this.f35022g = tPConstraintCardView3;
        this.f35023h = tPTwoLineItemView;
        this.f35024i = recyclerView2;
    }

    @NonNull
    public static e a(@NonNull View view) {
        int i10 = c.a.mp_iptv_dhcp_option_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.a.mp_iptv_dhcp_option_switch;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
            if (tPSingleLineItemView != null) {
                i10 = c.a.mp_iptv_lan_port_cv;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView2 != null) {
                    i10 = c.a.mp_iptv_lan_port_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                    if (recyclerView != null) {
                        i10 = c.a.mp_iptv_lan_port_title;
                        TextView textView = (TextView) d.a(view, i10);
                        if (textView != null) {
                            i10 = c.a.mp_iptv_profile_cv;
                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, i10);
                            if (tPConstraintCardView3 != null) {
                                i10 = c.a.mp_iptv_profile_item;
                                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
                                if (tPTwoLineItemView != null) {
                                    i10 = c.a.mp_iptv_vendor_id_rv;
                                    RecyclerView recyclerView2 = (RecyclerView) d.a(view, i10);
                                    if (recyclerView2 != null) {
                                        return new e((ConstraintLayout) view, tPConstraintCardView, tPSingleLineItemView, tPConstraintCardView2, recyclerView, textView, tPConstraintCardView3, tPTwoLineItemView, recyclerView2);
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
    public static e c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.b.mp_wl_fragment_iptv_multiwan, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35016a;
    }
}
