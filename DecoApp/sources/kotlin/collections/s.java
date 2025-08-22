package kotlin.collections;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00028\u0000X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"Lkotlin/collections/s;", "", "", "b", "Z", "brittleContainsOptimizationEnabled", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
public final class s {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final s f92334a = new s();
    @JvmField

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f92335b;

    static {
        String property = System.getProperty("kotlin.collections.convert_arg_to_set_in_removeAll");
        f92335b = property != null ? Boolean.parseBoolean(property) : false;
    }

    private s() {
    }
}
