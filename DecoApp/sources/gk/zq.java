package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class zq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86945a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f86946b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86947c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f86948d;

    private zq(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f86945a = constraintLayout;
        this.f86946b = button;
        this.f86947c = textView;
        this.f86948d = tPTextView;
    }

    @NonNull
    public static zq a(@NonNull View view) {
        int i10 = R.id.mode_tip_action_btn;
        Button button = (Button) d.a(view, R.id.mode_tip_action_btn);
        if (button != null) {
            i10 = R.id.mode_tip_message_tv;
            TextView textView = (TextView) d.a(view, R.id.mode_tip_message_tv);
            if (textView != null) {
                i10 = R.id.mode_tip_title_tv;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.mode_tip_title_tv);
                if (tPTextView != null) {
                    return new zq((ConstraintLayout) view, button, textView, tPTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static zq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static zq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_onboarding_mode_tip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86945a;
    }
}
