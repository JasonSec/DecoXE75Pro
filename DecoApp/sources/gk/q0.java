package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class q0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84583a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f84584b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f84585c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f84586d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f84587e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f84588f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPInnerErrorTextField f84589g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ConstraintLayout f84590h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ConstraintLayout f84591i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Group f84592j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPSingleLineItemView f84593k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f84594l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTextField f84595m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPConstraintCardView f84596n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f84597o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPConstraintCardView f84598p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f84599q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final RecyclerView f84600r;

    private q0(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView, @NonNull TPInnerErrorTextField tPInnerErrorTextField, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull Group group, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TextView textView2, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TextView textView3, @NonNull RecyclerView recyclerView) {
        this.f84583a = constraintLayout;
        this.f84584b = tPConstraintCardView;
        this.f84585c = tPTwoLineItemView;
        this.f84586d = tPConstraintCardView2;
        this.f84587e = tPTwoLineItemView2;
        this.f84588f = textView;
        this.f84589g = tPInnerErrorTextField;
        this.f84590h = constraintLayout2;
        this.f84591i = constraintLayout3;
        this.f84592j = group;
        this.f84593k = tPSingleLineItemView;
        this.f84594l = tPConstraintCardView3;
        this.f84595m = tPTextField;
        this.f84596n = tPConstraintCardView4;
        this.f84597o = textView2;
        this.f84598p = tPConstraintCardView5;
        this.f84599q = textView3;
        this.f84600r = recyclerView;
    }

    @NonNull
    public static q0 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.auth_type_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.auth_type_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.auth_type_none_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.auth_type_none_item);
            if (tPTwoLineItemView != null) {
                i10 = R.id.auth_type_password_cv;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.auth_type_password_cv);
                if (tPConstraintCardView2 != null) {
                    i10 = R.id.auth_type_password_item;
                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.auth_type_password_item);
                    if (tPTwoLineItemView2 != null) {
                        i10 = R.id.auth_type_password_tip_tv;
                        TextView textView = (TextView) d.a(view2, R.id.auth_type_password_tip_tv);
                        if (textView != null) {
                            i10 = R.id.auth_type_password_tv;
                            TPInnerErrorTextField tPInnerErrorTextField = (TPInnerErrorTextField) d.a(view2, R.id.auth_type_password_tv);
                            if (tPInnerErrorTextField != null) {
                                i10 = R.id.captive_portal_auth_type_group;
                                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.captive_portal_auth_type_group);
                                if (constraintLayout != null) {
                                    i10 = R.id.captive_portal_redirect_url_group;
                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, R.id.captive_portal_redirect_url_group);
                                    if (constraintLayout2 != null) {
                                        i10 = R.id.captive_portal_time_limit_group;
                                        Group group = (Group) d.a(view2, R.id.captive_portal_time_limit_group);
                                        if (group != null) {
                                            i10 = R.id.redirect_enable_sw;
                                            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.redirect_enable_sw);
                                            if (tPSingleLineItemView != null) {
                                                i10 = R.id.redirect_url_edit_card;
                                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.redirect_url_edit_card);
                                                if (tPConstraintCardView3 != null) {
                                                    i10 = R.id.redirect_url_edit_tv;
                                                    TPTextField tPTextField = (TPTextField) d.a(view2, R.id.redirect_url_edit_tv);
                                                    if (tPTextField != null) {
                                                        i10 = R.id.redirect_url_enable_card;
                                                        TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.redirect_url_enable_card);
                                                        if (tPConstraintCardView4 != null) {
                                                            i10 = R.id.redirect_url_tip_tv;
                                                            TextView textView2 = (TextView) d.a(view2, R.id.redirect_url_tip_tv);
                                                            if (textView2 != null) {
                                                                i10 = R.id.time_limit_card;
                                                                TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, R.id.time_limit_card);
                                                                if (tPConstraintCardView5 != null) {
                                                                    i10 = R.id.time_limit_item_tip_tv;
                                                                    TextView textView3 = (TextView) d.a(view2, R.id.time_limit_item_tip_tv);
                                                                    if (textView3 != null) {
                                                                        i10 = R.id.time_limit_setting_rv;
                                                                        RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.time_limit_setting_rv);
                                                                        if (recyclerView != null) {
                                                                            return new q0((ConstraintLayout) view2, tPConstraintCardView, tPTwoLineItemView, tPConstraintCardView2, tPTwoLineItemView2, textView, tPInnerErrorTextField, constraintLayout, constraintLayout2, group, tPSingleLineItemView, tPConstraintCardView3, tPTextField, tPConstraintCardView4, textView2, tPConstraintCardView5, textView3, recyclerView);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static q0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_captive_portal_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84583a;
    }
}
