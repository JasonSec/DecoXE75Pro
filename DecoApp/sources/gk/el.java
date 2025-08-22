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

public final class el implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81673a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f81674b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81675c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81676d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f81677e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f81678f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f81679g;

    private el(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull Button button2, @NonNull TextView textView3) {
        this.f81673a = constraintLayout;
        this.f81674b = button;
        this.f81675c = textView;
        this.f81676d = textView2;
        this.f81677e = tPTextView;
        this.f81678f = button2;
        this.f81679g = textView3;
    }

    @NonNull
    public static el a(@NonNull View view) {
        int i10 = R.id.got_it_btn;
        Button button = (Button) d.a(view, R.id.got_it_btn);
        if (button != null) {
            i10 = R.id.note_tip;
            TextView textView = (TextView) d.a(view, R.id.note_tip);
            if (textView != null) {
                i10 = R.id.online_time_tip;
                TextView textView2 = (TextView) d.a(view, R.id.online_time_tip);
                if (textView2 != null) {
                    i10 = R.id.online_title;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.online_title);
                    if (tPTextView != null) {
                        i10 = R.id.reboot_btn;
                        Button button2 = (Button) d.a(view, R.id.reboot_btn);
                        if (button2 != null) {
                            i10 = R.id.runtime_tip;
                            TextView textView3 = (TextView) d.a(view, R.id.runtime_tip);
                            if (textView3 != null) {
                                return new el((ConstraintLayout) view, button, textView, textView2, tPTextView, button2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static el c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static el d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_runtime_introduce, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81673a;
    }
}
