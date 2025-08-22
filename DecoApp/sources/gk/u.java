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
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class u implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85581a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ek f85582b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f85583c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85584d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85585e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f85586f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f85587g;

    private u(@NonNull ConstraintLayout constraintLayout, @NonNull ek ekVar, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView) {
        this.f85581a = constraintLayout;
        this.f85582b = ekVar;
        this.f85583c = constraintLayout2;
        this.f85584d = textView;
        this.f85585e = textView2;
        this.f85586f = tPTwoLineItemView;
        this.f85587g = tPConstraintCardView;
    }

    @NonNull
    public static u a(@NonNull View view) {
        int i10 = R.id.manager_tip_layout;
        View a10 = d.a(view, R.id.manager_tip_layout);
        if (a10 != null) {
            ek a11 = ek.a(a10);
            i10 = R.id.system_time_cl;
            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, R.id.system_time_cl);
            if (constraintLayout != null) {
                i10 = R.id.system_time_date_tv;
                TextView textView = (TextView) d.a(view, R.id.system_time_date_tv);
                if (textView != null) {
                    i10 = R.id.system_time_tv;
                    TextView textView2 = (TextView) d.a(view, R.id.system_time_tv);
                    if (textView2 != null) {
                        i10 = R.id.system_timezone_select;
                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.system_timezone_select);
                        if (tPTwoLineItemView != null) {
                            i10 = R.id.system_timezone_select_card;
                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.system_timezone_select_card);
                            if (tPConstraintCardView != null) {
                                return new u((ConstraintLayout) view, a11, constraintLayout, textView, textView2, tPTwoLineItemView, tPConstraintCardView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static u c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_advanced_system_time_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85581a;
    }
}
