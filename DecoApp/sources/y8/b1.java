package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.divider.MaterialDivider;
import t1.c;
import t1.d;

public final class b1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52747a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f52748b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52749c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialDivider f52750d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f52751e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52752f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f52753g;

    private b1(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull MaterialDivider materialDivider, @NonNull ImageView imageView2, @NonNull TextView textView2, @NonNull Button button) {
        this.f52747a = constraintLayout;
        this.f52748b = imageView;
        this.f52749c = textView;
        this.f52750d = materialDivider;
        this.f52751e = imageView2;
        this.f52752f = textView2;
        this.f52753g = button;
    }

    @NonNull
    public static b1 a(@NonNull View view) {
        int i10 = c.d.device_icon;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.d.device_name;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.d.divider;
                MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
                if (materialDivider != null) {
                    i10 = c.d.edit_icon;
                    ImageView imageView2 = (ImageView) d.a(view, i10);
                    if (imageView2 != null) {
                        i10 = c.d.space_name;
                        TextView textView2 = (TextView) d.a(view, i10);
                        if (textView2 != null) {
                            i10 = c.d.test_btn;
                            Button button = (Button) d.a(view, i10);
                            if (button != null) {
                                return new b1((ConstraintLayout) view, imageView, textView, materialDivider, imageView2, textView2, button);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_item_iot_device_tss_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52747a;
    }
}
