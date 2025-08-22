package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ee implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81649a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f81650b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialDivider f81651c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81652d;

    private ee(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull MaterialDivider materialDivider, @NonNull TextView textView) {
        this.f81649a = constraintLayout;
        this.f81650b = button;
        this.f81651c = materialDivider;
        this.f81652d = textView;
    }

    @NonNull
    public static ee a(@NonNull View view) {
        int i10 = R.id.wifi_schedule_btn;
        Button button = (Button) d.a(view, R.id.wifi_schedule_btn);
        if (button != null) {
            i10 = R.id.wifi_schedule_divider;
            MaterialDivider materialDivider = (MaterialDivider) d.a(view, R.id.wifi_schedule_divider);
            if (materialDivider != null) {
                i10 = R.id.wifi_schedule_tv;
                TextView textView = (TextView) d.a(view, R.id.wifi_schedule_tv);
                if (textView != null) {
                    return new ee((ConstraintLayout) view, button, materialDivider, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ee c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ee d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_wifi_schedule, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81649a;
    }
}
