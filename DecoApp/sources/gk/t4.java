package gk;

import a7.g;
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

public final class t4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85427a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ek f85428b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f85429c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f85430d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f85431e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f85432f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f85433g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f85434h;

    private t4(@NonNull ConstraintLayout constraintLayout, @NonNull ek ekVar, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView, @NonNull g gVar) {
        this.f85427a = constraintLayout;
        this.f85428b = ekVar;
        this.f85429c = tPTwoLineItemView;
        this.f85430d = tPConstraintCardView;
        this.f85431e = tPSingleLineItemView;
        this.f85432f = tPConstraintCardView2;
        this.f85433g = textView;
        this.f85434h = gVar;
    }

    @NonNull
    public static t4 a(@NonNull View view) {
        int i10 = R.id.manager_tip_layout;
        View a10 = d.a(view, R.id.manager_tip_layout);
        if (a10 != null) {
            ek a11 = ek.a(a10);
            i10 = R.id.ofdma_mode;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.ofdma_mode);
            if (tPTwoLineItemView != null) {
                i10 = R.id.ofdma_mode_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.ofdma_mode_card);
                if (tPConstraintCardView != null) {
                    i10 = R.id.ofdma_status;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.ofdma_status);
                    if (tPSingleLineItemView != null) {
                        i10 = R.id.ofdma_status_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.ofdma_status_card);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.ofdma_tip;
                            TextView textView = (TextView) d.a(view, R.id.ofdma_tip);
                            if (textView != null) {
                                i10 = R.id.toolbar;
                                View a12 = d.a(view, R.id.toolbar);
                                if (a12 != null) {
                                    return new t4((ConstraintLayout) view, a11, tPTwoLineItemView, tPConstraintCardView, tPSingleLineItemView, tPConstraintCardView2, textView, g.a(a12));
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
    public static t4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_ofdma, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85427a;
    }
}
