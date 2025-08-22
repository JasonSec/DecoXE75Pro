package bd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.tplink.libtpinappmessaging.view.RoundCornerImageView;
import t1.c;
import yc.b;

public final class i implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f53637a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppCompatImageView f53638b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RoundCornerImageView f53639c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final FrameLayout f53640d;

    private i(@NonNull LinearLayout linearLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull RoundCornerImageView roundCornerImageView, @NonNull FrameLayout frameLayout) {
        this.f53637a = linearLayout;
        this.f53638b = appCompatImageView;
        this.f53639c = roundCornerImageView;
        this.f53640d = frameLayout;
    }

    @NonNull
    public static i a(@NonNull View view) {
        int i10 = b.h.iv_delete;
        AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i10);
        if (appCompatImageView != null) {
            i10 = b.h.iv_modal;
            RoundCornerImageView roundCornerImageView = (RoundCornerImageView) view.findViewById(i10);
            if (roundCornerImageView != null) {
                i10 = b.h.layout_delete;
                FrameLayout frameLayout = (FrameLayout) view.findViewById(i10);
                if (frameLayout != null) {
                    return new i((LinearLayout) view, appCompatImageView, roundCornerImageView, frameLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(b.k.layout_modal, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f53637a;
    }
}
