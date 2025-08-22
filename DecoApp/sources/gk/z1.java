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

public final class z1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86790a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f86791b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f86792c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f86793d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f86794e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f86795f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f86796g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f86797h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f86798i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f86799j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPSingleLineItemView f86800k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPSingleLineItemView f86801l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ek f86802m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTwoLineItemView f86803n;

    private z1(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull ek ekVar, @NonNull TPTwoLineItemView tPTwoLineItemView5) {
        this.f86790a = constraintLayout;
        this.f86791b = tPTwoLineItemView;
        this.f86792c = tPConstraintCardView;
        this.f86793d = tPTwoLineItemView2;
        this.f86794e = tPConstraintCardView2;
        this.f86795f = tPTwoLineItemView3;
        this.f86796g = tPConstraintCardView3;
        this.f86797h = tPTwoLineItemView4;
        this.f86798i = tPConstraintCardView4;
        this.f86799j = textView;
        this.f86800k = tPSingleLineItemView;
        this.f86801l = tPSingleLineItemView2;
        this.f86802m = ekVar;
        this.f86803n = tPTwoLineItemView5;
    }

    @NonNull
    public static z1 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.advanced_data_allowance;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.advanced_data_allowance);
        if (tPTwoLineItemView != null) {
            i10 = R.id.advanced_data_allowance_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.advanced_data_allowance_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.advanced_data_usage;
                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.advanced_data_usage);
                if (tPTwoLineItemView2 != null) {
                    i10 = R.id.advanced_data_usage_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.advanced_data_usage_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.advanced_date_start;
                        TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.advanced_date_start);
                        if (tPTwoLineItemView3 != null) {
                            i10 = R.id.advanced_date_start_card;
                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.advanced_date_start_card);
                            if (tPConstraintCardView3 != null) {
                                i10 = R.id.advanced_limit_mode;
                                TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, R.id.advanced_limit_mode);
                                if (tPTwoLineItemView4 != null) {
                                    i10 = R.id.advanced_limit_mode_card;
                                    TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.advanced_limit_mode_card);
                                    if (tPConstraintCardView4 != null) {
                                        i10 = R.id.data_setting_disable_hint;
                                        TextView textView = (TextView) d.a(view2, R.id.data_setting_disable_hint);
                                        if (textView != null) {
                                            i10 = R.id.data_usage_adjust;
                                            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.data_usage_adjust);
                                            if (tPSingleLineItemView != null) {
                                                i10 = R.id.limit_sw;
                                                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.limit_sw);
                                                if (tPSingleLineItemView2 != null) {
                                                    i10 = R.id.manager_tip_layout;
                                                    View a10 = d.a(view2, R.id.manager_tip_layout);
                                                    if (a10 != null) {
                                                        ek a11 = ek.a(a10);
                                                        i10 = R.id.usage_alert;
                                                        TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, R.id.usage_alert);
                                                        if (tPTwoLineItemView5 != null) {
                                                            return new z1((ConstraintLayout) view2, tPTwoLineItemView, tPConstraintCardView, tPTwoLineItemView2, tPConstraintCardView2, tPTwoLineItemView3, tPConstraintCardView3, tPTwoLineItemView4, tPConstraintCardView4, textView, tPSingleLineItemView, tPSingleLineItemView2, a11, tPTwoLineItemView5);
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
    public static z1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_data_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86790a;
    }
}
