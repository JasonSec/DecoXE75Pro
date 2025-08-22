package ic;

import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class b implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66248a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f66249b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f66250c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextureView f66251d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f66252e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPMaterialToolBar f66253f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f66254g;

    private b(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextureView textureView, @NonNull ImageView imageView2, @NonNull TPMaterialToolBar tPMaterialToolBar, @NonNull ImageView imageView3) {
        this.f66248a = constraintLayout;
        this.f66249b = textView;
        this.f66250c = imageView;
        this.f66251d = textureView;
        this.f66252e = imageView2;
        this.f66253f = tPMaterialToolBar;
        this.f66254g = imageView3;
    }

    @NonNull
    public static b a(@NonNull View view) {
        int i10 = c.i.infrared_camera_help_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.i.infrared_camera_scan_iv;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.i.infrared_camera_texture_view;
                TextureView textureView = (TextureView) d.a(view, i10);
                if (textureView != null) {
                    i10 = c.i.iv_warning_point;
                    ImageView imageView2 = (ImageView) d.a(view, i10);
                    if (imageView2 != null) {
                        i10 = c.i.toolbar;
                        TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view, i10);
                        if (tPMaterialToolBar != null) {
                            i10 = c.i.warn_iv;
                            ImageView imageView3 = (ImageView) d.a(view, i10);
                            if (imageView3 != null) {
                                return new b((ConstraintLayout) view, textView, imageView, textureView, imageView2, tPMaterialToolBar, imageView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_activity_camera_detect, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66248a;
    }
}
