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
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class eo implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81692a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f81693b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f81694c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f81695d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f81696e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f81697f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f81698g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f81699h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ConstraintLayout f81700i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Group f81701j;

    private eo(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull Button button2, @NonNull TPTextView tPTextView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull RecyclerView recyclerView, @NonNull ConstraintLayout constraintLayout2, @NonNull Group group) {
        this.f81692a = constraintLayout;
        this.f81693b = button;
        this.f81694c = button2;
        this.f81695d = tPTextView;
        this.f81696e = imageView;
        this.f81697f = textView;
        this.f81698g = textView2;
        this.f81699h = recyclerView;
        this.f81700i = constraintLayout2;
        this.f81701j = group;
    }

    @NonNull
    public static eo a(@NonNull View view) {
        int i10 = R.id.add_all_btn;
        Button button = (Button) d.a(view, R.id.add_all_btn);
        if (button != null) {
            i10 = R.id.add_this_btn;
            Button button2 = (Button) d.a(view, R.id.add_this_btn);
            if (button2 != null) {
                i10 = R.id.content_title;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.content_title);
                if (tPTextView != null) {
                    i10 = R.id.device_iv;
                    ImageView imageView = (ImageView) d.a(view, R.id.device_iv);
                    if (imageView != null) {
                        i10 = R.id.device_mac;
                        TextView textView = (TextView) d.a(view, R.id.device_mac);
                        if (textView != null) {
                            i10 = R.id.device_model;
                            TextView textView2 = (TextView) d.a(view, R.id.device_model);
                            if (textView2 != null) {
                                i10 = R.id.multi_device_rv;
                                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.multi_device_rv);
                                if (recyclerView != null) {
                                    i10 = R.id.single_device_cv;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, R.id.single_device_cv);
                                    if (constraintLayout != null) {
                                        i10 = R.id.single_device_group;
                                        Group group = (Group) d.a(view, R.id.single_device_group);
                                        if (group != null) {
                                            return new eo((ConstraintLayout) view, button, button2, tPTextView, imageView, textView, textView2, recyclerView, constraintLayout, group);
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
    public static eo c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static eo d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_deco_tss_result, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81692a;
    }
}
