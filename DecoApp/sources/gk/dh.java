package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;

public final class dh implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPBlankView f81336a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f81337b;

    private dh(@NonNull TPBlankView tPBlankView, @NonNull TPBlankView tPBlankView2) {
        this.f81336a = tPBlankView;
        this.f81337b = tPBlankView2;
    }

    @NonNull
    public static dh a(@NonNull View view) {
        if (view != null) {
            TPBlankView tPBlankView = (TPBlankView) view;
            return new dh(tPBlankView, tPBlankView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static dh c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static dh d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_security_history_empty, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPBlankView getRoot() {
        return this.f81336a;
    }
}
