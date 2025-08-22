package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import com.tplink.tpm5.R;
import com.tplink.tpm5.widget.CropImageView;
import t1.c;
import t1.d;

public final class s0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85149a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f85150b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f85151c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final AppCompatImageButton f85152d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final AppCompatImageButton f85153e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f85154f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final AppCompatImageButton f85155g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f85156h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Group f85157i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f85158j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f85159k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f85160l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f85161m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ConstraintLayout f85162n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final AppCompatImageButton f85163o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final CropImageView f85164p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final Guideline f85165q;

    private s0(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull Group group, @NonNull AppCompatImageButton appCompatImageButton, @NonNull AppCompatImageButton appCompatImageButton2, @NonNull Button button2, @NonNull AppCompatImageButton appCompatImageButton3, @NonNull TextView textView, @NonNull Group group2, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ConstraintLayout constraintLayout2, @NonNull AppCompatImageButton appCompatImageButton4, @NonNull CropImageView cropImageView, @NonNull Guideline guideline) {
        this.f85149a = constraintLayout;
        this.f85150b = button;
        this.f85151c = group;
        this.f85152d = appCompatImageButton;
        this.f85153e = appCompatImageButton2;
        this.f85154f = button2;
        this.f85155g = appCompatImageButton3;
        this.f85156h = textView;
        this.f85157i = group2;
        this.f85158j = imageView;
        this.f85159k = textView2;
        this.f85160l = textView3;
        this.f85161m = textView4;
        this.f85162n = constraintLayout2;
        this.f85163o = appCompatImageButton4;
        this.f85164p = cropImageView;
        this.f85165q = guideline;
    }

    @NonNull
    public static s0 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.corp_image_cancel_btn;
        Button button = (Button) d.a(view2, R.id.corp_image_cancel_btn);
        if (button != null) {
            i10 = R.id.corp_image_crop_group;
            Group group = (Group) d.a(view2, R.id.corp_image_crop_group);
            if (group != null) {
                i10 = R.id.corp_image_crop_landscape;
                AppCompatImageButton appCompatImageButton = (AppCompatImageButton) d.a(view2, R.id.corp_image_crop_landscape);
                if (appCompatImageButton != null) {
                    i10 = R.id.corp_image_crop_portrait;
                    AppCompatImageButton appCompatImageButton2 = (AppCompatImageButton) d.a(view2, R.id.corp_image_crop_portrait);
                    if (appCompatImageButton2 != null) {
                        i10 = R.id.corp_image_done_btn;
                        Button button2 = (Button) d.a(view2, R.id.corp_image_done_btn);
                        if (button2 != null) {
                            i10 = R.id.corp_image_preview;
                            AppCompatImageButton appCompatImageButton3 = (AppCompatImageButton) d.a(view2, R.id.corp_image_preview);
                            if (appCompatImageButton3 != null) {
                                i10 = R.id.corp_image_preview_fore;
                                TextView textView = (TextView) d.a(view2, R.id.corp_image_preview_fore);
                                if (textView != null) {
                                    i10 = R.id.corp_image_preview_group;
                                    Group group2 = (Group) d.a(view2, R.id.corp_image_preview_group);
                                    if (group2 != null) {
                                        i10 = R.id.corp_image_preview_iv;
                                        ImageView imageView = (ImageView) d.a(view2, R.id.corp_image_preview_iv);
                                        if (imageView != null) {
                                            i10 = R.id.corp_image_preview_one;
                                            TextView textView2 = (TextView) d.a(view2, R.id.corp_image_preview_one);
                                            if (textView2 != null) {
                                                i10 = R.id.corp_image_preview_three;
                                                TextView textView3 = (TextView) d.a(view2, R.id.corp_image_preview_three);
                                                if (textView3 != null) {
                                                    i10 = R.id.corp_image_preview_two;
                                                    TextView textView4 = (TextView) d.a(view2, R.id.corp_image_preview_two);
                                                    if (textView4 != null) {
                                                        i10 = R.id.corp_image_touch_view;
                                                        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.corp_image_touch_view);
                                                        if (constraintLayout != null) {
                                                            i10 = R.id.corp_image_zoom;
                                                            AppCompatImageButton appCompatImageButton4 = (AppCompatImageButton) d.a(view2, R.id.corp_image_zoom);
                                                            if (appCompatImageButton4 != null) {
                                                                i10 = R.id.crop_image_iv;
                                                                CropImageView cropImageView = (CropImageView) d.a(view2, R.id.crop_image_iv);
                                                                if (cropImageView != null) {
                                                                    i10 = R.id.guide_line_center;
                                                                    Guideline guideline = (Guideline) d.a(view2, R.id.guide_line_center);
                                                                    if (guideline != null) {
                                                                        return new s0((ConstraintLayout) view2, button, group, appCompatImageButton, appCompatImageButton2, button2, appCompatImageButton3, textView, group2, imageView, textView2, textView3, textView4, constraintLayout, appCompatImageButton4, cropImageView, guideline);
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
    public static s0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_captive_portal_picture_zoom, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85149a;
    }
}
