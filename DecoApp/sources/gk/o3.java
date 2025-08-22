package gk;

import a7.h;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPIndicatorInnerErrorTextField;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class o3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f84040a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f84041b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f84042c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f84043d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f84044e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f84045f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f84046g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f84047h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f84048i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPIndicatorInnerErrorTextField f84049j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f84050k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPInnerErrorTextField f84051l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final h f84052m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ek f84053n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f84054o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTwoLineItemView f84055p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f84056q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final Group f84057r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f84058s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPTwoLineItemView f84059t;

    private o3(@NonNull CoordinatorLayout coordinatorLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPInnerErrorTextField tPInnerErrorTextField, @NonNull h hVar, @NonNull ek ekVar, @NonNull TextView textView4, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView5, @NonNull Group group, @NonNull TextView textView6, @NonNull TPTwoLineItemView tPTwoLineItemView2) {
        this.f84040a = coordinatorLayout;
        this.f84041b = tPSingleLineItemView;
        this.f84042c = tPConstraintCardView;
        this.f84043d = tPConstraintCardView2;
        this.f84044e = constraintLayout;
        this.f84045f = tPConstraintCardView3;
        this.f84046g = textView;
        this.f84047h = textView2;
        this.f84048i = textView3;
        this.f84049j = tPIndicatorInnerErrorTextField;
        this.f84050k = tPConstraintCardView4;
        this.f84051l = tPInnerErrorTextField;
        this.f84052m = hVar;
        this.f84053n = ekVar;
        this.f84054o = textView4;
        this.f84055p = tPTwoLineItemView;
        this.f84056q = textView5;
        this.f84057r = group;
        this.f84058s = textView6;
        this.f84059t = tPTwoLineItemView2;
    }

    @NonNull
    public static o3 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.enable_sw;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.enable_sw);
        if (tPSingleLineItemView != null) {
            i10 = R.id.iot_network_bands_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.iot_network_bands_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.iot_network_card;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.iot_network_card);
                if (tPConstraintCardView2 != null) {
                    i10 = R.id.iot_network_enable_group;
                    ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.iot_network_enable_group);
                    if (constraintLayout != null) {
                        i10 = R.id.iot_network_encryption_card;
                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.iot_network_encryption_card);
                        if (tPConstraintCardView3 != null) {
                            i10 = R.id.iot_network_no_password_tv;
                            TextView textView = (TextView) d.a(view2, R.id.iot_network_no_password_tv);
                            if (textView != null) {
                                i10 = R.id.iot_network_note_tv;
                                TextView textView2 = (TextView) d.a(view2, R.id.iot_network_note_tv);
                                if (textView2 != null) {
                                    i10 = R.id.iot_network_passwd_tip;
                                    TextView textView3 = (TextView) d.a(view2, R.id.iot_network_passwd_tip);
                                    if (textView3 != null) {
                                        i10 = R.id.iot_network_passwd_tv;
                                        TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = (TPIndicatorInnerErrorTextField) d.a(view2, R.id.iot_network_passwd_tv);
                                        if (tPIndicatorInnerErrorTextField != null) {
                                            i10 = R.id.iot_network_ssid_card;
                                            TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.iot_network_ssid_card);
                                            if (tPConstraintCardView4 != null) {
                                                i10 = R.id.iot_network_ssid_tv;
                                                TPInnerErrorTextField tPInnerErrorTextField = (TPInnerErrorTextField) d.a(view2, R.id.iot_network_ssid_tv);
                                                if (tPInnerErrorTextField != null) {
                                                    i10 = R.id.iot_network_toolbar;
                                                    View a10 = d.a(view2, R.id.iot_network_toolbar);
                                                    if (a10 != null) {
                                                        h a11 = h.a(a10);
                                                        i10 = R.id.manager_tip_layout;
                                                        View a12 = d.a(view2, R.id.manager_tip_layout);
                                                        if (a12 != null) {
                                                            ek a13 = ek.a(a12);
                                                            i10 = R.id.wireless_guest_encryption_none_tv;
                                                            TextView textView4 = (TextView) d.a(view2, R.id.wireless_guest_encryption_none_tv);
                                                            if (textView4 != null) {
                                                                i10 = R.id.wireless_iot_bands_setting;
                                                                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.wireless_iot_bands_setting);
                                                                if (tPTwoLineItemView != null) {
                                                                    i10 = R.id.wireless_iot_eco_action_tv;
                                                                    TextView textView5 = (TextView) d.a(view2, R.id.wireless_iot_eco_action_tv);
                                                                    if (textView5 != null) {
                                                                        i10 = R.id.wireless_iot_eco_group;
                                                                        Group group = (Group) d.a(view2, R.id.wireless_iot_eco_group);
                                                                        if (group != null) {
                                                                            i10 = R.id.wireless_iot_eco_tip_tv;
                                                                            TextView textView6 = (TextView) d.a(view2, R.id.wireless_iot_eco_tip_tv);
                                                                            if (textView6 != null) {
                                                                                i10 = R.id.wireless_iot_encryption_setting;
                                                                                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.wireless_iot_encryption_setting);
                                                                                if (tPTwoLineItemView2 != null) {
                                                                                    return new o3((CoordinatorLayout) view2, tPSingleLineItemView, tPConstraintCardView, tPConstraintCardView2, constraintLayout, tPConstraintCardView3, textView, textView2, textView3, tPIndicatorInnerErrorTextField, tPConstraintCardView4, tPInnerErrorTextField, a11, a13, textView4, tPTwoLineItemView, textView5, group, textView6, tPTwoLineItemView2);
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
    public static o3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_iot_network_home, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f84040a;
    }
}
