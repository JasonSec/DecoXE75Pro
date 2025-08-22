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

public final class wc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ImmersiveCoordinatorLayout f86148a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ek f86149b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f86150c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f86151d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86152e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImmersiveCoordinatorLayout f86153f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPMaterialToolBar f86154g;

    private wc(@NonNull ImmersiveCoordinatorLayout immersiveCoordinatorLayout, @NonNull ek ekVar, @NonNull Button button, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImmersiveCoordinatorLayout immersiveCoordinatorLayout2, @NonNull TPMaterialToolBar tPMaterialToolBar) {
        this.f86148a = immersiveCoordinatorLayout;
        this.f86149b = ekVar;
        this.f86150c = button;
        this.f86151d = imageView;
        this.f86152e = textView;
        this.f86153f = immersiveCoordinatorLayout2;
        this.f86154g = tPMaterialToolBar;
    }

    @NonNull
    public static wc a(@NonNull View view) {
        int i10 = R.id.manager_tip_layout;
        View a10 = d.a(view, R.id.manager_tip_layout);
        if (a10 != null) {
            ek a11 = ek.a(a10);
            i10 = R.id.network_optimization_guide_btn;
            Button button = (Button) d.a(view, R.id.network_optimization_guide_btn);
            if (button != null) {
                i10 = R.id.network_optimization_guide_iv;
                ImageView imageView = (ImageView) d.a(view, R.id.network_optimization_guide_iv);
                if (imageView != null) {
                    i10 = R.id.network_optimization_guide_tip;
                    TextView textView = (TextView) d.a(view, R.id.network_optimization_guide_tip);
                    if (textView != null) {
                        ImmersiveCoordinatorLayout immersiveCoordinatorLayout = (ImmersiveCoordinatorLayout) view;
                        i10 = R.id.toolbar;
                        TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view, R.id.toolbar);
                        if (tPMaterialToolBar != null) {
                            return new wc(immersiveCoordinatorLayout, a11, button, imageView, textView, immersiveCoordinatorLayout, tPMaterialToolBar);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static wc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static wc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_network_performance_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ImmersiveCoordinatorLayout getRoot() {
        return this.f86148a;
    }
}
