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
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class qa implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84697a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f84698b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f84699c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f84700d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f84701e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f84702f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f84703g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f84704h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final PAGView f84705i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPUnderlineButton f84706j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final g f84707k;

    private qa(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull Button button, @NonNull TPTextView tPTextView, @NonNull PAGView pAGView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull g gVar) {
        this.f84697a = constraintLayout;
        this.f84698b = imageView;
        this.f84699c = textView;
        this.f84700d = textView2;
        this.f84701e = textView3;
        this.f84702f = textView4;
        this.f84703g = button;
        this.f84704h = tPTextView;
        this.f84705i = pAGView;
        this.f84706j = tPUnderlineButton;
        this.f84707k = gVar;
    }

    @NonNull
    public static qa a(@NonNull View view) {
        int i10 = R.id.all_set_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.all_set_iv);
        if (imageView != null) {
            i10 = R.id.all_set_tip;
            TextView textView = (TextView) d.a(view, R.id.all_set_tip);
            if (textView != null) {
                i10 = R.id.auto_mesh_guide_tv;
                TextView textView2 = (TextView) d.a(view, R.id.auto_mesh_guide_tv);
                if (textView2 != null) {
                    i10 = R.id.avira_tip;
                    TextView textView3 = (TextView) d.a(view, R.id.avira_tip);
                    if (textView3 != null) {
                        i10 = R.id.backup_restore_tip;
                        TextView textView4 = (TextView) d.a(view, R.id.backup_restore_tip);
                        if (textView4 != null) {
                            i10 = R.id.btn_done;
                            Button button = (Button) d.a(view, R.id.btn_done);
                            if (button != null) {
                                i10 = R.id.onboarding_success_title;
                                TPTextView tPTextView = (TPTextView) d.a(view, R.id.onboarding_success_title);
                                if (tPTextView != null) {
                                    i10 = R.id.pag_view;
                                    PAGView pAGView = (PAGView) d.a(view, R.id.pag_view);
                                    if (pAGView != null) {
                                        i10 = R.id.placement_guide_link;
                                        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.placement_guide_link);
                                        if (tPUnderlineButton != null) {
                                            i10 = R.id.toolbar;
                                            View a10 = d.a(view, R.id.toolbar);
                                            if (a10 != null) {
                                                return new qa((ConstraintLayout) view, imageView, textView, textView2, textView3, textView4, button, tPTextView, pAGView, tPUnderlineButton, g.a(a10));
                                            }
                                        }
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
    public static qa c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static qa d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_auto_mesh_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84697a;
    }
}
