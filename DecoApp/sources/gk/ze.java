package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;

public final class ze implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPBlankView f86901a;

    private ze(@NonNull TPBlankView tPBlankView) {
        this.f86901a = tPBlankView;
    }

    @NonNull
    public static ze a(@NonNull View view) {
        if (view != null) {
            return new ze((TPBlankView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ze c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ze d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_client_list_empty, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPBlankView getRoot() {
        return this.f86901a;
    }
}
