package gk;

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

public final class lq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83576a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f83577b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f83578c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f83579d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f83580e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f83581f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextViewDrawable f83582g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextViewDrawable f83583h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f83584i;

    private lq(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextViewDrawable tPTextViewDrawable4, @NonNull TPTextViewDrawable tPTextViewDrawable5, @NonNull TPTextViewDrawable tPTextViewDrawable6, @NonNull TextView textView) {
        this.f83576a = constraintLayout;
        this.f83577b = button;
        this.f83578c = tPTextViewDrawable;
        this.f83579d = tPTextViewDrawable2;
        this.f83580e = tPTextViewDrawable3;
        this.f83581f = tPTextViewDrawable4;
        this.f83582g = tPTextViewDrawable5;
        this.f83583h = tPTextViewDrawable6;
        this.f83584i = textView;
    }

    @NonNull
    public static lq a(@NonNull View view) {
        int i10 = R.id.btn_got_it;
        Button button = (Button) d.a(view, R.id.btn_got_it);
        if (button != null) {
            i10 = R.id.tv_content_1;
            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.tv_content_1);
            if (tPTextViewDrawable != null) {
                i10 = R.id.tv_content_2;
                TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.tv_content_2);
                if (tPTextViewDrawable2 != null) {
                    i10 = R.id.tv_content_3;
                    TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, R.id.tv_content_3);
                    if (tPTextViewDrawable3 != null) {
                        i10 = R.id.tv_content_4;
                        TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view, R.id.tv_content_4);
                        if (tPTextViewDrawable4 != null) {
                            i10 = R.id.tv_content_5;
                            TPTextViewDrawable tPTextViewDrawable5 = (TPTextViewDrawable) d.a(view, R.id.tv_content_5);
                            if (tPTextViewDrawable5 != null) {
                                i10 = R.id.tv_content_6;
                                TPTextViewDrawable tPTextViewDrawable6 = (TPTextViewDrawable) d.a(view, R.id.tv_content_6);
                                if (tPTextViewDrawable6 != null) {
                                    i10 = R.id.tv_title;
                                    TextView textView = (TextView) d.a(view, R.id.tv_title);
                                    if (textView != null) {
                                        return new lq((ConstraintLayout) view, button, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPTextViewDrawable4, tPTextViewDrawable5, tPTextViewDrawable6, textView);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static lq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static lq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_mesh_re_onboarding_wifi_interfer, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83576a;
    }
}
