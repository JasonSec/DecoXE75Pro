package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class p9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84394a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextView f84395b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f84396c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final NestedScrollView f84397d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final PAGView f84398e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final LinearLayout f84399f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f84400g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f84401h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ConstraintLayout f84402i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Button f84403j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f84404k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final g f84405l;

    private p9(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextView tPTextView, @NonNull Button button, @NonNull NestedScrollView nestedScrollView, @NonNull PAGView pAGView, @NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TPTextView tPTextView2, @NonNull ConstraintLayout constraintLayout2, @NonNull Button button2, @NonNull ImageView imageView, @NonNull g gVar) {
        this.f84394a = constraintLayout;
        this.f84395b = tPTextView;
        this.f84396c = button;
        this.f84397d = nestedScrollView;
        this.f84398e = pAGView;
        this.f84399f = linearLayout;
        this.f84400g = textView;
        this.f84401h = tPTextView2;
        this.f84402i = constraintLayout2;
        this.f84403j = button2;
        this.f84404k = imageView;
        this.f84405l = gVar;
    }

    @NonNull
    public static p9 a(@NonNull View view) {
        int i10 = R.id.bottom_tip;
        TPTextView tPTextView = (TPTextView) d.a(view, R.id.bottom_tip);
        if (tPTextView != null) {
            i10 = R.id.finish_button;
            Button button = (Button) d.a(view, R.id.finish_button);
            if (button != null) {
                i10 = R.id.loading_group;
                NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, R.id.loading_group);
                if (nestedScrollView != null) {
                    i10 = R.id.pag_view;
                    PAGView pAGView = (PAGView) d.a(view, R.id.pag_view);
                    if (pAGView != null) {
                        i10 = R.id.result_lv;
                        LinearLayout linearLayout = (LinearLayout) d.a(view, R.id.result_lv);
                        if (linearLayout != null) {
                            i10 = R.id.result_note;
                            TextView textView = (TextView) d.a(view, R.id.result_note);
                            if (textView != null) {
                                i10 = R.id.result_title;
                                TPTextView tPTextView2 = (TPTextView) d.a(view, R.id.result_title);
                                if (tPTextView2 != null) {
                                    i10 = R.id.result_view;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, R.id.result_view);
                                    if (constraintLayout != null) {
                                        i10 = R.id.setup_later_btn;
                                        Button button2 = (Button) d.a(view, R.id.setup_later_btn);
                                        if (button2 != null) {
                                            i10 = R.id.status_iv;
                                            ImageView imageView = (ImageView) d.a(view, R.id.status_iv);
                                            if (imageView != null) {
                                                i10 = R.id.toolbar;
                                                View a10 = d.a(view, R.id.toolbar);
                                                if (a10 != null) {
                                                    return new p9((ConstraintLayout) view, tPTextView, button, nestedScrollView, pAGView, linearLayout, textView, tPTextView2, constraintLayout, button2, imageView, g.a(a10));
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_easy_mesh_alias_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84394a;
    }
}
