package com.tplink.design.text;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import com.tplink.design.extentions.f;
import com.tplink.design.util.accessibility.g;
import com.tplink.design.util.accessibility.h;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import wb.a;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010)\u001a\u00020'\u0012\u0006\u0010+\u001a\u00020\u0010¢\u0006\u0004\b7\u00108J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J&\u0010\u000b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u0007H\u0007J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0002Jd\u0010\u0019\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u0017J*\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002J\u0010\u0010 \u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eJ\u000e\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u0017J\u000e\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0017J\u0010\u0010%\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002J\u0006\u0010&\u001a\u00020\nR\u0014\u0010)\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0014\u0010+\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010*R\u0014\u0010.\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010-R\u0016\u00100\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010/R\u0016\u00101\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u00102R\u0018\u00104\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u00105¨\u00069"}, d2 = {"Lcom/tplink/design/text/i;", "", "", "inputFixText", "b", "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/d1;", "d", "placeholderText", "c", "Landroidx/core/view/accessibility/f0;", "info", "Landroid/widget/EditText;", "internalEditText", "fixInputLabel", "errorOrHelpText", "extrasLabel", "label", "placeholderLabel", "", "placeholderLabelFlag", "j", "oldValue", "newVisible", "errorText", "a", "Lwb/a;", "formatter", "f", "isForLabel", "g", "important", "h", "i", "e", "Landroid/view/ViewGroup;", "Landroid/view/ViewGroup;", "textFieldView", "Landroid/widget/EditText;", "textFieldInnerEditText", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Z", "isPlaceholderTextForAccessibilityLabel", "isPlaceholderTextImportantForAccessibility", "Ljava/lang/CharSequence;", "placeholderTextLabel", "inputLabel", "Lwb/a;", "inputTextFormatter", "<init>", "(Landroid/view/ViewGroup;Landroid/widget/EditText;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class i {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ViewGroup f46858a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final EditText f46859b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Context f46860c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f46861d = true;

    /* renamed from: e  reason: collision with root package name */
    private boolean f46862e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private CharSequence f46863f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private CharSequence f46864g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private a f46865h;

    public i(@NotNull ViewGroup viewGroup, @NotNull EditText editText) {
        f0.p(viewGroup, "textFieldView");
        f0.p(editText, "textFieldInnerEditText");
        this.f46858a = viewGroup;
        this.f46859b = editText;
        Context context = viewGroup.getContext();
        f0.o(context, "textFieldView.context");
        this.f46860c = context;
    }

    private final CharSequence b(CharSequence charSequence) {
        a aVar = this.f46865h;
        return aVar != null ? aVar.a(charSequence) : charSequence;
    }

    public final void a(@NotNull EditText editText, @Nullable CharSequence charSequence, boolean z10, @Nullable CharSequence charSequence2) {
        ViewGroup viewGroup;
        h hVar;
        f0.p(editText, "internalEditText");
        if (g.q(this.f46860c)) {
            if (editText.isFocused()) {
                if (z10 != (!TextUtils.isEmpty(charSequence))) {
                    if (!z10) {
                        viewGroup = this.f46858a;
                        hVar = new h(this.f46858a, this.f46860c.getString(b.o.tpds_textfield_status_error_correct));
                    } else if (!TextUtils.isEmpty(charSequence2)) {
                        this.f46858a.postDelayed(new h(this.f46858a, f.a(this.f46860c.getString(b.o.error_icon_content_description), charSequence2, kl.a.f87086c)), 250);
                        return;
                    } else {
                        return;
                    }
                } else if (!TextUtils.equals(charSequence, charSequence2) && z10) {
                    viewGroup = this.f46858a;
                    hVar = new h(this.f46858a, charSequence2);
                } else {
                    return;
                }
                viewGroup.postDelayed(hVar, 250);
            } else if (z10 && !TextUtils.isEmpty(charSequence2) && !TextUtils.equals(charSequence, charSequence2)) {
                this.f46858a.postDelayed(new h(this.f46858a, f.a(this.f46864g, f.a(this.f46860c.getString(b.o.error_icon_content_description), charSequence2, kl.a.f87086c), ", ")), 500);
            }
        }
    }

    @Nullable
    public final CharSequence c(@Nullable CharSequence charSequence) {
        boolean z10;
        CharSequence charSequence2;
        if (!TextUtils.isEmpty(this.f46863f)) {
            charSequence2 = this.f46863f;
            z10 = TextUtils.equals(charSequence2, charSequence);
        } else {
            charSequence2 = null;
            z10 = false;
        }
        return (!z10 && this.f46861d) ? f.a(charSequence2, charSequence, ", ") : charSequence2;
    }

    @SuppressLint({"ResourceType"})
    public final void d(@Nullable AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        TypedArray obtainStyledAttributes = this.f46860c.obtainStyledAttributes(attributeSet, new int[]{b.c.placeholderTextForAccessibilityLabel, b.c.placeholderTextImportantForAccessibility, b.c.placeholderTextLabel}, i10, i11);
        f0.o(obtainStyledAttributes, "context.obtainStyledAttr…efStyleAttr, defStyleRes)");
        this.f46861d = obtainStyledAttributes.getBoolean(0, true);
        this.f46862e = obtainStyledAttributes.getBoolean(1, false);
        this.f46863f = obtainStyledAttributes.getText(2);
        obtainStyledAttributes.recycle();
    }

    public final void e() {
        this.f46859b.clearFocus();
        this.f46859b.requestFocus();
        EditText editText = this.f46859b;
        editText.setSelection(editText.getText().length());
        this.f46859b.sendAccessibilityEvent(8);
    }

    public final void f(@Nullable a aVar) {
        this.f46865h = aVar;
    }

    public final void g(boolean z10) {
        this.f46861d = z10;
    }

    public final void h(boolean z10) {
        this.f46862e = z10;
    }

    public final void i(@Nullable CharSequence charSequence) {
        this.f46863f = charSequence;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00de  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00ee  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(@org.jetbrains.annotations.NotNull androidx.core.view.accessibility.f0 r16, @org.jetbrains.annotations.NotNull android.widget.EditText r17, @org.jetbrains.annotations.Nullable java.lang.CharSequence r18, @org.jetbrains.annotations.Nullable java.lang.CharSequence r19, @org.jetbrains.annotations.Nullable java.lang.CharSequence r20, @org.jetbrains.annotations.Nullable java.lang.CharSequence r21, @org.jetbrains.annotations.Nullable java.lang.CharSequence r22, @org.jetbrains.annotations.Nullable java.lang.CharSequence r23, @org.jetbrains.annotations.Nullable java.lang.CharSequence r24, boolean r25) {
        /*
            r15 = this;
            r0 = r15
            r1 = r16
            r2 = r19
            r3 = r24
            java.lang.String r4 = "info"
            kotlin.jvm.internal.f0.p(r1, r4)
            java.lang.String r4 = "internalEditText"
            r5 = r17
            kotlin.jvm.internal.f0.p(r5, r4)
            r4 = r18
            java.lang.CharSequence r4 = r15.b(r4)
            android.text.Editable r6 = r17.getText()
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            r8 = 1
            r7 = r7 ^ r8
            r17.isFocused()
            r9 = 0
            if (r3 == 0) goto L_0x0032
            int r10 = r24.length()
            if (r10 != 0) goto L_0x0030
            goto L_0x0032
        L_0x0030:
            r10 = r9
            goto L_0x0033
        L_0x0032:
            r10 = r8
        L_0x0033:
            r11 = 2
            r12 = 0
            if (r10 != 0) goto L_0x0055
            if (r2 == 0) goto L_0x0042
            int r10 = r19.length()
            if (r10 != 0) goto L_0x0040
            goto L_0x0042
        L_0x0040:
            r10 = r9
            goto L_0x0043
        L_0x0042:
            r10 = r8
        L_0x0043:
            if (r10 != 0) goto L_0x0055
            boolean r10 = android.text.TextUtils.equals(r3, r2)
            if (r10 != 0) goto L_0x0051
            boolean r3 = kotlin.text.StringsKt__StringsKt.V2(r3, r2, r9, r11, r12)
            if (r3 == 0) goto L_0x0055
        L_0x0051:
            r3 = r23
            r10 = r8
            goto L_0x0058
        L_0x0055:
            r3 = r23
            r10 = r9
        L_0x0058:
            boolean r13 = android.text.TextUtils.equals(r3, r2)
            if (r13 != 0) goto L_0x0065
            if (r25 == 0) goto L_0x0063
            if (r10 == 0) goto L_0x0063
            goto L_0x0065
        L_0x0063:
            r10 = r9
            goto L_0x0066
        L_0x0065:
            r10 = r8
        L_0x0066:
            r1.E1(r9)
            android.content.Context r13 = r0.f46860c
            int r14 = pb.b.o.tpds_textfield_passwd
            java.lang.String r13 = r13.getString(r14)
            java.lang.String r14 = "context.getString(R.string.tpds_textfield_passwd)"
            kotlin.jvm.internal.f0.o(r13, r14)
            boolean r14 = com.tplink.design.extentions.f.e(r17)
            if (r14 == 0) goto L_0x00b7
            boolean r14 = android.text.TextUtils.isEmpty(r23)
            if (r14 == 0) goto L_0x0087
            boolean r10 = android.text.TextUtils.equals(r13, r2)
            goto L_0x0088
        L_0x0087:
            r13 = r3
        L_0x0088:
            android.text.method.TransformationMethod r3 = r17.getTransformationMethod()
            boolean r3 = r3 instanceof android.text.method.PasswordTransformationMethod
            if (r3 == 0) goto L_0x00b8
            int r3 = r6.length()
            android.content.Context r4 = r0.f46860c
            if (r3 <= r8) goto L_0x00a7
            int r5 = pb.b.o.tpds_textfield_input_passwd_characters
            java.lang.Object[] r6 = new java.lang.Object[r8]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r6[r9] = r3
            java.lang.String r3 = r4.getString(r5, r6)
            goto L_0x00b5
        L_0x00a7:
            int r5 = pb.b.o.tpds_textfield_input_passwd_character
            java.lang.Object[] r6 = new java.lang.Object[r8]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r6[r9] = r3
            java.lang.String r3 = r4.getString(r5, r6)
        L_0x00b5:
            r4 = r3
            goto L_0x00b8
        L_0x00b7:
            r13 = r3
        L_0x00b8:
            java.lang.String r3 = ", "
            r5 = r20
            java.lang.CharSequence r5 = com.tplink.design.extentions.f.a(r13, r5, r3)
            r0.f46864g = r5
            r6 = 3
            java.lang.String[] r6 = new java.lang.String[r6]
            java.lang.String r13 = ""
            if (r5 != 0) goto L_0x00ca
            r5 = r13
        L_0x00ca:
            java.lang.String r5 = r5.toString()
            r6[r9] = r5
            if (r21 != 0) goto L_0x00d4
            r5 = r13
            goto L_0x00d6
        L_0x00d4:
            r5 = r21
        L_0x00d6:
            java.lang.String r5 = r5.toString()
            r6[r8] = r5
            if (r22 != 0) goto L_0x00e0
            r5 = r13
            goto L_0x00e2
        L_0x00e0:
            r5 = r22
        L_0x00e2:
            java.lang.String r5 = r5.toString()
            r6[r11] = r5
            java.lang.String r5 = com.tplink.design.util.accessibility.g.u(r6, r12, r11, r12)
            if (r7 == 0) goto L_0x00f2
            java.lang.CharSequence r5 = com.tplink.design.extentions.f.a(r5, r4, r3)
        L_0x00f2:
            r1.O1(r5)
            r1.r1(r12)
            r1.k1(r13)
            java.lang.String r3 = "."
            r1.o1(r3)
            boolean r3 = r0.f46862e
            if (r3 == 0) goto L_0x010b
            if (r10 != 0) goto L_0x010b
            if (r7 != 0) goto L_0x010b
            r1.S1(r2)
        L_0x010b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.text.i.j(androidx.core.view.accessibility.f0, android.widget.EditText, java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, java.lang.CharSequence, boolean):void");
    }
}
