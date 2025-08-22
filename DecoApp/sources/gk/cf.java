package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class cf implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81043a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPListSectionView f81044b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f81045c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f81046d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f81047e;

    private cf(@NonNull ConstraintLayout constraintLayout, @NonNull TPListSectionView tPListSectionView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPSingleLineItemView tPSingleLineItemView) {
        this.f81043a = constraintLayout;
        this.f81044b = tPListSectionView;
        this.f81045c = tPConstraintCardView;
        this.f81046d = tPTextField;
        this.f81047e = tPSingleLineItemView;
    }

    @NonNull
    public static cf a(@NonNull View view) {
        int i10 = R.id.firewall_client_list_sv;
        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.firewall_client_list_sv);
        if (tPListSectionView != null) {
            i10 = R.id.internal_ip_custom_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.internal_ip_custom_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.internal_ip_custom_input;
                TPTextField tPTextField = (TPTextField) d.a(view, R.id.internal_ip_custom_input);
                if (tPTextField != null) {
                    i10 = R.id.internal_ip_custom_item;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.internal_ip_custom_item);
                    if (tPSingleLineItemView != null) {
                        return new cf((ConstraintLayout) view, tPListSectionView, tPConstraintCardView, tPTextField, tPSingleLineItemView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static cf c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static cf d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_custom_internal_ip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81043a;
    }
}
