package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButton;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class n1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66588a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f66589b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialButton f66590c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f66591d;

    private n1(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull MaterialButton materialButton, @NonNull TextView textView) {
        this.f66588a = constraintLayout;
        this.f66589b = imageView;
        this.f66590c = materialButton;
        this.f66591d = textView;
    }

    @NonNull
    public static n1 a(@NonNull View view) {
        int i10 = c.i.iv_tips;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.i.tv_detect;
            MaterialButton materialButton = (MaterialButton) d.a(view, i10);
            if (materialButton != null) {
                i10 = c.i.tv_tips;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    return new n1((ConstraintLayout) view, imageView, materialButton, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_layout_network_scanner_camera_found, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66588a;
    }
}
