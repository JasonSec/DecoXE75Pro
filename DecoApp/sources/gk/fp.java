package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class fp implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f81932a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Group f81933b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f81934c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f81935d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f81936e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f81937f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f81938g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f81939h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f81940i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f81941j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final PAGView f81942k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Button f81943l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f81944m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f81945n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final Group f81946o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f81947p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final ConstraintLayout f81948q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final ConstraintLayout f81949r;

    private fp(@NonNull NestedScrollView nestedScrollView, @NonNull Group group, @NonNull Button button, @NonNull Button button2, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull TextView textView2, @NonNull PAGView pAGView, @NonNull Button button3, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull Group group2, @NonNull TextView textView5, @NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2) {
        this.f81932a = nestedScrollView;
        this.f81933b = group;
        this.f81934c = button;
        this.f81935d = button2;
        this.f81936e = tPTextViewDrawable;
        this.f81937f = tPTextViewDrawable2;
        this.f81938g = imageView;
        this.f81939h = textView;
        this.f81940i = imageView2;
        this.f81941j = textView2;
        this.f81942k = pAGView;
        this.f81943l = button3;
        this.f81944m = textView3;
        this.f81945n = textView4;
        this.f81946o = group2;
        this.f81947p = textView5;
        this.f81948q = constraintLayout;
        this.f81949r = constraintLayout2;
    }

    @NonNull
    public static fp a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.add_result_view;
        Group group = (Group) d.a(view2, R.id.add_result_view);
        if (group != null) {
            i10 = R.id.connectivity_test_btn;
            Button button = (Button) d.a(view2, R.id.connectivity_test_btn);
            if (button != null) {
                i10 = R.id.done_btn;
                Button button2 = (Button) d.a(view2, R.id.done_btn);
                if (button2 != null) {
                    i10 = R.id.guide_tip1;
                    TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view2, R.id.guide_tip1);
                    if (tPTextViewDrawable != null) {
                        i10 = R.id.guide_tip2;
                        TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view2, R.id.guide_tip2);
                        if (tPTextViewDrawable2 != null) {
                            i10 = R.id.hotpot_add_success_iv;
                            ImageView imageView = (ImageView) d.a(view2, R.id.hotpot_add_success_iv);
                            if (imageView != null) {
                                i10 = R.id.hotpot_add_success_title;
                                TextView textView = (TextView) d.a(view2, R.id.hotpot_add_success_title);
                                if (textView != null) {
                                    i10 = R.id.hotpot_result_iv;
                                    ImageView imageView2 = (ImageView) d.a(view2, R.id.hotpot_result_iv);
                                    if (imageView2 != null) {
                                        i10 = R.id.hotpot_result_title;
                                        TextView textView2 = (TextView) d.a(view2, R.id.hotpot_result_title);
                                        if (textView2 != null) {
                                            i10 = R.id.pag_view;
                                            PAGView pAGView = (PAGView) d.a(view2, R.id.pag_view);
                                            if (pAGView != null) {
                                                i10 = R.id.result_btn;
                                                Button button3 = (Button) d.a(view2, R.id.result_btn);
                                                if (button3 != null) {
                                                    i10 = R.id.test_connection_tv;
                                                    TextView textView3 = (TextView) d.a(view2, R.id.test_connection_tv);
                                                    if (textView3 != null) {
                                                        i10 = R.id.test_description;
                                                        TextView textView4 = (TextView) d.a(view2, R.id.test_description);
                                                        if (textView4 != null) {
                                                            i10 = R.id.test_failed_group;
                                                            Group group2 = (Group) d.a(view2, R.id.test_failed_group);
                                                            if (group2 != null) {
                                                                i10 = R.id.test_failed_subtitle;
                                                                TextView textView5 = (TextView) d.a(view2, R.id.test_failed_subtitle);
                                                                if (textView5 != null) {
                                                                    i10 = R.id.testing_pag_view;
                                                                    ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.testing_pag_view);
                                                                    if (constraintLayout != null) {
                                                                        i10 = R.id.testing_result_view;
                                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, R.id.testing_result_view);
                                                                        if (constraintLayout2 != null) {
                                                                            return new fp((NestedScrollView) view2, group, button, button2, tPTextViewDrawable, tPTextViewDrawable2, imageView, textView, imageView2, textView2, pAGView, button3, textView3, textView4, group2, textView5, constraintLayout, constraintLayout2);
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static fp c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static fp d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_hotspot_internet_test, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f81932a;
    }
}
