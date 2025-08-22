package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class d5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81230a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ek f81231b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f81232c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f81233d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81234e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f81235f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f81236g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f81237h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f81238i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f81239j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f81240k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f81241l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPConstraintCardView f81242m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f81243n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPSingleLineItemView f81244o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPConstraintCardView f81245p;

    private d5(@NonNull ConstraintLayout constraintLayout, @NonNull ek ekVar, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TextView textView4, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull TPConstraintCardView tPConstraintCardView5) {
        this.f81230a = constraintLayout;
        this.f81231b = ekVar;
        this.f81232c = tPConstraintCardView;
        this.f81233d = tPSingleLineItemView;
        this.f81234e = textView;
        this.f81235f = tPSingleLineItemView2;
        this.f81236g = tPConstraintCardView2;
        this.f81237h = tPConstraintCardView3;
        this.f81238i = tPSingleLineItemView3;
        this.f81239j = textView2;
        this.f81240k = textView3;
        this.f81241l = tPTwoLineItemView;
        this.f81242m = tPConstraintCardView4;
        this.f81243n = textView4;
        this.f81244o = tPSingleLineItemView4;
        this.f81245p = tPConstraintCardView5;
    }

    @NonNull
    public static d5 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.manager_tip_layout;
        View a10 = d.a(view2, R.id.manager_tip_layout);
        if (a10 != null) {
            ek a11 = ek.a(a10);
            i10 = R.id.pin_auto_unlock_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.pin_auto_unlock_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.pin_auto_unlock_sw;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.pin_auto_unlock_sw);
                if (tPSingleLineItemView != null) {
                    i10 = R.id.pin_auto_unlock_tips;
                    TextView textView = (TextView) d.a(view2, R.id.pin_auto_unlock_tips);
                    if (textView != null) {
                        i10 = R.id.pin_change_pin;
                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.pin_change_pin);
                        if (tPSingleLineItemView2 != null) {
                            i10 = R.id.pin_change_pin_card;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.pin_change_pin_card);
                            if (tPConstraintCardView2 != null) {
                                i10 = R.id.pin_code_card;
                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.pin_code_card);
                                if (tPConstraintCardView3 != null) {
                                    i10 = R.id.pin_code_sw;
                                    TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, R.id.pin_code_sw);
                                    if (tPSingleLineItemView3 != null) {
                                        i10 = R.id.pin_code_tip;
                                        TextView textView2 = (TextView) d.a(view2, R.id.pin_code_tip);
                                        if (textView2 != null) {
                                            i10 = R.id.pin_disable_hint;
                                            TextView textView3 = (TextView) d.a(view2, R.id.pin_disable_hint);
                                            if (textView3 != null) {
                                                i10 = R.id.pin_sim_status;
                                                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.pin_sim_status);
                                                if (tPTwoLineItemView != null) {
                                                    i10 = R.id.pin_sim_status_card;
                                                    TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.pin_sim_status_card);
                                                    if (tPConstraintCardView4 != null) {
                                                        i10 = R.id.pin_sim_status_tips;
                                                        TextView textView4 = (TextView) d.a(view2, R.id.pin_sim_status_tips);
                                                        if (textView4 != null) {
                                                            i10 = R.id.pin_unlock;
                                                            TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) d.a(view2, R.id.pin_unlock);
                                                            if (tPSingleLineItemView4 != null) {
                                                                i10 = R.id.pin_unlock_sim_btn;
                                                                TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, R.id.pin_unlock_sim_btn);
                                                                if (tPConstraintCardView5 != null) {
                                                                    return new d5((ConstraintLayout) view2, a11, tPConstraintCardView, tPSingleLineItemView, textView, tPSingleLineItemView2, tPConstraintCardView2, tPConstraintCardView3, tPSingleLineItemView3, textView2, textView3, tPTwoLineItemView, tPConstraintCardView4, textView4, tPSingleLineItemView4, tPConstraintCardView5);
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
    public static d5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_pin_management, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81230a;
    }
}
