package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class gc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82091a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f82092b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82093c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f82094d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f82095e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f82096f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextViewDrawable f82097g;

    private gc(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextViewDrawable tPTextViewDrawable4) {
        this.f82091a = constraintLayout;
        this.f82092b = textView;
        this.f82093c = textView2;
        this.f82094d = tPTextViewDrawable;
        this.f82095e = tPTextViewDrawable2;
        this.f82096f = tPTextViewDrawable3;
        this.f82097g = tPTextViewDrawable4;
    }

    @NonNull
    public static gc a(@NonNull View view) {
        int i10 = R.id.contact_us_tv;
        TextView textView = (TextView) d.a(view, R.id.contact_us_tv);
        if (textView != null) {
            i10 = R.id.first_note_tv;
            TextView textView2 = (TextView) d.a(view, R.id.first_note_tv);
            if (textView2 != null) {
                i10 = R.id.fourth_note_tv;
                TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.fourth_note_tv);
                if (tPTextViewDrawable != null) {
                    i10 = R.id.second_note_tv;
                    TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.second_note_tv);
                    if (tPTextViewDrawable2 != null) {
                        i10 = R.id.third_note_tv;
                        TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, R.id.third_note_tv);
                        if (tPTextViewDrawable3 != null) {
                            i10 = R.id.title_tv;
                            TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view, R.id.title_tv);
                            if (tPTextViewDrawable4 != null) {
                                return new gc((ConstraintLayout) view, textView, textView2, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPTextViewDrawable4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static gc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static gc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_signal_plc_first, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82091a;
    }
}
