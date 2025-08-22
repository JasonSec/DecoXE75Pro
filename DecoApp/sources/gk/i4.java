package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPIndicatorInnerErrorTextField;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class i4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82559a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f82560b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ek f82561c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ek f82562d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f82563e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f82564f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f82565g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Group f82566h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Group f82567i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f82568j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f82569k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPUnderlineButton f82570l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ConstraintLayout f82571m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f82572n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPSingleLineItemView f82573o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f82574p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f82575q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPIndicatorInnerErrorTextField f82576r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPInnerErrorTextField f82577s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPConstraintCardView f82578t;

    private i4(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull ek ekVar, @NonNull ek ekVar2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Button button, @NonNull Group group, @NonNull Group group2, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView2, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField, @NonNull TPInnerErrorTextField tPInnerErrorTextField, @NonNull TPConstraintCardView tPConstraintCardView4) {
        this.f82559a = constraintLayout;
        this.f82560b = tPSingleLineItemView;
        this.f82561c = ekVar;
        this.f82562d = ekVar2;
        this.f82563e = tPConstraintCardView;
        this.f82564f = tPConstraintCardView2;
        this.f82565g = button;
        this.f82566h = group;
        this.f82567i = group2;
        this.f82568j = textView;
        this.f82569k = tPConstraintCardView3;
        this.f82570l = tPUnderlineButton;
        this.f82571m = constraintLayout2;
        this.f82572n = textView2;
        this.f82573o = tPSingleLineItemView2;
        this.f82574p = textView3;
        this.f82575q = textView4;
        this.f82576r = tPIndicatorInnerErrorTextField;
        this.f82577s = tPInnerErrorTextField;
        this.f82578t = tPConstraintCardView4;
    }

    @NonNull
    public static i4 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.enable_sw;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.enable_sw);
        if (tPSingleLineItemView != null) {
            i10 = R.id.manager_tip_tv1;
            View a10 = d.a(view2, R.id.manager_tip_tv1);
            if (a10 != null) {
                ek a11 = ek.a(a10);
                i10 = R.id.manager_tip_tv2;
                View a12 = d.a(view2, R.id.manager_tip_tv2);
                if (a12 != null) {
                    ek a13 = ek.a(a12);
                    i10 = R.id.mlo_network_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.mlo_network_card);
                    if (tPConstraintCardView != null) {
                        i10 = R.id.mlo_network_detail_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.mlo_network_detail_card);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.mlo_network_enable_button;
                            Button button = (Button) d.a(view2, R.id.mlo_network_enable_button);
                            if (button != null) {
                                i10 = R.id.mlo_network_enable_group;
                                Group group = (Group) d.a(view2, R.id.mlo_network_enable_group);
                                if (group != null) {
                                    i10 = R.id.mlo_network_guide_group;
                                    Group group2 = (Group) d.a(view2, R.id.mlo_network_guide_group);
                                    if (group2 != null) {
                                        i10 = R.id.mlo_network_guide_tip1;
                                        TextView textView = (TextView) d.a(view2, R.id.mlo_network_guide_tip1);
                                        if (textView != null) {
                                            i10 = R.id.mlo_network_guide_view;
                                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.mlo_network_guide_view);
                                            if (tPConstraintCardView3 != null) {
                                                i10 = R.id.mlo_network_note_tv;
                                                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.mlo_network_note_tv);
                                                if (tPUnderlineButton != null) {
                                                    i10 = R.id.mlo_network_setting_group;
                                                    ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.mlo_network_setting_group);
                                                    if (constraintLayout != null) {
                                                        i10 = R.id.password_tip_tv;
                                                        TextView textView2 = (TextView) d.a(view2, R.id.password_tip_tv);
                                                        if (textView2 != null) {
                                                            i10 = R.id.wireless_mlo_advanced_setting;
                                                            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.wireless_mlo_advanced_setting);
                                                            if (tPSingleLineItemView2 != null) {
                                                                i10 = R.id.wireless_mlo_encryption_none_tv;
                                                                TextView textView3 = (TextView) d.a(view2, R.id.wireless_mlo_encryption_none_tv);
                                                                if (textView3 != null) {
                                                                    i10 = R.id.wireless_no_password;
                                                                    TextView textView4 = (TextView) d.a(view2, R.id.wireless_no_password);
                                                                    if (textView4 != null) {
                                                                        i10 = R.id.wireless_password_et;
                                                                        TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = (TPIndicatorInnerErrorTextField) d.a(view2, R.id.wireless_password_et);
                                                                        if (tPIndicatorInnerErrorTextField != null) {
                                                                            i10 = R.id.wireless_ssid_et;
                                                                            TPInnerErrorTextField tPInnerErrorTextField = (TPInnerErrorTextField) d.a(view2, R.id.wireless_ssid_et);
                                                                            if (tPInnerErrorTextField != null) {
                                                                                i10 = R.id.wireless_ssid_et_card;
                                                                                TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.wireless_ssid_et_card);
                                                                                if (tPConstraintCardView4 != null) {
                                                                                    return new i4((ConstraintLayout) view2, tPSingleLineItemView, a11, a13, tPConstraintCardView, tPConstraintCardView2, button, group, group2, textView, tPConstraintCardView3, tPUnderlineButton, constraintLayout, textView2, tPSingleLineItemView2, textView3, textView4, tPIndicatorInnerErrorTextField, tPInnerErrorTextField, tPConstraintCardView4);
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
    public static i4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_mlo_network_home, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82559a;
    }
}
