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

public final class sm implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85311a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f85312b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85313c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85314d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85315e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f85316f;

    private sm(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull Button button) {
        this.f85311a = constraintLayout;
        this.f85312b = textView;
        this.f85313c = textView2;
        this.f85314d = textView3;
        this.f85315e = textView4;
        this.f85316f = button;
    }

    @NonNull
    public static sm a(@NonNull View view) {
        int i10 = R.id.camera_security_note;
        TextView textView = (TextView) d.a(view, R.id.camera_security_note);
        if (textView != null) {
            i10 = R.id.camera_security_tip1;
            TextView textView2 = (TextView) d.a(view, R.id.camera_security_tip1);
            if (textView2 != null) {
                i10 = R.id.camera_security_tip2;
                TextView textView3 = (TextView) d.a(view, R.id.camera_security_tip2);
                if (textView3 != null) {
                    i10 = R.id.camera_security_title;
                    TextView textView4 = (TextView) d.a(view, R.id.camera_security_title);
                    if (textView4 != null) {
                        i10 = R.id.done_btn;
                        Button button = (Button) d.a(view, R.id.done_btn);
                        if (button != null) {
                            return new sm((ConstraintLayout) view, textView, textView2, textView3, textView4, button);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static sm c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static sm d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_camera_security_help, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85311a;
    }
}
