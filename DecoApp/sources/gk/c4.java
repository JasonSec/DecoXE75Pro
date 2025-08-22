package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class c4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80921a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f80922b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f80923c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f80924d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f80925e;

    private c4(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView) {
        this.f80921a = constraintLayout;
        this.f80922b = textView;
        this.f80923c = tPSingleLineItemView;
        this.f80924d = button;
        this.f80925e = tPConstraintCardView;
    }

    @NonNull
    public static c4 a(@NonNull View view) {
        int i10 = R.id.monthly_mgr_hint;
        TextView textView = (TextView) d.a(view, R.id.monthly_mgr_hint);
        if (textView != null) {
            i10 = R.id.monthly_mgr_switch;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.monthly_mgr_switch);
            if (tPSingleLineItemView != null) {
                i10 = R.id.remove_monthly_report_bn;
                Button button = (Button) d.a(view, R.id.remove_monthly_report_bn);
                if (button != null) {
                    i10 = R.id.switch_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.switch_card);
                    if (tPConstraintCardView != null) {
                        return new c4((ConstraintLayout) view, textView, tPSingleLineItemView, button, tPConstraintCardView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_m6_monthly_report_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80921a;
    }
}
