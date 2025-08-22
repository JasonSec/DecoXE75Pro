package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.design.divider.MaterialDivider;
import t1.c;
import t1.d;

public final class a1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52705a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPCheckbox f52706b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f52707c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52708d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52709e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52710f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final MaterialDivider f52711g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final LinearLayout f52712h;

    private a1(@NonNull ConstraintLayout constraintLayout, @NonNull TPCheckbox tPCheckbox, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull MaterialDivider materialDivider, @NonNull LinearLayout linearLayout) {
        this.f52705a = constraintLayout;
        this.f52706b = tPCheckbox;
        this.f52707c = imageView;
        this.f52708d = textView;
        this.f52709e = textView2;
        this.f52710f = textView3;
        this.f52711g = materialDivider;
        this.f52712h = linearLayout;
    }

    @NonNull
    public static a1 a(@NonNull View view) {
        int i10 = c.d.client_checkbox;
        TPCheckbox tPCheckbox = (TPCheckbox) d.a(view, i10);
        if (tPCheckbox != null) {
            i10 = c.d.client_icon;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.d.client_mac;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.d.client_name;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.d.client_test_button;
                        TextView textView3 = (TextView) d.a(view, i10);
                        if (textView3 != null) {
                            i10 = c.d.divider;
                            MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
                            if (materialDivider != null) {
                                i10 = c.d.iot_device_test_ll;
                                LinearLayout linearLayout = (LinearLayout) d.a(view, i10);
                                if (linearLayout != null) {
                                    return new a1((ConstraintLayout) view, tPCheckbox, imageView, textView, textView2, textView3, materialDivider, linearLayout);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_item_iot_device_found, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52705a;
    }
}
