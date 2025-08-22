package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;

public final class ot implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPTextField f84270a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f84271b;

    private ot(@NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2) {
        this.f84270a = tPTextField;
        this.f84271b = tPTextField2;
    }

    @NonNull
    public static ot a(@NonNull View view) {
        if (view != null) {
            TPTextField tPTextField = (TPTextField) view;
            return new ot(tPTextField, tPTextField);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ot c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ot d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_vpn_ipsec_key, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPTextField getRoot() {
        return this.f84270a;
    }
}
