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

public final class zc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86893a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final e8 f86894b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86895c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPWaveBallProgressIndicator f86896d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86897e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f86898f;

    private zc(@NonNull ConstraintLayout constraintLayout, @NonNull e8 e8Var, @NonNull TextView textView, @NonNull TPWaveBallProgressIndicator tPWaveBallProgressIndicator, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f86893a = constraintLayout;
        this.f86894b = e8Var;
        this.f86895c = textView;
        this.f86896d = tPWaveBallProgressIndicator;
        this.f86897e = textView2;
        this.f86898f = textView3;
    }

    @NonNull
    public static zc a(@NonNull View view) {
        int i10 = R.id.network_top_bar;
        View a10 = d.a(view, R.id.network_top_bar);
        if (a10 != null) {
            e8 a11 = e8.a(a10);
            i10 = R.id.reboot_note_tv;
            TextView textView = (TextView) d.a(view, R.id.reboot_note_tv);
            if (textView != null) {
                i10 = R.id.reboot_progress;
                TPWaveBallProgressIndicator tPWaveBallProgressIndicator = (TPWaveBallProgressIndicator) d.a(view, R.id.reboot_progress);
                if (tPWaveBallProgressIndicator != null) {
                    i10 = R.id.reboot_tip_tv;
                    TextView textView2 = (TextView) d.a(view, R.id.reboot_tip_tv);
                    if (textView2 != null) {
                        i10 = R.id.set_wan_tv;
                        TextView textView3 = (TextView) d.a(view, R.id.set_wan_tv);
                        if (textView3 != null) {
                            return new zc((ConstraintLayout) view, a11, textView, tPWaveBallProgressIndicator, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static zc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static zc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_network_reboot, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86893a;
    }
}
