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

public final class d1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81177a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f81178b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ek f81179c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81180d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f81181e;

    private d1(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull ek ekVar, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView) {
        this.f81177a = constraintLayout;
        this.f81178b = tPSingleLineItemView;
        this.f81179c = ekVar;
        this.f81180d = textView;
        this.f81181e = tPConstraintCardView;
    }

    @NonNull
    public static d1 a(@NonNull View view) {
        int i10 = R.id.enable_sw;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.enable_sw);
        if (tPSingleLineItemView != null) {
            i10 = R.id.manager_tip_layout;
            View a10 = d.a(view, R.id.manager_tip_layout);
            if (a10 != null) {
                ek a11 = ek.a(a10);
                i10 = R.id.note_tv;
                TextView textView = (TextView) d.a(view, R.id.note_tv);
                if (textView != null) {
                    i10 = R.id.sub_client_isolation_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.sub_client_isolation_card);
                    if (tPConstraintCardView != null) {
                        return new d1((ConstraintLayout) view, tPSingleLineItemView, a11, textView, tPConstraintCardView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static d1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_client_detail_isolation, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81177a;
    }
}
