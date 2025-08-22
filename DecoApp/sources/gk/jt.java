package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class jt implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83057a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f83058b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f83059c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83060d;

    private jt(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView) {
        this.f83057a = constraintLayout;
        this.f83058b = tPTextField;
        this.f83059c = tPConstraintCardView;
        this.f83060d = textView;
    }

    @NonNull
    public static jt a(@NonNull View view) {
        int i10 = R.id.voice_setting_edit;
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.voice_setting_edit);
        if (tPTextField != null) {
            i10 = R.id.voice_setting_edit_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.voice_setting_edit_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.voice_setting_title_illusion_tv;
                TextView textView = (TextView) d.a(view, R.id.voice_setting_title_illusion_tv);
                if (textView != null) {
                    return new jt((ConstraintLayout) view, tPTextField, tPConstraintCardView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static jt c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static jt d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_voice_setting_input, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83057a;
    }
}
