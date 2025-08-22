package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class f9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81842a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f81843b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81844c;

    private f9(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView) {
        this.f81842a = constraintLayout;
        this.f81843b = button;
        this.f81844c = textView;
    }

    @NonNull
    public static f9 a(@NonNull View view) {
        int i10 = R.id.speed_diagnose_btn;
        Button button = (Button) d.a(view, R.id.speed_diagnose_btn);
        if (button != null) {
            i10 = R.id.speed_diagnose_tv;
            TextView textView = (TextView) d.a(view, R.id.speed_diagnose_tv);
            if (textView != null) {
                return new f9((ConstraintLayout) view, button, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_device_diagnose, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81842a;
    }
}
