package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import t1.c;
import t1.d;

public final class d2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52826a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f52827b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52828c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52829d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f52830e;

    private d2(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull Button button) {
        this.f52826a = constraintLayout;
        this.f52827b = textView;
        this.f52828c = textView2;
        this.f52829d = textView3;
        this.f52830e = button;
    }

    @NonNull
    public static d2 a(@NonNull View view) {
        int i10 = c.d.content_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.d.sub_content_tv;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                i10 = c.d.title;
                TextView textView3 = (TextView) d.a(view, i10);
                if (textView3 != null) {
                    i10 = c.d.tv_ok;
                    Button button = (Button) d.a(view, i10);
                    if (button != null) {
                        return new d2((ConstraintLayout) view, textView, textView2, textView3, button);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static d2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_sheet_deco_network_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52826a;
    }
}
