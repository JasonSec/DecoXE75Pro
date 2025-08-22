package tp;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.tpresourceupdate.b;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.koin.core.error.NoParameterFoundException;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\bB!\b\u0000\u0012\u0016\u0010\u0016\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0013\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001H\bJ\u0016\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0002H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0016\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0016\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0002H\u0002¢\u0006\u0004\b\f\u0010\tJ\u0016\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0002H\u0002¢\u0006\u0004\b\r\u0010\tJ\u001e\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u0006\u0010\u000f\u001a\u00020\u0003J\u0006\u0010\u0011\u001a\u00020\u0010J\u0006\u0010\u0012\u001a\u00020\u0010R!\u0010\u0016\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u00138\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0004\u0010\u0015¨\u0006\u0019"}, d2 = {"Ltp/a;", "", "T", "", "i", "f", "(I)Ljava/lang/Object;", "g", "a", "()Ljava/lang/Object;", "b", "c", "d", "e", "h", "l", "", "j", "k", "", "[Ljava/lang/Object;", "()[Ljava/lang/Object;", "values", "<init>", "([Ljava/lang/Object;)V", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class a {

    /* renamed from: b  reason: collision with root package name */
    public static final int f104381b = 5;

    /* renamed from: c  reason: collision with root package name */
    public static final C0746a f104382c = new C0746a((u) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Object[] f104383a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Ltp/a$a;", "", "", "MAX_PARAMS", "I", "<init>", "()V", "koin-core"}, k = 1, mv = {1, 4, 0})
    /* renamed from: tp.a$a  reason: collision with other inner class name */
    public static final class C0746a {
        private C0746a() {
        }

        public /* synthetic */ C0746a(u uVar) {
            this();
        }
    }

    public a(@NotNull Object... objArr) {
        f0.q(objArr, b.f79973j);
        this.f104383a = objArr;
    }

    private final <T> T f(int i10) {
        T[] tArr = this.f104383a;
        if (tArr.length > i10) {
            return tArr[i10];
        }
        throw new NoParameterFoundException("Can't get parameter value #" + i10 + " from " + this);
    }

    private final <T> Object g() {
        for (Object obj : i()) {
            f0.y(3, ExifInterface.GPS_DIRECTION_TRUE);
            if (obj instanceof Object) {
                return obj;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final <T> T a() {
        return f(0);
    }

    public final <T> T b() {
        return f(1);
    }

    public final <T> T c() {
        return f(2);
    }

    public final <T> T d() {
        return f(3);
    }

    public final <T> T e() {
        return f(4);
    }

    public final <T> T h(int i10) {
        return this.f104383a[i10];
    }

    @NotNull
    public final Object[] i() {
        return this.f104383a;
    }

    public final boolean j() {
        return l() == 0;
    }

    public final boolean k() {
        return !j();
    }

    public final int l() {
        return this.f104383a.length;
    }
}
