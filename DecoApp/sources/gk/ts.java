package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ts implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85558a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f85559b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f85560c;

    private ts(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPTextView tPTextView) {
        this.f85558a = constraintLayout;
        this.f85559b = button;
        this.f85560c = tPTextView;
    }

    @NonNull
    public static ts a(@NonNull View view) {
        int i10 = R.id.confirm_btn;
        Button button = (Button) d.a(view, R.id.confirm_btn);
        if (button != null) {
            i10 = R.id.connect_wifi_tv;
            TPTextView tPTextView = (TPTextView) d.a(view, R.id.connect_wifi_tv);
            if (tPTextView != null) {
                return new ts((ConstraintLayout) view, button, tPTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ts c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ts d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_system_connect_to_wifi, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85558a;
    }
}
