package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class m implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83613a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f83614b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f83615c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ek f83616d;

    private m(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ek ekVar) {
        this.f83613a = constraintLayout;
        this.f83614b = tPSingleLineItemView;
        this.f83615c = tPConstraintCardView;
        this.f83616d = ekVar;
    }

    @NonNull
    public static m a(@NonNull View view) {
        int i10 = R.id.advanced_bandwidth_enhance;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.advanced_bandwidth_enhance);
        if (tPSingleLineItemView != null) {
            i10 = R.id.advanced_bandwidth_enhance_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.advanced_bandwidth_enhance_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.manager_tip_layout;
                View a10 = d.a(view, R.id.manager_tip_layout);
                if (a10 != null) {
                    return new m((ConstraintLayout) view, tPSingleLineItemView, tPConstraintCardView, ek.a(a10));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_advanced_bandwidth_enhance_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83613a;
    }
}
