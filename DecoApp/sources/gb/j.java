package gb;

import com.google.gson.annotations.SerializedName;
import jcifs.ntlmssp.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\bm\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b<\b\b\u0018\u00002\u00020\u0001B\u0004\u0012\b\u00109\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010:\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010;\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010<\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010=\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010>\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010?\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010@\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010A\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010B\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010C\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010D\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010E\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010F\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010G\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010H\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010I\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010J\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010K\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010L\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010M\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010N\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010O\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010P\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010Q\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010R\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010S\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010T\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010U\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010V\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010W\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010X\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010Y\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010Z\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010[\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\\\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010]\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010^\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010_\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010`\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010d\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010g\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010h\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010i\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010j\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010k\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010l\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010m\u001a\u0004\u0018\u00010\u0002¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0004J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0004J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\u0004J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\u0004J\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\u0004J\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u0004J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\u0004J\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u0004J\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u0004J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u0004J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0004J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0004J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0004J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0004J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0004J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0004J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0004J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0004J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0004J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0004J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0004J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0004J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0004J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0004J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0004J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0004J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0004J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0004J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0004J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0004J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0004J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0004J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u0004J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u0004J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u0004J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u0004J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u0004J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u0004J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\u0004J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\u0004J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u0004J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u0004J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010\u0004J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010\u0004J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010\u0004J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010\u0004J\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010\u0004J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010\u0004J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010\u0004J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010\u0004J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010\u0004J\u0012\u00108\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b8\u0010\u0004J\u0005\u0010n\u001a\u00020\u00002\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010V\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010W\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010X\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010^\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010_\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010`\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010c\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010d\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010g\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010h\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010i\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010j\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010k\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010l\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010m\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\bn\u0010oJ\t\u0010q\u001a\u00020pHÖ\u0001J\t\u0010s\u001a\u00020rHÖ\u0001J\u0013\u0010v\u001a\u00020u2\b\u0010t\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u00109\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010w\u001a\u0004\bx\u0010\u0004\"\u0004\by\u0010zR\u001c\u0010:\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\r\u0010w\u001a\u0004\b{\u0010\u0004R\u001c\u0010;\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u000e\u0010w\u001a\u0004\b|\u0010\u0004R\u001c\u0010<\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u000f\u0010w\u001a\u0004\b}\u0010\u0004R\u001c\u0010=\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0010\u0010w\u001a\u0004\b~\u0010\u0004R\u001c\u0010>\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0011\u0010w\u001a\u0004\b\u0010\u0004R\u001d\u0010?\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\u0012\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010@\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\u0013\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010A\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\u0014\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010B\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\u0015\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010C\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\u0016\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010D\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\u0005\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010E\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\u0017\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010F\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\u0018\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010G\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\u0019\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010H\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\u001a\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010I\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\u001b\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010J\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\u001c\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010K\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\u001d\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010L\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\u001e\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010M\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\u001f\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010N\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b \u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010O\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\u0006\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010P\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b!\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010Q\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\"\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010R\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b#\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010S\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b$\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010T\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b%\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010U\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b&\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010V\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b'\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010W\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b(\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010X\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b)\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010Y\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b*\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010Z\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\u0007\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010[\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b+\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010\\\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b,\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010]\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b-\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010^\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b.\u0010w\u001a\u0005\b\u0001\u0010\u0004R\u001d\u0010_\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b/\u0010w\u001a\u0005\b \u0001\u0010\u0004R\u001d\u0010`\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b0\u0010w\u001a\u0005\b¡\u0001\u0010\u0004R\u001d\u0010a\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b1\u0010w\u001a\u0005\b¢\u0001\u0010\u0004R\u001d\u0010b\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b2\u0010w\u001a\u0005\b£\u0001\u0010\u0004R\u001d\u0010c\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b3\u0010w\u001a\u0005\b¤\u0001\u0010\u0004R\u001d\u0010d\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b4\u0010w\u001a\u0005\b¥\u0001\u0010\u0004R\u001d\u0010e\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\b\u0010w\u001a\u0005\b¦\u0001\u0010\u0004R\u001d\u0010f\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b5\u0010w\u001a\u0005\b§\u0001\u0010\u0004R\u001d\u0010g\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b6\u0010w\u001a\u0005\b¨\u0001\u0010\u0004R\u001d\u0010h\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b7\u0010w\u001a\u0005\b©\u0001\u0010\u0004R\u001d\u0010i\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b8\u0010w\u001a\u0005\bª\u0001\u0010\u0004R\u001d\u0010j\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\t\u0010w\u001a\u0005\b«\u0001\u0010\u0004R\u001d\u0010k\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\n\u0010w\u001a\u0005\b¬\u0001\u0010\u0004R\u001d\u0010l\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\u000b\u0010w\u001a\u0005\b­\u0001\u0010\u0004R\u001d\u0010m\u001a\u0004\u0018\u00010\u00028\u0006X\u0004¢\u0006\r\n\u0004\b\f\u0010w\u001a\u0005\b®\u0001\u0010\u0004¨\u0006±\u0001"}, d2 = {"Lgb/j;", "", "", "a", "()Ljava/lang/Long;", "l", "w", "H", "S", "X", "Y", "Z", "a0", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "T", "U", "V", "W", "state", "CaState", "retransmits", "probes", "backoff", "options", "wScale", "appLimited", "rto", "ato", "sndMss", "rcvMss", "unacked", "sacked", "lost", "retrans", "fackets", "lastDataSent", "lastAckSent", "lastDataRecv", "lastAckRecv", "pmtu", "rcvSsThresh", "rtt", "rttVar", "sndSsThresth", "sndCwnd", "advMss", "reordering", "rcvRtt", "rcvSpace", "totalRetrans", "pacingRate", "maxPacingRate", "bytesAcked", "bytesReceived", "segsOut", "segsIn", "notSentBytes", "minRtt", "dataSegsIn", "dataSegsOut", "deliveryRate", "busyTime", "rWndLimited", "sndBufLimited", "delivered", "deliveredCE", "bytesSent", "bytesRetrans", "dSackDups", "reordSeen", "elapsedTime", "b0", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lgb/j;", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/Long;", "a1", "e1", "(Ljava/lang/Long;)V", "m0", "P0", "G0", "g0", "D0", "d1", "e0", "Q0", "f0", "Y0", "I0", "c1", "T0", "z0", "O0", "u0", "y0", "w0", "x0", "v0", "F0", "L0", "R0", "S0", "Z0", "X0", "d0", "N0", "J0", "K0", "b1", "E0", "A0", "i0", "j0", "V0", "U0", "C0", "B0", "o0", "p0", "s0", "h0", "H0", "W0", "q0", "r0", "l0", "k0", "n0", "M0", "t0", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class j {
    @SerializedName("SndCwnd")
    @Nullable
    private final Long A;
    @SerializedName("AdvMSS")
    @Nullable
    private final Long B;
    @SerializedName("Reordering")
    @Nullable
    private final Long C;
    @SerializedName("RcvRTT")
    @Nullable
    private final Long D;
    @SerializedName("RcvSpace")
    @Nullable
    private final Long E;
    @SerializedName("TotalRetrans")
    @Nullable
    private final Long F;
    @SerializedName("PacingRate")
    @Nullable
    private final Long G;
    @SerializedName("MaxPacingRate")
    @Nullable
    private final Long H;
    @SerializedName("BytesAcked")
    @Nullable
    private final Long I;
    @SerializedName("BytesReceived")
    @Nullable
    private final Long J;
    @SerializedName("SegsOut")
    @Nullable
    private final Long K;
    @SerializedName("SegsIn")
    @Nullable
    private final Long L;
    @SerializedName("NotsentBytes")
    @Nullable
    private final Long M;
    @SerializedName("MinRTT")
    @Nullable
    private final Long N;
    @SerializedName("DataSegsIn")
    @Nullable
    private final Long O;
    @SerializedName("DataSegsOut")
    @Nullable
    private final Long P;
    @SerializedName("DeliveryRate")
    @Nullable
    private final Long Q;
    @SerializedName("BusyTime")
    @Nullable
    private final Long R;
    @SerializedName("RWndLimited")
    @Nullable
    private final Long S;
    @SerializedName("SndBufLimited")
    @Nullable
    private final Long T;
    @SerializedName("Delivered")
    @Nullable
    private final Long U;
    @SerializedName("DeliveredCE")
    @Nullable
    private final Long V;
    @SerializedName("BytesSent")
    @Nullable
    private final Long W;
    @SerializedName("BytesRetrans")
    @Nullable
    private final Long X;
    @SerializedName("DSackDups")
    @Nullable
    private final Long Y;
    @SerializedName("ReordSeen")
    @Nullable
    private final Long Z;
    @SerializedName("State")
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Long f47805a;
    @SerializedName("ElapsedTime")
    @Nullable

    /* renamed from: a0  reason: collision with root package name */
    private final Long f47806a0;
    @SerializedName("CAState")
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Long f47807b;
    @SerializedName("Retransmits")
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final Long f47808c;
    @SerializedName("Probes")
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final Long f47809d;
    @SerializedName("Backoff")
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final Long f47810e;
    @SerializedName("Options")
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private final Long f47811f;
    @SerializedName("WScale")
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private final Long f47812g;
    @SerializedName("AppLimited")
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private final Long f47813h;
    @SerializedName("RTO")
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private final Long f47814i;
    @SerializedName("ATO")
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private final Long f47815j;
    @SerializedName("SndMSS")
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private final Long f47816k;
    @SerializedName("RcvMSS")
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private final Long f47817l;
    @SerializedName("Unacked")
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private final Long f47818m;
    @SerializedName("Sacked")
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private final Long f47819n;
    @SerializedName("Lost")
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private final Long f47820o;
    @SerializedName("Retrans")
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private final Long f47821p;
    @SerializedName("Fackets")
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private final Long f47822q;
    @SerializedName("LastDataSent")
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private final Long f47823r;
    @SerializedName("LastAckSent")
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private final Long f47824s;
    @SerializedName("LastDataRecv")
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private final Long f47825t;
    @SerializedName("LastAckRecv")
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private final Long f47826u;
    @SerializedName("PMTU")
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    private final Long f47827v;
    @SerializedName("RcvSsThresh")
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    private final Long f47828w;
    @SerializedName("RTT")
    @Nullable

    /* renamed from: x  reason: collision with root package name */
    private final Long f47829x;
    @SerializedName("RTTVar")
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    private final Long f47830y;
    @SerializedName("SndSsThresh")
    @Nullable

    /* renamed from: z  reason: collision with root package name */
    private final Long f47831z;

    public j(@Nullable Long l10, @Nullable Long l11, @Nullable Long l12, @Nullable Long l13, @Nullable Long l14, @Nullable Long l15, @Nullable Long l16, @Nullable Long l17, @Nullable Long l18, @Nullable Long l19, @Nullable Long l20, @Nullable Long l21, @Nullable Long l22, @Nullable Long l23, @Nullable Long l24, @Nullable Long l25, @Nullable Long l26, @Nullable Long l27, @Nullable Long l28, @Nullable Long l29, @Nullable Long l30, @Nullable Long l31, @Nullable Long l32, @Nullable Long l33, @Nullable Long l34, @Nullable Long l35, @Nullable Long l36, @Nullable Long l37, @Nullable Long l38, @Nullable Long l39, @Nullable Long l40, @Nullable Long l41, @Nullable Long l42, @Nullable Long l43, @Nullable Long l44, @Nullable Long l45, @Nullable Long l46, @Nullable Long l47, @Nullable Long l48, @Nullable Long l49, @Nullable Long l50, @Nullable Long l51, @Nullable Long l52, @Nullable Long l53, @Nullable Long l54, @Nullable Long l55, @Nullable Long l56, @Nullable Long l57, @Nullable Long l58, @Nullable Long l59, @Nullable Long l60, @Nullable Long l61, @Nullable Long l62) {
        this.f47805a = l10;
        this.f47807b = l11;
        this.f47808c = l12;
        this.f47809d = l13;
        this.f47810e = l14;
        this.f47811f = l15;
        this.f47812g = l16;
        this.f47813h = l17;
        this.f47814i = l18;
        this.f47815j = l19;
        this.f47816k = l20;
        this.f47817l = l21;
        this.f47818m = l22;
        this.f47819n = l23;
        this.f47820o = l24;
        this.f47821p = l25;
        this.f47822q = l26;
        this.f47823r = l27;
        this.f47824s = l28;
        this.f47825t = l29;
        this.f47826u = l30;
        this.f47827v = l31;
        this.f47828w = l32;
        this.f47829x = l33;
        this.f47830y = l34;
        this.f47831z = l35;
        this.A = l36;
        this.B = l37;
        this.C = l38;
        this.D = l39;
        this.E = l40;
        this.F = l41;
        this.G = l42;
        this.H = l43;
        this.I = l44;
        this.J = l45;
        this.K = l46;
        this.L = l47;
        this.M = l48;
        this.N = l49;
        this.O = l50;
        this.P = l51;
        this.Q = l52;
        this.R = l53;
        this.S = l54;
        this.T = l55;
        this.U = l56;
        this.V = l57;
        this.W = l58;
        this.X = l59;
        this.Y = l60;
        this.Z = l61;
        this.f47806a0 = l62;
    }

    public static /* synthetic */ j c0(j jVar, Long l10, Long l11, Long l12, Long l13, Long l14, Long l15, Long l16, Long l17, Long l18, Long l19, Long l20, Long l21, Long l22, Long l23, Long l24, Long l25, Long l26, Long l27, Long l28, Long l29, Long l30, Long l31, Long l32, Long l33, Long l34, Long l35, Long l36, Long l37, Long l38, Long l39, Long l40, Long l41, Long l42, Long l43, Long l44, Long l45, Long l46, Long l47, Long l48, Long l49, Long l50, Long l51, Long l52, Long l53, Long l54, Long l55, Long l56, Long l57, Long l58, Long l59, Long l60, Long l61, Long l62, int i10, int i11, Object obj) {
        j jVar2 = jVar;
        int i12 = i10;
        int i13 = i11;
        return jVar.b0((i12 & 1) != 0 ? jVar2.f47805a : l10, (i12 & 2) != 0 ? jVar2.f47807b : l11, (i12 & 4) != 0 ? jVar2.f47808c : l12, (i12 & 8) != 0 ? jVar2.f47809d : l13, (i12 & 16) != 0 ? jVar2.f47810e : l14, (i12 & 32) != 0 ? jVar2.f47811f : l15, (i12 & 64) != 0 ? jVar2.f47812g : l16, (i12 & 128) != 0 ? jVar2.f47813h : l17, (i12 & 256) != 0 ? jVar2.f47814i : l18, (i12 & 512) != 0 ? jVar2.f47815j : l19, (i12 & 1024) != 0 ? jVar2.f47816k : l20, (i12 & 2048) != 0 ? jVar2.f47817l : l21, (i12 & 4096) != 0 ? jVar2.f47818m : l22, (i12 & 8192) != 0 ? jVar2.f47819n : l23, (i12 & 16384) != 0 ? jVar2.f47820o : l24, (i12 & 32768) != 0 ? jVar2.f47821p : l25, (i12 & 65536) != 0 ? jVar2.f47822q : l26, (i12 & 131072) != 0 ? jVar2.f47823r : l27, (i12 & 262144) != 0 ? jVar2.f47824s : l28, (i12 & 524288) != 0 ? jVar2.f47825t : l29, (i12 & 1048576) != 0 ? jVar2.f47826u : l30, (i12 & 2097152) != 0 ? jVar2.f47827v : l31, (i12 & 4194304) != 0 ? jVar2.f47828w : l32, (i12 & 8388608) != 0 ? jVar2.f47829x : l33, (i12 & 16777216) != 0 ? jVar2.f47830y : l34, (i12 & a.f91728w) != 0 ? jVar2.f47831z : l35, (i12 & 67108864) != 0 ? jVar2.A : l36, (i12 & 134217728) != 0 ? jVar2.B : l37, (i12 & 268435456) != 0 ? jVar2.C : l38, (i12 & 536870912) != 0 ? jVar2.D : l39, (i12 & 1073741824) != 0 ? jVar2.E : l40, (i12 & Integer.MIN_VALUE) != 0 ? jVar2.F : l41, (i13 & 1) != 0 ? jVar2.G : l42, (i13 & 2) != 0 ? jVar2.H : l43, (i13 & 4) != 0 ? jVar2.I : l44, (i13 & 8) != 0 ? jVar2.J : l45, (i13 & 16) != 0 ? jVar2.K : l46, (i13 & 32) != 0 ? jVar2.L : l47, (i13 & 64) != 0 ? jVar2.M : l48, (i13 & 128) != 0 ? jVar2.N : l49, (i13 & 256) != 0 ? jVar2.O : l50, (i13 & 512) != 0 ? jVar2.P : l51, (i13 & 1024) != 0 ? jVar2.Q : l52, (i13 & 2048) != 0 ? jVar2.R : l53, (i13 & 4096) != 0 ? jVar2.S : l54, (i13 & 8192) != 0 ? jVar2.T : l55, (i13 & 16384) != 0 ? jVar2.U : l56, (i13 & 32768) != 0 ? jVar2.V : l57, (i13 & 65536) != 0 ? jVar2.W : l58, (i13 & 131072) != 0 ? jVar2.X : l59, (i13 & 262144) != 0 ? jVar2.Y : l60, (i13 & 524288) != 0 ? jVar2.Z : l61, (i13 & 1048576) != 0 ? jVar2.f47806a0 : l62);
    }

    @Nullable
    public final Long A() {
        return this.G;
    }

    @Nullable
    public final Long A0() {
        return this.H;
    }

    @Nullable
    public final Long B() {
        return this.H;
    }

    @Nullable
    public final Long B0() {
        return this.N;
    }

    @Nullable
    public final Long C() {
        return this.I;
    }

    @Nullable
    public final Long C0() {
        return this.M;
    }

    @Nullable
    public final Long D() {
        return this.J;
    }

    @Nullable
    public final Long D0() {
        return this.f47811f;
    }

    @Nullable
    public final Long E() {
        return this.K;
    }

    @Nullable
    public final Long E0() {
        return this.G;
    }

    @Nullable
    public final Long F() {
        return this.L;
    }

    @Nullable
    public final Long F0() {
        return this.f47827v;
    }

    @Nullable
    public final Long G() {
        return this.M;
    }

    @Nullable
    public final Long G0() {
        return this.f47809d;
    }

    @Nullable
    public final Long H() {
        return this.f47809d;
    }

    @Nullable
    public final Long H0() {
        return this.S;
    }

    @Nullable
    public final Long I() {
        return this.N;
    }

    @Nullable
    public final Long I0() {
        return this.f47817l;
    }

    @Nullable
    public final Long J() {
        return this.O;
    }

    @Nullable
    public final Long J0() {
        return this.D;
    }

    @Nullable
    public final Long K() {
        return this.P;
    }

    @Nullable
    public final Long K0() {
        return this.E;
    }

    @Nullable
    public final Long L() {
        return this.Q;
    }

    @Nullable
    public final Long L0() {
        return this.f47828w;
    }

    @Nullable
    public final Long M() {
        return this.R;
    }

    @Nullable
    public final Long M0() {
        return this.Z;
    }

    @Nullable
    public final Long N() {
        return this.S;
    }

    @Nullable
    public final Long N0() {
        return this.C;
    }

    @Nullable
    public final Long O() {
        return this.T;
    }

    @Nullable
    public final Long O0() {
        return this.f47821p;
    }

    @Nullable
    public final Long P() {
        return this.U;
    }

    @Nullable
    public final Long P0() {
        return this.f47808c;
    }

    @Nullable
    public final Long Q() {
        return this.V;
    }

    @Nullable
    public final Long Q0() {
        return this.f47814i;
    }

    @Nullable
    public final Long R() {
        return this.W;
    }

    @Nullable
    public final Long R0() {
        return this.f47829x;
    }

    @Nullable
    public final Long S() {
        return this.f47810e;
    }

    @Nullable
    public final Long S0() {
        return this.f47830y;
    }

    @Nullable
    public final Long T() {
        return this.X;
    }

    @Nullable
    public final Long T0() {
        return this.f47819n;
    }

    @Nullable
    public final Long U() {
        return this.Y;
    }

    @Nullable
    public final Long U0() {
        return this.L;
    }

    @Nullable
    public final Long V() {
        return this.Z;
    }

    @Nullable
    public final Long V0() {
        return this.K;
    }

    @Nullable
    public final Long W() {
        return this.f47806a0;
    }

    @Nullable
    public final Long W0() {
        return this.T;
    }

    @Nullable
    public final Long X() {
        return this.f47811f;
    }

    @Nullable
    public final Long X0() {
        return this.A;
    }

    @Nullable
    public final Long Y() {
        return this.f47812g;
    }

    @Nullable
    public final Long Y0() {
        return this.f47816k;
    }

    @Nullable
    public final Long Z() {
        return this.f47813h;
    }

    @Nullable
    public final Long Z0() {
        return this.f47831z;
    }

    @Nullable
    public final Long a() {
        return this.f47805a;
    }

    @Nullable
    public final Long a0() {
        return this.f47814i;
    }

    @Nullable
    public final Long a1() {
        return this.f47805a;
    }

    @Nullable
    public final Long b() {
        return this.f47815j;
    }

    @NotNull
    public final j b0(@Nullable Long l10, @Nullable Long l11, @Nullable Long l12, @Nullable Long l13, @Nullable Long l14, @Nullable Long l15, @Nullable Long l16, @Nullable Long l17, @Nullable Long l18, @Nullable Long l19, @Nullable Long l20, @Nullable Long l21, @Nullable Long l22, @Nullable Long l23, @Nullable Long l24, @Nullable Long l25, @Nullable Long l26, @Nullable Long l27, @Nullable Long l28, @Nullable Long l29, @Nullable Long l30, @Nullable Long l31, @Nullable Long l32, @Nullable Long l33, @Nullable Long l34, @Nullable Long l35, @Nullable Long l36, @Nullable Long l37, @Nullable Long l38, @Nullable Long l39, @Nullable Long l40, @Nullable Long l41, @Nullable Long l42, @Nullable Long l43, @Nullable Long l44, @Nullable Long l45, @Nullable Long l46, @Nullable Long l47, @Nullable Long l48, @Nullable Long l49, @Nullable Long l50, @Nullable Long l51, @Nullable Long l52, @Nullable Long l53, @Nullable Long l54, @Nullable Long l55, @Nullable Long l56, @Nullable Long l57, @Nullable Long l58, @Nullable Long l59, @Nullable Long l60, @Nullable Long l61, @Nullable Long l62) {
        return new j(l10, l11, l12, l13, l14, l15, l16, l17, l18, l19, l20, l21, l22, l23, l24, l25, l26, l27, l28, l29, l30, l31, l32, l33, l34, l35, l36, l37, l38, l39, l40, l41, l42, l43, l44, l45, l46, l47, l48, l49, l50, l51, l52, l53, l54, l55, l56, l57, l58, l59, l60, l61, l62);
    }

    @Nullable
    public final Long b1() {
        return this.F;
    }

    @Nullable
    public final Long c() {
        return this.f47816k;
    }

    @Nullable
    public final Long c1() {
        return this.f47818m;
    }

    @Nullable
    public final Long d() {
        return this.f47817l;
    }

    @Nullable
    public final Long d0() {
        return this.B;
    }

    @Nullable
    public final Long d1() {
        return this.f47812g;
    }

    @Nullable
    public final Long e() {
        return this.f47818m;
    }

    @Nullable
    public final Long e0() {
        return this.f47813h;
    }

    public final void e1(@Nullable Long l10) {
        this.f47805a = l10;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return f0.g(this.f47805a, jVar.f47805a) && f0.g(this.f47807b, jVar.f47807b) && f0.g(this.f47808c, jVar.f47808c) && f0.g(this.f47809d, jVar.f47809d) && f0.g(this.f47810e, jVar.f47810e) && f0.g(this.f47811f, jVar.f47811f) && f0.g(this.f47812g, jVar.f47812g) && f0.g(this.f47813h, jVar.f47813h) && f0.g(this.f47814i, jVar.f47814i) && f0.g(this.f47815j, jVar.f47815j) && f0.g(this.f47816k, jVar.f47816k) && f0.g(this.f47817l, jVar.f47817l) && f0.g(this.f47818m, jVar.f47818m) && f0.g(this.f47819n, jVar.f47819n) && f0.g(this.f47820o, jVar.f47820o) && f0.g(this.f47821p, jVar.f47821p) && f0.g(this.f47822q, jVar.f47822q) && f0.g(this.f47823r, jVar.f47823r) && f0.g(this.f47824s, jVar.f47824s) && f0.g(this.f47825t, jVar.f47825t) && f0.g(this.f47826u, jVar.f47826u) && f0.g(this.f47827v, jVar.f47827v) && f0.g(this.f47828w, jVar.f47828w) && f0.g(this.f47829x, jVar.f47829x) && f0.g(this.f47830y, jVar.f47830y) && f0.g(this.f47831z, jVar.f47831z) && f0.g(this.A, jVar.A) && f0.g(this.B, jVar.B) && f0.g(this.C, jVar.C) && f0.g(this.D, jVar.D) && f0.g(this.E, jVar.E) && f0.g(this.F, jVar.F) && f0.g(this.G, jVar.G) && f0.g(this.H, jVar.H) && f0.g(this.I, jVar.I) && f0.g(this.J, jVar.J) && f0.g(this.K, jVar.K) && f0.g(this.L, jVar.L) && f0.g(this.M, jVar.M) && f0.g(this.N, jVar.N) && f0.g(this.O, jVar.O) && f0.g(this.P, jVar.P) && f0.g(this.Q, jVar.Q) && f0.g(this.R, jVar.R) && f0.g(this.S, jVar.S) && f0.g(this.T, jVar.T) && f0.g(this.U, jVar.U) && f0.g(this.V, jVar.V) && f0.g(this.W, jVar.W) && f0.g(this.X, jVar.X) && f0.g(this.Y, jVar.Y) && f0.g(this.Z, jVar.Z) && f0.g(this.f47806a0, jVar.f47806a0);
    }

    @Nullable
    public final Long f() {
        return this.f47819n;
    }

    @Nullable
    public final Long f0() {
        return this.f47815j;
    }

    @Nullable
    public final Long g() {
        return this.f47820o;
    }

    @Nullable
    public final Long g0() {
        return this.f47810e;
    }

    @Nullable
    public final Long h() {
        return this.f47821p;
    }

    @Nullable
    public final Long h0() {
        return this.R;
    }

    public int hashCode() {
        Long l10 = this.f47805a;
        int i10 = 0;
        int hashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Long l11 = this.f47807b;
        int hashCode2 = (hashCode + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.f47808c;
        int hashCode3 = (hashCode2 + (l12 == null ? 0 : l12.hashCode())) * 31;
        Long l13 = this.f47809d;
        int hashCode4 = (hashCode3 + (l13 == null ? 0 : l13.hashCode())) * 31;
        Long l14 = this.f47810e;
        int hashCode5 = (hashCode4 + (l14 == null ? 0 : l14.hashCode())) * 31;
        Long l15 = this.f47811f;
        int hashCode6 = (hashCode5 + (l15 == null ? 0 : l15.hashCode())) * 31;
        Long l16 = this.f47812g;
        int hashCode7 = (hashCode6 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.f47813h;
        int hashCode8 = (hashCode7 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Long l18 = this.f47814i;
        int hashCode9 = (hashCode8 + (l18 == null ? 0 : l18.hashCode())) * 31;
        Long l19 = this.f47815j;
        int hashCode10 = (hashCode9 + (l19 == null ? 0 : l19.hashCode())) * 31;
        Long l20 = this.f47816k;
        int hashCode11 = (hashCode10 + (l20 == null ? 0 : l20.hashCode())) * 31;
        Long l21 = this.f47817l;
        int hashCode12 = (hashCode11 + (l21 == null ? 0 : l21.hashCode())) * 31;
        Long l22 = this.f47818m;
        int hashCode13 = (hashCode12 + (l22 == null ? 0 : l22.hashCode())) * 31;
        Long l23 = this.f47819n;
        int hashCode14 = (hashCode13 + (l23 == null ? 0 : l23.hashCode())) * 31;
        Long l24 = this.f47820o;
        int hashCode15 = (hashCode14 + (l24 == null ? 0 : l24.hashCode())) * 31;
        Long l25 = this.f47821p;
        int hashCode16 = (hashCode15 + (l25 == null ? 0 : l25.hashCode())) * 31;
        Long l26 = this.f47822q;
        int hashCode17 = (hashCode16 + (l26 == null ? 0 : l26.hashCode())) * 31;
        Long l27 = this.f47823r;
        int hashCode18 = (hashCode17 + (l27 == null ? 0 : l27.hashCode())) * 31;
        Long l28 = this.f47824s;
        int hashCode19 = (hashCode18 + (l28 == null ? 0 : l28.hashCode())) * 31;
        Long l29 = this.f47825t;
        int hashCode20 = (hashCode19 + (l29 == null ? 0 : l29.hashCode())) * 31;
        Long l30 = this.f47826u;
        int hashCode21 = (hashCode20 + (l30 == null ? 0 : l30.hashCode())) * 31;
        Long l31 = this.f47827v;
        int hashCode22 = (hashCode21 + (l31 == null ? 0 : l31.hashCode())) * 31;
        Long l32 = this.f47828w;
        int hashCode23 = (hashCode22 + (l32 == null ? 0 : l32.hashCode())) * 31;
        Long l33 = this.f47829x;
        int hashCode24 = (hashCode23 + (l33 == null ? 0 : l33.hashCode())) * 31;
        Long l34 = this.f47830y;
        int hashCode25 = (hashCode24 + (l34 == null ? 0 : l34.hashCode())) * 31;
        Long l35 = this.f47831z;
        int hashCode26 = (hashCode25 + (l35 == null ? 0 : l35.hashCode())) * 31;
        Long l36 = this.A;
        int hashCode27 = (hashCode26 + (l36 == null ? 0 : l36.hashCode())) * 31;
        Long l37 = this.B;
        int hashCode28 = (hashCode27 + (l37 == null ? 0 : l37.hashCode())) * 31;
        Long l38 = this.C;
        int hashCode29 = (hashCode28 + (l38 == null ? 0 : l38.hashCode())) * 31;
        Long l39 = this.D;
        int hashCode30 = (hashCode29 + (l39 == null ? 0 : l39.hashCode())) * 31;
        Long l40 = this.E;
        int hashCode31 = (hashCode30 + (l40 == null ? 0 : l40.hashCode())) * 31;
        Long l41 = this.F;
        int hashCode32 = (hashCode31 + (l41 == null ? 0 : l41.hashCode())) * 31;
        Long l42 = this.G;
        int hashCode33 = (hashCode32 + (l42 == null ? 0 : l42.hashCode())) * 31;
        Long l43 = this.H;
        int hashCode34 = (hashCode33 + (l43 == null ? 0 : l43.hashCode())) * 31;
        Long l44 = this.I;
        int hashCode35 = (hashCode34 + (l44 == null ? 0 : l44.hashCode())) * 31;
        Long l45 = this.J;
        int hashCode36 = (hashCode35 + (l45 == null ? 0 : l45.hashCode())) * 31;
        Long l46 = this.K;
        int hashCode37 = (hashCode36 + (l46 == null ? 0 : l46.hashCode())) * 31;
        Long l47 = this.L;
        int hashCode38 = (hashCode37 + (l47 == null ? 0 : l47.hashCode())) * 31;
        Long l48 = this.M;
        int hashCode39 = (hashCode38 + (l48 == null ? 0 : l48.hashCode())) * 31;
        Long l49 = this.N;
        int hashCode40 = (hashCode39 + (l49 == null ? 0 : l49.hashCode())) * 31;
        Long l50 = this.O;
        int hashCode41 = (hashCode40 + (l50 == null ? 0 : l50.hashCode())) * 31;
        Long l51 = this.P;
        int hashCode42 = (hashCode41 + (l51 == null ? 0 : l51.hashCode())) * 31;
        Long l52 = this.Q;
        int hashCode43 = (hashCode42 + (l52 == null ? 0 : l52.hashCode())) * 31;
        Long l53 = this.R;
        int hashCode44 = (hashCode43 + (l53 == null ? 0 : l53.hashCode())) * 31;
        Long l54 = this.S;
        int hashCode45 = (hashCode44 + (l54 == null ? 0 : l54.hashCode())) * 31;
        Long l55 = this.T;
        int hashCode46 = (hashCode45 + (l55 == null ? 0 : l55.hashCode())) * 31;
        Long l56 = this.U;
        int hashCode47 = (hashCode46 + (l56 == null ? 0 : l56.hashCode())) * 31;
        Long l57 = this.V;
        int hashCode48 = (hashCode47 + (l57 == null ? 0 : l57.hashCode())) * 31;
        Long l58 = this.W;
        int hashCode49 = (hashCode48 + (l58 == null ? 0 : l58.hashCode())) * 31;
        Long l59 = this.X;
        int hashCode50 = (hashCode49 + (l59 == null ? 0 : l59.hashCode())) * 31;
        Long l60 = this.Y;
        int hashCode51 = (hashCode50 + (l60 == null ? 0 : l60.hashCode())) * 31;
        Long l61 = this.Z;
        int hashCode52 = (hashCode51 + (l61 == null ? 0 : l61.hashCode())) * 31;
        Long l62 = this.f47806a0;
        if (l62 != null) {
            i10 = l62.hashCode();
        }
        return hashCode52 + i10;
    }

    @Nullable
    public final Long i() {
        return this.f47822q;
    }

    @Nullable
    public final Long i0() {
        return this.I;
    }

    @Nullable
    public final Long j() {
        return this.f47823r;
    }

    @Nullable
    public final Long j0() {
        return this.J;
    }

    @Nullable
    public final Long k() {
        return this.f47824s;
    }

    @Nullable
    public final Long k0() {
        return this.X;
    }

    @Nullable
    public final Long l() {
        return this.f47807b;
    }

    @Nullable
    public final Long l0() {
        return this.W;
    }

    @Nullable
    public final Long m() {
        return this.f47825t;
    }

    @Nullable
    public final Long m0() {
        return this.f47807b;
    }

    @Nullable
    public final Long n() {
        return this.f47826u;
    }

    @Nullable
    public final Long n0() {
        return this.Y;
    }

    @Nullable
    public final Long o() {
        return this.f47827v;
    }

    @Nullable
    public final Long o0() {
        return this.O;
    }

    @Nullable
    public final Long p() {
        return this.f47828w;
    }

    @Nullable
    public final Long p0() {
        return this.P;
    }

    @Nullable
    public final Long q() {
        return this.f47829x;
    }

    @Nullable
    public final Long q0() {
        return this.U;
    }

    @Nullable
    public final Long r() {
        return this.f47830y;
    }

    @Nullable
    public final Long r0() {
        return this.V;
    }

    @Nullable
    public final Long s() {
        return this.f47831z;
    }

    @Nullable
    public final Long s0() {
        return this.Q;
    }

    @Nullable
    public final Long t() {
        return this.A;
    }

    @Nullable
    public final Long t0() {
        return this.f47806a0;
    }

    @NotNull
    public String toString() {
        return "TCPInfo(state=" + this.f47805a + ", CaState=" + this.f47807b + ", retransmits=" + this.f47808c + ", probes=" + this.f47809d + ", backoff=" + this.f47810e + ", options=" + this.f47811f + ", wScale=" + this.f47812g + ", appLimited=" + this.f47813h + ", rto=" + this.f47814i + ", ato=" + this.f47815j + ", sndMss=" + this.f47816k + ", rcvMss=" + this.f47817l + ", unacked=" + this.f47818m + ", sacked=" + this.f47819n + ", lost=" + this.f47820o + ", retrans=" + this.f47821p + ", fackets=" + this.f47822q + ", lastDataSent=" + this.f47823r + ", lastAckSent=" + this.f47824s + ", lastDataRecv=" + this.f47825t + ", lastAckRecv=" + this.f47826u + ", pmtu=" + this.f47827v + ", rcvSsThresh=" + this.f47828w + ", rtt=" + this.f47829x + ", rttVar=" + this.f47830y + ", sndSsThresth=" + this.f47831z + ", sndCwnd=" + this.A + ", advMss=" + this.B + ", reordering=" + this.C + ", rcvRtt=" + this.D + ", rcvSpace=" + this.E + ", totalRetrans=" + this.F + ", pacingRate=" + this.G + ", maxPacingRate=" + this.H + ", bytesAcked=" + this.I + ", bytesReceived=" + this.J + ", segsOut=" + this.K + ", segsIn=" + this.L + ", notSentBytes=" + this.M + ", minRtt=" + this.N + ", dataSegsIn=" + this.O + ", dataSegsOut=" + this.P + ", deliveryRate=" + this.Q + ", busyTime=" + this.R + ", rWndLimited=" + this.S + ", sndBufLimited=" + this.T + ", delivered=" + this.U + ", deliveredCE=" + this.V + ", bytesSent=" + this.W + ", bytesRetrans=" + this.X + ", dSackDups=" + this.Y + ", reordSeen=" + this.Z + ", elapsedTime=" + this.f47806a0 + ')';
    }

    @Nullable
    public final Long u() {
        return this.B;
    }

    @Nullable
    public final Long u0() {
        return this.f47822q;
    }

    @Nullable
    public final Long v() {
        return this.C;
    }

    @Nullable
    public final Long v0() {
        return this.f47826u;
    }

    @Nullable
    public final Long w() {
        return this.f47808c;
    }

    @Nullable
    public final Long w0() {
        return this.f47824s;
    }

    @Nullable
    public final Long x() {
        return this.D;
    }

    @Nullable
    public final Long x0() {
        return this.f47825t;
    }

    @Nullable
    public final Long y() {
        return this.E;
    }

    @Nullable
    public final Long y0() {
        return this.f47823r;
    }

    @Nullable
    public final Long z() {
        return this.F;
    }

    @Nullable
    public final Long z0() {
        return this.f47820o;
    }
}
