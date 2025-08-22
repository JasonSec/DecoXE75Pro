package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class y implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86543a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f86544b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f86545c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f86546d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f86547e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f86548f;

    private y(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull ConstraintLayout constraintLayout2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3) {
        this.f86543a = constraintLayout;
        this.f86544b = tPConstraintCardView;
        this.f86545c = tPTwoLineItemView;
        this.f86546d = constraintLayout2;
        this.f86547e = tPTwoLineItemView2;
        this.f86548f = tPTwoLineItemView3;
    }

    @NonNull
    public static y a(@NonNull View view) {
        int i10 = R.id.appearance_setting_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.appearance_setting_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.auto_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.auto_item);
            if (tPTwoLineItemView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i10 = R.id.dark_item;
                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.dark_item);
                if (tPTwoLineItemView2 != null) {
                    i10 = R.id.light_item;
                    TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.light_item);
                    if (tPTwoLineItemView3 != null) {
                        return new y(constraintLayout, tPConstraintCardView, tPTwoLineItemView, constraintLayout, tPTwoLineItemView2, tPTwoLineItemView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static y c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_appearance_settings, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86543a;
    }
}
