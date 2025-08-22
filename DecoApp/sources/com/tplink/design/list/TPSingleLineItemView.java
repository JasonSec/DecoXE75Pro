package com.tplink.design.list;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.core.widget.TextViewCompat;
import com.tplink.design.util.accessibility.g;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\b\u0002\u0010!\u001a\u00020\u0002\u0012\b\b\u0002\u0010\"\u001a\u00020\u0002¢\u0006\u0004\b#\u0010$J\u0010\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\tJ\b\u0010\r\u001a\u00020\u0006H\u0016R\u001b\u0010\u0013\u001a\u00020\u000e8FX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006%"}, d2 = {"Lcom/tplink/design/list/TPSingleLineItemView;", "Lcom/tplink/design/list/TPListItemView;", "", "resId", "Lkotlin/d1;", "setDescriptionText", "", "descriptionText", "", "", "L", "isInclude", "setItemCardIncludeDescriptionLayer", "getItemContentDescription", "Lcom/tplink/design/list/TPListItemViewHelper;", "I", "Lkotlin/p;", "getItemViewHelper", "()Lcom/tplink/design/list/TPListItemViewHelper;", "itemViewHelper", "Landroid/widget/TextView;", "J", "Landroid/widget/TextView;", "getDescription", "()Landroid/widget/TextView;", "description", "K", "Z", "itemCardIncludeDescription", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPSingleLineItemView extends TPListItemView {
    @NotNull
    private final p I;
    @NotNull
    private final TextView J;
    private boolean K;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPSingleLineItemView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPSingleLineItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPSingleLineItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPSingleLineItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        f0.p(context, "context");
        this.I = r.a(new TPSingleLineItemView$itemViewHelper$2(this));
        getItemViewHelper().r(attributeSet, i10, i11);
        View findViewById = findViewById(b.h.description);
        f0.o(findViewById, "findViewById(R.id.description)");
        TextView textView = (TextView) findViewById;
        this.J = textView;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.q.TPSingleLineItemView, i10, i11);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…tr, defStyleRes\n        )");
        String string = obtainStyledAttributes.getString(b.q.TPSingleLineItemView_itemDescription);
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(b.q.TPSingleLineItemView_itemDescriptionTextColor);
        int resourceId = obtainStyledAttributes.getResourceId(b.q.TPSingleLineItemView_itemDescriptionTextAppearance, 0);
        this.K = obtainStyledAttributes.getBoolean(b.q.TPSingleLineItemView_itemCardIncludeDescription, false);
        obtainStyledAttributes.recycle();
        if (resourceId > 0) {
            TextViewCompat.E(textView, resourceId);
        }
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
        setDescriptionText(string);
        setItemCardIncludeDescriptionLayer(this.K);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPSingleLineItemView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.singleLineItemStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_List_Single : i11);
    }

    public final boolean L() {
        return this.K;
    }

    @NotNull
    public final TextView getDescription() {
        return this.J;
    }

    @NotNull
    public String getItemContentDescription() {
        String obj;
        CharSequence G = G(getTitle());
        String str = "";
        if (!(G == null || (obj = G.toString()) == null)) {
            str = g.t(new String[]{str, obj}, Boolean.TRUE);
        }
        if (!(getActionLoading().getVisibility() == 0) && !getActionCheckbox().w() && !getActionRadio().d() && !getActionSwitch().r()) {
            return str;
        }
        String string = getContext().getString(b.o.tpds_progressing);
        f0.o(string, "context.getString(R.string.tpds_progressing)");
        return g.u(new String[]{str, string}, (Boolean) null, 2, (Object) null);
    }

    @NotNull
    public final TPListItemViewHelper getItemViewHelper() {
        return (TPListItemViewHelper) this.I.getValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0022, code lost:
        if ((r0.length() == 0) != false) goto L_0x0024;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setDescriptionText(@androidx.annotation.StringRes int r3) {
        /*
            r2 = this;
            android.widget.TextView r0 = r2.J
            r0.setText(r3)
            android.widget.TextView r3 = r2.J
            java.lang.CharSequence r0 = r3.getText()
            if (r0 == 0) goto L_0x0024
            android.widget.TextView r0 = r2.J
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r1 = "description.text"
            kotlin.jvm.internal.f0.o(r0, r1)
            int r0 = r0.length()
            r1 = 0
            if (r0 != 0) goto L_0x0021
            r0 = 1
            goto L_0x0022
        L_0x0021:
            r0 = r1
        L_0x0022:
            if (r0 == 0) goto L_0x0026
        L_0x0024:
            r1 = 8
        L_0x0026:
            r3.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.list.TPSingleLineItemView.setDescriptionText(int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0013, code lost:
        if ((r3.length() == 0) != false) goto L_0x0015;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setDescriptionText(@org.jetbrains.annotations.Nullable java.lang.CharSequence r3) {
        /*
            r2 = this;
            android.widget.TextView r0 = r2.J
            r0.setText(r3)
            android.widget.TextView r0 = r2.J
            if (r3 == 0) goto L_0x0015
            int r3 = r3.length()
            r1 = 0
            if (r3 != 0) goto L_0x0012
            r3 = 1
            goto L_0x0013
        L_0x0012:
            r3 = r1
        L_0x0013:
            if (r3 == 0) goto L_0x0017
        L_0x0015:
            r1 = 8
        L_0x0017:
            r0.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.list.TPSingleLineItemView.setDescriptionText(java.lang.CharSequence):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0013, code lost:
        if ((r3.length() == 0) != false) goto L_0x0015;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setDescriptionText(@org.jetbrains.annotations.Nullable java.lang.String r3) {
        /*
            r2 = this;
            android.widget.TextView r0 = r2.J
            r0.setText(r3)
            android.widget.TextView r0 = r2.J
            if (r3 == 0) goto L_0x0015
            int r3 = r3.length()
            r1 = 0
            if (r3 != 0) goto L_0x0012
            r3 = 1
            goto L_0x0013
        L_0x0012:
            r3 = r1
        L_0x0013:
            if (r3 == 0) goto L_0x0017
        L_0x0015:
            r1 = 8
        L_0x0017:
            r0.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.list.TPSingleLineItemView.setDescriptionText(java.lang.String):void");
    }

    public final void setItemCardIncludeDescriptionLayer(boolean z10) {
        int[] iArr;
        if (J()) {
            View findViewById = findViewById(b.h.shape_layer);
            f0.o(findViewById, "findViewById(R.id.shape_layer)");
            Layer layer = (Layer) findViewById;
            int[] referencedIds = layer.getReferencedIds();
            int length = referencedIds.length;
            int[] iArr2 = new int[length];
            int length2 = referencedIds.length;
            boolean z11 = false;
            for (int i10 = 0; i10 < length2; i10++) {
                int i11 = referencedIds[i10];
                if (i11 == b.h.description) {
                    z11 = true;
                } else {
                    iArr2[z11 ? i10 - 1 : i10] = i11;
                }
            }
            if (z10 != z11) {
                this.K = z10;
                if (z11) {
                    iArr = Arrays.copyOf(iArr2, length - 1);
                    f0.o(iArr, "copyOf(this, newSize)");
                } else {
                    iArr = Arrays.copyOf(referencedIds, length + 1);
                    f0.o(iArr, "copyOf(ids, length + 1)");
                    iArr[length] = b.h.description;
                }
                layer.setReferencedIds(iArr);
                layer.requestLayout();
            }
        }
    }
}
