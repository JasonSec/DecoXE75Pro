package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.tplink.tpm5.R;
import t1.c;

public final class p8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final MaterialCardView f84393a;

    private p8(@NonNull MaterialCardView materialCardView) {
        this.f84393a = materialCardView;
    }

    @NonNull
    public static p8 a(@NonNull View view) {
        if (view != null) {
            return new p8((MaterialCardView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static p8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_card_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public MaterialCardView getRoot() {
        return this.f84393a;
    }
}
