package i8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.divider.MaterialDivider;
import t1.c;
import t1.d;

public final class n implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48102a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f48103b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f48104c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialDivider f48105d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f48106e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f48107f;

    private n(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull MaterialDivider materialDivider, @NonNull TextView textView2, @NonNull ImageView imageView2) {
        this.f48102a = constraintLayout;
        this.f48103b = imageView;
        this.f48104c = textView;
        this.f48105d = materialDivider;
        this.f48106e = textView2;
        this.f48107f = imageView2;
    }

    @NonNull
    public static n a(@NonNull View view) {
        int i10 = c.C0331c.end_icon;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.C0331c.item_content;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0331c.item_divider;
                MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
                if (materialDivider != null) {
                    i10 = c.C0331c.item_title;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.C0331c.start_icon;
                        ImageView imageView2 = (ImageView) d.a(view, i10);
                        if (imageView2 != null) {
                            return new n((ConstraintLayout) view, imageView, textView, materialDivider, textView2, imageView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.item_system_manage, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48102a;
    }
}
