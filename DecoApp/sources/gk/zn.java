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
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class zn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86935a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86936b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f86937c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f86938d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f86939e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f86940f;

    private zn(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextView tPTextView, @NonNull Button button) {
        this.f86935a = constraintLayout;
        this.f86936b = textView;
        this.f86937c = tPTextViewDrawable;
        this.f86938d = tPTextViewDrawable2;
        this.f86939e = tPTextView;
        this.f86940f = button;
    }

    @NonNull
    public static zn a(@NonNull View view) {
        int i10 = R.id.hint_note;
        TextView textView = (TextView) d.a(view, R.id.hint_note);
        if (textView != null) {
            i10 = R.id.hint_one;
            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.hint_one);
            if (tPTextViewDrawable != null) {
                i10 = R.id.hint_two;
                TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.hint_two);
                if (tPTextViewDrawable2 != null) {
                    i10 = R.id.title;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.title);
                    if (tPTextView != null) {
                        i10 = R.id.tv_ok;
                        Button button = (Button) d.a(view, R.id.tv_ok);
                        if (button != null) {
                            return new zn((ConstraintLayout) view, textView, tPTextViewDrawable, tPTextViewDrawable2, tPTextView, button);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static zn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static zn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_create_wifi_failed, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86935a;
    }
}
