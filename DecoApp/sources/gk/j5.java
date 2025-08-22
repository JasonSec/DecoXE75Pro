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
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class j5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82842a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f82843b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f82844c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f82845d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82846e;

    private j5(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TextView textView) {
        this.f82842a = constraintLayout;
        this.f82843b = tPSingleLineItemView;
        this.f82844c = tPConstraintCardView;
        this.f82845d = tPSingleLineItemView2;
        this.f82846e = textView;
    }

    @NonNull
    public static j5 a(@NonNull View view) {
        int i10 = R.id.user_statistics_app_item;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.user_statistics_app_item);
        if (tPSingleLineItemView != null) {
            i10 = R.id.user_statistics_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.user_statistics_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.user_statistics_device_item;
                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.user_statistics_device_item);
                if (tPSingleLineItemView2 != null) {
                    i10 = R.id.user_statistics_tip_tv;
                    TextView textView = (TextView) d.a(view, R.id.user_statistics_tip_tv);
                    if (textView != null) {
                        return new j5((ConstraintLayout) view, tPSingleLineItemView, tPConstraintCardView, tPSingleLineItemView2, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_privacy_setting_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82842a;
    }
}
