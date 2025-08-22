package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class oj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f84213a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final PAGView f84214b;

    private oj(@NonNull LinearLayout linearLayout, @NonNull PAGView pAGView) {
        this.f84213a = linearLayout;
        this.f84214b = pAGView;
    }

    @NonNull
    public static oj a(@NonNull View view) {
        PAGView pAGView = (PAGView) d.a(view, R.id.progressbar);
        if (pAGView != null) {
            return new oj((LinearLayout) view, pAGView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.progressbar)));
    }

    @NonNull
    public static oj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static oj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_firmware_loading, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f84213a;
    }
}
