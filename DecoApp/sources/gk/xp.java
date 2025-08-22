package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class xp implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f86483a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPUnderlineButton f86484b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialCardView f86485c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f86486d;

    private xp(@NonNull NestedScrollView nestedScrollView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView) {
        this.f86483a = nestedScrollView;
        this.f86484b = tPUnderlineButton;
        this.f86485c = materialCardView;
        this.f86486d = recyclerView;
    }

    @NonNull
    public static xp a(@NonNull View view) {
        int i10 = R.id.help_tv;
        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.help_tv);
        if (tPUnderlineButton != null) {
            i10 = R.id.profile_cv;
            MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.profile_cv);
            if (materialCardView != null) {
                i10 = R.id.profile_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.profile_rv);
                if (recyclerView != null) {
                    return new xp((NestedScrollView) view, tPUnderlineButton, materialCardView, recyclerView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static xp c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static xp d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_mesh_ap_onboarding_cpe_profile_menu, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f86483a;
    }
}
