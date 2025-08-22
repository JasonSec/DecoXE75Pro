package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.indicator.TPWaveBallProgressIndicator;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ga implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82077a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f82078b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82079c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82080d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82081e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPWaveBallProgressIndicator f82082f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f82083g;

    private ga(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPWaveBallProgressIndicator tPWaveBallProgressIndicator, @NonNull TPTextView tPTextView) {
        this.f82077a = constraintLayout;
        this.f82078b = imageView;
        this.f82079c = textView;
        this.f82080d = textView2;
        this.f82081e = textView3;
        this.f82082f = tPWaveBallProgressIndicator;
        this.f82083g = tPTextView;
    }

    @NonNull
    public static ga a(@NonNull View view) {
        int i10 = R.id.close_btn;
        ImageView imageView = (ImageView) d.a(view, R.id.close_btn);
        if (imageView != null) {
            i10 = R.id.m6_device_home_care_tip;
            TextView textView = (TextView) d.a(view, R.id.m6_device_home_care_tip);
            if (textView != null) {
                i10 = R.id.reboot_note_center_tv;
                TextView textView2 = (TextView) d.a(view, R.id.reboot_note_center_tv);
                if (textView2 != null) {
                    i10 = R.id.reboot_note_tv;
                    TextView textView3 = (TextView) d.a(view, R.id.reboot_note_tv);
                    if (textView3 != null) {
                        i10 = R.id.reboot_progress;
                        TPWaveBallProgressIndicator tPWaveBallProgressIndicator = (TPWaveBallProgressIndicator) d.a(view, R.id.reboot_progress);
                        if (tPWaveBallProgressIndicator != null) {
                            i10 = R.id.reboot_title_tv;
                            TPTextView tPTextView = (TPTextView) d.a(view, R.id.reboot_title_tv);
                            if (tPTextView != null) {
                                return new ga((ConstraintLayout) view, imageView, textView, textView2, textView3, tPWaveBallProgressIndicator, tPTextView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ga c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ga d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_ap_onboarding_ap_reboot, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82077a;
    }
}
