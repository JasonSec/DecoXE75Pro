package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.text.TPIndicatorInnerErrorTextField;
import com.tplink.tpm5.R;
import t1.c;

public final class al implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPIndicatorInnerErrorTextField f80560a;

    private al(@NonNull TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField) {
        this.f80560a = tPIndicatorInnerErrorTextField;
    }

    @NonNull
    public static al a(@NonNull View view) {
        if (view != null) {
            return new al((TPIndicatorInnerErrorTextField) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static al c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static al d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_passwd_edit_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPIndicatorInnerErrorTextField getRoot() {
        return this.f80560a;
    }
}
