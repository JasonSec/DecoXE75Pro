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

public final class r2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84906a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f84907b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f84908c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f84909d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f84910e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f84911f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f84912g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ek f84913h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f84914i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f84915j;

    private r2(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull ek ekVar, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPSingleLineItemView tPSingleLineItemView4) {
        this.f84906a = constraintLayout;
        this.f84907b = tPTwoLineItemView;
        this.f84908c = tPTwoLineItemView2;
        this.f84909d = tPConstraintCardView;
        this.f84910e = tPSingleLineItemView;
        this.f84911f = textView;
        this.f84912g = tPSingleLineItemView2;
        this.f84913h = ekVar;
        this.f84914i = tPSingleLineItemView3;
        this.f84915j = tPSingleLineItemView4;
    }

    @NonNull
    public static r2 a(@NonNull View view) {
        int i10 = R.id.advanced_annex_type;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.advanced_annex_type);
        if (tPTwoLineItemView != null) {
            i10 = R.id.advanced_dsl_modulation;
            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.advanced_dsl_modulation);
            if (tPTwoLineItemView2 != null) {
                i10 = R.id.advanced_dsl_setting_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.advanced_dsl_setting_card);
                if (tPConstraintCardView != null) {
                    i10 = R.id.bit_swap_enable;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.bit_swap_enable);
                    if (tPSingleLineItemView != null) {
                        i10 = R.id.dsl_setting_disable_hint;
                        TextView textView = (TextView) d.a(view, R.id.dsl_setting_disable_hint);
                        if (textView != null) {
                            i10 = R.id.dsl_status_siv;
                            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.dsl_status_siv);
                            if (tPSingleLineItemView2 != null) {
                                i10 = R.id.manager_tip_layout;
                                View a10 = d.a(view, R.id.manager_tip_layout);
                                if (a10 != null) {
                                    ek a11 = ek.a(a10);
                                    i10 = R.id.roc_enable_switch;
                                    TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view, R.id.roc_enable_switch);
                                    if (tPSingleLineItemView3 != null) {
                                        i10 = R.id.sra_enable;
                                        TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) d.a(view, R.id.sra_enable);
                                        if (tPSingleLineItemView4 != null) {
                                            return new r2((ConstraintLayout) view, tPTwoLineItemView, tPTwoLineItemView2, tPConstraintCardView, tPSingleLineItemView, textView, tPSingleLineItemView2, a11, tPSingleLineItemView3, tPSingleLineItemView4);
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
    public static r2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_dsl_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84906a;
    }
}
