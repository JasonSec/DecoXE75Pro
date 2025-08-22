package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class pc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84420a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f84421b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f84422c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f84423d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f84424e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f84425f;

    private pc(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull ImageView imageView, @NonNull g gVar, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f84420a = constraintLayout;
        this.f84421b = button;
        this.f84422c = imageView;
        this.f84423d = gVar;
        this.f84424e = textView;
        this.f84425f = tPTextView;
    }

    @NonNull
    public static pc a(@NonNull View view) {
        int i10 = R.id.next_btn;
        Button button = (Button) d.a(view, R.id.next_btn);
        if (button != null) {
            i10 = R.id.sync_guide_iv_deco;
            ImageView imageView = (ImageView) d.a(view, R.id.sync_guide_iv_deco);
            if (imageView != null) {
                i10 = R.id.toolbar;
                View a10 = d.a(view, R.id.toolbar);
                if (a10 != null) {
                    g a11 = g.a(a10);
                    i10 = R.id.unplug_guide_tip;
                    TextView textView = (TextView) d.a(view, R.id.unplug_guide_tip);
                    if (textView != null) {
                        i10 = R.id.unplug_guide_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.unplug_guide_title);
                        if (tPTextView != null) {
                            return new pc((ConstraintLayout) view, button, imageView, a11, textView, tPTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static pc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static pc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_unplug_router, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84420a;
    }
}
