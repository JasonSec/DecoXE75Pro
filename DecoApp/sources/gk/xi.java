package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class xi implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86445a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86446b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86447c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f86448d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86449e;

    private xi(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView3) {
        this.f86445a = constraintLayout;
        this.f86446b = textView;
        this.f86447c = textView2;
        this.f86448d = constraintLayout2;
        this.f86449e = textView3;
    }

    @NonNull
    public static xi a(@NonNull View view) {
        int i10 = R.id.flow_date_tv;
        TextView textView = (TextView) d.a(view, R.id.flow_date_tv);
        if (textView != null) {
            i10 = R.id.flow_detail_tv;
            TextView textView2 = (TextView) d.a(view, R.id.flow_detail_tv);
            if (textView2 != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i10 = R.id.uploaded_tv;
                TextView textView3 = (TextView) d.a(view, R.id.uploaded_tv);
                if (textView3 != null) {
                    return new xi(constraintLayout, textView, textView2, constraintLayout, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static xi c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static xi d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_camera_security_mark_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86445a;
    }
}
