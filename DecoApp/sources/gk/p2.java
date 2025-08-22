package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class p2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84326a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f84327b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f84328c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f84329d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f84330e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f84331f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f84332g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPListSectionView f84333h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f84334i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f84335j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ek f84336k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final g f84337l;

    private p2(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TPListSectionView tPListSectionView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull ek ekVar, @NonNull g gVar) {
        this.f84326a = constraintLayout;
        this.f84327b = tPConstraintCardView;
        this.f84328c = tPTwoLineItemView;
        this.f84329d = tPTwoLineItemView2;
        this.f84330e = tPConstraintCardView2;
        this.f84331f = recyclerView;
        this.f84332g = textView;
        this.f84333h = tPListSectionView;
        this.f84334i = tPConstraintCardView3;
        this.f84335j = tPSingleLineItemView;
        this.f84336k = ekVar;
        this.f84337l = gVar;
    }

    @NonNull
    public static p2 a(@NonNull View view) {
        int i10 = R.id.dns_config_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.dns_config_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.dns_mode;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.dns_mode);
            if (tPTwoLineItemView != null) {
                i10 = R.id.dns_privacy;
                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.dns_privacy);
                if (tPTwoLineItemView2 != null) {
                    i10 = R.id.dns_server_list_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.dns_server_list_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.dns_server_list_rv;
                        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.dns_server_list_rv);
                        if (recyclerView != null) {
                            i10 = R.id.dns_server_tip;
                            TextView textView = (TextView) d.a(view, R.id.dns_server_tip);
                            if (textView != null) {
                                i10 = R.id.dns_server_title;
                                TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.dns_server_title);
                                if (tPListSectionView != null) {
                                    i10 = R.id.dns_switch_card;
                                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, R.id.dns_switch_card);
                                    if (tPConstraintCardView3 != null) {
                                        i10 = R.id.dns_switch_sw;
                                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.dns_switch_sw);
                                        if (tPSingleLineItemView != null) {
                                            i10 = R.id.manager_tip_layout;
                                            View a10 = d.a(view, R.id.manager_tip_layout);
                                            if (a10 != null) {
                                                ek a11 = ek.a(a10);
                                                i10 = R.id.toolbar;
                                                View a12 = d.a(view, R.id.toolbar);
                                                if (a12 != null) {
                                                    return new p2((ConstraintLayout) view, tPConstraintCardView, tPTwoLineItemView, tPTwoLineItemView2, tPConstraintCardView2, recyclerView, textView, tPListSectionView, tPConstraintCardView3, tPSingleLineItemView, a11, g.a(a12));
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
    public static p2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_doh_dot, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84326a;
    }
}
