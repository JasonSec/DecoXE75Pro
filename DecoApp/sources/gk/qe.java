package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class qe implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final MaterialCardView f84733a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f84734b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f84735c;

    private qe(@NonNull MaterialCardView materialCardView, @NonNull MaterialCardView materialCardView2, @NonNull TPBlankView tPBlankView) {
        this.f84733a = materialCardView;
        this.f84734b = materialCardView2;
        this.f84735c = tPBlankView;
    }

    @NonNull
    public static qe a(@NonNull View view) {
        MaterialCardView materialCardView = (MaterialCardView) view;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.mobile_phone_empty_view);
        if (tPBlankView != null) {
            return new qe(materialCardView, materialCardView, tPBlankView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.mobile_phone_empty_view)));
    }

    @NonNull
    public static qe c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static qe d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_camera_empty_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public MaterialCardView getRoot() {
        return this.f84733a;
    }
}
