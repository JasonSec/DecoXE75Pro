package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class bh implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f80777a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f80778b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f80779c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f80780d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f80781e;

    private bh(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView2) {
        this.f80777a = tPConstraintCardView;
        this.f80778b = tPTwoLineItemView;
        this.f80779c = tPTwoLineItemView2;
        this.f80780d = tPTwoLineItemView3;
        this.f80781e = tPConstraintCardView2;
    }

    @NonNull
    public static bh a(@NonNull View view) {
        int i10 = R.id.infected_devices_lv;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.infected_devices_lv);
        if (tPTwoLineItemView != null) {
            i10 = R.id.intrusion_prevention_lv;
            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.intrusion_prevention_lv);
            if (tPTwoLineItemView2 != null) {
                i10 = R.id.malicious_content_lv;
                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.malicious_content_lv);
                if (tPTwoLineItemView3 != null) {
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
                    return new bh(tPConstraintCardView, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPConstraintCardView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static bh c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static bh d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_security_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f80777a;
    }
}
