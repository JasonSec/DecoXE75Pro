package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class vl implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85989a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f85990b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f85991c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85992d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f85993e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f85994f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f85995g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f85996h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f85997i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f85998j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextField f85999k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextField f86000l;

    private vl(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2) {
        this.f85989a = constraintLayout;
        this.f85990b = textView;
        this.f85991c = tPConstraintCardView;
        this.f85992d = textView2;
        this.f85993e = tPConstraintCardView2;
        this.f85994f = tPTwoLineItemView;
        this.f85995g = tPConstraintCardView3;
        this.f85996h = tPTwoLineItemView2;
        this.f85997i = tPConstraintCardView4;
        this.f85998j = tPTwoLineItemView3;
        this.f85999k = tPTextField;
        this.f86000l = tPTextField2;
    }

    @NonNull
    public static vl a(@NonNull View view) {
        int i10 = R.id.advanced_mac_clone_tip_tv;
        TextView textView = (TextView) d.a(view, R.id.advanced_mac_clone_tip_tv);
        if (textView != null) {
            i10 = R.id.pppoe_account_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.pppoe_account_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.pppoe_account_tip;
                TextView textView2 = (TextView) d.a(view, R.id.pppoe_account_tip);
                if (textView2 != null) {
                    i10 = R.id.pppoe_advanced_setting_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.pppoe_advanced_setting_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.pppoe_advanced_setting_item;
                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.pppoe_advanced_setting_item);
                        if (tPTwoLineItemView != null) {
                            i10 = R.id.pppoe_auto_account_card;
                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, R.id.pppoe_auto_account_card);
                            if (tPConstraintCardView3 != null) {
                                i10 = R.id.pppoe_auto_account_item;
                                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.pppoe_auto_account_item);
                                if (tPTwoLineItemView2 != null) {
                                    i10 = R.id.pppoe_dns_setting_card;
                                    TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view, R.id.pppoe_dns_setting_card);
                                    if (tPConstraintCardView4 != null) {
                                        i10 = R.id.pppoe_dns_setting_item;
                                        TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.pppoe_dns_setting_item);
                                        if (tPTwoLineItemView3 != null) {
                                            i10 = R.id.pppoe_password_input;
                                            TPTextField tPTextField = (TPTextField) d.a(view, R.id.pppoe_password_input);
                                            if (tPTextField != null) {
                                                i10 = R.id.pppoe_username_input;
                                                TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.pppoe_username_input);
                                                if (tPTextField2 != null) {
                                                    return new vl((ConstraintLayout) view, textView, tPConstraintCardView, textView2, tPConstraintCardView2, tPTwoLineItemView, tPConstraintCardView3, tPTwoLineItemView2, tPConstraintCardView4, tPTwoLineItemView3, tPTextField, tPTextField2);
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
    public static vl c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static vl d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_wan_setting_pppoe, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85989a;
    }
}
