package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.widget.ImmersiveCoordinatorLayout;
import t1.c;
import t1.d;

public final class xc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ImmersiveCoordinatorLayout f86413a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f86414b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f86415c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86416d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPMaterialToolBar f86417e;

    private xc(@NonNull ImmersiveCoordinatorLayout immersiveCoordinatorLayout, @NonNull Button button, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPMaterialToolBar tPMaterialToolBar) {
        this.f86413a = immersiveCoordinatorLayout;
        this.f86414b = button;
        this.f86415c = imageView;
        this.f86416d = textView;
        this.f86417e = tPMaterialToolBar;
    }

    @NonNull
    public static xc a(@NonNull View view) {
        int i10 = R.id.network_optimize_btn;
        Button button = (Button) d.a(view, R.id.network_optimize_btn);
        if (button != null) {
            i10 = R.id.network_optimize_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.network_optimize_iv);
            if (imageView != null) {
                i10 = R.id.network_optimize_tip;
                TextView textView = (TextView) d.a(view, R.id.network_optimize_tip);
                if (textView != null) {
                    i10 = R.id.toolbar;
                    TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view, R.id.toolbar);
                    if (tPMaterialToolBar != null) {
                        return new xc((ImmersiveCoordinatorLayout) view, button, imageView, textView, tPMaterialToolBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static xc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static xc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_network_performance_optimize, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ImmersiveCoordinatorLayout getRoot() {
        return this.f86413a;
    }
}
