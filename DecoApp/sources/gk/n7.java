package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.card.MaterialCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class n7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f83850a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f83851b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialCardView f83852c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f83853d;

    private n7(@NonNull CoordinatorLayout coordinatorLayout, @NonNull MaterialCardView materialCardView, @NonNull MaterialCardView materialCardView2, @NonNull MaterialCardView materialCardView3) {
        this.f83850a = coordinatorLayout;
        this.f83851b = materialCardView;
        this.f83852c = materialCardView2;
        this.f83853d = materialCardView3;
    }

    @NonNull
    public static n7 a(@NonNull View view) {
        int i10 = R.id.embedding_alexa_container;
        MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.embedding_alexa_container);
        if (materialCardView != null) {
            i10 = R.id.embedding_google_container;
            MaterialCardView materialCardView2 = (MaterialCardView) d.a(view, R.id.embedding_google_container);
            if (materialCardView2 != null) {
                i10 = R.id.embedding_spotify_container;
                MaterialCardView materialCardView3 = (MaterialCardView) d.a(view, R.id.embedding_spotify_container);
                if (materialCardView3 != null) {
                    return new n7((CoordinatorLayout) view, materialCardView, materialCardView2, materialCardView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_web_embedding, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f83850a;
    }
}
