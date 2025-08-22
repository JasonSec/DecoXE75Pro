package com.zyyoona7.wheel.formatter;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\bB\u0013\b\u0007\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/zyyoona7/wheel/formatter/a;", "Lcom/zyyoona7/wheel/formatter/b;", "", "", "format", "<init>", "(Ljava/lang/String;)V", "b", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class a extends b<Integer> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final C0529a f80204b = new C0529a((u) null);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final String f80205c = "%d";
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final String f80206d = "%02d";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/zyyoona7/wheel/formatter/a$a;", "", "", "DEFAULT_INT_FORMAT", "Ljava/lang/String;", "SINGLE_INT_FORMAT", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.zyyoona7.wheel.formatter.a$a  reason: collision with other inner class name */
    public static final class C0529a {
        private C0529a() {
        }

        public /* synthetic */ C0529a(u uVar) {
            this();
        }
    }

    @JvmOverloads
    public a() {
        this((String) null, 1, (u) null);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public a(@NotNull String str) {
        super(str);
        f0.p(str, "format");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(String str, int i10, u uVar) {
        this((i10 & 1) != 0 ? "%02d" : str);
    }
}
