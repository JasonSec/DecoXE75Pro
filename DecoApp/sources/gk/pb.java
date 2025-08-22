package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class pb implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84415a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f84416b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f84417c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f84418d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f84419e;

    private pb(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull g gVar, @NonNull Button button) {
        this.f84415a = constraintLayout;
        this.f84416b = textView;
        this.f84417c = tPTextViewDrawable;
        this.f84418d = gVar;
        this.f84419e = button;
    }

    @NonNull
    public static pb a(@NonNull View view) {
        int i10 = R.id.help_tips_first;
        TextView textView = (TextView) d.a(view, R.id.help_tips_first);
        if (textView != null) {
            i10 = R.id.title_text;
            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.title_text);
            if (tPTextViewDrawable != null) {
                i10 = R.id.toolbar;
                View a10 = d.a(view, R.id.toolbar);
                if (a10 != null) {
                    g a11 = g.a(a10);
                    i10 = R.id.try_again_btn;
                    Button button = (Button) d.a(view, R.id.try_again_btn);
                    if (button != null) {
                        return new pb((ConstraintLayout) view, textView, tPTextViewDrawable, a11, button);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static pb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static pb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_onboarding_old_firmware, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84415a;
    }
}
