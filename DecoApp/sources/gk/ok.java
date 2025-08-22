package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ok implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f84215a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f84216b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f84217c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f84218d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f84219e;

    private ok(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView) {
        this.f84215a = tPConstraintCardView;
        this.f84216b = tPTextField;
        this.f84217c = tPTextField2;
        this.f84218d = tPConstraintCardView2;
        this.f84219e = tPSingleLineItemView;
    }

    @NonNull
    public static ok a(@NonNull View view) {
        int i10 = R.id.vlan_id_tf;
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.vlan_id_tf);
        if (tPTextField != null) {
            i10 = R.id.vlan_priority_tf;
            TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.vlan_priority_tf);
            if (tPTextField2 != null) {
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
                i10 = R.id.vlan_tag_item;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.vlan_tag_item);
                if (tPSingleLineItemView != null) {
                    return new ok(tPConstraintCardView, tPTextField, tPTextField2, tPConstraintCardView, tPSingleLineItemView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ok c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ok d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_mesh_ap_onboarding_vlan_v2, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f84215a;
    }
}
