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
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class v2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85827a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f85828b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPThreeLineItemView f85829c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f85830d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f85831e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ek f85832f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f85833g;

    private v2(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPThreeLineItemView tPThreeLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull ek ekVar, @NonNull g gVar) {
        this.f85827a = constraintLayout;
        this.f85828b = textView;
        this.f85829c = tPThreeLineItemView;
        this.f85830d = tPConstraintCardView;
        this.f85831e = tPSingleLineItemView;
        this.f85832f = ekVar;
        this.f85833g = gVar;
    }

    @NonNull
    public static v2 a(@NonNull View view) {
        int i10 = R.id.external_antennas_disable_hint;
        TextView textView = (TextView) d.a(view, R.id.external_antennas_disable_hint);
        if (textView != null) {
            i10 = R.id.external_antennas_enable;
            TPThreeLineItemView tPThreeLineItemView = (TPThreeLineItemView) d.a(view, R.id.external_antennas_enable);
            if (tPThreeLineItemView != null) {
                i10 = R.id.external_antennas_enable_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.external_antennas_enable_card);
                if (tPConstraintCardView != null) {
                    i10 = R.id.internal_antennas_enable;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.internal_antennas_enable);
                    if (tPSingleLineItemView != null) {
                        i10 = R.id.manager_tip_layout;
                        View a10 = d.a(view, R.id.manager_tip_layout);
                        if (a10 != null) {
                            ek a11 = ek.a(a10);
                            i10 = R.id.toolbar;
                            View a12 = d.a(view, R.id.toolbar);
                            if (a12 != null) {
                                return new v2((ConstraintLayout) view, textView, tPThreeLineItemView, tPConstraintCardView, tPSingleLineItemView, a11, g.a(a12));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_external_antennas, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85827a;
    }
}
