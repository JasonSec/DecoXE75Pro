package gk;

import a7.g;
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

public final class o2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84035a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f84036b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f84037c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f84038d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final g f84039e;

    private o2(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull g gVar) {
        this.f84035a = constraintLayout;
        this.f84036b = tPTwoLineItemView;
        this.f84037c = tPTwoLineItemView2;
        this.f84038d = tPConstraintCardView;
        this.f84039e = gVar;
    }

    @NonNull
    public static o2 a(@NonNull View view) {
        int i10 = R.id.dns_config_1;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.dns_config_1);
        if (tPTwoLineItemView != null) {
            i10 = R.id.dns_config_2;
            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.dns_config_2);
            if (tPTwoLineItemView2 != null) {
                i10 = R.id.dns_config_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.dns_config_card);
                if (tPConstraintCardView != null) {
                    i10 = R.id.toolbar;
                    View a10 = d.a(view, R.id.toolbar);
                    if (a10 != null) {
                        return new o2((ConstraintLayout) view, tPTwoLineItemView, tPTwoLineItemView2, tPConstraintCardView, g.a(a10));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_dns_config, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84035a;
    }
}
