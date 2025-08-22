package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPIndicatorInnerErrorTextField;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ge implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f82122a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ek f82123b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82124c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f82125d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f82126e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f82127f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f82128g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f82129h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f82130i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f82131j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final NestedScrollView f82132k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ConstraintLayout f82133l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f82134m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPIndicatorInnerErrorTextField f82135n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPInnerErrorTextField f82136o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPConstraintCardView f82137p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPTwoLineItemView f82138q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final MaterialCardView f82139r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f82140s;

    private ge(@NonNull NestedScrollView nestedScrollView, @NonNull ek ekVar, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull NestedScrollView nestedScrollView2, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView3, @NonNull TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField, @NonNull TPInnerErrorTextField tPInnerErrorTextField, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull MaterialCardView materialCardView, @NonNull TextView textView4) {
        this.f82122a = nestedScrollView;
        this.f82123b = ekVar;
        this.f82124c = textView;
        this.f82125d = tPConstraintCardView;
        this.f82126e = tPSingleLineItemView;
        this.f82127f = tPTwoLineItemView;
        this.f82128g = tPConstraintCardView2;
        this.f82129h = tPTwoLineItemView2;
        this.f82130i = textView2;
        this.f82131j = tPTwoLineItemView3;
        this.f82132k = nestedScrollView2;
        this.f82133l = constraintLayout;
        this.f82134m = textView3;
        this.f82135n = tPIndicatorInnerErrorTextField;
        this.f82136o = tPInnerErrorTextField;
        this.f82137p = tPConstraintCardView3;
        this.f82138q = tPTwoLineItemView4;
        this.f82139r = materialCardView;
        this.f82140s = textView4;
    }

    @NonNull
    public static ge a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.manager_tip_layout;
        View a10 = d.a(view2, R.id.manager_tip_layout);
        if (a10 != null) {
            ek a11 = ek.a(a10);
            i10 = R.id.password_tip_tv;
            TextView textView = (TextView) d.a(view2, R.id.password_tip_tv);
            if (textView != null) {
                i10 = R.id.wireless_guest_advanced_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.wireless_guest_advanced_card);
                if (tPConstraintCardView != null) {
                    i10 = R.id.wireless_guest_advanced_setting;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.wireless_guest_advanced_setting);
                    if (tPSingleLineItemView != null) {
                        i10 = R.id.wireless_guest_bands_setting;
                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.wireless_guest_bands_setting);
                        if (tPTwoLineItemView != null) {
                            i10 = R.id.wireless_guest_detail_card;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.wireless_guest_detail_card);
                            if (tPConstraintCardView2 != null) {
                                i10 = R.id.wireless_guest_duration_setting;
                                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.wireless_guest_duration_setting);
                                if (tPTwoLineItemView2 != null) {
                                    i10 = R.id.wireless_guest_encryption_none_tv;
                                    TextView textView2 = (TextView) d.a(view2, R.id.wireless_guest_encryption_none_tv);
                                    if (textView2 != null) {
                                        i10 = R.id.wireless_guest_encryption_setting;
                                        TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.wireless_guest_encryption_setting);
                                        if (tPTwoLineItemView3 != null) {
                                            NestedScrollView nestedScrollView = (NestedScrollView) view2;
                                            i10 = R.id.wireless_guest_network_switch_info;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.wireless_guest_network_switch_info);
                                            if (constraintLayout != null) {
                                                i10 = R.id.wireless_guest_no_password;
                                                TextView textView3 = (TextView) d.a(view2, R.id.wireless_guest_no_password);
                                                if (textView3 != null) {
                                                    i10 = R.id.wireless_guest_password_et;
                                                    TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = (TPIndicatorInnerErrorTextField) d.a(view2, R.id.wireless_guest_password_et);
                                                    if (tPIndicatorInnerErrorTextField != null) {
                                                        i10 = R.id.wireless_guest_ssid_et;
                                                        TPInnerErrorTextField tPInnerErrorTextField = (TPInnerErrorTextField) d.a(view2, R.id.wireless_guest_ssid_et);
                                                        if (tPInnerErrorTextField != null) {
                                                            i10 = R.id.wireless_guest_ssid_et_card;
                                                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.wireless_guest_ssid_et_card);
                                                            if (tPConstraintCardView3 != null) {
                                                                i10 = R.id.wireless_guest_switch;
                                                                TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, R.id.wireless_guest_switch);
                                                                if (tPTwoLineItemView4 != null) {
                                                                    i10 = R.id.wireless_guest_switch_card;
                                                                    MaterialCardView materialCardView = (MaterialCardView) d.a(view2, R.id.wireless_guest_switch_card);
                                                                    if (materialCardView != null) {
                                                                        i10 = R.id.wireless_schedule_tip_tv;
                                                                        TextView textView4 = (TextView) d.a(view2, R.id.wireless_schedule_tip_tv);
                                                                        if (textView4 != null) {
                                                                            return new ge(nestedScrollView, a11, textView, tPConstraintCardView, tPSingleLineItemView, tPTwoLineItemView, tPConstraintCardView2, tPTwoLineItemView2, textView2, tPTwoLineItemView3, nestedScrollView, constraintLayout, textView3, tPIndicatorInnerErrorTextField, tPInnerErrorTextField, tPConstraintCardView3, tPTwoLineItemView4, materialCardView, textView4);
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
    public static ge c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ge d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_wireless_guest_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f82122a;
    }
}
