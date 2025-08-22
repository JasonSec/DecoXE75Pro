package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;

public final class rg implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPTwoLineItemView f85025a;

    private rg(@NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f85025a = tPTwoLineItemView;
    }

    @NonNull
    public static rg a(@NonNull View view) {
        if (view != null) {
            return new rg((TPTwoLineItemView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static rg c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static rg d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_qos_client, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPTwoLineItemView getRoot() {
        return this.f85025a;
    }
}
