package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;

public final class wg implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPBlankView f86178a;

    private wg(@NonNull TPBlankView tPBlankView) {
        this.f86178a = tPBlankView;
    }

    @NonNull
    public static wg a(@NonNull View view) {
        if (view != null) {
            return new wg((TPBlankView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static wg c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static wg d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_radio_frequency_empty_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPBlankView getRoot() {
        return this.f86178a;
    }
}
