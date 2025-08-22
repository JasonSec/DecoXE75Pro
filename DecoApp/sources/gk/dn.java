package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class dn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f81387a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f81388b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f81389c;

    private dn(@NonNull LinearLayout linearLayout, @NonNull MaterialCardView materialCardView, @NonNull TPTextField tPTextField) {
        this.f81387a = linearLayout;
        this.f81388b = materialCardView;
        this.f81389c = tPTextField;
    }

    @NonNull
    public static dn a(@NonNull View view) {
        int i10 = R.id.custom_mac_card;
        MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.custom_mac_card);
        if (materialCardView != null) {
            i10 = R.id.custom_mac_tv;
            TPTextField tPTextField = (TPTextField) d.a(view, R.id.custom_mac_tv);
            if (tPTextField != null) {
                return new dn((LinearLayout) view, materialCardView, tPTextField);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static dn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static dn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_client_block_list_custom, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f81387a;
    }
}
