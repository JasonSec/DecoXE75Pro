package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class fc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81872a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f81873b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81874c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Group f81875d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81876e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f81877f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Group f81878g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextViewDrawable f81879h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextViewDrawable f81880i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextViewDrawable f81881j;

    private fc(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull Group group, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull Group group2, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3) {
        this.f81872a = constraintLayout;
        this.f81873b = imageView;
        this.f81874c = textView;
        this.f81875d = group;
        this.f81876e = textView2;
        this.f81877f = textView3;
        this.f81878g = group2;
        this.f81879h = tPTextViewDrawable;
        this.f81880i = tPTextViewDrawable2;
        this.f81881j = tPTextViewDrawable3;
    }

    @NonNull
    public static fc a(@NonNull View view) {
        int i10 = R.id.content_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.content_iv);
        if (imageView != null) {
            i10 = R.id.place_close_first_tv;
            TextView textView = (TextView) d.a(view, R.id.place_close_first_tv);
            if (textView != null) {
                i10 = R.id.place_close_group;
                Group group = (Group) d.a(view, R.id.place_close_group);
                if (group != null) {
                    i10 = R.id.place_close_second_tv;
                    TextView textView2 = (TextView) d.a(view, R.id.place_close_second_tv);
                    if (textView2 != null) {
                        i10 = R.id.place_far_first_tv;
                        TextView textView3 = (TextView) d.a(view, R.id.place_far_first_tv);
                        if (textView3 != null) {
                            i10 = R.id.place_far_group;
                            Group group2 = (Group) d.a(view, R.id.place_far_group);
                            if (group2 != null) {
                                i10 = R.id.place_far_second_tv;
                                TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.place_far_second_tv);
                                if (tPTextViewDrawable != null) {
                                    i10 = R.id.place_far_third_tv;
                                    TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.place_far_third_tv);
                                    if (tPTextViewDrawable2 != null) {
                                        i10 = R.id.title_tv;
                                        TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, R.id.title_tv);
                                        if (tPTextViewDrawable3 != null) {
                                            return new fc((ConstraintLayout) view, imageView, textView, group, textView2, textView3, group2, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3);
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
    public static fc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static fc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_signal_first, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81872a;
    }
}
