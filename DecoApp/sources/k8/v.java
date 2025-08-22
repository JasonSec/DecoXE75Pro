package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.blank.TPBlankView;
import t1.c;

public final class v implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPBlankView f48605a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f48606b;

    private v(@NonNull TPBlankView tPBlankView, @NonNull TPBlankView tPBlankView2) {
        this.f48605a = tPBlankView;
        this.f48606b = tPBlankView2;
    }

    @NonNull
    public static v a(@NonNull View view) {
        if (view != null) {
            TPBlankView tPBlankView = (TPBlankView) view;
            return new v(tPBlankView, tPBlankView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static v c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.item_blank_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPBlankView getRoot() {
        return this.f48605a;
    }
}
