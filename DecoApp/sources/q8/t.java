package q8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class t implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51790a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextView f51791b;

    private t(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextView tPTextView) {
        this.f51790a = constraintLayout;
        this.f51791b = tPTextView;
    }

    @NonNull
    public static t a(@NonNull View view) {
        int i10 = c.C0342c.subtitle_tv;
        TPTextView tPTextView = (TPTextView) d.a(view, i10);
        if (tPTextView != null) {
            return new t((ConstraintLayout) view, tPTextView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static t c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_item_norton_security_subtitle, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51790a;
    }
}
