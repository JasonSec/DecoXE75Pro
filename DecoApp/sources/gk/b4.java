package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class b4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80651a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f80652b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f80653c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f80654d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f80655e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f80656f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f80657g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f80658h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f80659i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f80660j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPSingleLineItemView f80661k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPSingleLineItemView f80662l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPBlankView f80663m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPConstraintCardView f80664n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f80665o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final NestedScrollView f80666p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPTwoLineItemView f80667q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPConstraintCardView f80668r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPSingleLineItemView f80669s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f80670t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final Group f80671u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final Group f80672v;

    private b4(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView3, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView4, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPBlankView tPBlankView, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TextView textView5, @NonNull NestedScrollView nestedScrollView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull TextView textView6, @NonNull Group group, @NonNull Group group2) {
        this.f80651a = constraintLayout;
        this.f80652b = tPConstraintCardView;
        this.f80653c = textView;
        this.f80654d = textView2;
        this.f80655e = tPTwoLineItemView;
        this.f80656f = tPConstraintCardView2;
        this.f80657g = textView3;
        this.f80658h = tPSingleLineItemView;
        this.f80659i = textView4;
        this.f80660j = tPConstraintCardView3;
        this.f80661k = tPSingleLineItemView2;
        this.f80662l = tPSingleLineItemView3;
        this.f80663m = tPBlankView;
        this.f80664n = tPConstraintCardView4;
        this.f80665o = textView5;
        this.f80666p = nestedScrollView;
        this.f80667q = tPTwoLineItemView2;
        this.f80668r = tPConstraintCardView5;
        this.f80669s = tPSingleLineItemView4;
        this.f80670t = textView6;
        this.f80671u = group;
        this.f80672v = group2;
    }

    @NonNull
    public static b4 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.alternative_method_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.alternative_method_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.alternative_method_hint_tv;
            TextView textView = (TextView) d.a(view2, R.id.alternative_method_hint_tv);
            if (textView != null) {
                i10 = R.id.alternative_method_tv;
                TextView textView2 = (TextView) d.a(view2, R.id.alternative_method_tv);
                if (textView2 != null) {
                    i10 = R.id.alternative_method_tw;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.alternative_method_tw);
                    if (tPTwoLineItemView != null) {
                        i10 = R.id.default_method_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.default_method_card);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.default_method_hint_tv;
                            TextView textView3 = (TextView) d.a(view2, R.id.default_method_hint_tv);
                            if (textView3 != null) {
                                i10 = R.id.default_method_sw;
                                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.default_method_sw);
                                if (tPSingleLineItemView != null) {
                                    i10 = R.id.default_method_tv;
                                    TextView textView4 = (TextView) d.a(view2, R.id.default_method_tv);
                                    if (textView4 != null) {
                                        i10 = R.id.login_activity_card;
                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.login_activity_card);
                                        if (tPConstraintCardView3 != null) {
                                            i10 = R.id.login_activity_sw;
                                            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.login_activity_sw);
                                            if (tPSingleLineItemView2 != null) {
                                                i10 = R.id.login_activity_sw_off;
                                                TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, R.id.login_activity_sw_off);
                                                if (tPSingleLineItemView3 != null) {
                                                    i10 = R.id.login_security_loading_bv;
                                                    TPBlankView tPBlankView = (TPBlankView) d.a(view2, R.id.login_security_loading_bv);
                                                    if (tPBlankView != null) {
                                                        i10 = R.id.manage_logins_card;
                                                        TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.manage_logins_card);
                                                        if (tPConstraintCardView4 != null) {
                                                            i10 = R.id.manage_logins_tv;
                                                            TextView textView5 = (TextView) d.a(view2, R.id.manage_logins_tv);
                                                            if (textView5 != null) {
                                                                i10 = R.id.secure_nv;
                                                                NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.secure_nv);
                                                                if (nestedScrollView != null) {
                                                                    i10 = R.id.trusted_devices_tw;
                                                                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.trusted_devices_tw);
                                                                    if (tPTwoLineItemView2 != null) {
                                                                        i10 = R.id.two_step_verification_card;
                                                                        TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, R.id.two_step_verification_card);
                                                                        if (tPConstraintCardView5 != null) {
                                                                            i10 = R.id.two_step_verification_sw;
                                                                            TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) d.a(view2, R.id.two_step_verification_sw);
                                                                            if (tPSingleLineItemView4 != null) {
                                                                                i10 = R.id.two_step_verification_tv;
                                                                                TextView textView6 = (TextView) d.a(view2, R.id.two_step_verification_tv);
                                                                                if (textView6 != null) {
                                                                                    i10 = R.id.two_verify_group;
                                                                                    Group group = (Group) d.a(view2, R.id.two_verify_group);
                                                                                    if (group != null) {
                                                                                        i10 = R.id.two_verify_on_group;
                                                                                        Group group2 = (Group) d.a(view2, R.id.two_verify_on_group);
                                                                                        if (group2 != null) {
                                                                                            return new b4((ConstraintLayout) view2, tPConstraintCardView, textView, textView2, tPTwoLineItemView, tPConstraintCardView2, textView3, tPSingleLineItemView, textView4, tPConstraintCardView3, tPSingleLineItemView2, tPSingleLineItemView3, tPBlankView, tPConstraintCardView4, textView5, nestedScrollView, tPTwoLineItemView2, tPConstraintCardView5, tPSingleLineItemView4, textView6, group, group2);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_login_security, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80651a;
    }
}
