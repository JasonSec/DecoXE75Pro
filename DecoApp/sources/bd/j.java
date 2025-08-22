package bd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.libtpinappmessaging.view.RoundCornerImageView;
import t1.c;
import yc.b;

public final class j implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53641a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f53642b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RoundCornerImageView f53643c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final AppCompatImageView f53644d;

    private j(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull RoundCornerImageView roundCornerImageView, @NonNull AppCompatImageView appCompatImageView) {
        this.f53641a = constraintLayout;
        this.f53642b = constraintLayout2;
        this.f53643c = roundCornerImageView;
        this.f53644d = appCompatImageView;
    }

    @NonNull
    public static j a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = b.h.iv_splash;
        RoundCornerImageView roundCornerImageView = (RoundCornerImageView) view.findViewById(i10);
        if (roundCornerImageView != null) {
            i10 = b.h.tv_count;
            AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i10);
            if (appCompatImageView != null) {
                return new j((ConstraintLayout) view, constraintLayout, roundCornerImageView, appCompatImageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(b.k.layout_splash, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53641a;
    }
}
