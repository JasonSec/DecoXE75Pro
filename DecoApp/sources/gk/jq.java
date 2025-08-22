package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;

public final class jq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPTextField f83044a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f83045b;

    private jq(@NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2) {
        this.f83044a = tPTextField;
        this.f83045b = tPTextField2;
    }

    @NonNull
    public static jq a(@NonNull View view) {
        if (view != null) {
            TPTextField tPTextField = (TPTextField) view;
            return new jq(tPTextField, tPTextField);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static jq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static jq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_mesh_onboarding_device_setting_custom, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPTextField getRoot() {
        return this.f83044a;
    }
}
