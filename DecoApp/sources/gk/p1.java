package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.indicator.TPWaveBallProgressIndicator;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class p1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84323a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f84324b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPWaveBallProgressIndicator f84325c;

    private p1(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPWaveBallProgressIndicator tPWaveBallProgressIndicator) {
        this.f84323a = constraintLayout;
        this.f84324b = textView;
        this.f84325c = tPWaveBallProgressIndicator;
    }

    @NonNull
    public static p1 a(@NonNull View view) {
        int i10 = R.id.reboot_note_tv;
        TextView textView = (TextView) d.a(view, R.id.reboot_note_tv);
        if (textView != null) {
            i10 = R.id.reboot_progress;
            TPWaveBallProgressIndicator tPWaveBallProgressIndicator = (TPWaveBallProgressIndicator) d.a(view, R.id.reboot_progress);
            if (tPWaveBallProgressIndicator != null) {
                return new p1((ConstraintLayout) view, textView, tPWaveBallProgressIndicator);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_combo_port_reboot, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84323a;
    }
}
