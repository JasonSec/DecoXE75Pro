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

public final class i5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82579a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f82580b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f82581c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f82582d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f82583e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f82584f;

    private i5(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TextView textView) {
        this.f82579a = constraintLayout;
        this.f82580b = button;
        this.f82581c = tPConstraintCardView;
        this.f82582d = tPSingleLineItemView;
        this.f82583e = tPSingleLineItemView2;
        this.f82584f = textView;
    }

    @NonNull
    public static i5 a(@NonNull View view) {
        int i10 = R.id.delete_account_btn;
        Button button = (Button) d.a(view, R.id.delete_account_btn);
        if (button != null) {
            i10 = R.id.user_experience_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.user_experience_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.user_experience_item;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.user_experience_item);
                if (tPSingleLineItemView != null) {
                    i10 = R.id.user_experience_sw;
                    TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.user_experience_sw);
                    if (tPSingleLineItemView2 != null) {
                        i10 = R.id.user_experience_tip_tv;
                        TextView textView = (TextView) d.a(view, R.id.user_experience_tip_tv);
                        if (textView != null) {
                            return new i5((ConstraintLayout) view, button, tPConstraintCardView, tPSingleLineItemView, tPSingleLineItemView2, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static i5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_privacy_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82579a;
    }
}
