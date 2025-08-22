package bd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.libtpinappmessaging.view.banner.Banner;
import t1.c;
import yc.b;

public final class e implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53620a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppCompatImageView f53621b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final FrameLayout f53622c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Banner f53623d;

    private e(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull FrameLayout frameLayout, @NonNull Banner banner) {
        this.f53620a = constraintLayout;
        this.f53621b = appCompatImageView;
        this.f53622c = frameLayout;
        this.f53623d = banner;
    }

    @NonNull
    public static e a(@NonNull View view) {
        int i10 = b.h.iv_delete;
        AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i10);
        if (appCompatImageView != null) {
            i10 = b.h.layout_delete;
            FrameLayout frameLayout = (FrameLayout) view.findViewById(i10);
            if (frameLayout != null) {
                i10 = b.h.view_banner;
                Banner banner = (Banner) view.findViewById(i10);
                if (banner != null) {
                    return new e((ConstraintLayout) view, appCompatImageView, frameLayout, banner);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(b.k.layout_banner, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53620a;
    }
}
