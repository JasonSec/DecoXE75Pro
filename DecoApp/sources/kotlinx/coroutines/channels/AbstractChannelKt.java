package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u0004\u0018\u00010\u0001H\bø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u0006\u0012\u0002\b\u00030\u0005H\bø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0006\"\u0014\u0010\b\u001a\u00020\u00078\u0000XT¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u0014\u0010\n\u001a\u00020\u00078\u0000XT¢\u0006\u0006\n\u0004\b\n\u0010\t\"\u001a\u0010\f\u001a\u00020\u000b8\u0000X\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u0012\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0010\u001a\u00020\u000b8\u0000X\u0004¢\u0006\f\n\u0004\b\u0010\u0010\r\u0012\u0004\b\u0011\u0010\u000f\"\u001a\u0010\u0012\u001a\u00020\u000b8\u0000X\u0004¢\u0006\f\n\u0004\b\u0012\u0010\r\u0012\u0004\b\u0013\u0010\u000f\"\u001a\u0010\u0014\u001a\u00020\u000b8\u0000X\u0004¢\u0006\f\n\u0004\b\u0014\u0010\r\u0012\u0004\b\u0015\u0010\u000f\"\u001a\u0010\u0016\u001a\u00020\u000b8\u0000X\u0004¢\u0006\f\n\u0004\b\u0016\u0010\r\u0012\u0004\b\u0017\u0010\u000f\"\u001a\u0010\u0018\u001a\u00020\u000b8\u0000X\u0004¢\u0006\f\n\u0004\b\u0018\u0010\r\u0012\u0004\b\u0019\u0010\u000f*(\b\u0000\u0010\u001d\"\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u001c0\u001a2\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u001c0\u001a\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"E", "", "Lkotlinx/coroutines/channels/ChannelResult;", "toResult", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/Closed;", "(Lkotlinx/coroutines/channels/Closed;)Ljava/lang/Object;", "", "RECEIVE_THROWS_ON_CLOSE", "I", "RECEIVE_RESULT", "Lkotlinx/coroutines/internal/Symbol;", "EMPTY", "Lkotlinx/coroutines/internal/Symbol;", "getEMPTY$annotations", "()V", "OFFER_SUCCESS", "getOFFER_SUCCESS$annotations", "OFFER_FAILED", "getOFFER_FAILED$annotations", "POLL_FAILED", "getPOLL_FAILED$annotations", "ENQUEUE_FAILED", "getENQUEUE_FAILED$annotations", "HANDLER_INVOKED", "getHANDLER_INVOKED$annotations", "Lkotlin/Function1;", "", "Lkotlin/d1;", "Handler", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class AbstractChannelKt {
    @NotNull
    @JvmField
    public static final Symbol EMPTY = new Symbol("EMPTY");
    @NotNull
    @JvmField
    public static final Symbol ENQUEUE_FAILED = new Symbol("ENQUEUE_FAILED");
    @NotNull
    @JvmField
    public static final Symbol HANDLER_INVOKED = new Symbol("ON_CLOSE_HANDLER_INVOKED");
    @NotNull
    @JvmField
    public static final Symbol OFFER_FAILED = new Symbol("OFFER_FAILED");
    @NotNull
    @JvmField
    public static final Symbol OFFER_SUCCESS = new Symbol("OFFER_SUCCESS");
    @NotNull
    @JvmField
    public static final Symbol POLL_FAILED = new Symbol("POLL_FAILED");
    public static final int RECEIVE_RESULT = 1;
    public static final int RECEIVE_THROWS_ON_CLOSE = 0;

    public static /* synthetic */ void getEMPTY$annotations() {
    }

    public static /* synthetic */ void getENQUEUE_FAILED$annotations() {
    }

    public static /* synthetic */ void getHANDLER_INVOKED$annotations() {
    }

    public static /* synthetic */ void getOFFER_FAILED$annotations() {
    }

    public static /* synthetic */ void getOFFER_SUCCESS$annotations() {
    }

    public static /* synthetic */ void getPOLL_FAILED$annotations() {
    }

    private static final <E> Object toResult(Object obj) {
        return obj instanceof Closed ? ChannelResult.Companion.m48closedJP2dKIU(((Closed) obj).closeCause) : ChannelResult.Companion.m50successJP2dKIU(obj);
    }

    private static final <E> Object toResult(Closed<?> closed) {
        return ChannelResult.Companion.m48closedJP2dKIU(closed.closeCause);
    }
}
