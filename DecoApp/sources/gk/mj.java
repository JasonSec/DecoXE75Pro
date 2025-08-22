package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class mj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83745a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f83746b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPListSectionView f83747c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f83748d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f83749e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f83750f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextViewDrawable f83751g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f83752h;

    private mj(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPListSectionView tPListSectionView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextViewDrawable tPTextViewDrawable4, @NonNull TextView textView) {
        this.f83745a = constraintLayout;
        this.f83746b = button;
        this.f83747c = tPListSectionView;
        this.f83748d = tPTextViewDrawable;
        this.f83749e = tPTextViewDrawable2;
        this.f83750f = tPTextViewDrawable3;
        this.f83751g = tPTextViewDrawable4;
        this.f83752h = textView;
    }

    @NonNull
    public static mj a(@NonNull View view) {
        int i10 = R.id.btn_try_check;
        Button button = (Button) d.a(view, R.id.btn_try_check);
        if (button != null) {
            i10 = R.id.check_fail_section;
            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.check_fail_section);
            if (tPListSectionView != null) {
                i10 = R.id.check_fail_tip1;
                TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.check_fail_tip1);
                if (tPTextViewDrawable != null) {
                    i10 = R.id.check_fail_tip2;
                    TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.check_fail_tip2);
                    if (tPTextViewDrawable2 != null) {
                        i10 = R.id.check_fail_tip3;
                        TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, R.id.check_fail_tip3);
                        if (tPTextViewDrawable3 != null) {
                            i10 = R.id.check_fail_tip4;
                            TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view, R.id.check_fail_tip4);
                            if (tPTextViewDrawable4 != null) {
                                i10 = R.id.check_fail_tv;
                                TextView textView = (TextView) d.a(view, R.id.check_fail_tv);
                                if (textView != null) {
                                    return new mj((ConstraintLayout) view, button, tPListSectionView, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPTextViewDrawable4, textView);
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
    public static mj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static mj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_firmware_check_fail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83745a;
    }
}
