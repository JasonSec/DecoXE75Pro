package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import t1.c;

public final class oi implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f84212a;

    private oi(@NonNull LinearLayout linearLayout) {
        this.f84212a = linearLayout;
    }

    @NonNull
    public static oi a(@NonNull View view) {
        if (view != null) {
            return new oi((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static oi c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static oi d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_account_lock_dlg_custom_title, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f84212a;
    }
}
