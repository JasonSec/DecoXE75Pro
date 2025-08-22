package androidx.window.embedding;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import androidx.window.core.ExperimentalWindowApi;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0014\u001a\u00020\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0010\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007J\u0013\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016R\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0013R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0015\u0010\u0019¨\u0006\u001d"}, d2 = {"Landroidx/window/embedding/u;", "", "Landroid/app/Activity;", "primaryActivity", "secondaryActivity", "", "e", "Landroid/content/Intent;", "secondaryActivityIntent", "d", "other", "equals", "", "hashCode", "", "toString", "Landroid/content/ComponentName;", "a", "Landroid/content/ComponentName;", "()Landroid/content/ComponentName;", "primaryActivityName", "b", "c", "secondaryActivityName", "Ljava/lang/String;", "()Ljava/lang/String;", "secondaryActivityIntentAction", "<init>", "(Landroid/content/ComponentName;Landroid/content/ComponentName;Ljava/lang/String;)V", "window_release"}, k = 1, mv = {1, 6, 0})
@ExperimentalWindowApi
public final class u {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ComponentName f15360a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ComponentName f15361b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f15362c;

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00d5  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x013c  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0148  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public u(@org.jetbrains.annotations.NotNull android.content.ComponentName r18, @org.jetbrains.annotations.NotNull android.content.ComponentName r19, @org.jetbrains.annotations.Nullable java.lang.String r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            java.lang.String r3 = "primaryActivityName"
            kotlin.jvm.internal.f0.p(r1, r3)
            java.lang.String r3 = "secondaryActivityName"
            kotlin.jvm.internal.f0.p(r2, r3)
            r17.<init>()
            r0.f15360a = r1
            r0.f15361b = r2
            r3 = r20
            r0.f15362c = r3
            java.lang.String r7 = r18.getPackageName()
            java.lang.String r3 = "primaryActivityName.packageName"
            kotlin.jvm.internal.f0.o(r7, r3)
            java.lang.String r14 = r18.getClassName()
            java.lang.String r1 = "primaryActivityName.className"
            kotlin.jvm.internal.f0.o(r14, r1)
            java.lang.String r15 = r19.getPackageName()
            java.lang.String r1 = "secondaryActivityName.packageName"
            kotlin.jvm.internal.f0.o(r15, r1)
            java.lang.String r13 = r19.getClassName()
            java.lang.String r1 = "secondaryActivityName.className"
            kotlin.jvm.internal.f0.o(r13, r1)
            int r1 = r7.length()
            r16 = 1
            r12 = 0
            if (r1 != 0) goto L_0x004b
            r1 = r16
            goto L_0x004c
        L_0x004b:
            r1 = r12
        L_0x004c:
            if (r1 != 0) goto L_0x005d
            int r1 = r15.length()
            if (r1 != 0) goto L_0x0057
            r1 = r16
            goto L_0x0058
        L_0x0057:
            r1 = r12
        L_0x0058:
            if (r1 != 0) goto L_0x005d
            r1 = r16
            goto L_0x005e
        L_0x005d:
            r1 = r12
        L_0x005e:
            if (r1 == 0) goto L_0x0148
            int r1 = r14.length()
            if (r1 != 0) goto L_0x0069
            r1 = r16
            goto L_0x006a
        L_0x0069:
            r1 = r12
        L_0x006a:
            if (r1 != 0) goto L_0x007b
            int r1 = r13.length()
            if (r1 != 0) goto L_0x0075
            r1 = r16
            goto L_0x0076
        L_0x0075:
            r1 = r12
        L_0x0076:
            if (r1 != 0) goto L_0x007b
            r1 = r16
            goto L_0x007c
        L_0x007b:
            r1 = r12
        L_0x007c:
            if (r1 == 0) goto L_0x013c
            java.lang.String r11 = "*"
            r10 = 2
            r9 = 0
            boolean r1 = kotlin.text.StringsKt__StringsKt.V2(r7, r11, r12, r10, r9)
            if (r1 == 0) goto L_0x009e
            java.lang.String r2 = "*"
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            r1 = r7
            int r1 = kotlin.text.StringsKt__StringsKt.r3(r1, r2, r3, r4, r5, r6)
            int r2 = r7.length()
            int r2 = r2 + -1
            if (r1 != r2) goto L_0x009c
            goto L_0x009e
        L_0x009c:
            r1 = r12
            goto L_0x00a0
        L_0x009e:
            r1 = r16
        L_0x00a0:
            java.lang.String r2 = "Wildcard in package name is only allowed at the end."
            if (r1 == 0) goto L_0x0132
            boolean r1 = kotlin.text.StringsKt__StringsKt.V2(r14, r11, r12, r10, r9)
            if (r1 == 0) goto L_0x00ca
            java.lang.String r1 = "*"
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            r8 = r14
            r7 = r9
            r9 = r1
            r1 = r10
            r10 = r3
            r3 = r11
            r11 = r4
            r4 = r12
            r12 = r5
            r5 = r13
            r13 = r6
            int r6 = kotlin.text.StringsKt__StringsKt.r3(r8, r9, r10, r11, r12, r13)
            int r8 = r14.length()
            int r8 = r8 + -1
            if (r6 != r8) goto L_0x00c8
            goto L_0x00cf
        L_0x00c8:
            r12 = r4
            goto L_0x00d1
        L_0x00ca:
            r7 = r9
            r1 = r10
            r3 = r11
            r4 = r12
            r5 = r13
        L_0x00cf:
            r12 = r16
        L_0x00d1:
            java.lang.String r6 = "Wildcard in class name is only allowed at the end."
            if (r12 == 0) goto L_0x0128
            boolean r8 = kotlin.text.StringsKt__StringsKt.V2(r15, r3, r4, r1, r7)
            if (r8 == 0) goto L_0x00f1
            java.lang.String r9 = "*"
            r10 = 0
            r11 = 0
            r12 = 6
            r13 = 0
            r8 = r15
            int r8 = kotlin.text.StringsKt__StringsKt.r3(r8, r9, r10, r11, r12, r13)
            int r9 = r15.length()
            int r9 = r9 + -1
            if (r8 != r9) goto L_0x00ef
            goto L_0x00f1
        L_0x00ef:
            r12 = r4
            goto L_0x00f3
        L_0x00f1:
            r12 = r16
        L_0x00f3:
            if (r12 == 0) goto L_0x011e
            boolean r1 = kotlin.text.StringsKt__StringsKt.V2(r5, r3, r4, r1, r7)
            if (r1 == 0) goto L_0x0111
            java.lang.String r9 = "*"
            r10 = 0
            r11 = 0
            r12 = 6
            r13 = 0
            r8 = r5
            int r1 = kotlin.text.StringsKt__StringsKt.r3(r8, r9, r10, r11, r12, r13)
            int r2 = r5.length()
            int r2 = r2 + -1
            if (r1 != r2) goto L_0x010f
            goto L_0x0111
        L_0x010f:
            r16 = r4
        L_0x0111:
            if (r16 == 0) goto L_0x0114
            return
        L_0x0114:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r6.toString()
            r1.<init>(r2)
            throw r1
        L_0x011e:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0128:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r6.toString()
            r1.<init>(r2)
            throw r1
        L_0x0132:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x013c:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Activity class name must not be empty."
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0148:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Package name must not be empty"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.window.embedding.u.<init>(android.content.ComponentName, android.content.ComponentName, java.lang.String):void");
    }

    @NotNull
    public final ComponentName a() {
        return this.f15360a;
    }

    @Nullable
    public final String b() {
        return this.f15362c;
    }

    @NotNull
    public final ComponentName c() {
        return this.f15361b;
    }

    public final boolean d(@NotNull Activity activity, @NotNull Intent intent) {
        f0.p(activity, "primaryActivity");
        f0.p(intent, "secondaryActivityIntent");
        ComponentName componentName = activity.getComponentName();
        r rVar = r.f15348a;
        if (!rVar.b(componentName, this.f15360a) || !rVar.b(intent.getComponent(), this.f15361b)) {
            return false;
        }
        String str = this.f15362c;
        return str == null || f0.g(str, intent.getAction());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003e, code lost:
        if (d(r6, r7) != false) goto L_0x0042;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(@org.jetbrains.annotations.NotNull android.app.Activity r6, @org.jetbrains.annotations.NotNull android.app.Activity r7) {
        /*
            r5 = this;
            java.lang.String r0 = "primaryActivity"
            kotlin.jvm.internal.f0.p(r6, r0)
            java.lang.String r0 = "secondaryActivity"
            kotlin.jvm.internal.f0.p(r7, r0)
            androidx.window.embedding.r r0 = androidx.window.embedding.r.f15348a
            android.content.ComponentName r1 = r6.getComponentName()
            android.content.ComponentName r2 = r5.f15360a
            boolean r1 = r0.b(r1, r2)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0028
            android.content.ComponentName r1 = r7.getComponentName()
            android.content.ComponentName r4 = r5.f15361b
            boolean r0 = r0.b(r1, r4)
            if (r0 == 0) goto L_0x0028
            r0 = r2
            goto L_0x0029
        L_0x0028:
            r0 = r3
        L_0x0029:
            android.content.Intent r1 = r7.getIntent()
            if (r1 == 0) goto L_0x0043
            if (r0 == 0) goto L_0x0041
            android.content.Intent r7 = r7.getIntent()
            java.lang.String r0 = "secondaryActivity.intent"
            kotlin.jvm.internal.f0.o(r7, r0)
            boolean r6 = r5.d(r6, r7)
            if (r6 == 0) goto L_0x0041
            goto L_0x0042
        L_0x0041:
            r2 = r3
        L_0x0042:
            r0 = r2
        L_0x0043:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.window.embedding.u.e(android.app.Activity, android.app.Activity):boolean");
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return f0.g(this.f15360a, uVar.f15360a) && f0.g(this.f15361b, uVar.f15361b) && f0.g(this.f15362c, uVar.f15362c);
    }

    public int hashCode() {
        int hashCode = ((this.f15360a.hashCode() * 31) + this.f15361b.hashCode()) * 31;
        String str = this.f15362c;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "SplitPairFilter{primaryActivityName=" + this.f15360a + ", secondaryActivityName=" + this.f15361b + ", secondaryActivityAction=" + this.f15362c + '}';
    }
}
