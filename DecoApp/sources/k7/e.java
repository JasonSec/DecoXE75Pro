package k7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.radio.TPRadioButton;
import t1.c;
import t1.d;

public final class e implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f33677a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f33678b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialDivider f33679c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f33680d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f33681e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f33682f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f33683g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final MaterialDivider f33684h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final LinearLayout f33685i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPLoadingIndicator f33686j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPRadioButton f33687k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPRadioButton f33688l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Barrier f33689m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f33690n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f33691o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f33692p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f33693q;

    private e(@NonNull LinearLayout linearLayout, @NonNull Barrier barrier, @NonNull MaterialDivider materialDivider, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull MaterialDivider materialDivider2, @NonNull LinearLayout linearLayout2, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPRadioButton tPRadioButton, @NonNull TPRadioButton tPRadioButton2, @NonNull Barrier barrier2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6) {
        this.f33677a = linearLayout;
        this.f33678b = barrier;
        this.f33679c = materialDivider;
        this.f33680d = textView;
        this.f33681e = textView2;
        this.f33682f = tPConstraintCardView;
        this.f33683g = tPConstraintCardView2;
        this.f33684h = materialDivider2;
        this.f33685i = linearLayout2;
        this.f33686j = tPLoadingIndicator;
        this.f33687k = tPRadioButton;
        this.f33688l = tPRadioButton2;
        this.f33689m = barrier2;
        this.f33690n = textView3;
        this.f33691o = textView4;
        this.f33692p = textView5;
        this.f33693q = textView6;
    }

    @NonNull
    public static e a(@NonNull View view) {
        View view2 = view;
        int i10 = c.C0293c.ap_barrier;
        Barrier barrier = (Barrier) d.a(view2, i10);
        if (barrier != null) {
            i10 = c.C0293c.ap_divider;
            MaterialDivider materialDivider = (MaterialDivider) d.a(view2, i10);
            if (materialDivider != null) {
                i10 = c.C0293c.ap_tag_tv;
                TextView textView = (TextView) d.a(view2, i10);
                if (textView != null) {
                    i10 = c.C0293c.ap_tv;
                    TextView textView2 = (TextView) d.a(view2, i10);
                    if (textView2 != null) {
                        i10 = c.C0293c.cv_ap;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
                        if (tPConstraintCardView != null) {
                            i10 = c.C0293c.cv_router;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                            if (tPConstraintCardView2 != null) {
                                i10 = c.C0293c.divider;
                                MaterialDivider materialDivider2 = (MaterialDivider) d.a(view2, i10);
                                if (materialDivider2 != null) {
                                    i10 = c.C0293c.ll_rb;
                                    LinearLayout linearLayout = (LinearLayout) d.a(view2, i10);
                                    if (linearLayout != null) {
                                        i10 = c.C0293c.loading_indicator;
                                        TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view2, i10);
                                        if (tPLoadingIndicator != null) {
                                            i10 = c.C0293c.rb_ap;
                                            TPRadioButton tPRadioButton = (TPRadioButton) d.a(view2, i10);
                                            if (tPRadioButton != null) {
                                                i10 = c.C0293c.rb_router;
                                                TPRadioButton tPRadioButton2 = (TPRadioButton) d.a(view2, i10);
                                                if (tPRadioButton2 != null) {
                                                    i10 = c.C0293c.router_barrier;
                                                    Barrier barrier2 = (Barrier) d.a(view2, i10);
                                                    if (barrier2 != null) {
                                                        i10 = c.C0293c.router_tag_tv;
                                                        TextView textView3 = (TextView) d.a(view2, i10);
                                                        if (textView3 != null) {
                                                            i10 = c.C0293c.router_tv;
                                                            TextView textView4 = (TextView) d.a(view2, i10);
                                                            if (textView4 != null) {
                                                                i10 = c.C0293c.tv_ap;
                                                                TextView textView5 = (TextView) d.a(view2, i10);
                                                                if (textView5 != null) {
                                                                    i10 = c.C0293c.tv_router;
                                                                    TextView textView6 = (TextView) d.a(view2, i10);
                                                                    if (textView6 != null) {
                                                                        return new e((LinearLayout) view2, barrier, materialDivider, textView, textView2, tPConstraintCardView, tPConstraintCardView2, materialDivider2, linearLayout, tPLoadingIndicator, tPRadioButton, tPRadioButton2, barrier2, textView3, textView4, textView5, textView6);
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
    public static e c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_ad_activity_operation_mode, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f33677a;
    }
}
