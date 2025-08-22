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

public final class mo implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83780a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f83781b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83782c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83783d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83784e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f83785f;

    private mo(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f83780a = constraintLayout;
        this.f83781b = button;
        this.f83782c = textView;
        this.f83783d = textView2;
        this.f83784e = textView3;
        this.f83785f = textView4;
    }

    @NonNull
    public static mo a(@NonNull View view) {
        int i10 = R.id.got_button;
        Button button = (Button) d.a(view, R.id.got_button);
        if (button != null) {
            i10 = R.id.guide_tip1;
            TextView textView = (TextView) d.a(view, R.id.guide_tip1);
            if (textView != null) {
                i10 = R.id.guide_tip2;
                TextView textView2 = (TextView) d.a(view, R.id.guide_tip2);
                if (textView2 != null) {
                    i10 = R.id.guide_tip3;
                    TextView textView3 = (TextView) d.a(view, R.id.guide_tip3);
                    if (textView3 != null) {
                        i10 = R.id.guide_title;
                        TextView textView4 = (TextView) d.a(view, R.id.guide_title);
                        if (textView4 != null) {
                            return new mo((ConstraintLayout) view, button, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static mo c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static mo d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_easy_mesh_agent_working_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83780a;
    }
}
