package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class d6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81246a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f81247b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f81248c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f81249d;

    private d6(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull g gVar) {
        this.f81246a = constraintLayout;
        this.f81247b = materialCardView;
        this.f81248c = tPSingleLineItemView;
        this.f81249d = gVar;
    }

    @NonNull
    public static d6 a(@NonNull View view) {
        int i10 = R.id.smart_dhcp_cv;
        MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.smart_dhcp_cv);
        if (materialCardView != null) {
            i10 = R.id.smart_dhcp_status_item;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.smart_dhcp_status_item);
            if (tPSingleLineItemView != null) {
                i10 = R.id.toolbar;
                View a10 = d.a(view, R.id.toolbar);
                if (a10 != null) {
                    return new d6((ConstraintLayout) view, materialCardView, tPSingleLineItemView, g.a(a10));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static d6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_smart_dhcp_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81246a;
    }
}
