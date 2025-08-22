package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.text.TPTextViewDrawable;
import t1.c;
import t1.d;

public final class k2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f53014a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextViewDrawable f53015b;

    private k2(@NonNull LinearLayout linearLayout, @NonNull TPTextViewDrawable tPTextViewDrawable) {
        this.f53014a = linearLayout;
        this.f53015b = tPTextViewDrawable;
    }

    @NonNull
    public static k2 a(@NonNull View view) {
        int i10 = c.d.tips_tvd;
        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, i10);
        if (tPTextViewDrawable != null) {
            return new k2((LinearLayout) view, tPTextViewDrawable);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_view_stub_need_update_tapo_firmware_fail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f53014a;
    }
}
