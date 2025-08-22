package kotlinx.coroutines.channels;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlinx.coroutines.channels.ChannelResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aX\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012#\u0010\u0007\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00028\u00000\u0002H\bø\u0001\u0000ø\u0001\u0001\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b\b\u0010\t\u001a\\\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0002H\bø\u0001\u0000ø\u0001\u0001\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b\u000e\u0010\t\u001a^\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012#\u0010\r\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\f0\u0002H\bø\u0001\u0000ø\u0001\u0001\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b\u0010\u0010\t\u001a^\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012#\u0010\r\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\f0\u0002H\bø\u0001\u0000ø\u0001\u0001\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b\u0011\u0010\t\u001a>\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019\"\u0004\b\u0000\u0010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f\u0018\u00010\u0002\u001a\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019\"\u0004\b\u0000\u0010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0007\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"T", "Lkotlinx/coroutines/channels/ChannelResult;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "exception", "onFailure", "getOrElse-WpGqRn0", "(Ljava/lang/Object;Lgm/l;)Ljava/lang/Object;", "getOrElse", "value", "Lkotlin/d1;", "action", "onSuccess-WpGqRn0", "onSuccess", "onFailure-WpGqRn0", "onClosed-WpGqRn0", "onClosed", "E", "", "capacity", "Lkotlinx/coroutines/channels/BufferOverflow;", "onBufferOverflow", "onUndeliveredElement", "Lkotlinx/coroutines/channels/Channel;", "Channel", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class ChannelKt {
    @NotNull
    public static final <E> Channel<E> Channel(int i10, @NotNull BufferOverflow bufferOverflow, @Nullable l<? super E, d1> lVar) {
        int i11 = 1;
        if (i10 == -2) {
            if (bufferOverflow == BufferOverflow.SUSPEND) {
                i11 = Channel.Factory.getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core();
            }
            return new ArrayChannel(i11, bufferOverflow, lVar);
        } else if (i10 != -1) {
            return i10 != 0 ? i10 != Integer.MAX_VALUE ? (i10 == 1 && bufferOverflow == BufferOverflow.DROP_OLDEST) ? new ConflatedChannel(lVar) : new ArrayChannel(i10, bufferOverflow, lVar) : new LinkedListChannel(lVar) : bufferOverflow == BufferOverflow.SUSPEND ? new RendezvousChannel(lVar) : new ArrayChannel(1, bufferOverflow, lVar);
        } else {
            if (bufferOverflow != BufferOverflow.SUSPEND) {
                i11 = 0;
            }
            if (i11 != 0) {
                return new ConflatedChannel(lVar);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
        }
    }

    public static /* synthetic */ Channel Channel$default(int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return Channel$default(i10, (BufferOverflow) null, (l) null, 6, (Object) null);
    }

    public static /* synthetic */ Channel Channel$default(int i10, BufferOverflow bufferOverflow, l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        if ((i11 & 4) != 0) {
            lVar = null;
        }
        return Channel(i10, bufferOverflow, lVar);
    }

    /* renamed from: getOrElse-WpGqRn0  reason: not valid java name */
    public static final <T> T m31getOrElseWpGqRn0(@NotNull Object obj, @NotNull l<? super Throwable, ? extends T> lVar) {
        return obj instanceof ChannelResult.Failed ? lVar.invoke(ChannelResult.m39exceptionOrNullimpl(obj)) : obj;
    }

    @NotNull
    /* renamed from: onClosed-WpGqRn0  reason: not valid java name */
    public static final <T> Object m32onClosedWpGqRn0(@NotNull Object obj, @NotNull l<? super Throwable, d1> lVar) {
        if (obj instanceof ChannelResult.Closed) {
            lVar.invoke(ChannelResult.m39exceptionOrNullimpl(obj));
        }
        return obj;
    }

    @NotNull
    /* renamed from: onFailure-WpGqRn0  reason: not valid java name */
    public static final <T> Object m33onFailureWpGqRn0(@NotNull Object obj, @NotNull l<? super Throwable, d1> lVar) {
        if (obj instanceof ChannelResult.Failed) {
            lVar.invoke(ChannelResult.m39exceptionOrNullimpl(obj));
        }
        return obj;
    }

    @NotNull
    /* renamed from: onSuccess-WpGqRn0  reason: not valid java name */
    public static final <T> Object m34onSuccessWpGqRn0(@NotNull Object obj, @NotNull l<? super T, d1> lVar) {
        if (!(obj instanceof ChannelResult.Failed)) {
            lVar.invoke(obj);
        }
        return obj;
    }
}
