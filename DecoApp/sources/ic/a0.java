package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class a0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66227a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f66228b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialDivider f66229c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f66230d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f66231e;

    private a0(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull MaterialDivider materialDivider, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.f66227a = constraintLayout;
        this.f66228b = button;
        this.f66229c = materialDivider;
        this.f66230d = imageView;
        this.f66231e = textView;
    }

    @NonNull
    public static a0 a(@NonNull View view) {
        int i10 = c.i.btn_detect;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.i.divider;
            MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
            if (materialDivider != null) {
                i10 = c.i.illustration_iv;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.i.tip2;
                    TextView textView = (TextView) d.a(view, i10);
                    if (textView != null) {
                        return new a0((ConstraintLayout) view, button, materialDivider, imageView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_fragment_camera_detect_manually_introduction, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66227a;
    }
}
