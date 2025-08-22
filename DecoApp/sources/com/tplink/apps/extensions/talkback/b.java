package com.tplink.apps.extensions.talkback;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J!\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/extensions/talkback/b;", "", "", "a", "Lcom/tplink/apps/extensions/talkback/a;", "b", "actionName", "actionListener", "c", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "h", "(Ljava/lang/String;)V", "Lcom/tplink/apps/extensions/talkback/a;", "e", "()Lcom/tplink/apps/extensions/talkback/a;", "g", "(Lcom/tplink/apps/extensions/talkback/a;)V", "<init>", "(Ljava/lang/String;Lcom/tplink/apps/extensions/talkback/a;)V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f29807a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private a f29808b;

    public b(@Nullable String str, @Nullable a aVar) {
        this.f29807a = str;
        this.f29808b = aVar;
    }

    public static /* synthetic */ b d(b bVar, String str, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bVar.f29807a;
        }
        if ((i10 & 2) != 0) {
            aVar = bVar.f29808b;
        }
        return bVar.c(str, aVar);
    }

    @Nullable
    public final String a() {
        return this.f29807a;
    }

    @Nullable
    public final a b() {
        return this.f29808b;
    }

    @NotNull
    public final b c(@Nullable String str, @Nullable a aVar) {
        return new b(str, aVar);
    }

    @Nullable
    public final a e() {
        return this.f29808b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f0.g(this.f29807a, bVar.f29807a) && f0.g(this.f29808b, bVar.f29808b);
    }

    @Nullable
    public final String f() {
        return this.f29807a;
    }

    public final void g(@Nullable a aVar) {
        this.f29808b = aVar;
    }

    public final void h(@Nullable String str) {
        this.f29807a = str;
    }

    public int hashCode() {
        String str = this.f29807a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        a aVar = this.f29808b;
        if (aVar != null) {
            i10 = aVar.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "AccessibilityActionNode(actionName=" + this.f29807a + ", actionListener=" + this.f29808b + ')';
    }
}
