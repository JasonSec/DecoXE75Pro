package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class dm implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f81376a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f81377b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f81378c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f81379d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81380e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f81381f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageButton f81382g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Button f81383h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f81384i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final RecyclerView f81385j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Group f81386k;

    private dm(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageButton imageButton, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull Group group) {
        this.f81376a = nestedScrollView;
        this.f81377b = textView;
        this.f81378c = tPTextView;
        this.f81379d = imageView;
        this.f81380e = textView2;
        this.f81381f = textView3;
        this.f81382g = imageButton;
        this.f81383h = button;
        this.f81384i = tPConstraintCardView;
        this.f81385j = recyclerView;
        this.f81386k = group;
    }

    @NonNull
    public static dm a(@NonNull View view) {
        int i10 = R.id.content_tip;
        TextView textView = (TextView) d.a(view, R.id.content_tip);
        if (textView != null) {
            i10 = R.id.content_title;
            TPTextView tPTextView = (TPTextView) d.a(view, R.id.content_title);
            if (tPTextView != null) {
                i10 = R.id.device_iv;
                ImageView imageView = (ImageView) d.a(view, R.id.device_iv);
                if (imageView != null) {
                    i10 = R.id.device_mac;
                    TextView textView2 = (TextView) d.a(view, R.id.device_mac);
                    if (textView2 != null) {
                        i10 = R.id.device_model;
                        TextView textView3 = (TextView) d.a(view, R.id.device_model);
                        if (textView3 != null) {
                            i10 = R.id.device_model_edit_iv;
                            ImageButton imageButton = (ImageButton) d.a(view, R.id.device_model_edit_iv);
                            if (imageButton != null) {
                                i10 = R.id.got_it_btn;
                                Button button = (Button) d.a(view, R.id.got_it_btn);
                                if (button != null) {
                                    i10 = R.id.multi_device_cv;
                                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.multi_device_cv);
                                    if (tPConstraintCardView != null) {
                                        i10 = R.id.multi_device_rv;
                                        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.multi_device_rv);
                                        if (recyclerView != null) {
                                            i10 = R.id.single_device_group;
                                            Group group = (Group) d.a(view, R.id.single_device_group);
                                            if (group != null) {
                                                return new dm((NestedScrollView) view, textView, tPTextView, imageView, textView2, textView3, imageButton, button, tPConstraintCardView, recyclerView, group);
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
    public static dm c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static dm d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_auto_pair_edit_name, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f81376a;
    }
}
