package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.text.TPTextView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class sq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f85332a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f85333b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85334c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f85335d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f85336e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f85337f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f85338g;

    private sq(@NonNull NestedScrollView nestedScrollView, @NonNull Button button, @NonNull TextView textView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextView tPTextView) {
        this.f85332a = nestedScrollView;
        this.f85333b = button;
        this.f85334c = textView;
        this.f85335d = tPTextViewDrawable;
        this.f85336e = tPTextViewDrawable2;
        this.f85337f = tPTextViewDrawable3;
        this.f85338g = tPTextView;
    }

    @NonNull
    public static sq a(@NonNull View view) {
        int i10 = R.id.btn_done;
        Button button = (Button) d.a(view, R.id.btn_done);
        if (button != null) {
            i10 = R.id.tv_content_1;
            TextView textView = (TextView) d.a(view, R.id.tv_content_1);
            if (textView != null) {
                i10 = R.id.tv_content_2;
                TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.tv_content_2);
                if (tPTextViewDrawable != null) {
                    i10 = R.id.tv_content_3;
                    TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.tv_content_3);
                    if (tPTextViewDrawable2 != null) {
                        i10 = R.id.tv_content_4;
                        TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, R.id.tv_content_4);
                        if (tPTextViewDrawable3 != null) {
                            i10 = R.id.tv_title_1;
                            TPTextView tPTextView = (TPTextView) d.a(view, R.id.tv_title_1);
                            if (tPTextView != null) {
                                return new sq((NestedScrollView) view, button, textView, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPTextView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static sq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static sq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_network_error_tip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f85332a;
    }
}
