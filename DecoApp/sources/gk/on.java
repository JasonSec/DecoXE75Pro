package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class on implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84240a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f84241b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f84242c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f84243d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f84244e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f84245f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f84246g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextViewDrawable f84247h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextViewDrawable f84248i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f84249j;

    private on(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ImageView imageView, @NonNull TPTextView tPTextView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TextView textView5) {
        this.f84240a = constraintLayout;
        this.f84241b = textView;
        this.f84242c = textView2;
        this.f84243d = textView3;
        this.f84244e = textView4;
        this.f84245f = imageView;
        this.f84246g = tPTextView;
        this.f84247h = tPTextViewDrawable;
        this.f84248i = tPTextViewDrawable2;
        this.f84249j = textView5;
    }

    @NonNull
    public static on a(@NonNull View view) {
        int i10 = R.id.learn_content_tv1;
        TextView textView = (TextView) d.a(view, R.id.learn_content_tv1);
        if (textView != null) {
            i10 = R.id.learn_content_tv2;
            TextView textView2 = (TextView) d.a(view, R.id.learn_content_tv2);
            if (textView2 != null) {
                i10 = R.id.learn_content_tv3;
                TextView textView3 = (TextView) d.a(view, R.id.learn_content_tv3);
                if (textView3 != null) {
                    i10 = R.id.learn_content_tv4;
                    TextView textView4 = (TextView) d.a(view, R.id.learn_content_tv4);
                    if (textView4 != null) {
                        i10 = R.id.learn_guide_image1;
                        ImageView imageView = (ImageView) d.a(view, R.id.learn_guide_image1);
                        if (imageView != null) {
                            i10 = R.id.learn_title_tv;
                            TPTextView tPTextView = (TPTextView) d.a(view, R.id.learn_title_tv);
                            if (tPTextView != null) {
                                i10 = R.id.note_tip1;
                                TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.note_tip1);
                                if (tPTextViewDrawable != null) {
                                    i10 = R.id.note_tip2;
                                    TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.note_tip2);
                                    if (tPTextViewDrawable2 != null) {
                                        i10 = R.id.note_tv;
                                        TextView textView5 = (TextView) d.a(view, R.id.note_tv);
                                        if (textView5 != null) {
                                            return new on((ConstraintLayout) view, textView, textView2, textView3, textView4, imageView, tPTextView, tPTextViewDrawable, tPTextViewDrawable2, textView5);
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
    public static on c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static on d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_config_backup_content, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84240a;
    }
}
