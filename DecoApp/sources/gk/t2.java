package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class t2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f85412a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FrameLayout f85413b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f85414c;

    private t2(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull TPBlankView tPBlankView) {
        this.f85412a = frameLayout;
        this.f85413b = frameLayout2;
        this.f85414c = tPBlankView;
    }

    @NonNull
    public static t2 a(@NonNull View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.loading_blank);
        if (tPBlankView != null) {
            return new t2(frameLayout, frameLayout, tPBlankView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.loading_blank)));
    }

    @NonNull
    public static t2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_dsl_wan_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FrameLayout getRoot() {
        return this.f85412a;
    }
}
