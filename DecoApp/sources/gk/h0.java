package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class h0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82242a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f82243b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f82244c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f82245d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82246e;

    private h0(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView) {
        this.f82242a = constraintLayout;
        this.f82243b = tPBlankView;
        this.f82244c = tPConstraintCardView;
        this.f82245d = tPSingleLineItemView;
        this.f82246e = textView;
    }

    @NonNull
    public static h0 a(@NonNull View view) {
        int i10 = R.id.touch_id_bv;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.touch_id_bv);
        if (tPBlankView != null) {
            i10 = R.id.touch_id_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.touch_id_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.touch_id_sw;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.touch_id_sw);
                if (tPSingleLineItemView != null) {
                    i10 = R.id.touch_id_tv;
                    TextView textView = (TextView) d.a(view, R.id.touch_id_tv);
                    if (textView != null) {
                        return new h0((ConstraintLayout) view, tPBlankView, tPConstraintCardView, tPSingleLineItemView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_biometric_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82242a;
    }
}
