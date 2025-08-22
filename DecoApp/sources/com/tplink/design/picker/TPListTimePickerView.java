package com.tplink.design.picker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.tplink.design.divider.MaterialDivider;
import kl.a;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;
import yb.b;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\r\u001a\u00020\n\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010*\u001a\u00020)\u0012\b\b\u0002\u0010+\u001a\u00020)¢\u0006\u0004\b,\u0010-J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0015\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006."}, d2 = {"Lcom/tplink/design/picker/TPListTimePickerView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "timePosition", "Lkotlin/d1;", "K", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "tag", "setTimePicker", "Landroid/content/Context;", "I", "Landroid/content/Context;", "context", "Landroid/widget/TextView;", "J", "Landroid/widget/TextView;", "getTvTimeStart", "()Landroid/widget/TextView;", "tvTimeStart", "getTvTimeEnd", "tvTimeEnd", "Landroid/widget/ImageView;", "L", "Landroid/widget/ImageView;", "getIvTimeIcon", "()Landroid/widget/ImageView;", "ivTimeIcon", "Lcom/tplink/design/divider/MaterialDivider;", "M", "Lcom/tplink/design/divider/MaterialDivider;", "getDivider", "()Lcom/tplink/design/divider/MaterialDivider;", "divider", "P", "Landroidx/fragment/app/FragmentManager;", "supportFragmentManager", "Q", "Ljava/lang/String;", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPListTimePickerView extends ConstraintLayout {
    private static c S;
    @NotNull
    private Context I;
    @NotNull
    private final TextView J;
    @NotNull
    private final TextView K;
    @NotNull
    private final ImageView L;
    @NotNull
    private final MaterialDivider M;
    @Nullable
    private FragmentManager P;
    @Nullable
    private String Q;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPListTimePickerView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPListTimePickerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPListTimePickerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPListTimePickerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(b.a(context, attributeSet, i10, i11), attributeSet, i10, i11);
        f0.p(context, "context");
        this.I = context;
        Context context2 = getContext();
        f0.o(context2, "getContext()");
        this.I = context2;
        View.inflate(getContext(), b.k.tpds_list_time_picker_view, this);
        View findViewById = findViewById(b.h.tv_time_start);
        f0.o(findViewById, "findViewById(R.id.tv_time_start)");
        TextView textView = (TextView) findViewById;
        this.J = textView;
        View findViewById2 = findViewById(b.h.tv_time_end);
        f0.o(findViewById2, "findViewById(R.id.tv_time_end)");
        TextView textView2 = (TextView) findViewById2;
        this.K = textView2;
        View findViewById3 = findViewById(b.h.iv_time_icon);
        f0.o(findViewById3, "findViewById(R.id.iv_time_icon)");
        ImageView imageView = (ImageView) findViewById3;
        this.L = imageView;
        View findViewById4 = findViewById(b.h.divider);
        f0.o(findViewById4, "findViewById(R.id.divider)");
        MaterialDivider materialDivider = (MaterialDivider) findViewById4;
        this.M = materialDivider;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.q.TPListTimePickerView, i10, i11);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…efStyleAttr, defStyleRes)");
        int i12 = b.q.TPListTimePickerView_timeIcon;
        int i13 = 0;
        if (obtainStyledAttributes.hasValue(i12)) {
            imageView.setImageResource(obtainStyledAttributes.getResourceId(i12, 0));
        }
        textView.setText(obtainStyledAttributes.getString(b.q.TPListTimePickerView_timeStartText));
        textView2.setText(obtainStyledAttributes.getString(b.q.TPListTimePickerView_timeEndText));
        boolean z10 = obtainStyledAttributes.getBoolean(b.q.TPListTimePickerView_itemDivider, true);
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(b.q.TPListTimePickerView_android_textColor);
        int resourceId = obtainStyledAttributes.getResourceId(b.q.TPListTimePickerView_android_textAppearance, 0);
        obtainStyledAttributes.recycle();
        materialDivider.setVisibility(!z10 ? 8 : i13);
        if (resourceId > 0) {
            TextViewCompat.E(textView, resourceId);
            TextViewCompat.E(textView2, resourceId);
        }
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
            textView2.setTextColor(colorStateList);
        }
        textView.setOnClickListener(new b(this));
        textView2.setOnClickListener(new c(this));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPListTimePickerView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.listItemViewStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_List : i11);
    }

    /* access modifiers changed from: private */
    public static final void I(TPListTimePickerView tPListTimePickerView, View view) {
        if (S == null) {
            S = new c();
        }
        if (!S.b(d.b("com/tplink/design/picker/TPListTimePickerView", "_init_$lambda$0", new Object[]{view}))) {
            f0.p(tPListTimePickerView, "this$0");
            tPListTimePickerView.K("start");
        }
    }

    /* access modifiers changed from: private */
    public static final void J(TPListTimePickerView tPListTimePickerView, View view) {
        if (S == null) {
            S = new c();
        }
        if (!S.b(d.b("com/tplink/design/picker/TPListTimePickerView", "_init_$lambda$1", new Object[]{view}))) {
            f0.p(tPListTimePickerView, "this$0");
            tPListTimePickerView.K("end");
        }
    }

    private final void K(String str) {
        MaterialTimePicker j10 = new MaterialTimePicker.d().k(0).m(0).l(0).j();
        f0.o(j10, "Builder()\n            .s…OCK)\n            .build()");
        FragmentManager fragmentManager = this.P;
        if (fragmentManager != null) {
            j10.show(fragmentManager, this.Q);
        }
        j10.w0(new d(j10, str, this));
    }

    /* access modifiers changed from: private */
    public static final void L(MaterialTimePicker materialTimePicker, String str, TPListTimePickerView tPListTimePickerView, View view) {
        if (S == null) {
            S = new c();
        }
        if (!S.b(d.b("com/tplink/design/picker/TPListTimePickerView", "showTimepicker$lambda$3", new Object[]{view}))) {
            f0.p(materialTimePicker, "$picker");
            f0.p(str, "$timePosition");
            f0.p(tPListTimePickerView, "this$0");
            String str2 = "00";
            String valueOf = f0.g(String.valueOf(materialTimePicker.y0()), "0") ? str2 : String.valueOf(materialTimePicker.y0());
            if (!f0.g(String.valueOf(materialTimePicker.A0()), "0")) {
                str2 = String.valueOf(materialTimePicker.y0());
            }
            (f0.g(str, "start") ? tPListTimePickerView.J : tPListTimePickerView.K).setText(valueOf + a.f87086c + str2);
        }
    }

    @NotNull
    public final MaterialDivider getDivider() {
        return this.M;
    }

    @NotNull
    public final ImageView getIvTimeIcon() {
        return this.L;
    }

    @NotNull
    public final TextView getTvTimeEnd() {
        return this.K;
    }

    @NotNull
    public final TextView getTvTimeStart() {
        return this.J;
    }

    public final void setTimePicker(@NotNull FragmentManager fragmentManager, @NotNull String str) {
        f0.p(fragmentManager, "fragmentManager");
        f0.p(str, "tag");
        this.P = fragmentManager;
        this.Q = str;
    }
}
