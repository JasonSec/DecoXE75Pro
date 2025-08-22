package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.qos.dpi.c;
import t1.c;
import t1.d;

public final class n0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48568a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f48569b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f48570c;

    private n0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f48568a = constraintLayout;
        this.f48569b = textView;
        this.f48570c = textView2;
    }

    @NonNull
    public static n0 a(@NonNull View view) {
        int i10 = c.C0337c.content_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.C0337c.title_tv;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                return new n0((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.sheet_qos_help, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48568a;
    }
}
