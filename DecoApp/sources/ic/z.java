package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButton;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.utils.ui.SingleLineZoomTextView;
import t1.c;
import t1.d;

public final class z implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66954a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialButton f66955b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f66956c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f66957d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f66958e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f66959f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f66960g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f66961h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f66962i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f66963j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final SingleLineZoomTextView f66964k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final SingleLineZoomTextView f66965l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f66966m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f66967n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f66968o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f66969p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f66970q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f66971r;

    private z(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialButton materialButton, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull SingleLineZoomTextView singleLineZoomTextView, @NonNull SingleLineZoomTextView singleLineZoomTextView2, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11) {
        this.f66954a = constraintLayout;
        this.f66955b = materialButton;
        this.f66956c = constraintLayout2;
        this.f66957d = imageView;
        this.f66958e = imageView2;
        this.f66959f = textView;
        this.f66960g = textView2;
        this.f66961h = textView3;
        this.f66962i = textView4;
        this.f66963j = textView5;
        this.f66964k = singleLineZoomTextView;
        this.f66965l = singleLineZoomTextView2;
        this.f66966m = textView6;
        this.f66967n = textView7;
        this.f66968o = textView8;
        this.f66969p = textView9;
        this.f66970q = textView10;
        this.f66971r = textView11;
    }

    @NonNull
    public static z a(@NonNull View view) {
        View view2 = view;
        int i10 = c.i.btn_try_again;
        MaterialButton materialButton = (MaterialButton) d.a(view2, i10);
        if (materialButton != null) {
            i10 = c.i.cl_content;
            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
            if (constraintLayout != null) {
                i10 = c.i.iv_car;
                ImageView imageView = (ImageView) d.a(view2, i10);
                if (imageView != null) {
                    i10 = c.i.iv_road;
                    ImageView imageView2 = (ImageView) d.a(view2, i10);
                    if (imageView2 != null) {
                        i10 = c.i.tips_detail;
                        TextView textView = (TextView) d.a(view2, i10);
                        if (textView != null) {
                            i10 = c.i.tv_download;
                            TextView textView2 = (TextView) d.a(view2, i10);
                            if (textView2 != null) {
                                i10 = c.i.tv_download_detail;
                                TextView textView3 = (TextView) d.a(view2, i10);
                                if (textView3 != null) {
                                    i10 = c.i.tv_download_unit;
                                    TextView textView4 = (TextView) d.a(view2, i10);
                                    if (textView4 != null) {
                                        i10 = c.i.tv_ping;
                                        TextView textView5 = (TextView) d.a(view2, i10);
                                        if (textView5 != null) {
                                            i10 = c.i.tv_ping_detail;
                                            SingleLineZoomTextView singleLineZoomTextView = (SingleLineZoomTextView) d.a(view2, i10);
                                            if (singleLineZoomTextView != null) {
                                                i10 = c.i.tv_ping_detail_long;
                                                SingleLineZoomTextView singleLineZoomTextView2 = (SingleLineZoomTextView) d.a(view2, i10);
                                                if (singleLineZoomTextView2 != null) {
                                                    i10 = c.i.tv_ping_unit;
                                                    TextView textView6 = (TextView) d.a(view2, i10);
                                                    if (textView6 != null) {
                                                        i10 = c.i.tv_summary;
                                                        TextView textView7 = (TextView) d.a(view2, i10);
                                                        if (textView7 != null) {
                                                            i10 = c.i.tv_tips;
                                                            TextView textView8 = (TextView) d.a(view2, i10);
                                                            if (textView8 != null) {
                                                                i10 = c.i.tv_upload;
                                                                TextView textView9 = (TextView) d.a(view2, i10);
                                                                if (textView9 != null) {
                                                                    i10 = c.i.tv_upload_detail;
                                                                    TextView textView10 = (TextView) d.a(view2, i10);
                                                                    if (textView10 != null) {
                                                                        i10 = c.i.tv_upload_unit;
                                                                        TextView textView11 = (TextView) d.a(view2, i10);
                                                                        if (textView11 != null) {
                                                                            return new z((ConstraintLayout) view2, materialButton, constraintLayout, imageView, imageView2, textView, textView2, textView3, textView4, textView5, singleLineZoomTextView, singleLineZoomTextView2, textView6, textView7, textView8, textView9, textView10, textView11);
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
    public static z c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_dialog_speed_test_result, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66954a;
    }
}
