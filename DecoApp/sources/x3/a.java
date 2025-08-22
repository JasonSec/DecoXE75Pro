package x3;

import android.view.View;
import com.lzf.easyfloat.enums.ShowPattern;
import com.lzf.easyfloat.enums.SidePattern;
import com.lzf.easyfloat.interfaces.b;
import com.lzf.easyfloat.interfaces.c;
import com.lzf.easyfloat.interfaces.d;
import com.lzf.easyfloat.interfaces.e;
import com.lzf.easyfloat.interfaces.g;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b|\b\b\u0018\u00002\u00020\u0001B§\u0002\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010-\u001a\u00020\t\u0012\b\b\u0002\u0010.\u001a\u00020\t\u0012\b\b\u0002\u0010/\u001a\u00020\t\u0012\b\b\u0002\u00100\u001a\u00020\t\u0012\b\b\u0002\u00101\u001a\u00020\t\u0012\b\b\u0002\u00102\u001a\u00020\u000f\u0012\b\b\u0002\u00103\u001a\u00020\u0011\u0012\b\b\u0002\u00104\u001a\u00020\t\u0012\b\b\u0002\u00105\u001a\u00020\t\u0012\b\b\u0002\u00106\u001a\u00020\u0002\u0012\u0014\b\u0002\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0016\u0012\u0014\b\u0002\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0016\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010>\u001a\u00020#\u0012\u000e\b\u0002\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00070%\u0012\b\b\u0002\u0010@\u001a\u00020\t\u0012\b\b\u0002\u0010A\u001a\u00020\t¢\u0006\u0006\b\u0001\u0010 \u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003J\t\u0010\u000b\u001a\u00020\tHÆ\u0003J\t\u0010\f\u001a\u00020\tHÆ\u0003J\t\u0010\r\u001a\u00020\tHÆ\u0003J\t\u0010\u000e\u001a\u00020\tHÆ\u0003J\t\u0010\u0010\u001a\u00020\u000fHÆ\u0003J\t\u0010\u0012\u001a\u00020\u0011HÆ\u0003J\t\u0010\u0013\u001a\u00020\tHÆ\u0003J\t\u0010\u0014\u001a\u00020\tHÆ\u0003J\t\u0010\u0015\u001a\u00020\u0002HÆ\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0016HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0016HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u001fHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010!HÆ\u0003J\t\u0010$\u001a\u00020#HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070%HÆ\u0003J\u0010\u0010'\u001a\u00020\tHÀ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\tHÀ\u0003¢\u0006\u0004\b)\u0010(J®\u0002\u0010B\u001a\u00020\u00002\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010-\u001a\u00020\t2\b\b\u0002\u0010.\u001a\u00020\t2\b\b\u0002\u0010/\u001a\u00020\t2\b\b\u0002\u00100\u001a\u00020\t2\b\b\u0002\u00101\u001a\u00020\t2\b\b\u0002\u00102\u001a\u00020\u000f2\b\b\u0002\u00103\u001a\u00020\u00112\b\b\u0002\u00104\u001a\u00020\t2\b\b\u0002\u00105\u001a\u00020\t2\b\b\u0002\u00106\u001a\u00020\u00022\u0014\b\u0002\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00162\u0014\b\u0002\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00162\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010>\u001a\u00020#2\u000e\b\u0002\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00070%2\b\b\u0002\u0010@\u001a\u00020\t2\b\b\u0002\u0010A\u001a\u00020\tHÆ\u0001¢\u0006\u0004\bB\u0010CJ\t\u0010D\u001a\u00020\u0007HÖ\u0001J\t\u0010E\u001a\u00020\u0002HÖ\u0001J\u0013\u0010G\u001a\u00020\t2\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010*\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010H\u001a\u0004\bI\u0010\u0004\"\u0004\bJ\u0010KR$\u0010+\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010,\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010-\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010V\u001a\u0004\bW\u0010(\"\u0004\bX\u0010YR\"\u0010.\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010V\u001a\u0004\bZ\u0010(\"\u0004\b[\u0010YR\"\u0010/\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010V\u001a\u0004\b\\\u0010(\"\u0004\b]\u0010YR\"\u00100\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010V\u001a\u0004\b^\u0010(\"\u0004\b_\u0010YR\"\u00101\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010V\u001a\u0004\b`\u0010(\"\u0004\ba\u0010YR\"\u00102\u001a\u00020\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u00103\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u00104\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010V\u001a\u0004\bl\u0010(\"\u0004\bm\u0010YR\"\u00105\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010V\u001a\u0004\bn\u0010(\"\u0004\bo\u0010YR\"\u00106\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010R\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR.\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00168\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR.\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00168\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b&\u0010t\u001a\u0004\by\u0010v\"\u0004\bz\u0010xR$\u00109\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010R)\u0010:\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b)\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R)\u0010;\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b\b\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R)\u0010<\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b\n\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R(\u0010=\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b\u000b\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0005\bV\u0010\u0001R'\u0010>\u001a\u00020#8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b\f\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R \u0010?\u001a\b\u0012\u0004\u0012\u00020\u00070%8\u0006¢\u0006\u000f\n\u0005\b\r\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R$\u0010@\u001a\u00020\t8\u0000@\u0000X\u000e¢\u0006\u0014\n\u0004\b\u000e\u0010V\u001a\u0005\b\u0001\u0010(\"\u0005\b\u0001\u0010YR$\u0010A\u001a\u00020\t8\u0000@\u0000X\u000e¢\u0006\u0014\n\u0004\b\u0010\u0010V\u001a\u0005\b\u0001\u0010(\"\u0005\b\u0001\u0010Y¨\u0006¡\u0001"}, d2 = {"Lx3/a;", "", "", "a", "()Ljava/lang/Integer;", "Landroid/view/View;", "l", "", "r", "", "s", "t", "u", "v", "w", "Lcom/lzf/easyfloat/enums/SidePattern;", "x", "Lcom/lzf/easyfloat/enums/ShowPattern;", "b", "c", "d", "e", "Lkotlin/Pair;", "f", "g", "Lcom/lzf/easyfloat/interfaces/g;", "h", "Lcom/lzf/easyfloat/interfaces/e;", "i", "Lcom/lzf/easyfloat/interfaces/a;", "j", "Lcom/lzf/easyfloat/interfaces/d;", "k", "Lcom/lzf/easyfloat/interfaces/b;", "m", "Lcom/lzf/easyfloat/interfaces/c;", "n", "", "o", "p", "()Z", "q", "layoutId", "layoutView", "floatTag", "dragEnable", "isDrag", "isAnim", "isShow", "hasEditText", "sidePattern", "showPattern", "widthMatch", "heightMatch", "gravity", "offsetPair", "locationPair", "invokeView", "callbacks", "floatCallbacks", "floatAnimator", "appFloatAnimator", "displayHeight", "filterSet", "filterSelf", "needShow", "y", "(Ljava/lang/Integer;Landroid/view/View;Ljava/lang/String;ZZZZZLcom/lzf/easyfloat/enums/SidePattern;Lcom/lzf/easyfloat/enums/ShowPattern;ZZILkotlin/Pair;Lkotlin/Pair;Lcom/lzf/easyfloat/interfaces/g;Lcom/lzf/easyfloat/interfaces/e;Lcom/lzf/easyfloat/interfaces/a;Lcom/lzf/easyfloat/interfaces/d;Lcom/lzf/easyfloat/interfaces/b;Lcom/lzf/easyfloat/interfaces/c;Ljava/util/Set;ZZ)Lx3/a;", "toString", "hashCode", "other", "equals", "Ljava/lang/Integer;", "N", "m0", "(Ljava/lang/Integer;)V", "Landroid/view/View;", "O", "()Landroid/view/View;", "n0", "(Landroid/view/View;)V", "Ljava/lang/String;", "I", "()Ljava/lang/String;", "h0", "(Ljava/lang/String;)V", "Z", "D", "d0", "(Z)V", "W", "c0", "V", "Y", "X", "r0", "K", "j0", "Lcom/lzf/easyfloat/enums/SidePattern;", "T", "()Lcom/lzf/easyfloat/enums/SidePattern;", "t0", "(Lcom/lzf/easyfloat/enums/SidePattern;)V", "Lcom/lzf/easyfloat/enums/ShowPattern;", "S", "()Lcom/lzf/easyfloat/enums/ShowPattern;", "s0", "(Lcom/lzf/easyfloat/enums/ShowPattern;)V", "U", "u0", "L", "k0", "J", "()I", "i0", "(I)V", "Lkotlin/Pair;", "R", "()Lkotlin/Pair;", "q0", "(Lkotlin/Pair;)V", "P", "o0", "Lcom/lzf/easyfloat/interfaces/g;", "M", "()Lcom/lzf/easyfloat/interfaces/g;", "l0", "(Lcom/lzf/easyfloat/interfaces/g;)V", "Lcom/lzf/easyfloat/interfaces/e;", "B", "()Lcom/lzf/easyfloat/interfaces/e;", "a0", "(Lcom/lzf/easyfloat/interfaces/e;)V", "Lcom/lzf/easyfloat/interfaces/a;", "H", "()Lcom/lzf/easyfloat/interfaces/a;", "g0", "(Lcom/lzf/easyfloat/interfaces/a;)V", "Lcom/lzf/easyfloat/interfaces/d;", "G", "()Lcom/lzf/easyfloat/interfaces/d;", "f0", "(Lcom/lzf/easyfloat/interfaces/d;)V", "Lcom/lzf/easyfloat/interfaces/b;", "A", "()Lcom/lzf/easyfloat/interfaces/b;", "(Lcom/lzf/easyfloat/interfaces/b;)V", "Lcom/lzf/easyfloat/interfaces/c;", "C", "()Lcom/lzf/easyfloat/interfaces/c;", "b0", "(Lcom/lzf/easyfloat/interfaces/c;)V", "Ljava/util/Set;", "F", "()Ljava/util/Set;", "E", "e0", "Q", "p0", "<init>", "(Ljava/lang/Integer;Landroid/view/View;Ljava/lang/String;ZZZZZLcom/lzf/easyfloat/enums/SidePattern;Lcom/lzf/easyfloat/enums/ShowPattern;ZZILkotlin/Pair;Lkotlin/Pair;Lcom/lzf/easyfloat/interfaces/g;Lcom/lzf/easyfloat/interfaces/e;Lcom/lzf/easyfloat/interfaces/a;Lcom/lzf/easyfloat/interfaces/d;Lcom/lzf/easyfloat/interfaces/b;Lcom/lzf/easyfloat/interfaces/c;Ljava/util/Set;ZZ)V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
public final class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Integer f35212a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private View f35213b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f35214c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f35215d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f35216e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f35217f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f35218g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f35219h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private SidePattern f35220i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private ShowPattern f35221j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f35222k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f35223l;

    /* renamed from: m  reason: collision with root package name */
    private int f35224m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private Pair<Integer, Integer> f35225n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private Pair<Integer, Integer> f35226o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private g f35227p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private e f35228q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private com.lzf.easyfloat.interfaces.a f35229r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private d f35230s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private b f35231t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private c f35232u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final Set<String> f35233v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f35234w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f35235x;

    public a() {
        this((Integer) null, (View) null, (String) null, false, false, false, false, false, (SidePattern) null, (ShowPattern) null, false, false, 0, (Pair) null, (Pair) null, (g) null, (e) null, (com.lzf.easyfloat.interfaces.a) null, (d) null, (b) null, (c) null, (Set) null, false, false, 16777215, (u) null);
    }

    public a(@Nullable Integer num, @Nullable View view, @Nullable String str, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, @NotNull SidePattern sidePattern, @NotNull ShowPattern showPattern, boolean z15, boolean z16, int i10, @NotNull Pair<Integer, Integer> pair, @NotNull Pair<Integer, Integer> pair2, @Nullable g gVar, @Nullable e eVar, @Nullable com.lzf.easyfloat.interfaces.a aVar, @Nullable d dVar, @Nullable b bVar, @NotNull c cVar, @NotNull Set<String> set, boolean z17, boolean z18) {
        SidePattern sidePattern2 = sidePattern;
        ShowPattern showPattern2 = showPattern;
        Pair<Integer, Integer> pair3 = pair;
        Pair<Integer, Integer> pair4 = pair2;
        c cVar2 = cVar;
        Set<String> set2 = set;
        f0.q(sidePattern2, "sidePattern");
        f0.q(showPattern2, "showPattern");
        f0.q(pair3, "offsetPair");
        f0.q(pair4, "locationPair");
        f0.q(cVar2, "displayHeight");
        f0.q(set2, "filterSet");
        this.f35212a = num;
        this.f35213b = view;
        this.f35214c = str;
        this.f35215d = z10;
        this.f35216e = z11;
        this.f35217f = z12;
        this.f35218g = z13;
        this.f35219h = z14;
        this.f35220i = sidePattern2;
        this.f35221j = showPattern2;
        this.f35222k = z15;
        this.f35223l = z16;
        this.f35224m = i10;
        this.f35225n = pair3;
        this.f35226o = pair4;
        this.f35227p = gVar;
        this.f35228q = eVar;
        this.f35229r = aVar;
        this.f35230s = dVar;
        this.f35231t = bVar;
        this.f35232u = cVar2;
        this.f35233v = set2;
        this.f35234w = z17;
        this.f35235x = z18;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ a(java.lang.Integer r26, android.view.View r27, java.lang.String r28, boolean r29, boolean r30, boolean r31, boolean r32, boolean r33, com.lzf.easyfloat.enums.SidePattern r34, com.lzf.easyfloat.enums.ShowPattern r35, boolean r36, boolean r37, int r38, kotlin.Pair r39, kotlin.Pair r40, com.lzf.easyfloat.interfaces.g r41, com.lzf.easyfloat.interfaces.e r42, com.lzf.easyfloat.interfaces.a r43, com.lzf.easyfloat.interfaces.d r44, com.lzf.easyfloat.interfaces.b r45, com.lzf.easyfloat.interfaces.c r46, java.util.Set r47, boolean r48, boolean r49, int r50, kotlin.jvm.internal.u r51) {
        /*
            r25 = this;
            r0 = r50
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0008
            r1 = 0
            goto L_0x000a
        L_0x0008:
            r1 = r26
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = 0
            goto L_0x0012
        L_0x0010:
            r3 = r27
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0018
            r4 = 0
            goto L_0x001a
        L_0x0018:
            r4 = r28
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = 1
            goto L_0x0022
        L_0x0020:
            r5 = r29
        L_0x0022:
            r7 = r0 & 16
            r8 = 0
            if (r7 == 0) goto L_0x0029
            r7 = r8
            goto L_0x002b
        L_0x0029:
            r7 = r30
        L_0x002b:
            r9 = r0 & 32
            if (r9 == 0) goto L_0x0031
            r9 = r8
            goto L_0x0033
        L_0x0031:
            r9 = r31
        L_0x0033:
            r10 = r0 & 64
            if (r10 == 0) goto L_0x0039
            r10 = r8
            goto L_0x003b
        L_0x0039:
            r10 = r32
        L_0x003b:
            r11 = r0 & 128(0x80, float:1.794E-43)
            if (r11 == 0) goto L_0x0041
            r11 = r8
            goto L_0x0043
        L_0x0041:
            r11 = r33
        L_0x0043:
            r12 = r0 & 256(0x100, float:3.59E-43)
            if (r12 == 0) goto L_0x004a
            com.lzf.easyfloat.enums.SidePattern r12 = com.lzf.easyfloat.enums.SidePattern.DEFAULT
            goto L_0x004c
        L_0x004a:
            r12 = r34
        L_0x004c:
            r13 = r0 & 512(0x200, float:7.175E-43)
            if (r13 == 0) goto L_0x0053
            com.lzf.easyfloat.enums.ShowPattern r13 = com.lzf.easyfloat.enums.ShowPattern.CURRENT_ACTIVITY
            goto L_0x0055
        L_0x0053:
            r13 = r35
        L_0x0055:
            r14 = r0 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L_0x005b
            r14 = r8
            goto L_0x005d
        L_0x005b:
            r14 = r36
        L_0x005d:
            r15 = r0 & 2048(0x800, float:2.87E-42)
            if (r15 == 0) goto L_0x0063
            r15 = r8
            goto L_0x0065
        L_0x0063:
            r15 = r37
        L_0x0065:
            r2 = r0 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto L_0x006b
            r2 = r8
            goto L_0x006d
        L_0x006b:
            r2 = r38
        L_0x006d:
            r6 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r6 == 0) goto L_0x0083
            kotlin.Pair r6 = new kotlin.Pair
            r16 = r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            r17 = r15
            java.lang.Integer r15 = java.lang.Integer.valueOf(r8)
            r6.<init>(r2, r15)
            goto L_0x0089
        L_0x0083:
            r16 = r2
            r17 = r15
            r6 = r39
        L_0x0089:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x009d
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Integer r15 = java.lang.Integer.valueOf(r8)
            r18 = r6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r8)
            r2.<init>(r15, r6)
            goto L_0x00a1
        L_0x009d:
            r18 = r6
            r2 = r40
        L_0x00a1:
            r6 = 32768(0x8000, float:4.5918E-41)
            r6 = r6 & r0
            if (r6 == 0) goto L_0x00a9
            r6 = 0
            goto L_0x00ab
        L_0x00a9:
            r6 = r41
        L_0x00ab:
            r15 = 65536(0x10000, float:9.18355E-41)
            r15 = r15 & r0
            if (r15 == 0) goto L_0x00b2
            r15 = 0
            goto L_0x00b4
        L_0x00b2:
            r15 = r42
        L_0x00b4:
            r19 = 131072(0x20000, float:1.83671E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x00bd
            r19 = 0
            goto L_0x00bf
        L_0x00bd:
            r19 = r43
        L_0x00bf:
            r20 = 262144(0x40000, float:3.67342E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x00cb
            com.lzf.easyfloat.anim.e r20 = new com.lzf.easyfloat.anim.e
            r20.<init>()
            goto L_0x00cd
        L_0x00cb:
            r20 = r44
        L_0x00cd:
            r21 = 524288(0x80000, float:7.34684E-40)
            r21 = r0 & r21
            if (r21 == 0) goto L_0x00d9
            com.lzf.easyfloat.anim.c r21 = new com.lzf.easyfloat.anim.c
            r21.<init>()
            goto L_0x00db
        L_0x00d9:
            r21 = r45
        L_0x00db:
            r22 = 1048576(0x100000, float:1.469368E-39)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x00e7
            com.lzf.easyfloat.utils.a r22 = new com.lzf.easyfloat.utils.a
            r22.<init>()
            goto L_0x00e9
        L_0x00e7:
            r22 = r46
        L_0x00e9:
            r23 = 2097152(0x200000, float:2.938736E-39)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00f5
            java.util.LinkedHashSet r23 = new java.util.LinkedHashSet
            r23.<init>()
            goto L_0x00f7
        L_0x00f5:
            r23 = r47
        L_0x00f7:
            r24 = 4194304(0x400000, float:5.877472E-39)
            r24 = r0 & r24
            if (r24 == 0) goto L_0x00fe
            goto L_0x0100
        L_0x00fe:
            r8 = r48
        L_0x0100:
            r24 = 8388608(0x800000, float:1.17549435E-38)
            r0 = r0 & r24
            if (r0 == 0) goto L_0x0108
            r0 = 1
            goto L_0x010a
        L_0x0108:
            r0 = r49
        L_0x010a:
            r26 = r25
            r27 = r1
            r28 = r3
            r29 = r4
            r30 = r5
            r31 = r7
            r32 = r9
            r33 = r10
            r34 = r11
            r35 = r12
            r36 = r13
            r37 = r14
            r38 = r17
            r39 = r16
            r40 = r18
            r41 = r2
            r42 = r6
            r43 = r15
            r44 = r19
            r45 = r20
            r46 = r21
            r47 = r22
            r48 = r23
            r49 = r8
            r50 = r0
            r26.<init>(r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.a.<init>(java.lang.Integer, android.view.View, java.lang.String, boolean, boolean, boolean, boolean, boolean, com.lzf.easyfloat.enums.SidePattern, com.lzf.easyfloat.enums.ShowPattern, boolean, boolean, int, kotlin.Pair, kotlin.Pair, com.lzf.easyfloat.interfaces.g, com.lzf.easyfloat.interfaces.e, com.lzf.easyfloat.interfaces.a, com.lzf.easyfloat.interfaces.d, com.lzf.easyfloat.interfaces.b, com.lzf.easyfloat.interfaces.c, java.util.Set, boolean, boolean, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ a z(a aVar, Integer num, View view, String str, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, SidePattern sidePattern, ShowPattern showPattern, boolean z15, boolean z16, int i10, Pair pair, Pair pair2, g gVar, e eVar, com.lzf.easyfloat.interfaces.a aVar2, d dVar, b bVar, c cVar, Set set, boolean z17, boolean z18, int i11, Object obj) {
        a aVar3 = aVar;
        int i12 = i11;
        return aVar.y((i12 & 1) != 0 ? aVar3.f35212a : num, (i12 & 2) != 0 ? aVar3.f35213b : view, (i12 & 4) != 0 ? aVar3.f35214c : str, (i12 & 8) != 0 ? aVar3.f35215d : z10, (i12 & 16) != 0 ? aVar3.f35216e : z11, (i12 & 32) != 0 ? aVar3.f35217f : z12, (i12 & 64) != 0 ? aVar3.f35218g : z13, (i12 & 128) != 0 ? aVar3.f35219h : z14, (i12 & 256) != 0 ? aVar3.f35220i : sidePattern, (i12 & 512) != 0 ? aVar3.f35221j : showPattern, (i12 & 1024) != 0 ? aVar3.f35222k : z15, (i12 & 2048) != 0 ? aVar3.f35223l : z16, (i12 & 4096) != 0 ? aVar3.f35224m : i10, (i12 & 8192) != 0 ? aVar3.f35225n : pair, (i12 & 16384) != 0 ? aVar3.f35226o : pair2, (i12 & 32768) != 0 ? aVar3.f35227p : gVar, (i12 & 65536) != 0 ? aVar3.f35228q : eVar, (i12 & 131072) != 0 ? aVar3.f35229r : aVar2, (i12 & 262144) != 0 ? aVar3.f35230s : dVar, (i12 & 524288) != 0 ? aVar3.f35231t : bVar, (i12 & 1048576) != 0 ? aVar3.f35232u : cVar, (i12 & 2097152) != 0 ? aVar3.f35233v : set, (i12 & 4194304) != 0 ? aVar3.f35234w : z17, (i12 & 8388608) != 0 ? aVar3.f35235x : z18);
    }

    @Nullable
    public final b A() {
        return this.f35231t;
    }

    @Nullable
    public final e B() {
        return this.f35228q;
    }

    @NotNull
    public final c C() {
        return this.f35232u;
    }

    public final boolean D() {
        return this.f35215d;
    }

    public final boolean E() {
        return this.f35234w;
    }

    @NotNull
    public final Set<String> F() {
        return this.f35233v;
    }

    @Nullable
    public final d G() {
        return this.f35230s;
    }

    @Nullable
    public final com.lzf.easyfloat.interfaces.a H() {
        return this.f35229r;
    }

    @Nullable
    public final String I() {
        return this.f35214c;
    }

    public final int J() {
        return this.f35224m;
    }

    public final boolean K() {
        return this.f35219h;
    }

    public final boolean L() {
        return this.f35223l;
    }

    @Nullable
    public final g M() {
        return this.f35227p;
    }

    @Nullable
    public final Integer N() {
        return this.f35212a;
    }

    @Nullable
    public final View O() {
        return this.f35213b;
    }

    @NotNull
    public final Pair<Integer, Integer> P() {
        return this.f35226o;
    }

    public final boolean Q() {
        return this.f35235x;
    }

    @NotNull
    public final Pair<Integer, Integer> R() {
        return this.f35225n;
    }

    @NotNull
    public final ShowPattern S() {
        return this.f35221j;
    }

    @NotNull
    public final SidePattern T() {
        return this.f35220i;
    }

    public final boolean U() {
        return this.f35222k;
    }

    public final boolean V() {
        return this.f35217f;
    }

    public final boolean W() {
        return this.f35216e;
    }

    public final boolean X() {
        return this.f35218g;
    }

    public final void Y(boolean z10) {
        this.f35217f = z10;
    }

    public final void Z(@Nullable b bVar) {
        this.f35231t = bVar;
    }

    @Nullable
    public final Integer a() {
        return this.f35212a;
    }

    public final void a0(@Nullable e eVar) {
        this.f35228q = eVar;
    }

    @NotNull
    public final ShowPattern b() {
        return this.f35221j;
    }

    public final void b0(@NotNull c cVar) {
        f0.q(cVar, "<set-?>");
        this.f35232u = cVar;
    }

    public final boolean c() {
        return this.f35222k;
    }

    public final void c0(boolean z10) {
        this.f35216e = z10;
    }

    public final boolean d() {
        return this.f35223l;
    }

    public final void d0(boolean z10) {
        this.f35215d = z10;
    }

    public final int e() {
        return this.f35224m;
    }

    public final void e0(boolean z10) {
        this.f35234w = z10;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f35212a, aVar.f35212a) && f0.g(this.f35213b, aVar.f35213b) && f0.g(this.f35214c, aVar.f35214c) && this.f35215d == aVar.f35215d && this.f35216e == aVar.f35216e && this.f35217f == aVar.f35217f && this.f35218g == aVar.f35218g && this.f35219h == aVar.f35219h && f0.g(this.f35220i, aVar.f35220i) && f0.g(this.f35221j, aVar.f35221j) && this.f35222k == aVar.f35222k && this.f35223l == aVar.f35223l && this.f35224m == aVar.f35224m && f0.g(this.f35225n, aVar.f35225n) && f0.g(this.f35226o, aVar.f35226o) && f0.g(this.f35227p, aVar.f35227p) && f0.g(this.f35228q, aVar.f35228q) && f0.g(this.f35229r, aVar.f35229r) && f0.g(this.f35230s, aVar.f35230s) && f0.g(this.f35231t, aVar.f35231t) && f0.g(this.f35232u, aVar.f35232u) && f0.g(this.f35233v, aVar.f35233v) && this.f35234w == aVar.f35234w && this.f35235x == aVar.f35235x;
    }

    @NotNull
    public final Pair<Integer, Integer> f() {
        return this.f35225n;
    }

    public final void f0(@Nullable d dVar) {
        this.f35230s = dVar;
    }

    @NotNull
    public final Pair<Integer, Integer> g() {
        return this.f35226o;
    }

    public final void g0(@Nullable com.lzf.easyfloat.interfaces.a aVar) {
        this.f35229r = aVar;
    }

    @Nullable
    public final g h() {
        return this.f35227p;
    }

    public final void h0(@Nullable String str) {
        this.f35214c = str;
    }

    public int hashCode() {
        Integer num = this.f35212a;
        int i10 = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        View view = this.f35213b;
        int hashCode2 = (hashCode + (view != null ? view.hashCode() : 0)) * 31;
        String str = this.f35214c;
        int hashCode3 = (hashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        boolean z10 = this.f35215d;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i11 = (hashCode3 + (z10 ? 1 : 0)) * 31;
        boolean z12 = this.f35216e;
        if (z12) {
            z12 = true;
        }
        int i12 = (i11 + (z12 ? 1 : 0)) * 31;
        boolean z13 = this.f35217f;
        if (z13) {
            z13 = true;
        }
        int i13 = (i12 + (z13 ? 1 : 0)) * 31;
        boolean z14 = this.f35218g;
        if (z14) {
            z14 = true;
        }
        int i14 = (i13 + (z14 ? 1 : 0)) * 31;
        boolean z15 = this.f35219h;
        if (z15) {
            z15 = true;
        }
        int i15 = (i14 + (z15 ? 1 : 0)) * 31;
        SidePattern sidePattern = this.f35220i;
        int hashCode4 = (i15 + (sidePattern != null ? sidePattern.hashCode() : 0)) * 31;
        ShowPattern showPattern = this.f35221j;
        int hashCode5 = (hashCode4 + (showPattern != null ? showPattern.hashCode() : 0)) * 31;
        boolean z16 = this.f35222k;
        if (z16) {
            z16 = true;
        }
        int i16 = (hashCode5 + (z16 ? 1 : 0)) * 31;
        boolean z17 = this.f35223l;
        if (z17) {
            z17 = true;
        }
        int i17 = (((i16 + (z17 ? 1 : 0)) * 31) + this.f35224m) * 31;
        Pair<Integer, Integer> pair = this.f35225n;
        int hashCode6 = (i17 + (pair != null ? pair.hashCode() : 0)) * 31;
        Pair<Integer, Integer> pair2 = this.f35226o;
        int hashCode7 = (hashCode6 + (pair2 != null ? pair2.hashCode() : 0)) * 31;
        g gVar = this.f35227p;
        int hashCode8 = (hashCode7 + (gVar != null ? gVar.hashCode() : 0)) * 31;
        e eVar = this.f35228q;
        int hashCode9 = (hashCode8 + (eVar != null ? eVar.hashCode() : 0)) * 31;
        com.lzf.easyfloat.interfaces.a aVar = this.f35229r;
        int hashCode10 = (hashCode9 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        d dVar = this.f35230s;
        int hashCode11 = (hashCode10 + (dVar != null ? dVar.hashCode() : 0)) * 31;
        b bVar = this.f35231t;
        int hashCode12 = (hashCode11 + (bVar != null ? bVar.hashCode() : 0)) * 31;
        c cVar = this.f35232u;
        int hashCode13 = (hashCode12 + (cVar != null ? cVar.hashCode() : 0)) * 31;
        Set<String> set = this.f35233v;
        if (set != null) {
            i10 = set.hashCode();
        }
        int i18 = (hashCode13 + i10) * 31;
        boolean z18 = this.f35234w;
        if (z18) {
            z18 = true;
        }
        int i19 = (i18 + (z18 ? 1 : 0)) * 31;
        boolean z19 = this.f35235x;
        if (!z19) {
            z11 = z19;
        }
        return i19 + (z11 ? 1 : 0);
    }

    @Nullable
    public final e i() {
        return this.f35228q;
    }

    public final void i0(int i10) {
        this.f35224m = i10;
    }

    @Nullable
    public final com.lzf.easyfloat.interfaces.a j() {
        return this.f35229r;
    }

    public final void j0(boolean z10) {
        this.f35219h = z10;
    }

    @Nullable
    public final d k() {
        return this.f35230s;
    }

    public final void k0(boolean z10) {
        this.f35223l = z10;
    }

    @Nullable
    public final View l() {
        return this.f35213b;
    }

    public final void l0(@Nullable g gVar) {
        this.f35227p = gVar;
    }

    @Nullable
    public final b m() {
        return this.f35231t;
    }

    public final void m0(@Nullable Integer num) {
        this.f35212a = num;
    }

    @NotNull
    public final c n() {
        return this.f35232u;
    }

    public final void n0(@Nullable View view) {
        this.f35213b = view;
    }

    @NotNull
    public final Set<String> o() {
        return this.f35233v;
    }

    public final void o0(@NotNull Pair<Integer, Integer> pair) {
        f0.q(pair, "<set-?>");
        this.f35226o = pair;
    }

    public final boolean p() {
        return this.f35234w;
    }

    public final void p0(boolean z10) {
        this.f35235x = z10;
    }

    public final boolean q() {
        return this.f35235x;
    }

    public final void q0(@NotNull Pair<Integer, Integer> pair) {
        f0.q(pair, "<set-?>");
        this.f35225n = pair;
    }

    @Nullable
    public final String r() {
        return this.f35214c;
    }

    public final void r0(boolean z10) {
        this.f35218g = z10;
    }

    public final boolean s() {
        return this.f35215d;
    }

    public final void s0(@NotNull ShowPattern showPattern) {
        f0.q(showPattern, "<set-?>");
        this.f35221j = showPattern;
    }

    public final boolean t() {
        return this.f35216e;
    }

    public final void t0(@NotNull SidePattern sidePattern) {
        f0.q(sidePattern, "<set-?>");
        this.f35220i = sidePattern;
    }

    @NotNull
    public String toString() {
        return "FloatConfig(layoutId=" + this.f35212a + ", layoutView=" + this.f35213b + ", floatTag=" + this.f35214c + ", dragEnable=" + this.f35215d + ", isDrag=" + this.f35216e + ", isAnim=" + this.f35217f + ", isShow=" + this.f35218g + ", hasEditText=" + this.f35219h + ", sidePattern=" + this.f35220i + ", showPattern=" + this.f35221j + ", widthMatch=" + this.f35222k + ", heightMatch=" + this.f35223l + ", gravity=" + this.f35224m + ", offsetPair=" + this.f35225n + ", locationPair=" + this.f35226o + ", invokeView=" + this.f35227p + ", callbacks=" + this.f35228q + ", floatCallbacks=" + this.f35229r + ", floatAnimator=" + this.f35230s + ", appFloatAnimator=" + this.f35231t + ", displayHeight=" + this.f35232u + ", filterSet=" + this.f35233v + ", filterSelf=" + this.f35234w + ", needShow=" + this.f35235x + ")";
    }

    public final boolean u() {
        return this.f35217f;
    }

    public final void u0(boolean z10) {
        this.f35222k = z10;
    }

    public final boolean v() {
        return this.f35218g;
    }

    public final boolean w() {
        return this.f35219h;
    }

    @NotNull
    public final SidePattern x() {
        return this.f35220i;
    }

    @NotNull
    public final a y(@Nullable Integer num, @Nullable View view, @Nullable String str, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, @NotNull SidePattern sidePattern, @NotNull ShowPattern showPattern, boolean z15, boolean z16, int i10, @NotNull Pair<Integer, Integer> pair, @NotNull Pair<Integer, Integer> pair2, @Nullable g gVar, @Nullable e eVar, @Nullable com.lzf.easyfloat.interfaces.a aVar, @Nullable d dVar, @Nullable b bVar, @NotNull c cVar, @NotNull Set<String> set, boolean z17, boolean z18) {
        Integer num2 = num;
        f0.q(sidePattern, "sidePattern");
        f0.q(showPattern, "showPattern");
        f0.q(pair, "offsetPair");
        f0.q(pair2, "locationPair");
        f0.q(cVar, "displayHeight");
        f0.q(set, "filterSet");
        return new a(num, view, str, z10, z11, z12, z13, z14, sidePattern, showPattern, z15, z16, i10, pair, pair2, gVar, eVar, aVar, dVar, bVar, cVar, set, z17, z18);
    }
}
