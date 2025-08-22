package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import t1.c;

public final class te implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final View f85494a;

    private te(@NonNull View view) {
        this.f85494a = view;
    }

    @NonNull
    public static te a(@NonNull View view) {
        if (view != null) {
            return new te(view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static te b(@NonNull LayoutInflater layoutInflater) {
        return c(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static te c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_card_interval_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public View getRoot() {
        return this.f85494a;
    }
}
