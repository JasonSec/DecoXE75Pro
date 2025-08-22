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
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class kj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83230a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f83231b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83232c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83233d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f83234e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f83235f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f83236g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f83237h;

    private kj(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull Button button, @NonNull TPTextView tPTextView, @NonNull TextView textView4) {
        this.f83230a = constraintLayout;
        this.f83231b = textView;
        this.f83232c = textView2;
        this.f83233d = textView3;
        this.f83234e = imageView;
        this.f83235f = button;
        this.f83236g = tPTextView;
        this.f83237h = textView4;
    }

    @NonNull
    public static kj a(@NonNull View view) {
        int i10 = R.id.new_content_edit_tv;
        TextView textView = (TextView) d.a(view, R.id.new_content_edit_tv);
        if (textView != null) {
            i10 = R.id.new_content_title_tv;
            TextView textView2 = (TextView) d.a(view, R.id.new_content_title_tv);
            if (textView2 != null) {
                i10 = R.id.new_content_tv;
                TextView textView3 = (TextView) d.a(view, R.id.new_content_tv);
                if (textView3 != null) {
                    i10 = R.id.update_close_iv;
                    ImageView imageView = (ImageView) d.a(view, R.id.update_close_iv);
                    if (imageView != null) {
                        i10 = R.id.update_now_btn;
                        Button button = (Button) d.a(view, R.id.update_now_btn);
                        if (button != null) {
                            i10 = R.id.update_title_tv;
                            TPTextView tPTextView = (TPTextView) d.a(view, R.id.update_title_tv);
                            if (tPTextView != null) {
                                i10 = R.id.version_tv;
                                TextView textView4 = (TextView) d.a(view, R.id.version_tv);
                                if (textView4 != null) {
                                    return new kj((ConstraintLayout) view, textView, textView2, textView3, imageView, button, tPTextView, textView4);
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
    public static kj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static kj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_firmware_auto_update_failed, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83230a;
    }
}
