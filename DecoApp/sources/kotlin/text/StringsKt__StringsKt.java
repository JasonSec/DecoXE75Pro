package kotlin.text;

import androidx.constraintlayout.core.motion.utils.v;
import gm.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.OverloadResolutionByLambdaReturnType;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.collections.m0;
import kotlin.collections.r;
import kotlin.internal.InlineOnly;
import kotlin.j0;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import kotlin.ranges.j;
import kotlin.sequences.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0019\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0016\u001a$\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\bø\u0001\u0000\u001a$\u0010\u0007\u001a\u00020\u0006*\u00020\u00062\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\bø\u0001\u0000\u001a$\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\bø\u0001\u0000\u001a$\u0010\t\u001a\u00020\u0006*\u00020\u00062\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\bø\u0001\u0000\u001a$\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\bø\u0001\u0000\u001a$\u0010\u000b\u001a\u00020\u0006*\u00020\u00062\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\bø\u0001\u0000\u001a\u0016\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\n\u0010\r\u001a\u00020\f\"\u00020\u0002\u001a\u0016\u0010\u000f\u001a\u00020\u0006*\u00020\u00062\n\u0010\r\u001a\u00020\f\"\u00020\u0002\u001a\u0016\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\n\u0010\r\u001a\u00020\f\"\u00020\u0002\u001a\u0016\u0010\u0011\u001a\u00020\u0006*\u00020\u00062\n\u0010\r\u001a\u00020\f\"\u00020\u0002\u001a\u0016\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\n\u0010\r\u001a\u00020\f\"\u00020\u0002\u001a\u0016\u0010\u0013\u001a\u00020\u0006*\u00020\u00062\n\u0010\r\u001a\u00020\f\"\u00020\u0002\u001a\n\u0010\u0014\u001a\u00020\u0000*\u00020\u0000\u001a\r\u0010\u0015\u001a\u00020\u0006*\u00020\u0006H\b\u001a\n\u0010\u0016\u001a\u00020\u0000*\u00020\u0000\u001a\r\u0010\u0017\u001a\u00020\u0006*\u00020\u0006H\b\u001a\n\u0010\u0018\u001a\u00020\u0000*\u00020\u0000\u001a\r\u0010\u0019\u001a\u00020\u0006*\u00020\u0006H\b\u001a\u001c\u0010\u001d\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u0002\u001a\u001c\u0010\u001e\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u0002\u001a\u001c\u0010\u001f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u0002\u001a\u001c\u0010 \u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u0002\u001a \u0010!\u001a\u00020\u0003*\u0004\u0018\u00010\u0000H\b\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0001\u001a\u0004\b\u0003\u0010\u0000\u001a\r\u0010\"\u001a\u00020\u0003*\u00020\u0000H\b\u001a\r\u0010#\u001a\u00020\u0003*\u00020\u0000H\b\u001a\r\u0010$\u001a\u00020\u0003*\u00020\u0000H\b\u001a \u0010%\u001a\u00020\u0003*\u0004\u0018\u00010\u0000H\b\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0001\u001a\u0004\b\u0003\u0010\u0000\u001a\r\u0010'\u001a\u00020&*\u00020\u0000H\u0002\u001a\u000f\u0010(\u001a\u00020\u0006*\u0004\u0018\u00010\u0006H\b\u001a9\u0010-\u001a\u00028\u0001\"\f\b\u0000\u0010)*\u00020\u0000*\u00028\u0001\"\u0004\b\u0001\u0010**\u00028\u00002\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00010+H\bø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001a9\u0010/\u001a\u00028\u0001\"\f\b\u0000\u0010)*\u00020\u0000*\u00028\u0001\"\u0004\b\u0001\u0010**\u00028\u00002\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00010+H\bø\u0001\u0000¢\u0006\u0004\b/\u0010.\u001a\u0012\u00101\u001a\u00020\u0003*\u00020\u00002\u0006\u00100\u001a\u00020\u001a\u001a\u0012\u00104\u001a\u00020\u0006*\u00020\u00062\u0006\u00103\u001a\u000202\u001a\u0012\u00105\u001a\u00020\u0000*\u00020\u00002\u0006\u00103\u001a\u000202\u001a\u001d\u00108\u001a\u00020\u0000*\u00020\u00062\u0006\u00106\u001a\u00020\u001a2\u0006\u00107\u001a\u00020\u001aH\b\u001a\u001f\u0010;\u001a\u00020\u0006*\u00020\u00002\u0006\u00109\u001a\u00020\u001a2\b\b\u0002\u0010:\u001a\u00020\u001aH\b\u001a\u0012\u0010<\u001a\u00020\u0006*\u00020\u00002\u0006\u00103\u001a\u000202\u001a\u001c\u0010?\u001a\u00020\u0006*\u00020\u00062\u0006\u0010=\u001a\u00020\u00022\b\b\u0002\u0010>\u001a\u00020\u0006\u001a\u001c\u0010@\u001a\u00020\u0006*\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\b\b\u0002\u0010>\u001a\u00020\u0006\u001a\u001c\u0010A\u001a\u00020\u0006*\u00020\u00062\u0006\u0010=\u001a\u00020\u00022\b\b\u0002\u0010>\u001a\u00020\u0006\u001a\u001c\u0010B\u001a\u00020\u0006*\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\b\b\u0002\u0010>\u001a\u00020\u0006\u001a\u001c\u0010C\u001a\u00020\u0006*\u00020\u00062\u0006\u0010=\u001a\u00020\u00022\b\b\u0002\u0010>\u001a\u00020\u0006\u001a\u001c\u0010D\u001a\u00020\u0006*\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\b\b\u0002\u0010>\u001a\u00020\u0006\u001a\u001c\u0010E\u001a\u00020\u0006*\u00020\u00062\u0006\u0010=\u001a\u00020\u00022\b\b\u0002\u0010>\u001a\u00020\u0006\u001a\u001c\u0010F\u001a\u00020\u0006*\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\b\b\u0002\u0010>\u001a\u00020\u0006\u001a\"\u0010H\u001a\u00020\u0000*\u00020\u00002\u0006\u00109\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020\u0000\u001a%\u0010I\u001a\u00020\u0006*\u00020\u00062\u0006\u00109\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020\u0000H\b\u001a\u001a\u0010J\u001a\u00020\u0000*\u00020\u00002\u0006\u00103\u001a\u0002022\u0006\u0010G\u001a\u00020\u0000\u001a\u001d\u0010K\u001a\u00020\u0006*\u00020\u00062\u0006\u00103\u001a\u0002022\u0006\u0010G\u001a\u00020\u0000H\b\u001a\u001a\u0010L\u001a\u00020\u0000*\u00020\u00002\u0006\u00109\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\u001a\u001a\u001d\u0010M\u001a\u00020\u0006*\u00020\u00062\u0006\u00109\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\u001aH\b\u001a\u0012\u0010N\u001a\u00020\u0000*\u00020\u00002\u0006\u00103\u001a\u000202\u001a\u0015\u0010O\u001a\u00020\u0006*\u00020\u00062\u0006\u00103\u001a\u000202H\b\u001a\u0012\u0010Q\u001a\u00020\u0000*\u00020\u00002\u0006\u0010P\u001a\u00020\u0000\u001a\u0012\u0010R\u001a\u00020\u0006*\u00020\u00062\u0006\u0010P\u001a\u00020\u0000\u001a\u0012\u0010T\u001a\u00020\u0000*\u00020\u00002\u0006\u0010S\u001a\u00020\u0000\u001a\u0012\u0010U\u001a\u00020\u0006*\u00020\u00062\u0006\u0010S\u001a\u00020\u0000\u001a\u001a\u0010V\u001a\u00020\u0000*\u00020\u00002\u0006\u0010P\u001a\u00020\u00002\u0006\u0010S\u001a\u00020\u0000\u001a\u001a\u0010W\u001a\u00020\u0006*\u00020\u00062\u0006\u0010P\u001a\u00020\u00002\u0006\u0010S\u001a\u00020\u0000\u001a\u0012\u0010X\u001a\u00020\u0000*\u00020\u00002\u0006\u0010=\u001a\u00020\u0000\u001a\u0012\u0010Y\u001a\u00020\u0006*\u00020\u00062\u0006\u0010=\u001a\u00020\u0000\u001a$\u0010Z\u001a\u00020\u0006*\u00020\u00062\u0006\u0010=\u001a\u00020\u00022\u0006\u0010G\u001a\u00020\u00062\b\b\u0002\u0010>\u001a\u00020\u0006\u001a$\u0010[\u001a\u00020\u0006*\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u00062\b\b\u0002\u0010>\u001a\u00020\u0006\u001a$\u0010\\\u001a\u00020\u0006*\u00020\u00062\u0006\u0010=\u001a\u00020\u00022\u0006\u0010G\u001a\u00020\u00062\b\b\u0002\u0010>\u001a\u00020\u0006\u001a$\u0010]\u001a\u00020\u0006*\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u00062\b\b\u0002\u0010>\u001a\u00020\u0006\u001a$\u0010^\u001a\u00020\u0006*\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u00062\b\b\u0002\u0010>\u001a\u00020\u0006\u001a$\u0010_\u001a\u00020\u0006*\u00020\u00062\u0006\u0010=\u001a\u00020\u00022\u0006\u0010G\u001a\u00020\u00062\b\b\u0002\u0010>\u001a\u00020\u0006\u001a$\u0010`\u001a\u00020\u0006*\u00020\u00062\u0006\u0010=\u001a\u00020\u00022\u0006\u0010G\u001a\u00020\u00062\b\b\u0002\u0010>\u001a\u00020\u0006\u001a$\u0010a\u001a\u00020\u0006*\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u00062\b\b\u0002\u0010>\u001a\u00020\u0006\u001a\u001d\u0010d\u001a\u00020\u0006*\u00020\u00002\u0006\u0010c\u001a\u00020b2\u0006\u0010G\u001a\u00020\u0006H\b\u001a.\u0010g\u001a\u00020\u0006*\u00020\u00002\u0006\u0010c\u001a\u00020b2\u0014\b\b\u0010f\u001a\u000e\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020\u00000\u0001H\bø\u0001\u0000\u001a\u001d\u0010h\u001a\u00020\u0006*\u00020\u00002\u0006\u0010c\u001a\u00020b2\u0006\u0010G\u001a\u00020\u0006H\b\u001a+\u0010i\u001a\u00020\u0006*\u00020\u00062\u0012\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001H\bø\u0001\u0000¢\u0006\u0004\bi\u0010j\u001a+\u0010k\u001a\u00020\u0006*\u00020\u00062\u0012\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0001H\bø\u0001\u0000¢\u0006\u0004\bk\u0010j\u001a\u0015\u0010l\u001a\u00020\u0003*\u00020\u00002\u0006\u0010c\u001a\u00020bH\f\u001a4\u0010q\u001a\u00020\u0003*\u00020\u00002\u0006\u0010m\u001a\u00020\u001a2\u0006\u0010n\u001a\u00020\u00002\u0006\u0010o\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010p\u001a\u00020\u0003H\u0000\u001a\u001c\u0010s\u001a\u00020\u0003*\u00020\u00002\u0006\u0010r\u001a\u00020\u00022\b\b\u0002\u0010p\u001a\u00020\u0003\u001a\u001c\u0010t\u001a\u00020\u0003*\u00020\u00002\u0006\u0010r\u001a\u00020\u00022\b\b\u0002\u0010p\u001a\u00020\u0003\u001a\u001c\u0010u\u001a\u00020\u0003*\u00020\u00002\u0006\u0010P\u001a\u00020\u00002\b\b\u0002\u0010p\u001a\u00020\u0003\u001a$\u0010v\u001a\u00020\u0003*\u00020\u00002\u0006\u0010P\u001a\u00020\u00002\u0006\u00109\u001a\u00020\u001a2\b\b\u0002\u0010p\u001a\u00020\u0003\u001a\u001c\u0010w\u001a\u00020\u0003*\u00020\u00002\u0006\u0010S\u001a\u00020\u00002\b\b\u0002\u0010p\u001a\u00020\u0003\u001a\u001c\u0010x\u001a\u00020\u0006*\u00020\u00002\u0006\u0010n\u001a\u00020\u00002\b\b\u0002\u0010p\u001a\u00020\u0003\u001a\u001c\u0010y\u001a\u00020\u0006*\u00020\u00002\u0006\u0010n\u001a\u00020\u00002\b\b\u0002\u0010p\u001a\u00020\u0003\u001a&\u0010z\u001a\u00020\u001a*\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u00109\u001a\u00020\u001a2\b\b\u0002\u0010p\u001a\u00020\u0003\u001a&\u0010{\u001a\u00020\u001a*\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u00109\u001a\u00020\u001a2\b\b\u0002\u0010p\u001a\u00020\u0003\u001a=\u0010}\u001a\u00020\u001a*\u00020\u00002\u0006\u0010n\u001a\u00020\u00002\u0006\u00109\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\u001a2\u0006\u0010p\u001a\u00020\u00032\b\b\u0002\u0010|\u001a\u00020\u0003H\u0002¢\u0006\u0004\b}\u0010~\u001aL\u0010\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0001*\u00020\u00002\r\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u000602\u0006\u00109\u001a\u00020\u001a2\u0006\u0010p\u001a\u00020\u00032\u0006\u0010|\u001a\u00020\u0003H\u0002¢\u0006\u0006\b\u0001\u0010\u0001\u001a=\u0010\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0001*\u00020\u00002\r\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u000602\b\b\u0002\u00109\u001a\u00020\u001a2\b\b\u0002\u0010p\u001a\u00020\u0003\u001a=\u0010\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0001*\u00020\u00002\r\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u000602\b\b\u0002\u00109\u001a\u00020\u001a2\b\b\u0002\u0010p\u001a\u00020\u0003\u001a.\u0010\u0001\u001a\u00020\u001a*\u00020\u00002\r\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u000602\b\b\u0002\u00109\u001a\u00020\u001a2\b\b\u0002\u0010p\u001a\u00020\u0003\u001a.\u0010\u0001\u001a\u00020\u001a*\u00020\u00002\r\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u000602\b\b\u0002\u00109\u001a\u00020\u001a2\b\b\u0002\u0010p\u001a\u00020\u0003\u001a'\u0010\u0001\u001a\u00020\u001a*\u00020\u00002\u0006\u0010r\u001a\u00020\u00022\b\b\u0002\u00109\u001a\u00020\u001a2\b\b\u0002\u0010p\u001a\u00020\u0003\u001a(\u0010\u0001\u001a\u00020\u001a*\u00020\u00002\u0007\u0010\u0001\u001a\u00020\u00062\b\b\u0002\u00109\u001a\u00020\u001a2\b\b\u0002\u0010p\u001a\u00020\u0003\u001a'\u0010\u0001\u001a\u00020\u001a*\u00020\u00002\u0006\u0010r\u001a\u00020\u00022\b\b\u0002\u00109\u001a\u00020\u001a2\b\b\u0002\u0010p\u001a\u00020\u0003\u001a(\u0010\u0001\u001a\u00020\u001a*\u00020\u00002\u0007\u0010\u0001\u001a\u00020\u00062\b\b\u0002\u00109\u001a\u00020\u001a2\b\b\u0002\u0010p\u001a\u00020\u0003\u001a \u0010\u0001\u001a\u00020\u0003*\u00020\u00002\u0006\u0010n\u001a\u00020\u00002\b\b\u0002\u0010p\u001a\u00020\u0003H\u0002\u001a \u0010\u0001\u001a\u00020\u0003*\u00020\u00002\u0006\u0010r\u001a\u00020\u00022\b\b\u0002\u0010p\u001a\u00020\u0003H\u0002\u001a\u0016\u0010\u0001\u001a\u00020\u0003*\u00020\u00002\u0006\u0010c\u001a\u00020bH\n\u001aE\u0010\u0001\u001a\t\u0012\u0004\u0012\u0002020\u0001*\u00020\u00002\u0007\u0010\u0001\u001a\u00020\f2\b\b\u0002\u00109\u001a\u00020\u001a2\b\b\u0002\u0010p\u001a\u00020\u00032\t\b\u0002\u0010\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0006\b\u0001\u0010\u0001\u001aN\u0010\u0001\u001a\t\u0012\u0004\u0012\u0002020\u0001*\u00020\u00002\u0010\u0010\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020\u00060\u00012\b\b\u0002\u00109\u001a\u00020\u001a2\b\b\u0002\u0010p\u001a\u00020\u00032\t\b\u0002\u0010\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0006\b\u0001\u0010\u0001\u001a\u0013\u0010\u0001\u001a\u00030\u00012\u0007\u0010\u0001\u001a\u00020\u001aH\u0000\u001aF\u0010\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0001*\u00020\u00002\u0014\u0010\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020\u00060\u0001\"\u00020\u00062\b\b\u0002\u0010p\u001a\u00020\u00032\t\b\u0002\u0010\u0001\u001a\u00020\u001a¢\u0006\u0006\b\u0001\u0010\u0001\u001aF\u0010\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0001*\u00020\u00002\u0014\u0010\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020\u00060\u0001\"\u00020\u00062\b\b\u0002\u0010p\u001a\u00020\u00032\t\b\u0002\u0010\u0001\u001a\u00020\u001a¢\u0006\u0006\b\u0001\u0010\u0001\u001a4\u0010\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0001*\u00020\u00002\u000b\u0010\u0001\u001a\u00020\f\"\u00020\u00022\b\b\u0002\u0010p\u001a\u00020\u00032\t\b\u0002\u0010\u0001\u001a\u00020\u001a\u001a4\u0010 \u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0001*\u00020\u00002\u000b\u0010\u0001\u001a\u00020\f\"\u00020\u00022\b\b\u0002\u0010p\u001a\u00020\u00032\t\b\u0002\u0010\u0001\u001a\u00020\u001a\u001a6\u0010¡\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0001*\u00020\u00002\u0006\u0010=\u001a\u00020\u00062\u0006\u0010p\u001a\u00020\u00032\u0007\u0010\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0006\b¡\u0001\u0010¢\u0001\u001a(\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0001*\u00020\u00002\u0006\u0010c\u001a\u00020b2\t\b\u0002\u0010\u0001\u001a\u00020\u001aH\b\u001a(\u0010¤\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0001*\u00020\u00002\u0006\u0010c\u001a\u00020b2\t\b\u0002\u0010\u0001\u001a\u00020\u001aH\b\u001a\u0012\u0010¥\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0001*\u00020\u0000\u001a\u0012\u0010¦\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u0001*\u00020\u0000\u001a\u0019\u0010§\u0001\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\b\u0010n\u001a\u0004\u0018\u00010\u0000H\u0000\u001a\u0019\u0010¨\u0001\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\b\u0010n\u001a\u0004\u0018\u00010\u0000H\u0000\u001a\r\u0010©\u0001\u001a\u00020\u0003*\u00020\u0006H\u0007\u001a\u0018\u0010ª\u0001\u001a\u0004\u0018\u00010\u0003*\u00020\u0006H\u0007¢\u0006\u0006\bª\u0001\u0010«\u0001\"\u0018\u0010®\u0001\u001a\u000202*\u00020\u00008F¢\u0006\b\u001a\u0006\b¬\u0001\u0010­\u0001\"\u0018\u0010±\u0001\u001a\u00020\u001a*\u00020\u00008F¢\u0006\b\u001a\u0006\b¯\u0001\u0010°\u0001\u0002\u0007\n\u0005\b20\u0001¨\u0006²\u0001"}, d2 = {"", "Lkotlin/Function1;", "", "", "predicate", "F5", "", "I5", "R5", "U5", "L5", "O5", "", "chars", "G5", "J5", "S5", "V5", "M5", "P5", "E5", "H5", "Q5", "T5", "K5", "N5", "", "length", "padChar", "S3", "T3", "O3", "P3", "A3", "w3", "y3", "x3", "z3", "Lkotlin/collections/r;", "B3", "N3", "C", "R", "Lkotlin/Function0;", "defaultValue", "l3", "(Ljava/lang/CharSequence;Lgm/a;)Ljava/lang/Object;", "k3", "index", "j3", "Lkotlin/ranges/l;", "range", "k5", "g5", "start", "end", "h5", "startIndex", "endIndex", "i5", "j5", "delimiter", "missingDelimiterValue", "u5", "v5", "m5", "n5", "y5", "z5", "q5", "r5", "replacement", "I4", "K4", "J4", "L4", "d4", "f4", "e4", "g4", "prefix", "b4", "c4", "suffix", "h4", "i4", "k4", "m4", "j4", "l4", "x4", "y4", "p4", "q4", "u4", "t4", "B4", "C4", "Lkotlin/text/Regex;", "regex", "o4", "Lkotlin/text/k;", "transform", "n4", "F4", "G4", "(Ljava/lang/String;Lgm/l;)Ljava/lang/String;", "H4", "M3", "thisOffset", "other", "otherOffset", "ignoreCase", "a4", "char", "a5", "Y2", "c5", "b5", "Z2", "N2", "P2", "t3", "H3", "last", "o3", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZ)I", "", "strings", "Lkotlin/Pair;", "d3", "(Ljava/lang/CharSequence;Ljava/util/Collection;IZZ)Lkotlin/Pair;", "c3", "f3", "s3", "G3", "m3", "string", "n3", "C3", "D3", "S2", "R2", "T2", "delimiters", "limit", "Lkotlin/sequences/m;", "W3", "(Ljava/lang/CharSequence;[CIZI)Lkotlin/sequences/m;", "", "X3", "(Ljava/lang/CharSequence;[Ljava/lang/String;IZI)Lkotlin/sequences/m;", "Lkotlin/d1;", "M4", "W4", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Lkotlin/sequences/m;", "", "P4", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Ljava/util/List;", "V4", "O4", "Q4", "(Ljava/lang/CharSequence;Ljava/lang/String;ZI)Ljava/util/List;", "N4", "U4", "K3", "L3", "W2", "X2", "C5", "D5", "(Ljava/lang/String;)Ljava/lang/Boolean;", "h3", "(Ljava/lang/CharSequence;)Lkotlin/ranges/l;", "indices", "i3", "(Ljava/lang/CharSequence;)I", "lastIndex", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/text/StringsKt")
class StringsKt__StringsKt extends u {

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0005\u001a\u00020\u0004H\u0002R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"kotlin/text/StringsKt__StringsKt$a", "Lkotlin/collections/r;", "", "b", "", "hasNext", "", "a", "I", "index", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a extends r {

        /* renamed from: a  reason: collision with root package name */
        private int f92858a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CharSequence f92859b;

        a(CharSequence charSequence) {
            this.f92859b = charSequence;
        }

        public char b() {
            CharSequence charSequence = this.f92859b;
            int i10 = this.f92858a;
            this.f92858a = i10 + 1;
            return charSequence.charAt(i10);
        }

        public boolean hasNext() {
            return this.f92858a < this.f92859b.length();
        }
    }

    @InlineOnly
    private static final boolean A3(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static /* synthetic */ String A4(String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str4 = str;
        }
        return y4(str, str2, str3, str4);
    }

    public static /* synthetic */ String A5(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return y5(str, c10, str2);
    }

    @NotNull
    public static final r B3(@NotNull CharSequence charSequence) {
        f0.p(charSequence, "<this>");
        return new a(charSequence);
    }

    @NotNull
    public static final String B4(@NotNull String str, char c10, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "<this>");
        f0.p(str2, "replacement");
        f0.p(str3, "missingDelimiterValue");
        int E3 = E3(str, c10, 0, false, 6, (Object) null);
        return E3 == -1 ? str3 : I4(str, 0, E3, str2).toString();
    }

    public static /* synthetic */ String B5(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return z5(str, str2, str3);
    }

    public static final int C3(@NotNull CharSequence charSequence, char c10, int i10, boolean z10) {
        f0.p(charSequence, "<this>");
        if (!z10 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(c10, i10);
        }
        return H3(charSequence, new char[]{c10}, i10, z10);
    }

    @NotNull
    public static final String C4(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        f0.p(str, "<this>");
        f0.p(str2, "delimiter");
        f0.p(str3, "replacement");
        f0.p(str4, "missingDelimiterValue");
        int F3 = F3(str, str2, 0, false, 6, (Object) null);
        return F3 == -1 ? str4 : I4(str, 0, F3, str3).toString();
    }

    @SinceKotlin(version = "1.5")
    public static final boolean C5(@NotNull String str) {
        f0.p(str, "<this>");
        if (f0.g(str, ok.a.f87262g)) {
            return true;
        }
        if (f0.g(str, ok.a.f87261f)) {
            return false;
        }
        throw new IllegalArgumentException("The string doesn't represent a boolean value: " + str);
    }

    public static final int D3(@NotNull CharSequence charSequence, @NotNull String str, int i10, boolean z10) {
        f0.p(charSequence, "<this>");
        f0.p(str, v.b.f6153e);
        return (z10 || !(charSequence instanceof String)) ? o3(charSequence, str, i10, 0, z10, true) : ((String) charSequence).lastIndexOf(str, i10);
    }

    public static /* synthetic */ String D4(String str, char c10, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = str;
        }
        return B4(str, c10, str2, str3);
    }

    @SinceKotlin(version = "1.5")
    @Nullable
    public static final Boolean D5(@NotNull String str) {
        f0.p(str, "<this>");
        if (f0.g(str, ok.a.f87262g)) {
            return Boolean.TRUE;
        }
        if (f0.g(str, ok.a.f87261f)) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static /* synthetic */ int E3(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = i3(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return C3(charSequence, c10, i10, z10);
    }

    public static /* synthetic */ String E4(String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str4 = str;
        }
        return C4(str, str2, str3, str4);
    }

    @NotNull
    public static CharSequence E5(@NotNull CharSequence charSequence) {
        f0.p(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean r10 = b.r(charSequence.charAt(!z10 ? i10 : length));
            if (!z10) {
                if (!r10) {
                    z10 = true;
                } else {
                    i10++;
                }
            } else if (!r10) {
                break;
            } else {
                length--;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    public static /* synthetic */ int F3(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = i3(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return D3(charSequence, str, i10, z10);
    }

    @InlineOnly
    private static final String F4(CharSequence charSequence, Regex regex, String str) {
        f0.p(charSequence, "<this>");
        f0.p(regex, "regex");
        f0.p(str, "replacement");
        return regex.replaceFirst(charSequence, str);
    }

    @NotNull
    public static final CharSequence F5(@NotNull CharSequence charSequence, @NotNull l<? super Character, Boolean> lVar) {
        f0.p(charSequence, "<this>");
        f0.p(lVar, "predicate");
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean booleanValue = lVar.invoke(Character.valueOf(charSequence.charAt(!z10 ? i10 : length))).booleanValue();
            if (!z10) {
                if (!booleanValue) {
                    z10 = true;
                } else {
                    i10++;
                }
            } else if (!booleanValue) {
                break;
            } else {
                length--;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    public static final int G3(@NotNull CharSequence charSequence, @NotNull Collection<String> collection, int i10, boolean z10) {
        f0.p(charSequence, "<this>");
        f0.p(collection, "strings");
        Pair<Integer, String> d32 = d3(charSequence, collection, i10, z10, true);
        if (d32 != null) {
            return d32.getFirst().intValue();
        }
        return -1;
    }

    @OverloadResolutionByLambdaReturnType
    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @JvmName(name = "replaceFirstCharWithChar")
    private static final String G4(String str, l<? super Character, Character> lVar) {
        f0.p(str, "<this>");
        f0.p(lVar, "transform");
        if (!(str.length() > 0)) {
            return str;
        }
        char charValue = lVar.invoke(Character.valueOf(str.charAt(0))).charValue();
        String substring = str.substring(1);
        f0.o(substring, "this as java.lang.String).substring(startIndex)");
        return charValue + substring;
    }

    @NotNull
    public static final CharSequence G5(@NotNull CharSequence charSequence, @NotNull char... cArr) {
        f0.p(charSequence, "<this>");
        f0.p(cArr, "chars");
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean O8 = ArraysKt___ArraysKt.O8(cArr, charSequence.charAt(!z10 ? i10 : length));
            if (!z10) {
                if (!O8) {
                    z10 = true;
                } else {
                    i10++;
                }
            } else if (!O8) {
                break;
            } else {
                length--;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    public static final int H3(@NotNull CharSequence charSequence, @NotNull char[] cArr, int i10, boolean z10) {
        f0.p(charSequence, "<this>");
        f0.p(cArr, "chars");
        if (z10 || cArr.length != 1 || !(charSequence instanceof String)) {
            for (int B = u.B(i10, i3(charSequence)); -1 < B; B--) {
                char charAt = charSequence.charAt(B);
                int length = cArr.length;
                boolean z11 = false;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        break;
                    } else if (c.J(cArr[i11], charAt, z10)) {
                        z11 = true;
                        break;
                    } else {
                        i11++;
                    }
                }
                if (z11) {
                    return B;
                }
            }
            return -1;
        }
        return ((String) charSequence).lastIndexOf(ArraysKt___ArraysKt.xt(cArr), i10);
    }

    @OverloadResolutionByLambdaReturnType
    @SinceKotlin(version = "1.5")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @JvmName(name = "replaceFirstCharWithCharSequence")
    private static final String H4(String str, l<? super Character, ? extends CharSequence> lVar) {
        f0.p(str, "<this>");
        f0.p(lVar, "transform");
        if (!(str.length() > 0)) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(lVar.invoke(Character.valueOf(str.charAt(0))));
        String substring = str.substring(1);
        f0.o(substring, "this as java.lang.String).substring(startIndex)");
        sb2.append(substring);
        return sb2.toString();
    }

    @InlineOnly
    private static final String H5(String str) {
        f0.p(str, "<this>");
        return E5(str).toString();
    }

    public static /* synthetic */ int I3(CharSequence charSequence, Collection collection, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = i3(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return G3(charSequence, collection, i10, z10);
    }

    @NotNull
    public static CharSequence I4(@NotNull CharSequence charSequence, int i10, int i11, @NotNull CharSequence charSequence2) {
        f0.p(charSequence, "<this>");
        f0.p(charSequence2, "replacement");
        if (i11 >= i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(charSequence, 0, i10);
            f0.o(sb2, "this.append(value, startIndex, endIndex)");
            sb2.append(charSequence2);
            sb2.append(charSequence, i11, charSequence.length());
            f0.o(sb2, "this.append(value, startIndex, endIndex)");
            return sb2;
        }
        throw new IndexOutOfBoundsException("End index (" + i11 + ") is less than start index (" + i10 + ").");
    }

    @NotNull
    public static final String I5(@NotNull String str, @NotNull l<? super Character, Boolean> lVar) {
        f0.p(str, "<this>");
        f0.p(lVar, "predicate");
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean booleanValue = lVar.invoke(Character.valueOf(str.charAt(!z10 ? i10 : length))).booleanValue();
            if (!z10) {
                if (!booleanValue) {
                    z10 = true;
                } else {
                    i10++;
                }
            } else if (!booleanValue) {
                break;
            } else {
                length--;
            }
        }
        return str.subSequence(i10, length + 1).toString();
    }

    public static /* synthetic */ int J3(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = i3(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return H3(charSequence, cArr, i10, z10);
    }

    @NotNull
    public static final CharSequence J4(@NotNull CharSequence charSequence, @NotNull kotlin.ranges.l lVar, @NotNull CharSequence charSequence2) {
        f0.p(charSequence, "<this>");
        f0.p(lVar, "range");
        f0.p(charSequence2, "replacement");
        return I4(charSequence, lVar.c().intValue(), lVar.f().intValue() + 1, charSequence2);
    }

    @NotNull
    public static final String J5(@NotNull String str, @NotNull char... cArr) {
        f0.p(str, "<this>");
        f0.p(cArr, "chars");
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean O8 = ArraysKt___ArraysKt.O8(cArr, str.charAt(!z10 ? i10 : length));
            if (!z10) {
                if (!O8) {
                    z10 = true;
                } else {
                    i10++;
                }
            } else if (!O8) {
                break;
            } else {
                length--;
            }
        }
        return str.subSequence(i10, length + 1).toString();
    }

    @NotNull
    public static final m<String> K3(@NotNull CharSequence charSequence) {
        f0.p(charSequence, "<this>");
        return Z4(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, (Object) null);
    }

    @InlineOnly
    private static final String K4(String str, int i10, int i11, CharSequence charSequence) {
        f0.p(str, "<this>");
        f0.p(charSequence, "replacement");
        return I4(str, i10, i11, charSequence).toString();
    }

    @NotNull
    public static final CharSequence K5(@NotNull CharSequence charSequence) {
        f0.p(charSequence, "<this>");
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i10 = length - 1;
                if (!b.r(charSequence.charAt(length))) {
                    return charSequence.subSequence(0, length + 1);
                }
                if (i10 < 0) {
                    break;
                }
                length = i10;
            }
        }
        return "";
    }

    @NotNull
    public static final List<String> L3(@NotNull CharSequence charSequence) {
        f0.p(charSequence, "<this>");
        return SequencesKt___SequencesKt.c3(K3(charSequence));
    }

    @InlineOnly
    private static final String L4(String str, kotlin.ranges.l lVar, CharSequence charSequence) {
        f0.p(str, "<this>");
        f0.p(lVar, "range");
        f0.p(charSequence, "replacement");
        return J4(str, lVar, charSequence).toString();
    }

    @NotNull
    public static final CharSequence L5(@NotNull CharSequence charSequence, @NotNull l<? super Character, Boolean> lVar) {
        f0.p(charSequence, "<this>");
        f0.p(lVar, "predicate");
        int length = charSequence.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i10 = length - 1;
            if (!lVar.invoke(Character.valueOf(charSequence.charAt(length))).booleanValue()) {
                return charSequence.subSequence(0, length + 1);
            }
            if (i10 < 0) {
                return "";
            }
            length = i10;
        }
    }

    @InlineOnly
    private static final boolean M3(CharSequence charSequence, Regex regex) {
        f0.p(charSequence, "<this>");
        f0.p(regex, "regex");
        return regex.matches(charSequence);
    }

    public static final void M4(int i10) {
        if (!(i10 >= 0)) {
            throw new IllegalArgumentException(("Limit must be non-negative, but was " + i10).toString());
        }
    }

    @NotNull
    public static final CharSequence M5(@NotNull CharSequence charSequence, @NotNull char... cArr) {
        f0.p(charSequence, "<this>");
        f0.p(cArr, "chars");
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i10 = length - 1;
                if (!ArraysKt___ArraysKt.O8(cArr, charSequence.charAt(length))) {
                    return charSequence.subSequence(0, length + 1);
                }
                if (i10 < 0) {
                    break;
                }
                length = i10;
            }
        }
        return "";
    }

    @NotNull
    public static final String N2(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, boolean z10) {
        f0.p(charSequence, "<this>");
        f0.p(charSequence2, "other");
        int min = Math.min(charSequence.length(), charSequence2.length());
        int i10 = 0;
        while (i10 < min && c.J(charSequence.charAt(i10), charSequence2.charAt(i10), z10)) {
            i10++;
        }
        int i11 = i10 - 1;
        if (j3(charSequence, i11) || j3(charSequence2, i11)) {
            i10--;
        }
        return charSequence.subSequence(0, i10).toString();
    }

    @InlineOnly
    private static final String N3(String str) {
        return str == null ? "" : str;
    }

    @InlineOnly
    private static final List<String> N4(CharSequence charSequence, Regex regex, int i10) {
        f0.p(charSequence, "<this>");
        f0.p(regex, "regex");
        return regex.split(charSequence, i10);
    }

    @InlineOnly
    private static final String N5(String str) {
        f0.p(str, "<this>");
        return K5(str).toString();
    }

    public static /* synthetic */ String O2(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return N2(charSequence, charSequence2, z10);
    }

    @NotNull
    public static final CharSequence O3(@NotNull CharSequence charSequence, int i10, char c10) {
        f0.p(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException("Desired length " + i10 + " is less than zero.");
        } else if (i10 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        } else {
            StringBuilder sb2 = new StringBuilder(i10);
            sb2.append(charSequence);
            m0 p10 = new kotlin.ranges.l(1, i10 - charSequence.length()).iterator();
            while (p10.hasNext()) {
                p10.b();
                sb2.append(c10);
            }
            return sb2;
        }
    }

    @NotNull
    public static final List<String> O4(@NotNull CharSequence charSequence, @NotNull char[] cArr, boolean z10, int i10) {
        f0.p(charSequence, "<this>");
        f0.p(cArr, "delimiters");
        if (cArr.length == 1) {
            return Q4(charSequence, String.valueOf(cArr[0]), z10, i10);
        }
        Iterable<kotlin.ranges.l> N = SequencesKt___SequencesKt.N(Y3(charSequence, cArr, 0, z10, i10, 2, (Object) null));
        ArrayList arrayList = new ArrayList(v.Z(N, 10));
        for (kotlin.ranges.l j52 : N) {
            arrayList.add(j5(charSequence, j52));
        }
        return arrayList;
    }

    @NotNull
    public static final String O5(@NotNull String str, @NotNull l<? super Character, Boolean> lVar) {
        Object obj;
        f0.p(str, "<this>");
        f0.p(lVar, "predicate");
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i10 = length - 1;
                if (!lVar.invoke(Character.valueOf(str.charAt(length))).booleanValue()) {
                    obj = str.subSequence(0, length + 1);
                    break;
                } else if (i10 < 0) {
                    break;
                } else {
                    length = i10;
                }
            }
            return obj.toString();
        }
        obj = "";
        return obj.toString();
    }

    @NotNull
    public static final String P2(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, boolean z10) {
        f0.p(charSequence, "<this>");
        f0.p(charSequence2, "other");
        int length = charSequence.length();
        int length2 = charSequence2.length();
        int min = Math.min(length, length2);
        int i10 = 0;
        while (i10 < min && c.J(charSequence.charAt((length - i10) - 1), charSequence2.charAt((length2 - i10) - 1), z10)) {
            i10++;
        }
        if (j3(charSequence, (length - i10) - 1) || j3(charSequence2, (length2 - i10) - 1)) {
            i10--;
        }
        return charSequence.subSequence(length - i10, length).toString();
    }

    @NotNull
    public static final String P3(@NotNull String str, int i10, char c10) {
        f0.p(str, "<this>");
        return O3(str, i10, c10).toString();
    }

    @NotNull
    public static final List<String> P4(@NotNull CharSequence charSequence, @NotNull String[] strArr, boolean z10, int i10) {
        f0.p(charSequence, "<this>");
        f0.p(strArr, "delimiters");
        boolean z11 = true;
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                z11 = false;
            }
            if (!z11) {
                return Q4(charSequence, str, z10, i10);
            }
        }
        Iterable<kotlin.ranges.l> N = SequencesKt___SequencesKt.N(Z3(charSequence, strArr, 0, z10, i10, 2, (Object) null));
        ArrayList arrayList = new ArrayList(v.Z(N, 10));
        for (kotlin.ranges.l j52 : N) {
            arrayList.add(j5(charSequence, j52));
        }
        return arrayList;
    }

    @NotNull
    public static final String P5(@NotNull String str, @NotNull char... cArr) {
        Object obj;
        f0.p(str, "<this>");
        f0.p(cArr, "chars");
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i10 = length - 1;
                if (!ArraysKt___ArraysKt.O8(cArr, str.charAt(length))) {
                    obj = str.subSequence(0, length + 1);
                    break;
                } else if (i10 < 0) {
                    break;
                } else {
                    length = i10;
                }
            }
            return obj.toString();
        }
        obj = "";
        return obj.toString();
    }

    public static /* synthetic */ String Q2(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return P2(charSequence, charSequence2, z10);
    }

    public static /* synthetic */ CharSequence Q3(CharSequence charSequence, int i10, char c10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            c10 = ' ';
        }
        return O3(charSequence, i10, c10);
    }

    private static final List<String> Q4(CharSequence charSequence, String str, boolean z10, int i10) {
        M4(i10);
        int i11 = 0;
        int n32 = n3(charSequence, str, 0, z10);
        if (n32 == -1 || i10 == 1) {
            return u.l(charSequence.toString());
        }
        boolean z11 = i10 > 0;
        int i12 = 10;
        if (z11) {
            i12 = u.B(i10, 10);
        }
        ArrayList arrayList = new ArrayList(i12);
        do {
            arrayList.add(charSequence.subSequence(i11, n32).toString());
            i11 = str.length() + n32;
            if ((z11 && arrayList.size() == i10 - 1) || (n32 = n3(charSequence, str, i11, z10)) == -1) {
                arrayList.add(charSequence.subSequence(i11, charSequence.length()).toString());
            }
            arrayList.add(charSequence.subSequence(i11, n32).toString());
            i11 = str.length() + n32;
            break;
        } while ((n32 = n3(charSequence, str, i11, z10)) == -1);
        arrayList.add(charSequence.subSequence(i11, charSequence.length()).toString());
        return arrayList;
    }

    @NotNull
    public static final CharSequence Q5(@NotNull CharSequence charSequence) {
        f0.p(charSequence, "<this>");
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!b.r(charSequence.charAt(i10))) {
                return charSequence.subSequence(i10, charSequence.length());
            }
        }
        return "";
    }

    public static final boolean R2(@NotNull CharSequence charSequence, char c10, boolean z10) {
        f0.p(charSequence, "<this>");
        return q3(charSequence, c10, 0, z10, 2, (Object) null) >= 0;
    }

    public static /* synthetic */ String R3(String str, int i10, char c10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            c10 = ' ';
        }
        return P3(str, i10, c10);
    }

    static /* synthetic */ List R4(CharSequence charSequence, Regex regex, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        f0.p(charSequence, "<this>");
        f0.p(regex, "regex");
        return regex.split(charSequence, i10);
    }

    @NotNull
    public static final CharSequence R5(@NotNull CharSequence charSequence, @NotNull l<? super Character, Boolean> lVar) {
        f0.p(charSequence, "<this>");
        f0.p(lVar, "predicate");
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!lVar.invoke(Character.valueOf(charSequence.charAt(i10))).booleanValue()) {
                return charSequence.subSequence(i10, charSequence.length());
            }
        }
        return "";
    }

    public static boolean S2(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, boolean z10) {
        f0.p(charSequence, "<this>");
        f0.p(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (r3(charSequence, (String) charSequence2, 0, z10, 2, (Object) null) >= 0) {
                return true;
            }
        } else {
            if (p3(charSequence, charSequence2, 0, charSequence.length(), z10, false, 16, (Object) null) >= 0) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public static final CharSequence S3(@NotNull CharSequence charSequence, int i10, char c10) {
        f0.p(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException("Desired length " + i10 + " is less than zero.");
        } else if (i10 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        } else {
            StringBuilder sb2 = new StringBuilder(i10);
            m0 p10 = new kotlin.ranges.l(1, i10 - charSequence.length()).iterator();
            while (p10.hasNext()) {
                p10.b();
                sb2.append(c10);
            }
            sb2.append(charSequence);
            return sb2;
        }
    }

    public static /* synthetic */ List S4(CharSequence charSequence, char[] cArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return O4(charSequence, cArr, z10, i10);
    }

    @NotNull
    public static final CharSequence S5(@NotNull CharSequence charSequence, @NotNull char... cArr) {
        f0.p(charSequence, "<this>");
        f0.p(cArr, "chars");
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!ArraysKt___ArraysKt.O8(cArr, charSequence.charAt(i10))) {
                return charSequence.subSequence(i10, charSequence.length());
            }
        }
        return "";
    }

    @InlineOnly
    private static final boolean T2(CharSequence charSequence, Regex regex) {
        f0.p(charSequence, "<this>");
        f0.p(regex, "regex");
        return regex.containsMatchIn(charSequence);
    }

    @NotNull
    public static String T3(@NotNull String str, int i10, char c10) {
        f0.p(str, "<this>");
        return S3(str, i10, c10).toString();
    }

    public static /* synthetic */ List T4(CharSequence charSequence, String[] strArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return P4(charSequence, strArr, z10, i10);
    }

    @InlineOnly
    private static final String T5(String str) {
        f0.p(str, "<this>");
        return Q5(str).toString();
    }

    public static /* synthetic */ boolean U2(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return R2(charSequence, c10, z10);
    }

    public static /* synthetic */ CharSequence U3(CharSequence charSequence, int i10, char c10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            c10 = ' ';
        }
        return S3(charSequence, i10, c10);
    }

    @SinceKotlin(version = "1.6")
    @InlineOnly
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    private static final m<String> U4(CharSequence charSequence, Regex regex, int i10) {
        f0.p(charSequence, "<this>");
        f0.p(regex, "regex");
        return regex.splitToSequence(charSequence, i10);
    }

    @NotNull
    public static final String U5(@NotNull String str, @NotNull l<? super Character, Boolean> lVar) {
        Object obj;
        f0.p(str, "<this>");
        f0.p(lVar, "predicate");
        int length = str.length();
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                obj = "";
                break;
            } else if (!lVar.invoke(Character.valueOf(str.charAt(i10))).booleanValue()) {
                obj = str.subSequence(i10, str.length());
                break;
            } else {
                i10++;
            }
        }
        return obj.toString();
    }

    public static /* synthetic */ boolean V2(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return S2(charSequence, charSequence2, z10);
    }

    public static /* synthetic */ String V3(String str, int i10, char c10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            c10 = ' ';
        }
        return T3(str, i10, c10);
    }

    @NotNull
    public static final m<String> V4(@NotNull CharSequence charSequence, @NotNull char[] cArr, boolean z10, int i10) {
        f0.p(charSequence, "<this>");
        f0.p(cArr, "delimiters");
        return SequencesKt___SequencesKt.k1(Y3(charSequence, cArr, 0, z10, i10, 2, (Object) null), new StringsKt__StringsKt$splitToSequence$2(charSequence));
    }

    @NotNull
    public static final String V5(@NotNull String str, @NotNull char... cArr) {
        Object obj;
        f0.p(str, "<this>");
        f0.p(cArr, "chars");
        int length = str.length();
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                obj = "";
                break;
            } else if (!ArraysKt___ArraysKt.O8(cArr, str.charAt(i10))) {
                obj = str.subSequence(i10, str.length());
                break;
            } else {
                i10++;
            }
        }
        return obj.toString();
    }

    public static final boolean W2(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return u.K1((String) charSequence, (String) charSequence2, true);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!c.J(charSequence.charAt(i10), charSequence2.charAt(i10), true)) {
                return false;
            }
        }
        return true;
    }

    private static final m<kotlin.ranges.l> W3(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11) {
        M4(i11);
        return new f(charSequence, i10, i11, new StringsKt__StringsKt$rangesDelimitedBy$1(cArr, z10));
    }

    @NotNull
    public static final m<String> W4(@NotNull CharSequence charSequence, @NotNull String[] strArr, boolean z10, int i10) {
        f0.p(charSequence, "<this>");
        f0.p(strArr, "delimiters");
        return SequencesKt___SequencesKt.k1(Z3(charSequence, strArr, 0, z10, i10, 2, (Object) null), new StringsKt__StringsKt$splitToSequence$1(charSequence));
    }

    public static final boolean X2(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return f0.g(charSequence, charSequence2);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (charSequence.charAt(i10) != charSequence2.charAt(i10)) {
                return false;
            }
        }
        return true;
    }

    private static final m<kotlin.ranges.l> X3(CharSequence charSequence, String[] strArr, int i10, boolean z10, int i11) {
        M4(i11);
        return new f(charSequence, i10, i11, new StringsKt__StringsKt$rangesDelimitedBy$2(m.t(strArr), z10));
    }

    static /* synthetic */ m X4(CharSequence charSequence, Regex regex, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        f0.p(charSequence, "<this>");
        f0.p(regex, "regex");
        return regex.splitToSequence(charSequence, i10);
    }

    public static final boolean Y2(@NotNull CharSequence charSequence, char c10, boolean z10) {
        f0.p(charSequence, "<this>");
        return charSequence.length() > 0 && c.J(charSequence.charAt(i3(charSequence)), c10, z10);
    }

    static /* synthetic */ m Y3(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return W3(charSequence, cArr, i10, z10, i11);
    }

    public static /* synthetic */ m Y4(CharSequence charSequence, char[] cArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return V4(charSequence, cArr, z10, i10);
    }

    public static final boolean Z2(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, boolean z10) {
        f0.p(charSequence, "<this>");
        f0.p(charSequence2, "suffix");
        if (!z10 && (charSequence instanceof String) && (charSequence2 instanceof String)) {
            return u.J1((String) charSequence, (String) charSequence2, false, 2, (Object) null);
        }
        return a4(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z10);
    }

    static /* synthetic */ m Z3(CharSequence charSequence, String[] strArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return X3(charSequence, strArr, i10, z10, i11);
    }

    public static /* synthetic */ m Z4(CharSequence charSequence, String[] strArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return W4(charSequence, strArr, z10, i10);
    }

    public static /* synthetic */ boolean a3(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return Y2(charSequence, c10, z10);
    }

    public static final boolean a4(@NotNull CharSequence charSequence, int i10, @NotNull CharSequence charSequence2, int i11, int i12, boolean z10) {
        f0.p(charSequence, "<this>");
        f0.p(charSequence2, "other");
        if (i11 < 0 || i10 < 0 || i10 > charSequence.length() - i12 || i11 > charSequence2.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!c.J(charSequence.charAt(i10 + i13), charSequence2.charAt(i11 + i13), z10)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean a5(@NotNull CharSequence charSequence, char c10, boolean z10) {
        f0.p(charSequence, "<this>");
        return charSequence.length() > 0 && c.J(charSequence.charAt(0), c10, z10);
    }

    public static /* synthetic */ boolean b3(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return Z2(charSequence, charSequence2, z10);
    }

    @NotNull
    public static final CharSequence b4(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2) {
        f0.p(charSequence, "<this>");
        f0.p(charSequence2, "prefix");
        return f5(charSequence, charSequence2, false, 2, (Object) null) ? charSequence.subSequence(charSequence2.length(), charSequence.length()) : charSequence.subSequence(0, charSequence.length());
    }

    public static final boolean b5(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, int i10, boolean z10) {
        f0.p(charSequence, "<this>");
        f0.p(charSequence2, "prefix");
        if (!z10 && (charSequence instanceof String) && (charSequence2 instanceof String)) {
            return u.t2((String) charSequence, (String) charSequence2, i10, false, 4, (Object) null);
        }
        return a4(charSequence, i10, charSequence2, 0, charSequence2.length(), z10);
    }

    @Nullable
    public static final Pair<Integer, String> c3(@NotNull CharSequence charSequence, @NotNull Collection<String> collection, int i10, boolean z10) {
        f0.p(charSequence, "<this>");
        f0.p(collection, "strings");
        return d3(charSequence, collection, i10, z10, false);
    }

    @NotNull
    public static String c4(@NotNull String str, @NotNull CharSequence charSequence) {
        f0.p(str, "<this>");
        f0.p(charSequence, "prefix");
        if (!f5(str, charSequence, false, 2, (Object) null)) {
            return str;
        }
        String substring = str.substring(charSequence.length());
        f0.o(substring, "this as java.lang.String).substring(startIndex)");
        return substring;
    }

    public static final boolean c5(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, boolean z10) {
        f0.p(charSequence, "<this>");
        f0.p(charSequence2, "prefix");
        if (!z10 && (charSequence instanceof String) && (charSequence2 instanceof String)) {
            return u.u2((String) charSequence, (String) charSequence2, false, 2, (Object) null);
        }
        return a4(charSequence, 0, charSequence2, 0, charSequence2.length(), z10);
    }

    /* access modifiers changed from: private */
    public static final Pair<Integer, String> d3(CharSequence charSequence, Collection<String> collection, int i10, boolean z10, boolean z11) {
        int i11;
        Object obj;
        String str;
        Object obj2;
        if (z10 || collection.size() != 1) {
            j lVar = !z11 ? new kotlin.ranges.l(u.u(i10, 0), charSequence.length()) : u.k0(u.B(i10, i3(charSequence)), 0);
            if (charSequence instanceof String) {
                i11 = lVar.m();
                int n10 = lVar.n();
                int o10 = lVar.o();
                if ((o10 > 0 && i11 <= n10) || (o10 < 0 && n10 <= i11)) {
                    while (true) {
                        Iterator it2 = collection.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it2.next();
                            String str2 = (String) obj2;
                            if (u.d2(str2, 0, (String) charSequence, i11, str2.length(), z10)) {
                                break;
                            }
                        }
                        str = (String) obj2;
                        if (str == null) {
                            if (i11 == n10) {
                                break;
                            }
                            i11 += o10;
                        } else {
                            break;
                        }
                    }
                }
                return null;
            }
            int m10 = lVar.m();
            int n11 = lVar.n();
            int o11 = lVar.o();
            if ((o11 > 0 && m10 <= n11) || (o11 < 0 && n11 <= m10)) {
                while (true) {
                    Iterator it3 = collection.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it3.next();
                        String str3 = (String) obj;
                        if (a4(str3, 0, charSequence, i11, str3.length(), z10)) {
                            break;
                        }
                    }
                    str = (String) obj;
                    if (str == null) {
                        if (i11 == n11) {
                            break;
                        }
                        m10 = i11 + o11;
                    } else {
                        break;
                    }
                }
            }
            return null;
            return j0.a(Integer.valueOf(i11), str);
        }
        String str4 = (String) CollectionsKt___CollectionsKt.a5(collection);
        CharSequence charSequence2 = charSequence;
        String str5 = str4;
        int i12 = i10;
        int r32 = !z11 ? r3(charSequence2, str5, i12, false, 4, (Object) null) : F3(charSequence2, str5, i12, false, 4, (Object) null);
        if (r32 < 0) {
            return null;
        }
        return j0.a(Integer.valueOf(r32), str4);
    }

    @NotNull
    public static final CharSequence d4(@NotNull CharSequence charSequence, int i10, int i11) {
        f0.p(charSequence, "<this>");
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("End index (" + i11 + ") is less than start index (" + i10 + ").");
        } else if (i11 == i10) {
            return charSequence.subSequence(0, charSequence.length());
        } else {
            StringBuilder sb2 = new StringBuilder(charSequence.length() - (i11 - i10));
            sb2.append(charSequence, 0, i10);
            f0.o(sb2, "this.append(value, startIndex, endIndex)");
            sb2.append(charSequence, i11, charSequence.length());
            f0.o(sb2, "this.append(value, startIndex, endIndex)");
            return sb2;
        }
    }

    public static /* synthetic */ boolean d5(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return a5(charSequence, c10, z10);
    }

    public static /* synthetic */ Pair e3(CharSequence charSequence, Collection collection, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return c3(charSequence, collection, i10, z10);
    }

    @NotNull
    public static final CharSequence e4(@NotNull CharSequence charSequence, @NotNull kotlin.ranges.l lVar) {
        f0.p(charSequence, "<this>");
        f0.p(lVar, "range");
        return d4(charSequence, lVar.c().intValue(), lVar.f().intValue() + 1);
    }

    public static /* synthetic */ boolean e5(CharSequence charSequence, CharSequence charSequence2, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return b5(charSequence, charSequence2, i10, z10);
    }

    @Nullable
    public static final Pair<Integer, String> f3(@NotNull CharSequence charSequence, @NotNull Collection<String> collection, int i10, boolean z10) {
        f0.p(charSequence, "<this>");
        f0.p(collection, "strings");
        return d3(charSequence, collection, i10, z10, true);
    }

    @InlineOnly
    private static final String f4(String str, int i10, int i11) {
        f0.p(str, "<this>");
        return d4(str, i10, i11).toString();
    }

    public static /* synthetic */ boolean f5(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return c5(charSequence, charSequence2, z10);
    }

    public static /* synthetic */ Pair g3(CharSequence charSequence, Collection collection, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = i3(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return f3(charSequence, collection, i10, z10);
    }

    @InlineOnly
    private static final String g4(String str, kotlin.ranges.l lVar) {
        f0.p(str, "<this>");
        f0.p(lVar, "range");
        return e4(str, lVar).toString();
    }

    @NotNull
    public static final CharSequence g5(@NotNull CharSequence charSequence, @NotNull kotlin.ranges.l lVar) {
        f0.p(charSequence, "<this>");
        f0.p(lVar, "range");
        return charSequence.subSequence(lVar.c().intValue(), lVar.f().intValue() + 1);
    }

    @NotNull
    public static final kotlin.ranges.l h3(@NotNull CharSequence charSequence) {
        f0.p(charSequence, "<this>");
        return new kotlin.ranges.l(0, charSequence.length() - 1);
    }

    @NotNull
    public static final CharSequence h4(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2) {
        f0.p(charSequence, "<this>");
        f0.p(charSequence2, "suffix");
        return b3(charSequence, charSequence2, false, 2, (Object) null) ? charSequence.subSequence(0, charSequence.length() - charSequence2.length()) : charSequence.subSequence(0, charSequence.length());
    }

    @Deprecated(message = "Use parameters named startIndex and endIndex.", replaceWith = @ReplaceWith(expression = "subSequence(startIndex = start, endIndex = end)", imports = {}))
    @InlineOnly
    private static final CharSequence h5(String str, int i10, int i11) {
        f0.p(str, "<this>");
        return str.subSequence(i10, i11);
    }

    public static int i3(@NotNull CharSequence charSequence) {
        f0.p(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    @NotNull
    public static String i4(@NotNull String str, @NotNull CharSequence charSequence) {
        f0.p(str, "<this>");
        f0.p(charSequence, "suffix");
        if (!b3(str, charSequence, false, 2, (Object) null)) {
            return str;
        }
        String substring = str.substring(0, str.length() - charSequence.length());
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    @InlineOnly
    private static final String i5(CharSequence charSequence, int i10, int i11) {
        f0.p(charSequence, "<this>");
        return charSequence.subSequence(i10, i11).toString();
    }

    public static final boolean j3(@NotNull CharSequence charSequence, int i10) {
        f0.p(charSequence, "<this>");
        return new kotlin.ranges.l(0, charSequence.length() + -2).t(i10) && Character.isHighSurrogate(charSequence.charAt(i10)) && Character.isLowSurrogate(charSequence.charAt(i10 + 1));
    }

    @NotNull
    public static final CharSequence j4(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2) {
        f0.p(charSequence, "<this>");
        f0.p(charSequence2, "delimiter");
        return k4(charSequence, charSequence2, charSequence2);
    }

    @NotNull
    public static final String j5(@NotNull CharSequence charSequence, @NotNull kotlin.ranges.l lVar) {
        f0.p(charSequence, "<this>");
        f0.p(lVar, "range");
        return charSequence.subSequence(lVar.c().intValue(), lVar.f().intValue() + 1).toString();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [R, C, java.lang.CharSequence] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @kotlin.SinceKotlin(version = "1.3")
    @kotlin.internal.InlineOnly
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final <C extends java.lang.CharSequence & R, R> R k3(C r1, gm.a<? extends R> r2) {
        /*
            java.lang.String r0 = "defaultValue"
            kotlin.jvm.internal.f0.p(r2, r0)
            boolean r0 = kotlin.text.u.U1(r1)
            if (r0 == 0) goto L_0x000f
            java.lang.Object r1 = r2.invoke()
        L_0x000f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.StringsKt__StringsKt.k3(java.lang.CharSequence, gm.a):java.lang.Object");
    }

    @NotNull
    public static final CharSequence k4(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3) {
        f0.p(charSequence, "<this>");
        f0.p(charSequence2, "prefix");
        f0.p(charSequence3, "suffix");
        return (charSequence.length() < charSequence2.length() + charSequence3.length() || !f5(charSequence, charSequence2, false, 2, (Object) null) || !b3(charSequence, charSequence3, false, 2, (Object) null)) ? charSequence.subSequence(0, charSequence.length()) : charSequence.subSequence(charSequence2.length(), charSequence.length() - charSequence3.length());
    }

    @NotNull
    public static final String k5(@NotNull String str, @NotNull kotlin.ranges.l lVar) {
        f0.p(str, "<this>");
        f0.p(lVar, "range");
        String substring = str.substring(lVar.c().intValue(), lVar.f().intValue() + 1);
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [R, C, java.lang.CharSequence] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @kotlin.SinceKotlin(version = "1.3")
    @kotlin.internal.InlineOnly
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final <C extends java.lang.CharSequence & R, R> R l3(C r1, gm.a<? extends R> r2) {
        /*
            java.lang.String r0 = "defaultValue"
            kotlin.jvm.internal.f0.p(r2, r0)
            int r0 = r1.length()
            if (r0 != 0) goto L_0x000d
            r0 = 1
            goto L_0x000e
        L_0x000d:
            r0 = 0
        L_0x000e:
            if (r0 == 0) goto L_0x0014
            java.lang.Object r1 = r2.invoke()
        L_0x0014:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.StringsKt__StringsKt.l3(java.lang.CharSequence, gm.a):java.lang.Object");
    }

    @NotNull
    public static final String l4(@NotNull String str, @NotNull CharSequence charSequence) {
        f0.p(str, "<this>");
        f0.p(charSequence, "delimiter");
        return m4(str, charSequence, charSequence);
    }

    static /* synthetic */ String l5(CharSequence charSequence, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = charSequence.length();
        }
        f0.p(charSequence, "<this>");
        return charSequence.subSequence(i10, i11).toString();
    }

    public static final int m3(@NotNull CharSequence charSequence, char c10, int i10, boolean z10) {
        f0.p(charSequence, "<this>");
        if (!z10 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(c10, i10);
        }
        return t3(charSequence, new char[]{c10}, i10, z10);
    }

    @NotNull
    public static final String m4(@NotNull String str, @NotNull CharSequence charSequence, @NotNull CharSequence charSequence2) {
        f0.p(str, "<this>");
        f0.p(charSequence, "prefix");
        f0.p(charSequence2, "suffix");
        if (str.length() < charSequence.length() + charSequence2.length() || !f5(str, charSequence, false, 2, (Object) null) || !b3(str, charSequence2, false, 2, (Object) null)) {
            return str;
        }
        String substring = str.substring(charSequence.length(), str.length() - charSequence2.length());
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    @NotNull
    public static final String m5(@NotNull String str, char c10, @NotNull String str2) {
        f0.p(str, "<this>");
        f0.p(str2, "missingDelimiterValue");
        int q32 = q3(str, c10, 0, false, 6, (Object) null);
        if (q32 == -1) {
            return str2;
        }
        String substring = str.substring(q32 + 1, str.length());
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static final int n3(@NotNull CharSequence charSequence, @NotNull String str, int i10, boolean z10) {
        f0.p(charSequence, "<this>");
        f0.p(str, v.b.f6153e);
        if (!z10 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i10);
        }
        return p3(charSequence, str, i10, charSequence.length(), z10, false, 16, (Object) null);
    }

    @InlineOnly
    private static final String n4(CharSequence charSequence, Regex regex, l<? super k, ? extends CharSequence> lVar) {
        f0.p(charSequence, "<this>");
        f0.p(regex, "regex");
        f0.p(lVar, "transform");
        return regex.replace(charSequence, lVar);
    }

    @NotNull
    public static final String n5(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "<this>");
        f0.p(str2, "delimiter");
        f0.p(str3, "missingDelimiterValue");
        int r32 = r3(str, str2, 0, false, 6, (Object) null);
        if (r32 == -1) {
            return str3;
        }
        String substring = str.substring(r32 + str2.length(), str.length());
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    private static final int o3(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11) {
        j lVar = !z11 ? new kotlin.ranges.l(u.u(i10, 0), u.B(i11, charSequence.length())) : u.k0(u.B(i10, i3(charSequence)), u.u(i11, 0));
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            int m10 = lVar.m();
            int n10 = lVar.n();
            int o10 = lVar.o();
            if ((o10 <= 0 || m10 > n10) && (o10 >= 0 || n10 > m10)) {
                return -1;
            }
            while (true) {
                if (a4(charSequence2, 0, charSequence, m10, charSequence2.length(), z10)) {
                    return m10;
                }
                if (m10 == n10) {
                    return -1;
                }
                m10 += o10;
            }
        } else {
            int m11 = lVar.m();
            int n11 = lVar.n();
            int o11 = lVar.o();
            if ((o11 <= 0 || m11 > n11) && (o11 >= 0 || n11 > m11)) {
                return -1;
            }
            while (true) {
                if (u.d2((String) charSequence2, 0, (String) charSequence, m11, charSequence2.length(), z10)) {
                    return m11;
                }
                if (m11 == n11) {
                    return -1;
                }
                m11 += o11;
            }
        }
    }

    @InlineOnly
    private static final String o4(CharSequence charSequence, Regex regex, String str) {
        f0.p(charSequence, "<this>");
        f0.p(regex, "regex");
        f0.p(str, "replacement");
        return regex.replace(charSequence, str);
    }

    public static /* synthetic */ String o5(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return m5(str, c10, str2);
    }

    static /* synthetic */ int p3(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            z11 = false;
        }
        return o3(charSequence, charSequence2, i10, i11, z10, z11);
    }

    @NotNull
    public static final String p4(@NotNull String str, char c10, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "<this>");
        f0.p(str2, "replacement");
        f0.p(str3, "missingDelimiterValue");
        int q32 = q3(str, c10, 0, false, 6, (Object) null);
        return q32 == -1 ? str3 : I4(str, q32 + 1, str.length(), str2).toString();
    }

    public static /* synthetic */ String p5(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return n5(str, str2, str3);
    }

    public static /* synthetic */ int q3(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return m3(charSequence, c10, i10, z10);
    }

    @NotNull
    public static final String q4(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        f0.p(str, "<this>");
        f0.p(str2, "delimiter");
        f0.p(str3, "replacement");
        f0.p(str4, "missingDelimiterValue");
        int r32 = r3(str, str2, 0, false, 6, (Object) null);
        return r32 == -1 ? str4 : I4(str, r32 + str2.length(), str.length(), str3).toString();
    }

    @NotNull
    public static String q5(@NotNull String str, char c10, @NotNull String str2) {
        f0.p(str, "<this>");
        f0.p(str2, "missingDelimiterValue");
        int E3 = E3(str, c10, 0, false, 6, (Object) null);
        if (E3 == -1) {
            return str2;
        }
        String substring = str.substring(E3 + 1, str.length());
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static /* synthetic */ int r3(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return n3(charSequence, str, i10, z10);
    }

    public static /* synthetic */ String r4(String str, char c10, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = str;
        }
        return p4(str, c10, str2, str3);
    }

    @NotNull
    public static final String r5(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "<this>");
        f0.p(str2, "delimiter");
        f0.p(str3, "missingDelimiterValue");
        int F3 = F3(str, str2, 0, false, 6, (Object) null);
        if (F3 == -1) {
            return str3;
        }
        String substring = str.substring(F3 + str2.length(), str.length());
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static final int s3(@NotNull CharSequence charSequence, @NotNull Collection<String> collection, int i10, boolean z10) {
        f0.p(charSequence, "<this>");
        f0.p(collection, "strings");
        Pair<Integer, String> d32 = d3(charSequence, collection, i10, z10, false);
        if (d32 != null) {
            return d32.getFirst().intValue();
        }
        return -1;
    }

    public static /* synthetic */ String s4(String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str4 = str;
        }
        return q4(str, str2, str3, str4);
    }

    public static /* synthetic */ String s5(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return q5(str, c10, str2);
    }

    public static final int t3(@NotNull CharSequence charSequence, @NotNull char[] cArr, int i10, boolean z10) {
        boolean z11;
        f0.p(charSequence, "<this>");
        f0.p(cArr, "chars");
        if (z10 || cArr.length != 1 || !(charSequence instanceof String)) {
            m0 p10 = new kotlin.ranges.l(u.u(i10, 0), i3(charSequence)).iterator();
            while (p10.hasNext()) {
                int b10 = p10.b();
                char charAt = charSequence.charAt(b10);
                int length = cArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        z11 = false;
                        continue;
                        break;
                    } else if (c.J(cArr[i11], charAt, z10)) {
                        z11 = true;
                        continue;
                        break;
                    } else {
                        i11++;
                    }
                }
                if (z11) {
                    return b10;
                }
            }
            return -1;
        }
        return ((String) charSequence).indexOf(ArraysKt___ArraysKt.xt(cArr), i10);
    }

    @NotNull
    public static final String t4(@NotNull String str, char c10, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "<this>");
        f0.p(str2, "replacement");
        f0.p(str3, "missingDelimiterValue");
        int E3 = E3(str, c10, 0, false, 6, (Object) null);
        return E3 == -1 ? str3 : I4(str, E3 + 1, str.length(), str2).toString();
    }

    public static /* synthetic */ String t5(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return r5(str, str2, str3);
    }

    public static /* synthetic */ int u3(CharSequence charSequence, Collection collection, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return s3(charSequence, collection, i10, z10);
    }

    @NotNull
    public static final String u4(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        f0.p(str, "<this>");
        f0.p(str2, "delimiter");
        f0.p(str3, "replacement");
        f0.p(str4, "missingDelimiterValue");
        int F3 = F3(str, str2, 0, false, 6, (Object) null);
        return F3 == -1 ? str4 : I4(str, F3 + str2.length(), str.length(), str3).toString();
    }

    @NotNull
    public static final String u5(@NotNull String str, char c10, @NotNull String str2) {
        f0.p(str, "<this>");
        f0.p(str2, "missingDelimiterValue");
        int q32 = q3(str, c10, 0, false, 6, (Object) null);
        if (q32 == -1) {
            return str2;
        }
        String substring = str.substring(0, q32);
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static /* synthetic */ int v3(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return t3(charSequence, cArr, i10, z10);
    }

    public static /* synthetic */ String v4(String str, char c10, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = str;
        }
        return t4(str, c10, str2, str3);
    }

    @NotNull
    public static final String v5(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "<this>");
        f0.p(str2, "delimiter");
        f0.p(str3, "missingDelimiterValue");
        int r32 = r3(str, str2, 0, false, 6, (Object) null);
        if (r32 == -1) {
            return str3;
        }
        String substring = str.substring(0, r32);
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    @InlineOnly
    private static final boolean w3(CharSequence charSequence) {
        f0.p(charSequence, "<this>");
        return charSequence.length() == 0;
    }

    public static /* synthetic */ String w4(String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str4 = str;
        }
        return u4(str, str2, str3, str4);
    }

    public static /* synthetic */ String w5(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return u5(str, c10, str2);
    }

    @InlineOnly
    private static final boolean x3(CharSequence charSequence) {
        f0.p(charSequence, "<this>");
        return !u.U1(charSequence);
    }

    @NotNull
    public static final String x4(@NotNull String str, char c10, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "<this>");
        f0.p(str2, "replacement");
        f0.p(str3, "missingDelimiterValue");
        int q32 = q3(str, c10, 0, false, 6, (Object) null);
        return q32 == -1 ? str3 : I4(str, 0, q32, str2).toString();
    }

    public static /* synthetic */ String x5(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return v5(str, str2, str3);
    }

    @InlineOnly
    private static final boolean y3(CharSequence charSequence) {
        f0.p(charSequence, "<this>");
        return charSequence.length() > 0;
    }

    @NotNull
    public static final String y4(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        f0.p(str, "<this>");
        f0.p(str2, "delimiter");
        f0.p(str3, "replacement");
        f0.p(str4, "missingDelimiterValue");
        int r32 = r3(str, str2, 0, false, 6, (Object) null);
        return r32 == -1 ? str4 : I4(str, 0, r32, str3).toString();
    }

    @NotNull
    public static final String y5(@NotNull String str, char c10, @NotNull String str2) {
        f0.p(str, "<this>");
        f0.p(str2, "missingDelimiterValue");
        int E3 = E3(str, c10, 0, false, 6, (Object) null);
        if (E3 == -1) {
            return str2;
        }
        String substring = str.substring(0, E3);
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    @InlineOnly
    private static final boolean z3(CharSequence charSequence) {
        return charSequence == null || u.U1(charSequence);
    }

    public static /* synthetic */ String z4(String str, char c10, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = str;
        }
        return x4(str, c10, str2, str3);
    }

    @NotNull
    public static final String z5(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "<this>");
        f0.p(str2, "delimiter");
        f0.p(str3, "missingDelimiterValue");
        int F3 = F3(str, str2, 0, false, 6, (Object) null);
        if (F3 == -1) {
            return str3;
        }
        String substring = str.substring(0, F3);
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }
}
