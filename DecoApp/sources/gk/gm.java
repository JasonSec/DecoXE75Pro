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

public final class gm implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82194a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f82195b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82196c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82197d;

    private gm(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f82194a = constraintLayout;
        this.f82195b = button;
        this.f82196c = textView;
        this.f82197d = textView2;
    }

    @NonNull
    public static gm a(@NonNull View view) {
        int i10 = R.id.ca_outdoor_button;
        Button button = (Button) d.a(view, R.id.ca_outdoor_button);
        if (button != null) {
            i10 = R.id.ca_outdoor_content;
            TextView textView = (TextView) d.a(view, R.id.ca_outdoor_content);
            if (textView != null) {
                i10 = R.id.ca_outdoor_title;
                TextView textView2 = (TextView) d.a(view, R.id.ca_outdoor_title);
                if (textView2 != null) {
                    return new gm((ConstraintLayout) view, button, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static gm c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static gm d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_bandwidth_switch_down_ca, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82194a;
    }
}
