package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class c9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80963a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ViewStub f80964b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f80965c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f80966d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f80967e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f80968f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ViewStub f80969g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ViewStub f80970h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final MaterialCardView f80971i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f80972j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPSingleLineItemView f80973k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ek f80974l;

    private c9(@NonNull ConstraintLayout constraintLayout, @NonNull ViewStub viewStub, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ViewStub viewStub2, @NonNull ViewStub viewStub3, @NonNull MaterialCardView materialCardView, @NonNull TextView textView2, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull ek ekVar) {
        this.f80963a = constraintLayout;
        this.f80964b = viewStub;
        this.f80965c = textView;
        this.f80966d = tPSingleLineItemView;
        this.f80967e = tPTwoLineItemView;
        this.f80968f = tPConstraintCardView;
        this.f80969g = viewStub2;
        this.f80970h = viewStub3;
        this.f80971i = materialCardView;
        this.f80972j = textView2;
        this.f80973k = tPSingleLineItemView2;
        this.f80974l = ekVar;
    }

    @NonNull
    public static c9 a(@NonNull View view) {
        int i10 = R.id.ddns_ap_changed;
        ViewStub viewStub = (ViewStub) d.a(view, R.id.ddns_ap_changed);
        if (viewStub != null) {
            i10 = R.id.ddns_ap_changed_note;
            TextView textView = (TextView) d.a(view, R.id.ddns_ap_changed_note);
            if (textView != null) {
                i10 = R.id.ddns_change_domain_name;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.ddns_change_domain_name);
                if (tPSingleLineItemView != null) {
                    i10 = R.id.ddns_domain;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.ddns_domain);
                    if (tPTwoLineItemView != null) {
                        i10 = R.id.ddns_domain_card;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.ddns_domain_card);
                        if (tPConstraintCardView != null) {
                            i10 = R.id.ddns_list_empty;
                            ViewStub viewStub2 = (ViewStub) d.a(view, R.id.ddns_list_empty);
                            if (viewStub2 != null) {
                                i10 = R.id.ddns_list_offline;
                                ViewStub viewStub3 = (ViewStub) d.a(view, R.id.ddns_list_offline);
                                if (viewStub3 != null) {
                                    i10 = R.id.ddns_switch_card;
                                    MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.ddns_switch_card);
                                    if (materialCardView != null) {
                                        i10 = R.id.ddns_switch_tip;
                                        TextView textView2 = (TextView) d.a(view, R.id.ddns_switch_tip);
                                        if (textView2 != null) {
                                            i10 = R.id.ddns_switch_wrap;
                                            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.ddns_switch_wrap);
                                            if (tPSingleLineItemView2 != null) {
                                                i10 = R.id.manager_tip_layout;
                                                View a10 = d.a(view, R.id.manager_tip_layout);
                                                if (a10 != null) {
                                                    return new c9((ConstraintLayout) view, viewStub, textView, tPSingleLineItemView, tPTwoLineItemView, tPConstraintCardView, viewStub2, viewStub3, materialCardView, textView2, tPSingleLineItemView2, ek.a(a10));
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
    public static c9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_ddns, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80963a;
    }
}
