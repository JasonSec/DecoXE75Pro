package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.tpm5.R;
import t1.c;

public final class qg implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPThreeLineItemView f84742a;

    private qg(@NonNull TPThreeLineItemView tPThreeLineItemView) {
        this.f84742a = tPThreeLineItemView;
    }

    @NonNull
    public static qg a(@NonNull View view) {
        if (view != null) {
            return new qg((TPThreeLineItemView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static qg c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static qg d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_qos_client_avira, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPThreeLineItemView getRoot() {
        return this.f84742a;
    }
}
