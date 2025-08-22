package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class qb implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84708a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextViewDrawable f84709b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f84710c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f84711d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPUnderlineButton f84712e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f84713f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextViewDrawable f84714g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f84715h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Button f84716i;

    private qb(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull Button button, @NonNull TPTextViewDrawable tPTextViewDrawable4, @NonNull g gVar, @NonNull Button button2) {
        this.f84708a = constraintLayout;
        this.f84709b = tPTextViewDrawable;
        this.f84710c = tPTextViewDrawable2;
        this.f84711d = tPTextViewDrawable3;
        this.f84712e = tPUnderlineButton;
        this.f84713f = button;
        this.f84714g = tPTextViewDrawable4;
        this.f84715h = gVar;
        this.f84716i = button2;
    }

    @NonNull
    public static qb a(@NonNull View view) {
        int i10 = R.id.help_tips_first;
        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.help_tips_first);
        if (tPTextViewDrawable != null) {
            i10 = R.id.help_tips_second;
            TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.help_tips_second);
            if (tPTextViewDrawable2 != null) {
                i10 = R.id.help_tips_third;
                TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, R.id.help_tips_third);
                if (tPTextViewDrawable3 != null) {
                    i10 = R.id.link_text_button;
                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.link_text_button);
                    if (tPUnderlineButton != null) {
                        i10 = R.id.setup_via_ble_btn;
                        Button button = (Button) d.a(view, R.id.setup_via_ble_btn);
                        if (button != null) {
                            i10 = R.id.title_text_view;
                            TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view, R.id.title_text_view);
                            if (tPTextViewDrawable4 != null) {
                                i10 = R.id.toolbar;
                                View a10 = d.a(view, R.id.toolbar);
                                if (a10 != null) {
                                    g a11 = g.a(a10);
                                    i10 = R.id.try_again_btn;
                                    Button button2 = (Button) d.a(view, R.id.try_again_btn);
                                    if (button2 != null) {
                                        return new qb((ConstraintLayout) view, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPUnderlineButton, button, tPTextViewDrawable4, a11, button2);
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
    public static qb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static qb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_onboarding_show_ble, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84708a;
    }
}
