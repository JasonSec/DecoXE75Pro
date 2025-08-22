package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;

public final class ah implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPSingleLineItemView f80548a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f80549b;

    private ah(@NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2) {
        this.f80548a = tPSingleLineItemView;
        this.f80549b = tPSingleLineItemView2;
    }

    @NonNull
    public static ah a(@NonNull View view) {
        if (view != null) {
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) view;
            return new ah(tPSingleLineItemView, tPSingleLineItemView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ah c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ah d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_search_default, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPSingleLineItemView getRoot() {
        return this.f80548a;
    }
}
