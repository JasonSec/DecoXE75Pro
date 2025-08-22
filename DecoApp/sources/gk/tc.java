package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class tc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85485a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f85486b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f85487c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85488d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPUnderlineButton f85489e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f85490f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final MaterialDivider f85491g;

    private tc(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ConstraintLayout constraintLayout2, @NonNull MaterialDivider materialDivider) {
        this.f85485a = constraintLayout;
        this.f85486b = tPTwoLineItemView;
        this.f85487c = tPTwoLineItemView2;
        this.f85488d = textView;
        this.f85489e = tPUnderlineButton;
        this.f85490f = constraintLayout2;
        this.f85491g = materialDivider;
    }

    @NonNull
    public static tc a(@NonNull View view) {
        int i10 = R.id.call_log_first_lv;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.call_log_first_lv);
        if (tPTwoLineItemView != null) {
            i10 = R.id.call_log_second_lv;
            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.call_log_second_lv);
            if (tPTwoLineItemView2 != null) {
                i10 = R.id.call_log_title;
                TextView textView = (TextView) d.a(view, R.id.call_log_title);
                if (textView != null) {
                    i10 = R.id.show_more_tv;
                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.show_more_tv);
                    if (tPUnderlineButton != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i10 = R.id.title_divider;
                        MaterialDivider materialDivider = (MaterialDivider) d.a(view, R.id.title_divider);
                        if (materialDivider != null) {
                            return new tc(constraintLayout, tPTwoLineItemView, tPTwoLineItemView2, textView, tPUnderlineButton, constraintLayout, materialDivider);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static tc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static tc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_network_call_log_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85485a;
    }
}
