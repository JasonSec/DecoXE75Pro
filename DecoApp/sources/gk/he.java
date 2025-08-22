package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class he implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f82416a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPUnderlineButton f82417b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82418c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPUnderlineButton f82419d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f82420e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f82421f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ek f82422g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f82423h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f82424i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f82425j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPSingleLineItemView f82426k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final NestedScrollView f82427l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPSingleLineItemView f82428m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTwoLineItemView f82429n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTwoLineItemView f82430o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTwoLineItemView f82431p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPSingleLineItemView f82432q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPTwoLineItemView f82433r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPTwoLineItemView f82434s;

    private he(@NonNull NestedScrollView nestedScrollView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView, @NonNull TPUnderlineButton tPUnderlineButton2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ek ekVar, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull NestedScrollView nestedScrollView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPTwoLineItemView tPTwoLineItemView6) {
        this.f82416a = nestedScrollView;
        this.f82417b = tPUnderlineButton;
        this.f82418c = textView;
        this.f82419d = tPUnderlineButton2;
        this.f82420e = tPConstraintCardView;
        this.f82421f = tPConstraintCardView2;
        this.f82422g = ekVar;
        this.f82423h = tPTwoLineItemView;
        this.f82424i = tPConstraintCardView3;
        this.f82425j = tPSingleLineItemView;
        this.f82426k = tPSingleLineItemView2;
        this.f82427l = nestedScrollView2;
        this.f82428m = tPSingleLineItemView3;
        this.f82429n = tPTwoLineItemView2;
        this.f82430o = tPTwoLineItemView3;
        this.f82431p = tPTwoLineItemView4;
        this.f82432q = tPSingleLineItemView4;
        this.f82433r = tPTwoLineItemView5;
        this.f82434s = tPTwoLineItemView6;
    }

    @NonNull
    public static he a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.eco_common_jump_tv;
        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.eco_common_jump_tv);
        if (tPUnderlineButton != null) {
            i10 = R.id.eco_common_tip;
            TextView textView = (TextView) d.a(view2, R.id.eco_common_tip);
            if (textView != null) {
                i10 = R.id.guest_network_help;
                TPUnderlineButton tPUnderlineButton2 = (TPUnderlineButton) d.a(view2, R.id.guest_network_help);
                if (tPUnderlineButton2 != null) {
                    i10 = R.id.guest_wireless_6g_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.guest_wireless_6g_card);
                    if (tPConstraintCardView != null) {
                        i10 = R.id.guest_wireless_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.guest_wireless_card);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.manager_tip_layout;
                            View a10 = d.a(view2, R.id.manager_tip_layout);
                            if (a10 != null) {
                                ek a11 = ek.a(a10);
                                i10 = R.id.wireless_guest_advance_item;
                                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.wireless_guest_advance_item);
                                if (tPTwoLineItemView != null) {
                                    i10 = R.id.wireless_guest_advance_merge_card;
                                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.wireless_guest_advance_merge_card);
                                    if (tPConstraintCardView3 != null) {
                                        i10 = R.id.wireless_guest_band_2_4_and_5_title;
                                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.wireless_guest_band_2_4_and_5_title);
                                        if (tPSingleLineItemView != null) {
                                            i10 = R.id.wireless_guest_band_6_title;
                                            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.wireless_guest_band_6_title);
                                            if (tPSingleLineItemView2 != null) {
                                                NestedScrollView nestedScrollView = (NestedScrollView) view2;
                                                i10 = R.id.wireless_guest_info_6g_share;
                                                TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, R.id.wireless_guest_info_6g_share);
                                                if (tPSingleLineItemView3 != null) {
                                                    i10 = R.id.wireless_guest_info_password;
                                                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.wireless_guest_info_password);
                                                    if (tPTwoLineItemView2 != null) {
                                                        i10 = R.id.wireless_guest_info_password_6g;
                                                        TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.wireless_guest_info_password_6g);
                                                        if (tPTwoLineItemView3 != null) {
                                                            i10 = R.id.wireless_guest_info_remaining_time;
                                                            TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, R.id.wireless_guest_info_remaining_time);
                                                            if (tPTwoLineItemView4 != null) {
                                                                i10 = R.id.wireless_guest_info_share;
                                                                TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) d.a(view2, R.id.wireless_guest_info_share);
                                                                if (tPSingleLineItemView4 != null) {
                                                                    i10 = R.id.wireless_guest_info_ssid;
                                                                    TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, R.id.wireless_guest_info_ssid);
                                                                    if (tPTwoLineItemView5 != null) {
                                                                        i10 = R.id.wireless_guest_info_ssid_6g;
                                                                        TPTwoLineItemView tPTwoLineItemView6 = (TPTwoLineItemView) d.a(view2, R.id.wireless_guest_info_ssid_6g);
                                                                        if (tPTwoLineItemView6 != null) {
                                                                            return new he(nestedScrollView, tPUnderlineButton, textView, tPUnderlineButton2, tPConstraintCardView, tPConstraintCardView2, a11, tPTwoLineItemView, tPConstraintCardView3, tPSingleLineItemView, tPSingleLineItemView2, nestedScrollView, tPSingleLineItemView3, tPTwoLineItemView2, tPTwoLineItemView3, tPTwoLineItemView4, tPSingleLineItemView4, tPTwoLineItemView5, tPTwoLineItemView6);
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
    public static he c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static he d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_wireless_guest_setting_support_6g, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f82416a;
    }
}
