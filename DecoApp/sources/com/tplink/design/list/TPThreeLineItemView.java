package com.tplink.design.list;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u00101\u001a\u000200\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000102\u0012\b\b\u0002\u00104\u001a\u00020\t\u0012\b\b\u0002\u00105\u001a\u00020\t¢\u0006\u0004\b6\u00107J$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002J!\u0010\f\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004J\u001a\u0010\u000f\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004J\u001a\u0010\u0010\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004J\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0013\u001a\u00020\u00072\b\b\u0001\u0010\u0012\u001a\u00020\tJ\u0010\u0010\u0013\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014J\u0010\u0010\u0013\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0017\u001a\u00020\u00072\b\b\u0001\u0010\u0012\u001a\u00020\tJ\u0010\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014J\u0010\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0019\u001a\u00020\u00072\b\b\u0001\u0010\u0012\u001a\u00020\tJ\u0010\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0014J\u0010\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0016J\b\u0010\u001b\u001a\u00020\u0014H\u0016R\u001b\u0010!\u001a\u00020\u001c8FX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010'\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010*\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&R\u0017\u0010,\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b+\u0010&R\u0017\u0010/\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b-\u0010$\u001a\u0004\b.\u0010&¨\u00068"}, d2 = {"Lcom/tplink/design/list/TPThreeLineItemView;", "Lcom/tplink/design/list/TPListItemView;", "Lcom/tplink/design/text/TPTextView;", "textView", "Landroid/content/res/ColorStateList;", "normalModeColor", "highContrastModeColor", "Lkotlin/d1;", "L", "", "normalModeBackground", "highContrastModeBackground", "setLabelBackgrounds", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "setLabelTextColors", "setContentTextColors", "setTagTextColors", "setDetailTextColors", "resId", "setContentText", "", "contentText", "", "setLabelText", "labelText", "setTagText", "tagText", "getItemContentDescription", "Lcom/tplink/design/list/TPListItemViewHelper;", "I", "Lkotlin/p;", "getItemViewHelper", "()Lcom/tplink/design/list/TPListItemViewHelper;", "itemViewHelper", "Landroid/widget/TextView;", "J", "Landroid/widget/TextView;", "getContent", "()Landroid/widget/TextView;", "content", "K", "getLabel", "label", "getTag", "tag", "M", "getDetail", "detail", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPThreeLineItemView extends TPListItemView {
    @NotNull
    private final p I;
    @NotNull
    private final TextView J;
    @NotNull
    private final TextView K;
    @NotNull
    private final TextView L;
    @NotNull
    private final TextView M;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPThreeLineItemView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPThreeLineItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPThreeLineItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPThreeLineItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        AttributeSet attributeSet2 = attributeSet;
        int i12 = i10;
        int i13 = i11;
        f0.p(context, "context");
        this.I = r.a(new TPThreeLineItemView$itemViewHelper$2(this));
        getItemViewHelper().r(attributeSet2, i12, i13);
        View findViewById = findViewById(b.h.content);
        f0.o(findViewById, "findViewById(R.id.content)");
        TextView textView = (TextView) findViewById;
        this.J = textView;
        View findViewById2 = findViewById(b.h.label);
        f0.o(findViewById2, "findViewById(R.id.label)");
        TextView textView2 = (TextView) findViewById2;
        this.K = textView2;
        View findViewById3 = findViewById(b.h.tag);
        f0.o(findViewById3, "findViewById(R.id.tag)");
        TextView textView3 = (TextView) findViewById3;
        this.L = textView3;
        View findViewById4 = findViewById(b.h.detail);
        f0.o(findViewById4, "findViewById(R.id.detail)");
        TextView textView4 = (TextView) findViewById4;
        this.M = textView4;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet2, b.q.TPThreeLineItemView, i12, i13);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…tr, defStyleRes\n        )");
        String string = obtainStyledAttributes.getString(b.q.TPThreeLineItemView_itemContent);
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(b.q.TPThreeLineItemView_itemContentTextColor);
        ColorStateList colorStateList2 = obtainStyledAttributes.getColorStateList(b.q.TPThreeLineItemView_itemContentTextColorHighContrast);
        int resourceId = obtainStyledAttributes.getResourceId(b.q.TPThreeLineItemView_itemContentTextAppearance, 0);
        String string2 = obtainStyledAttributes.getString(b.q.TPThreeLineItemView_itemLabel);
        ColorStateList colorStateList3 = obtainStyledAttributes.getColorStateList(b.q.TPThreeLineItemView_itemLabelTextColor);
        ColorStateList colorStateList4 = obtainStyledAttributes.getColorStateList(b.q.TPThreeLineItemView_itemLabelTextColorHighContrast);
        int resourceId2 = obtainStyledAttributes.getResourceId(b.q.TPThreeLineItemView_itemLabelTextAppearance, 0);
        int resourceId3 = obtainStyledAttributes.getResourceId(b.q.TPThreeLineItemView_itemLabelBackground, -1);
        int resourceId4 = obtainStyledAttributes.getResourceId(b.q.TPThreeLineItemView_itemLabelBackgroundHighContrast, -1);
        String string3 = obtainStyledAttributes.getString(b.q.TPThreeLineItemView_itemTag);
        int i14 = resourceId4;
        ColorStateList colorStateList5 = obtainStyledAttributes.getColorStateList(b.q.TPThreeLineItemView_itemTagTextColor);
        ColorStateList colorStateList6 = colorStateList3;
        ColorStateList colorStateList7 = obtainStyledAttributes.getColorStateList(b.q.TPThreeLineItemView_itemTagTextColorHighContrast);
        ColorStateList colorStateList8 = colorStateList4;
        ColorStateList colorStateList9 = colorStateList;
        int resourceId5 = obtainStyledAttributes.getResourceId(b.q.TPThreeLineItemView_itemTagTextAppearance, 0);
        String string4 = obtainStyledAttributes.getString(b.q.TPThreeLineItemView_itemDetail);
        ColorStateList colorStateList10 = colorStateList2;
        ColorStateList colorStateList11 = obtainStyledAttributes.getColorStateList(b.q.TPThreeLineItemView_itemDetailTextColor);
        ColorStateList colorStateList12 = obtainStyledAttributes.getColorStateList(b.q.TPThreeLineItemView_itemDetailTextColorHighContrast);
        ColorStateList colorStateList13 = colorStateList5;
        int resourceId6 = obtainStyledAttributes.getResourceId(b.q.TPThreeLineItemView_itemDetailTextAppearance, 0);
        obtainStyledAttributes.recycle();
        if (resourceId > 0) {
            TextViewCompat.E(textView, resourceId);
        }
        textView.setText(string);
        if (resourceId2 > 0) {
            TextViewCompat.E(textView2, resourceId2);
        }
        setLabelText(string2);
        if (resourceId5 > 0) {
            TextViewCompat.E(textView3, resourceId5);
        }
        setTagText(string3);
        if (resourceId6 > 0) {
            TextViewCompat.E(textView4, resourceId6);
        }
        textView4.setText(string4);
        f0.n(textView3, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
        L((TPTextView) textView3, colorStateList13, colorStateList7);
        f0.n(textView, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
        L((TPTextView) textView, colorStateList9, colorStateList10);
        f0.n(textView4, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
        L((TPTextView) textView4, colorStateList11, colorStateList12);
        f0.n(textView2, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
        L((TPTextView) textView2, colorStateList6, colorStateList8);
        setLabelBackgrounds(Integer.valueOf(resourceId3), Integer.valueOf(i14));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPThreeLineItemView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? b.c.threeLineItemStyle : i10, (i12 & 8) != 0 ? b.p.Widget_TPDesign_List_Three : i11);
    }

    private final void L(TPTextView tPTextView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        if (colorStateList != null) {
            tPTextView.setTextColor(colorStateList);
        }
        if (colorStateList2 != null) {
            tPTextView.setTextColorResourceHighContrast(colorStateList2);
        }
    }

    @NotNull
    public final TextView getContent() {
        return this.J;
    }

    @NotNull
    public final TextView getDetail() {
        return this.M;
    }

    @NotNull
    public String getItemContentDescription() {
        String obj;
        String obj2;
        String obj3;
        String obj4;
        String obj5;
        CharSequence G = G(getTitle());
        String str = "";
        if (!(G == null || (obj5 = G.toString()) == null)) {
            str = g.t(new String[]{str, obj5}, Boolean.TRUE);
        }
        CharSequence G2 = G(this.K);
        if (!(G2 == null || (obj4 = G2.toString()) == null)) {
            if (obj4.length() > 0) {
                str = g.u(new String[]{str, obj4}, (Boolean) null, 2, (Object) null);
            }
        }
        CharSequence G3 = G(this.J);
        if (!(G3 == null || (obj3 = G3.toString()) == null)) {
            if (obj3.length() > 0) {
                str = g.u(new String[]{str, obj3}, (Boolean) null, 2, (Object) null);
            }
        }
        CharSequence G4 = G(this.M);
        if (!(G4 == null || (obj2 = G4.toString()) == null)) {
            if (obj2.length() > 0) {
                str = g.u(new String[]{str, obj2}, (Boolean) null, 2, (Object) null);
            }
        }
        CharSequence G5 = G(this.L);
        if (!(G5 == null || (obj = G5.toString()) == null)) {
            if (obj.length() > 0) {
                str = g.u(new String[]{str, obj}, (Boolean) null, 2, (Object) null);
            }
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

    @NotNull
    public final TextView getLabel() {
        return this.K;
    }

    @NotNull
    public final TextView getTag() {
        return this.L;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0022, code lost:
        if ((r0.length() == 0) != false) goto L_0x0024;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setContentText(@androidx.annotation.StringRes int r3) {
        /*
            r2 = this;
            android.widget.TextView r0 = r2.J
            r0.setText(r3)
            android.widget.TextView r3 = r2.J
            java.lang.CharSequence r0 = r3.getText()
            if (r0 == 0) goto L_0x0024
            android.widget.TextView r0 = r2.J
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r1 = "content.text"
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.list.TPThreeLineItemView.setContentText(int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0013, code lost:
        if ((r3.length() == 0) != false) goto L_0x0015;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setContentText(@org.jetbrains.annotations.Nullable java.lang.CharSequence r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.list.TPThreeLineItemView.setContentText(java.lang.CharSequence):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0013, code lost:
        if ((r3.length() == 0) != false) goto L_0x0015;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setContentText(@org.jetbrains.annotations.Nullable java.lang.String r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.list.TPThreeLineItemView.setContentText(java.lang.String):void");
    }

    public final void setContentTextColors(@Nullable ColorStateList colorStateList, @Nullable ColorStateList colorStateList2) {
        TextView textView = this.J;
        f0.n(textView, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
        L((TPTextView) textView, colorStateList, colorStateList2);
    }

    public final void setDetailTextColors(@Nullable ColorStateList colorStateList, @Nullable ColorStateList colorStateList2) {
        TextView textView = this.M;
        f0.n(textView, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
        L((TPTextView) textView, colorStateList, colorStateList2);
    }

    public final void setLabelBackgrounds(@Nullable Integer num, @Nullable Integer num2) {
        if (num != null) {
            int intValue = num.intValue();
            TextView textView = this.K;
            f0.n(textView, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
            ((TPTextView) textView).setBackgroundResource(intValue);
        }
        if (num2 != null) {
            int intValue2 = num2.intValue();
            TextView textView2 = this.K;
            f0.n(textView2, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
            ((TPTextView) textView2).setBackgroundResourceHighContrast(intValue2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0022, code lost:
        if ((r0.length() == 0) != false) goto L_0x0024;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setLabelText(@androidx.annotation.StringRes int r3) {
        /*
            r2 = this;
            android.widget.TextView r0 = r2.K
            r0.setText(r3)
            android.widget.TextView r3 = r2.K
            java.lang.CharSequence r0 = r3.getText()
            if (r0 == 0) goto L_0x0024
            android.widget.TextView r0 = r2.K
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r1 = "label.text"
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.list.TPThreeLineItemView.setLabelText(int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0013, code lost:
        if ((r3.length() == 0) != false) goto L_0x0015;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setLabelText(@org.jetbrains.annotations.Nullable java.lang.CharSequence r3) {
        /*
            r2 = this;
            android.widget.TextView r0 = r2.K
            r0.setText(r3)
            android.widget.TextView r0 = r2.K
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.list.TPThreeLineItemView.setLabelText(java.lang.CharSequence):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0013, code lost:
        if ((r3.length() == 0) != false) goto L_0x0015;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setLabelText(@org.jetbrains.annotations.Nullable java.lang.String r3) {
        /*
            r2 = this;
            android.widget.TextView r0 = r2.K
            r0.setText(r3)
            android.widget.TextView r0 = r2.K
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.list.TPThreeLineItemView.setLabelText(java.lang.String):void");
    }

    public final void setLabelTextColors(@Nullable ColorStateList colorStateList, @Nullable ColorStateList colorStateList2) {
        TextView textView = this.K;
        f0.n(textView, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
        L((TPTextView) textView, colorStateList, colorStateList2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0024, code lost:
        if ((r0.length() == 0) != false) goto L_0x0026;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setTagText(@androidx.annotation.StringRes int r3) {
        /*
            r2 = this;
            android.widget.TextView r0 = r2.L
            r0.setText(r3)
            android.widget.TextView r3 = r2.L
            android.widget.TextView r0 = r2.K
            java.lang.CharSequence r0 = r0.getText()
            if (r0 == 0) goto L_0x0026
            android.widget.TextView r0 = r2.K
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r1 = "label.text"
            kotlin.jvm.internal.f0.o(r0, r1)
            int r0 = r0.length()
            r1 = 0
            if (r0 != 0) goto L_0x0023
            r0 = 1
            goto L_0x0024
        L_0x0023:
            r0 = r1
        L_0x0024:
            if (r0 == 0) goto L_0x0028
        L_0x0026:
            r1 = 8
        L_0x0028:
            r3.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.list.TPThreeLineItemView.setTagText(int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0013, code lost:
        if ((r3.length() == 0) != false) goto L_0x0015;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setTagText(@org.jetbrains.annotations.Nullable java.lang.CharSequence r3) {
        /*
            r2 = this;
            android.widget.TextView r0 = r2.L
            r0.setText(r3)
            android.widget.TextView r0 = r2.L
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.list.TPThreeLineItemView.setTagText(java.lang.CharSequence):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0013, code lost:
        if ((r3.length() == 0) != false) goto L_0x0015;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setTagText(@org.jetbrains.annotations.Nullable java.lang.String r3) {
        /*
            r2 = this;
            android.widget.TextView r0 = r2.L
            r0.setText(r3)
            android.widget.TextView r0 = r2.L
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.list.TPThreeLineItemView.setTagText(java.lang.String):void");
    }

    public final void setTagTextColors(@Nullable ColorStateList colorStateList, @Nullable ColorStateList colorStateList2) {
        TextView textView = this.L;
        f0.n(textView, "null cannot be cast to non-null type com.tplink.design.text.TPTextView");
        L((TPTextView) textView, colorStateList, colorStateList2);
    }
}
