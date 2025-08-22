package com.tplink.design.menu;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b-\b\b\u0018\u00002\u00020\u0001:\u00015BI\b\u0007\u0012\b\b\u0003\u0010\u000b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b+\u0010,B\u001d\b\u0016\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0003\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b+\u0010-B\u001f\b\u0016\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b+\u0010.B'\b\u0016\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0003\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b+\u0010/B)\b\u0016\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b+\u00100B)\b\u0016\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0003\u0010\r\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b+\u00101B+\b\u0016\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\r\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b+\u00102B3\b\u0016\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0003\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b+\u00103B5\b\u0016\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b+\u00104J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003JI\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u000b\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0010\u001a\u00020\tHÆ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b \u0010\u0018\"\u0004\b!\u0010\u001aR\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001aR$\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001b\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u00066"}, d2 = {"Lcom/tplink/design/menu/TPSimplePopupMenuItem;", "", "", "a", "", "b", "c", "d", "e", "", "f", "itemTitleId", "itemTitle", "itemIconId", "maxLines", "itemContentDescription", "itemSelectedStatus", "g", "toString", "hashCode", "other", "equals", "I", "m", "()I", "s", "(I)V", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "r", "(Ljava/lang/String;)V", "j", "p", "n", "t", "i", "o", "Z", "k", "()Z", "q", "(Z)V", "<init>", "(ILjava/lang/String;IILjava/lang/String;Z)V", "(II)V", "(Ljava/lang/String;I)V", "(III)V", "(Ljava/lang/String;II)V", "(IILjava/lang/String;)V", "(Ljava/lang/String;ILjava/lang/String;)V", "(IIILjava/lang/String;)V", "(Ljava/lang/String;IILjava/lang/String;)V", "Builder", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class TPSimplePopupMenuItem {

    /* renamed from: a  reason: collision with root package name */
    private int f46432a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f46433b;

    /* renamed from: c  reason: collision with root package name */
    private int f46434c;

    /* renamed from: d  reason: collision with root package name */
    private int f46435d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private String f46436e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f46437f;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007J\u0010\u0010\u000b\u001a\u00020\u00002\b\b\u0001\u0010\n\u001a\u00020\u0004J\u0010\u0010\r\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u0004J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0007R\u001b\u0010\u0016\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/tplink/design/menu/TPSimplePopupMenuItem$Builder;", "", "Lcom/tplink/design/menu/TPSimplePopupMenuItem;", "a", "", "maxLines", "h", "", "itemTitle", "f", "itemTitleId", "g", "itemIconId", "d", "", "itemSelectedStatus", "e", "itemContentDescription", "c", "Lkotlin/p;", "b", "()Lcom/tplink/design/menu/TPSimplePopupMenuItem;", "popupMenuItem", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class Builder {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final p f46438a = r.a(TPSimplePopupMenuItem$Builder$popupMenuItem$2.f46439a);

        private final TPSimplePopupMenuItem b() {
            return (TPSimplePopupMenuItem) this.f46438a.getValue();
        }

        @NotNull
        public final TPSimplePopupMenuItem a() {
            return b();
        }

        @NotNull
        public final Builder c(@NotNull String str) {
            f0.p(str, "itemContentDescription");
            b().o(str);
            return this;
        }

        @NotNull
        public final Builder d(@DrawableRes int i10) {
            b().p(i10);
            return this;
        }

        @NotNull
        public final Builder e(boolean z10) {
            b().q(z10);
            return this;
        }

        @NotNull
        public final Builder f(@NotNull String str) {
            f0.p(str, "itemTitle");
            b().r(str);
            return this;
        }

        @NotNull
        public final Builder g(@StringRes int i10) {
            b().s(i10);
            return this;
        }

        @NotNull
        public final Builder h(int i10) {
            b().t(i10);
            return this;
        }
    }

    @JvmOverloads
    public TPSimplePopupMenuItem() {
        this(0, (String) null, 0, 0, (String) null, false, 63, (u) null);
    }

    @JvmOverloads
    public TPSimplePopupMenuItem(@StringRes int i10) {
        this(i10, (String) null, 0, 0, (String) null, false, 62, (u) null);
    }

    public TPSimplePopupMenuItem(@StringRes int i10, @DrawableRes int i11) {
        this(i10, (String) null, i11, 0, (String) null, false, 56, (u) null);
    }

    public TPSimplePopupMenuItem(@StringRes int i10, @DrawableRes int i11, int i12) {
        this(i10, (String) null, i11, i12, (String) null, false, 48, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPSimplePopupMenuItem(int i10, int i11, int i12, int i13, u uVar) {
        this(i10, (i13 & 2) != 0 ? 0 : i11, (i13 & 4) != 0 ? Integer.MAX_VALUE : i12);
    }

    public TPSimplePopupMenuItem(@StringRes int i10, @DrawableRes int i11, int i12, @Nullable String str) {
        this(i10, (String) null, i11, i12, str, false, 32, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPSimplePopupMenuItem(int i10, int i11, int i12, String str, int i13, u uVar) {
        this(i10, (i13 & 2) != 0 ? 0 : i11, (i13 & 4) != 0 ? Integer.MAX_VALUE : i12, (i13 & 8) != 0 ? null : str);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPSimplePopupMenuItem(int i10, int i11, int i12, u uVar) {
        this(i10, (i12 & 2) != 0 ? 0 : i11);
    }

    public TPSimplePopupMenuItem(@StringRes int i10, @DrawableRes int i11, @Nullable String str) {
        this(i10, (String) null, i11, Integer.MAX_VALUE, str, false, 32, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPSimplePopupMenuItem(int i10, int i11, String str, int i12, u uVar) {
        this(i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? null : str);
    }

    @JvmOverloads
    public TPSimplePopupMenuItem(@StringRes int i10, @Nullable String str) {
        this(i10, str, 0, 0, (String) null, false, 60, (u) null);
    }

    @JvmOverloads
    public TPSimplePopupMenuItem(@StringRes int i10, @Nullable String str, @DrawableRes int i11) {
        this(i10, str, i11, 0, (String) null, false, 56, (u) null);
    }

    @JvmOverloads
    public TPSimplePopupMenuItem(@StringRes int i10, @Nullable String str, @DrawableRes int i11, int i12) {
        this(i10, str, i11, i12, (String) null, false, 48, (u) null);
    }

    @JvmOverloads
    public TPSimplePopupMenuItem(@StringRes int i10, @Nullable String str, @DrawableRes int i11, int i12, @Nullable String str2) {
        this(i10, str, i11, i12, str2, false, 32, (u) null);
    }

    @JvmOverloads
    public TPSimplePopupMenuItem(@StringRes int i10, @Nullable String str, @DrawableRes int i11, int i12, @Nullable String str2, boolean z10) {
        this.f46432a = i10;
        this.f46433b = str;
        this.f46434c = i11;
        this.f46435d = i12;
        this.f46436e = str2;
        this.f46437f = z10;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TPSimplePopupMenuItem(int r6, java.lang.String r7, int r8, int r9, java.lang.String r10, boolean r11, int r12, kotlin.jvm.internal.u r13) {
        /*
            r5 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L_0x0007
            r13 = r0
            goto L_0x0008
        L_0x0007:
            r13 = r6
        L_0x0008:
            r6 = r12 & 2
            r1 = 0
            if (r6 == 0) goto L_0x000f
            r2 = r1
            goto L_0x0010
        L_0x000f:
            r2 = r7
        L_0x0010:
            r6 = r12 & 4
            if (r6 == 0) goto L_0x0016
            r3 = r0
            goto L_0x0017
        L_0x0016:
            r3 = r8
        L_0x0017:
            r6 = r12 & 8
            if (r6 == 0) goto L_0x001e
            r9 = 2147483647(0x7fffffff, float:NaN)
        L_0x001e:
            r4 = r9
            r6 = r12 & 16
            if (r6 == 0) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            r1 = r10
        L_0x0025:
            r6 = r12 & 32
            if (r6 == 0) goto L_0x002b
            r12 = r0
            goto L_0x002c
        L_0x002b:
            r12 = r11
        L_0x002c:
            r6 = r5
            r7 = r13
            r8 = r2
            r9 = r3
            r10 = r4
            r11 = r1
            r6.<init>((int) r7, (java.lang.String) r8, (int) r9, (int) r10, (java.lang.String) r11, (boolean) r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.menu.TPSimplePopupMenuItem.<init>(int, java.lang.String, int, int, java.lang.String, boolean, int, kotlin.jvm.internal.u):void");
    }

    public TPSimplePopupMenuItem(@Nullable String str, @DrawableRes int i10) {
        this(0, str, i10, 0, (String) null, false, 56, (u) null);
    }

    public TPSimplePopupMenuItem(@Nullable String str, @DrawableRes int i10, int i11) {
        this(0, str, i10, i11, (String) null, false, 48, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPSimplePopupMenuItem(String str, int i10, int i11, int i12, u uVar) {
        this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? Integer.MAX_VALUE : i11);
    }

    public TPSimplePopupMenuItem(@Nullable String str, @DrawableRes int i10, int i11, @Nullable String str2) {
        this(0, str, i10, i11, str2, false, 32, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPSimplePopupMenuItem(String str, int i10, int i11, String str2, int i12, u uVar) {
        this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? Integer.MAX_VALUE : i11, (i12 & 8) != 0 ? null : str2);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPSimplePopupMenuItem(String str, int i10, int i11, u uVar) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? 0 : i10);
    }

    public TPSimplePopupMenuItem(@Nullable String str, @DrawableRes int i10, @Nullable String str2) {
        this(0, str, i10, Integer.MAX_VALUE, str2, false, 32, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPSimplePopupMenuItem(String str, int i10, String str2, int i11, u uVar) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? null : str2);
    }

    public static /* synthetic */ TPSimplePopupMenuItem h(TPSimplePopupMenuItem tPSimplePopupMenuItem, int i10, String str, int i11, int i12, String str2, boolean z10, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = tPSimplePopupMenuItem.f46432a;
        }
        if ((i13 & 2) != 0) {
            str = tPSimplePopupMenuItem.f46433b;
        }
        String str3 = str;
        if ((i13 & 4) != 0) {
            i11 = tPSimplePopupMenuItem.f46434c;
        }
        int i14 = i11;
        if ((i13 & 8) != 0) {
            i12 = tPSimplePopupMenuItem.f46435d;
        }
        int i15 = i12;
        if ((i13 & 16) != 0) {
            str2 = tPSimplePopupMenuItem.f46436e;
        }
        String str4 = str2;
        if ((i13 & 32) != 0) {
            z10 = tPSimplePopupMenuItem.f46437f;
        }
        return tPSimplePopupMenuItem.g(i10, str3, i14, i15, str4, z10);
    }

    public final int a() {
        return this.f46432a;
    }

    @Nullable
    public final String b() {
        return this.f46433b;
    }

    public final int c() {
        return this.f46434c;
    }

    public final int d() {
        return this.f46435d;
    }

    @Nullable
    public final String e() {
        return this.f46436e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TPSimplePopupMenuItem)) {
            return false;
        }
        TPSimplePopupMenuItem tPSimplePopupMenuItem = (TPSimplePopupMenuItem) obj;
        return this.f46432a == tPSimplePopupMenuItem.f46432a && f0.g(this.f46433b, tPSimplePopupMenuItem.f46433b) && this.f46434c == tPSimplePopupMenuItem.f46434c && this.f46435d == tPSimplePopupMenuItem.f46435d && f0.g(this.f46436e, tPSimplePopupMenuItem.f46436e) && this.f46437f == tPSimplePopupMenuItem.f46437f;
    }

    public final boolean f() {
        return this.f46437f;
    }

    @NotNull
    public final TPSimplePopupMenuItem g(@StringRes int i10, @Nullable String str, @DrawableRes int i11, int i12, @Nullable String str2, boolean z10) {
        return new TPSimplePopupMenuItem(i10, str, i11, i12, str2, z10);
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.f46432a) * 31;
        String str = this.f46433b;
        int i10 = 0;
        int hashCode2 = (((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f46434c)) * 31) + Integer.hashCode(this.f46435d)) * 31;
        String str2 = this.f46436e;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        int i11 = (hashCode2 + i10) * 31;
        boolean z10 = this.f46437f;
        if (z10) {
            z10 = true;
        }
        return i11 + (z10 ? 1 : 0);
    }

    @Nullable
    public final String i() {
        return this.f46436e;
    }

    public final int j() {
        return this.f46434c;
    }

    public final boolean k() {
        return this.f46437f;
    }

    @Nullable
    public final String l() {
        return this.f46433b;
    }

    public final int m() {
        return this.f46432a;
    }

    public final int n() {
        return this.f46435d;
    }

    public final void o(@Nullable String str) {
        this.f46436e = str;
    }

    public final void p(int i10) {
        this.f46434c = i10;
    }

    public final void q(boolean z10) {
        this.f46437f = z10;
    }

    public final void r(@Nullable String str) {
        this.f46433b = str;
    }

    public final void s(int i10) {
        this.f46432a = i10;
    }

    public final void t(int i10) {
        this.f46435d = i10;
    }

    @NotNull
    public String toString() {
        return "TPSimplePopupMenuItem(itemTitleId=" + this.f46432a + ", itemTitle=" + this.f46433b + ", itemIconId=" + this.f46434c + ", maxLines=" + this.f46435d + ", itemContentDescription=" + this.f46436e + ", itemSelectedStatus=" + this.f46437f + ')';
    }
}
