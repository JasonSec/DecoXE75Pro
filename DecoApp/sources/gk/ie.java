package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentContainerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPIndicatorInnerErrorTextField;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ie implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f82666a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f82667b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ek f82668c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f82669d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f82670e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f82671f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f82672g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f82673h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f82674i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final NestedScrollView f82675j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f82676k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f82677l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPIndicatorInnerErrorTextField f82678m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f82679n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTwoLineItemView f82680o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final MaterialCardView f82681p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPInnerErrorTextField f82682q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPConstraintCardView f82683r;

    private ie(@NonNull NestedScrollView nestedScrollView, @NonNull FragmentContainerView fragmentContainerView, @NonNull ek ekVar, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView2, @NonNull NestedScrollView nestedScrollView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField, @NonNull TextView textView5, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull MaterialCardView materialCardView, @NonNull TPInnerErrorTextField tPInnerErrorTextField, @NonNull TPConstraintCardView tPConstraintCardView3) {
        this.f82666a = nestedScrollView;
        this.f82667b = fragmentContainerView;
        this.f82668c = ekVar;
        this.f82669d = tPConstraintCardView;
        this.f82670e = tPSingleLineItemView;
        this.f82671f = textView;
        this.f82672g = tPSingleLineItemView2;
        this.f82673h = tPConstraintCardView2;
        this.f82674i = textView2;
        this.f82675j = nestedScrollView2;
        this.f82676k = textView3;
        this.f82677l = textView4;
        this.f82678m = tPIndicatorInnerErrorTextField;
        this.f82679n = textView5;
        this.f82680o = tPTwoLineItemView;
        this.f82681p = materialCardView;
        this.f82682q = tPInnerErrorTextField;
        this.f82683r = tPConstraintCardView3;
    }

    @NonNull
    public static ie a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.afc_status_fcv;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view2, R.id.afc_status_fcv);
        if (fragmentContainerView != null) {
            i10 = R.id.manager_tip_layout;
            View a10 = d.a(view2, R.id.manager_tip_layout);
            if (a10 != null) {
                ek a11 = ek.a(a10);
                i10 = R.id.network_6g_enable_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.network_6g_enable_card);
                if (tPConstraintCardView != null) {
                    i10 = R.id.network_6g_enable_sw;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.network_6g_enable_sw);
                    if (tPSingleLineItemView != null) {
                        i10 = R.id.password_tip_tv;
                        TextView textView = (TextView) d.a(view2, R.id.password_tip_tv);
                        if (textView != null) {
                            i10 = R.id.wireless_advanced_setting;
                            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.wireless_advanced_setting);
                            if (tPSingleLineItemView2 != null) {
                                i10 = R.id.wireless_detail_card;
                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.wireless_detail_card);
                                if (tPConstraintCardView2 != null) {
                                    i10 = R.id.wireless_encryption_none_tv;
                                    TextView textView2 = (TextView) d.a(view2, R.id.wireless_encryption_none_tv);
                                    if (textView2 != null) {
                                        NestedScrollView nestedScrollView = (NestedScrollView) view2;
                                        i10 = R.id.wireless_main_network_6g_tip_tv;
                                        TextView textView3 = (TextView) d.a(view2, R.id.wireless_main_network_6g_tip_tv);
                                        if (textView3 != null) {
                                            i10 = R.id.wireless_no_password;
                                            TextView textView4 = (TextView) d.a(view2, R.id.wireless_no_password);
                                            if (textView4 != null) {
                                                i10 = R.id.wireless_password_et;
                                                TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = (TPIndicatorInnerErrorTextField) d.a(view2, R.id.wireless_password_et);
                                                if (tPIndicatorInnerErrorTextField != null) {
                                                    i10 = R.id.wireless_schedule_tip_tv;
                                                    TextView textView5 = (TextView) d.a(view2, R.id.wireless_schedule_tip_tv);
                                                    if (textView5 != null) {
                                                        i10 = R.id.wireless_setting_use_6g;
                                                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.wireless_setting_use_6g);
                                                        if (tPTwoLineItemView != null) {
                                                            i10 = R.id.wireless_setting_use_6g_card;
                                                            MaterialCardView materialCardView = (MaterialCardView) d.a(view2, R.id.wireless_setting_use_6g_card);
                                                            if (materialCardView != null) {
                                                                i10 = R.id.wireless_ssid_et;
                                                                TPInnerErrorTextField tPInnerErrorTextField = (TPInnerErrorTextField) d.a(view2, R.id.wireless_ssid_et);
                                                                if (tPInnerErrorTextField != null) {
                                                                    i10 = R.id.wireless_ssid_et_card;
                                                                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.wireless_ssid_et_card);
                                                                    if (tPConstraintCardView3 != null) {
                                                                        return new ie(nestedScrollView, fragmentContainerView, a11, tPConstraintCardView, tPSingleLineItemView, textView, tPSingleLineItemView2, tPConstraintCardView2, textView2, nestedScrollView, textView3, textView4, tPIndicatorInnerErrorTextField, textView5, tPTwoLineItemView, materialCardView, tPInnerErrorTextField, tPConstraintCardView3);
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
    public static ie c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ie d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_wireless_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f82666a;
    }
}
