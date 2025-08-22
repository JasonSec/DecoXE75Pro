package com.tplink.apps.extensions.inputmethod;

import android.text.InputFilter;
import android.text.TextWatcher;
import android.widget.EditText;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0005B\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J(\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016J(\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/extensions/inputmethod/b;", "Landroid/text/TextWatcher;", "", "address", "", "a", "", "s", "", "start", "count", "after", "Lkotlin/d1;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Landroid/widget/EditText;", "Landroid/widget/EditText;", "edit", "b", "Z", "isDel", "c", "Ljava/lang/String;", "beforeText", "<init>", "(Landroid/widget/EditText;)V", "d", "extensions_release"}, k = 1, mv = {1, 7, 1})
public class b implements TextWatcher {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f29713d = new a((u) null);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final Regex f29714e = new Regex("[A-Fa-f0-9]{0,2}");
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final Regex f29715f = new Regex("([A-Fa-f0-9]{2}-)[A-Fa-f0-9]{0,2}");
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final Regex f29716g = new Regex("([A-Fa-f0-9]{2}-){2}[A-Fa-f0-9]{0,2}");
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final Regex f29717h = new Regex("([A-Fa-f0-9]{2}-){3}[A-Fa-f0-9]{0,2}");
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final Regex f29718i = new Regex("([A-Fa-f0-9]{2}-){4}[A-Fa-f0-9]{0,2}");
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final Regex f29719j = new Regex("([A-Fa-f0-9]{2}-){5}[A-Fa-f0-9]{0,2}");
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final EditText f29720a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f29721b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f29722c;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0002X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u0012\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0002X\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u0012\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0002X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u0012\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0002X\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u0012\u0004\b\u000e\u0010\u0006R\u001a\u0010\u000f\u001a\u00020\u00028\u0002X\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u0012\u0004\b\u0010\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/tplink/apps/extensions/inputmethod/b$a;", "", "Lkotlin/text/Regex;", "macAddressRegex1", "Lkotlin/text/Regex;", "getMacAddressRegex1$annotations", "()V", "macAddressRegex2", "getMacAddressRegex2$annotations", "macAddressRegex3", "getMacAddressRegex3$annotations", "macAddressRegex4", "getMacAddressRegex4$annotations", "macAddressRegex5", "getMacAddressRegex5$annotations", "macAddressRegex6", "getMacAddressRegex6$annotations", "<init>", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        private static /* synthetic */ void a() {
        }

        @JvmStatic
        private static /* synthetic */ void b() {
        }

        @JvmStatic
        private static /* synthetic */ void c() {
        }

        @JvmStatic
        private static /* synthetic */ void d() {
        }

        @JvmStatic
        private static /* synthetic */ void e() {
        }

        @JvmStatic
        private static /* synthetic */ void f() {
        }
    }

    public b(@NotNull EditText editText) {
        f0.p(editText, "edit");
        this.f29720a = editText;
        editText.setFilters(new InputFilter[]{new InputFilter.AllCaps(), new InputFilter.LengthFilter(17)});
    }

    private final boolean a(String str) {
        if (xd.b.i(str)) {
            return true;
        }
        f0.m(str);
        return (str.length() < 3 ? f29714e : str.length() < 6 ? f29715f : str.length() < 9 ? f29716g : str.length() < 12 ? f29717h : str.length() < 15 ? f29718i : f29719j).matches(str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x009b A[LOOP:1: B:24:0x0097->B:26:0x009b, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void afterTextChanged(@org.jetbrains.annotations.NotNull android.text.Editable r10) {
        /*
            r9 = this;
            java.lang.String r0 = "s"
            kotlin.jvm.internal.f0.p(r10, r0)
            java.lang.String r1 = r10.toString()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L_0x0010
            return
        L_0x0010:
            boolean r0 = r9.a(r1)
            java.lang.String r7 = "-"
            r8 = 1
            if (r0 != 0) goto L_0x00ec
            java.lang.String r10 = r9.f29722c
            boolean r10 = r9.a(r10)
            if (r10 == 0) goto L_0x00d1
            kotlin.text.Regex r10 = new kotlin.text.Regex
            java.lang.String r0 = "^[0-9a-fA-F-]+$"
            r10.<init>((java.lang.String) r0)
            boolean r10 = r10.matches(r1)
            if (r10 == 0) goto L_0x00d1
            java.lang.String r2 = "-"
            java.lang.String r3 = ""
            r4 = 0
            r5 = 4
            r6 = 0
            java.lang.String r10 = kotlin.text.u.k2(r1, r2, r3, r4, r5, r6)
            kotlin.text.Regex r0 = new kotlin.text.Regex
            java.lang.String r1 = ""
            r0.<init>((java.lang.String) r1)
            r2 = 0
            java.util.List r10 = r0.split(r10, r2)
            boolean r0 = r10.isEmpty()
            if (r0 != 0) goto L_0x0076
            int r0 = r10.size()
            java.util.ListIterator r0 = r10.listIterator(r0)
        L_0x0053:
            boolean r3 = r0.hasPrevious()
            if (r3 == 0) goto L_0x0076
            java.lang.Object r3 = r0.previous()
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.length()
            if (r3 != 0) goto L_0x0067
            r3 = r8
            goto L_0x0068
        L_0x0067:
            r3 = r2
        L_0x0068:
            if (r3 != 0) goto L_0x0053
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            int r0 = r0.nextIndex()
            int r0 = r0 + r8
            java.util.List r10 = kotlin.collections.CollectionsKt___CollectionsKt.E5(r10, r0)
            goto L_0x007a
        L_0x0076:
            java.util.List r10 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x007a:
            java.util.Collection r10 = (java.util.Collection) r10
            java.lang.String[] r0 = new java.lang.String[r2]
            java.lang.Object[] r10 = r10.toArray(r0)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>"
            kotlin.jvm.internal.f0.n(r10, r0)
            java.lang.String[] r10 = (java.lang.String[]) r10
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r3 = r10[r2]
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r3)
            if (r1 == 0) goto L_0x0097
            r2 = r8
        L_0x0097:
            int r1 = r10.length
            int r1 = r1 - r8
            if (r2 >= r1) goto L_0x00ad
            r1 = r10[r2]
            r0.append(r1)
            int r1 = r2 + 1
            r1 = r10[r1]
            r0.append(r1)
            r0.append(r7)
            int r2 = r2 + 2
            goto L_0x0097
        L_0x00ad:
            int r1 = r10.length
            int r1 = r1 - r8
            if (r2 != r1) goto L_0x00b6
            r10 = r10[r2]
            r0.append(r10)
        L_0x00b6:
            android.widget.EditText r10 = r9.f29720a
            java.lang.String r0 = r0.toString()
        L_0x00bc:
            r10.setText(r0)
            android.widget.EditText r10 = r9.f29720a
            android.text.Editable r0 = r10.getText()
            java.lang.String r0 = r0.toString()
            int r0 = r0.length()
            r10.setSelection(r0)
            return
        L_0x00d1:
            java.lang.String r10 = r9.f29722c
            if (r10 == 0) goto L_0x00eb
            android.widget.EditText r0 = r9.f29720a
            r0.setText(r10)
            android.widget.EditText r10 = r9.f29720a
            android.text.Editable r0 = r10.getText()
            java.lang.String r0 = r0.toString()
            int r0 = r0.length()
            r10.setSelection(r0)
        L_0x00eb:
            return
        L_0x00ec:
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r2 = "getDefault()"
            kotlin.jvm.internal.f0.o(r0, r2)
            java.lang.String r0 = r1.toUpperCase(r0)
            java.lang.String r3 = "this as java.lang.String).toUpperCase(locale)"
            kotlin.jvm.internal.f0.o(r0, r3)
            boolean r0 = kotlin.jvm.internal.f0.g(r1, r0)
            if (r0 != 0) goto L_0x0115
            android.widget.EditText r10 = r9.f29720a
            java.util.Locale r0 = java.util.Locale.getDefault()
            kotlin.jvm.internal.f0.o(r0, r2)
            java.lang.String r0 = r1.toUpperCase(r0)
            kotlin.jvm.internal.f0.o(r0, r3)
            goto L_0x00bc
        L_0x0115:
            int r0 = r10.length()
            int r0 = r0 % 3
            r1 = 2
            if (r0 != r1) goto L_0x013e
            boolean r0 = r9.f29721b
            if (r0 == 0) goto L_0x012f
            int r0 = r10.length()
            int r0 = r0 - r8
            int r1 = r10.length()
            r10.delete(r0, r1)
            goto L_0x013e
        L_0x012f:
            int r0 = r10.length()
            r1 = 15
            if (r0 >= r1) goto L_0x013e
            int r0 = r10.length()
            r10.insert(r0, r7)
        L_0x013e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.extensions.inputmethod.b.afterTextChanged(android.text.Editable):void");
    }

    public void beforeTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
        f0.p(charSequence, "s");
        this.f29722c = charSequence.toString();
    }

    public void onTextChanged(@NotNull CharSequence charSequence, int i10, int i11, int i12) {
        f0.p(charSequence, "s");
        this.f29721b = i11 > i12;
    }
}
