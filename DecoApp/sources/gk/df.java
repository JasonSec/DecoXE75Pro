package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;

public final class df implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPBlankView f81333a;

    private df(@NonNull TPBlankView tPBlankView) {
        this.f81333a = tPBlankView;
    }

    @NonNull
    public static df a(@NonNull View view) {
        if (view != null) {
            return new df((TPBlankView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static df c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static df d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_device_client_empty, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPBlankView getRoot() {
        return this.f81333a;
    }
}
