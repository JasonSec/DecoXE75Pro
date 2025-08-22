package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.indicator.TPWaveBallProgressIndicator;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class rj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85030a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f85031b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPWaveBallProgressIndicator f85032c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85033d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85034e;

    private rj(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPWaveBallProgressIndicator tPWaveBallProgressIndicator, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f85030a = constraintLayout;
        this.f85031b = button;
        this.f85032c = tPWaveBallProgressIndicator;
        this.f85033d = textView;
        this.f85034e = textView2;
    }

    @NonNull
    public static rj a(@NonNull View view) {
        int i10 = R.id.btn_bottom_retry;
        Button button = (Button) d.a(view, R.id.btn_bottom_retry);
        if (button != null) {
            i10 = R.id.download_progress;
            TPWaveBallProgressIndicator tPWaveBallProgressIndicator = (TPWaveBallProgressIndicator) d.a(view, R.id.download_progress);
            if (tPWaveBallProgressIndicator != null) {
                i10 = R.id.tv_download;
                TextView textView = (TextView) d.a(view, R.id.tv_download);
                if (textView != null) {
                    i10 = R.id.tv_downloading_title;
                    TextView textView2 = (TextView) d.a(view, R.id.tv_downloading_title);
                    if (textView2 != null) {
                        return new rj((ConstraintLayout) view, button, tPWaveBallProgressIndicator, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static rj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static rj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_firmware_update, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85030a;
    }
}
