package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class p0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84311a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f84312b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f84313c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f84314d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Group f84315e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f84316f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f84317g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f84318h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f84319i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f84320j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPSingleLineItemView f84321k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ek f84322l;

    private p0(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Group group, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull ek ekVar) {
        this.f84311a = constraintLayout;
        this.f84312b = tPTwoLineItemView;
        this.f84313c = tPConstraintCardView;
        this.f84314d = tPConstraintCardView2;
        this.f84315e = group;
        this.f84316f = tPConstraintCardView3;
        this.f84317g = tPTwoLineItemView2;
        this.f84318h = textView;
        this.f84319i = tPTwoLineItemView3;
        this.f84320j = tPTwoLineItemView4;
        this.f84321k = tPSingleLineItemView;
        this.f84322l = ekVar;
    }

    @NonNull
    public static p0 a(@NonNull View view) {
        int i10 = R.id.captive_portal_auth_type_setting;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.captive_portal_auth_type_setting);
        if (tPTwoLineItemView != null) {
            i10 = R.id.captive_portal_enable_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.captive_portal_enable_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.captive_portal_items_card;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.captive_portal_items_card);
                if (tPConstraintCardView2 != null) {
                    i10 = R.id.captive_portal_items_cl;
                    Group group = (Group) d.a(view, R.id.captive_portal_items_cl);
                    if (group != null) {
                        i10 = R.id.captive_portal_login_page_card;
                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, R.id.captive_portal_login_page_card);
                        if (tPConstraintCardView3 != null) {
                            i10 = R.id.captive_portal_login_page_setting;
                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.captive_portal_login_page_setting);
                            if (tPTwoLineItemView2 != null) {
                                i10 = R.id.captive_portal_login_page_tip_tv;
                                TextView textView = (TextView) d.a(view, R.id.captive_portal_login_page_tip_tv);
                                if (textView != null) {
                                    i10 = R.id.captive_portal_redirect_url_setting;
                                    TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.captive_portal_redirect_url_setting);
                                    if (tPTwoLineItemView3 != null) {
                                        i10 = R.id.captive_portal_time_limit_setting;
                                        TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view, R.id.captive_portal_time_limit_setting);
                                        if (tPTwoLineItemView4 != null) {
                                            i10 = R.id.enable_sw;
                                            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.enable_sw);
                                            if (tPSingleLineItemView != null) {
                                                i10 = R.id.manager_tip_layout;
                                                View a10 = d.a(view, R.id.manager_tip_layout);
                                                if (a10 != null) {
                                                    return new p0((ConstraintLayout) view, tPTwoLineItemView, tPConstraintCardView, tPConstraintCardView2, group, tPConstraintCardView3, tPTwoLineItemView2, textView, tPTwoLineItemView3, tPTwoLineItemView4, tPSingleLineItemView, ek.a(a10));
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
    public static p0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_captive_portal, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84311a;
    }
}
