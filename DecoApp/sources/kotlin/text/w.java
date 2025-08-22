package kotlin.text;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"Lkotlin/text/w;", "", "", "b", "Ljava/lang/String;", "LINE_SEPARATOR", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class w {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final w f92892a = new w();
    @NotNull
    @JvmField

    /* renamed from: b  reason: collision with root package name */
    public static final String f92893b;

    static {
        String property = System.getProperty("line.separator");
        f0.m(property);
        f92893b = property;
    }

    private w() {
    }
}
