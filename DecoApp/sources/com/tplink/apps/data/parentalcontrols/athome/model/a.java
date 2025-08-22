package com.tplink.apps.data.parentalcontrols.athome.model;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0010\n\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\bd\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BÃ\u0002\b\u0007\u0012\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\u0014\u0012\u0010\b\u0002\u0010S\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010V\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010W\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010X\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010[\u001a\u0004\u0018\u000109\u0012\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010;\u0012\n\b\u0002\u0010]\u001a\u0004\u0018\u00010=\u0012\u0010\b\u0002\u0010^\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010_\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010`\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010a\u001a\u0004\u0018\u00010B\u0012\n\b\u0002\u0010b\u001a\u0004\u0018\u00010D\u0012\n\b\u0002\u0010c\u001a\u0004\u0018\u00010F\u0012\n\b\u0002\u0010d\u001a\u0004\u0018\u00010H\u0012\n\b\u0002\u0010e\u001a\u0004\u0018\u00010J\u0012\n\b\u0002\u0010f\u001a\u0004\u0018\u00010L\u0012\n\b\u0002\u0010g\u001a\u0004\u0018\u00010N¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J(\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002J\u0006\u0010\b\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\u0006J\u0006\u0010\n\u001a\u00020\u0006J\u0006\u0010\u000b\u001a\u00020\u0006J\u0006\u0010\f\u001a\u00020\u0006J\u0006\u0010\r\u001a\u00020\u0006J\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003J\u0006\u0010\u0011\u001a\u00020\u0006J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u000fJ\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u000fJ\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001a\u0010\u0016J\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0002J\u0006\u0010\u001f\u001a\u00020\u0006J\u000f\u0010 \u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b \u0010\u000fJ\b\u0010!\u001a\u0004\u0018\u00010\u0003J\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u0002J\u000f\u0010$\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b$\u0010\u000fJ\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u0002J\u000f\u0010&\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b&\u0010\u000fJ\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u0002J\u000f\u0010(\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b(\u0010\u001dJ\u0014\u0010)\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u0002\u0018\u00010\u0002J\u0006\u0010*\u001a\u00020\u0014J\u0006\u0010+\u001a\u00020\u0014J\u0011\u0010-\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u0000H\u0002J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u00100\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b0\u0010\u0016J\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\u0012\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b2\u0010\u000fJ\u0012\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b3\u0010\u000fJ\u0012\u00104\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b4\u0010\u0016J\u0012\u00105\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b5\u0010\u0016J\u0012\u00106\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b6\u0010\u0016J\u0012\u00107\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0004\b7\u0010\u001dJ\u0012\u00108\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0004\b8\u0010\u001dJ\u000b\u0010:\u001a\u0004\u0018\u000109HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010;HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010=HÆ\u0003J\u0011\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\u0011\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010BHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010DHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010FHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010HHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010JHÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010LHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010NHÆ\u0003JÈ\u0002\u0010h\u001a\u00020\u00002\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\u00142\u0010\b\u0002\u0010S\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010V\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010W\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010X\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010[\u001a\u0004\u0018\u0001092\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010;2\n\b\u0002\u0010]\u001a\u0004\u0018\u00010=2\u0010\b\u0002\u0010^\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010_\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010`\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010a\u001a\u0004\u0018\u00010B2\n\b\u0002\u0010b\u001a\u0004\u0018\u00010D2\n\b\u0002\u0010c\u001a\u0004\u0018\u00010F2\n\b\u0002\u0010d\u001a\u0004\u0018\u00010H2\n\b\u0002\u0010e\u001a\u0004\u0018\u00010J2\n\b\u0002\u0010f\u001a\u0004\u0018\u00010L2\n\b\u0002\u0010g\u001a\u0004\u0018\u00010NHÆ\u0001¢\u0006\u0004\bh\u0010iJ\t\u0010j\u001a\u00020\u0003HÖ\u0001J\t\u0010k\u001a\u00020\u0014HÖ\u0001J\u0013\u0010m\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010lHÖ\u0003R$\u0010P\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b-\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR$\u0010Q\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bs\u0010n\u001a\u0004\bt\u0010p\"\u0004\bu\u0010rR$\u0010R\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b.\u0010v\u001a\u0004\bw\u0010\u0016\"\u0004\bx\u0010yR*\u0010S\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010R(\u0010T\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b7\u0010\u0001\u001a\u0005\b\u0001\u0010\u000f\"\u0006\b\u0001\u0010\u0001R)\u0010U\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\b\u0001\u0010\u0001\u001a\u0005\b\u0001\u0010\u000f\"\u0006\b\u0001\u0010\u0001R&\u0010V\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b8\u0010v\u001a\u0005\b\u0001\u0010\u0016\"\u0005\b\u0001\u0010yR&\u0010W\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b:\u0010v\u001a\u0005\b\u0001\u0010\u0016\"\u0005\b\u0001\u0010yR'\u0010X\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010v\u001a\u0005\b\u0001\u0010\u0016\"\u0005\b\u0001\u0010yR(\u0010Y\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b<\u0010\u0001\u001a\u0005\b\u0001\u0010\u001d\"\u0006\b\u0001\u0010\u0001R(\u0010Z\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\b>\u0010\u0001\u001a\u0005\b\u0001\u0010\u001d\"\u0006\b\u0001\u0010\u0001R)\u0010[\u001a\u0004\u0018\u0001098\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b?\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R)\u0010\\\u001a\u0004\u0018\u00010;8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b@\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R*\u0010]\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R-\u0010^\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b¤\u0001\u0010{\u001a\u0005\b¥\u0001\u0010}\"\u0005\b¦\u0001\u0010R,\u0010_\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bA\u0010{\u001a\u0005\b§\u0001\u0010}\"\u0005\b¨\u0001\u0010R,\u0010`\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\bC\u0010{\u001a\u0005\b©\u0001\u0010}\"\u0005\bª\u0001\u0010R)\u0010a\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\bE\u0010«\u0001\u001a\u0006\b¬\u0001\u0010­\u0001\"\u0006\b®\u0001\u0010¯\u0001R)\u0010b\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b/\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R)\u0010c\u001a\u0004\u0018\u00010F8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\bG\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R)\u0010d\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\bI\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R)\u0010e\u001a\u0004\u0018\u00010J8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\bK\u0010¿\u0001\u001a\u0006\bÀ\u0001\u0010Á\u0001\"\u0006\bÂ\u0001\u0010Ã\u0001R)\u0010f\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\bM\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001\"\u0006\bÇ\u0001\u0010È\u0001R)\u0010g\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\bO\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001¨\u0006Ð\u0001"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/a;", "", "", "", "categoryList", "appList", "", "C0", "K", "U", "G0", "I0", "E0", "D0", "M", "()Ljava/lang/Boolean;", "N", "H0", "m0", "n0", "", "l0", "()Ljava/lang/Integer;", "r0", "q0", "p0", "o0", "", "j0", "()Ljava/lang/Byte;", "k0", "F0", "Z", "a0", "", "Y", "d0", "e0", "b0", "c0", "W", "X", "u0", "v0", "other", "a", "c", "s", "y", "z", "A", "B", "C", "D", "E", "e", "g", "Lcom/tplink/apps/data/parentalcontrols/athome/model/l;", "h", "Lcom/tplink/apps/data/parentalcontrols/athome/model/d;", "j", "Lcom/tplink/apps/data/parentalcontrols/athome/model/i;", "k", "l", "m", "p", "Lcom/tplink/apps/data/parentalcontrols/athome/model/j;", "q", "Lcom/tplink/apps/data/parentalcontrols/athome/model/o;", "r", "Lcom/tplink/apps/data/parentalcontrols/athome/model/b;", "t", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiFilterCategory;", "u", "Lcom/tplink/apps/data/parentalcontrols/athome/model/e;", "v", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppAllow;", "w", "Lcom/tplink/apps/data/parentalcontrols/athome/model/m;", "x", "ownerId", "name", "ageWheelPositon", "clientList", "available", "internetBlocked", "todayOnlineTime", "todayAllowMaxTime", "onlineTimeDiff", "workday", "weekend", "timeLimits", "bedTime", "offTime", "categoriesList", "websiteList", "whiteList", "safeSearch", "youtubeRestricted", "appBlock", "dpiFilterCategory", "dpiAppLimit", "dpiAppAllow", "tpFilterCategory", "F", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Byte;Ljava/lang/Byte;Lcom/tplink/apps/data/parentalcontrols/athome/model/l;Lcom/tplink/apps/data/parentalcontrols/athome/model/d;Lcom/tplink/apps/data/parentalcontrols/athome/model/i;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/tplink/apps/data/parentalcontrols/athome/model/j;Lcom/tplink/apps/data/parentalcontrols/athome/model/o;Lcom/tplink/apps/data/parentalcontrols/athome/model/b;Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiFilterCategory;Lcom/tplink/apps/data/parentalcontrols/athome/model/e;Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppAllow;Lcom/tplink/apps/data/parentalcontrols/athome/model/m;)Lcom/tplink/apps/data/parentalcontrols/athome/model/a;", "toString", "hashCode", "", "equals", "Ljava/lang/String;", "g0", "()Ljava/lang/String;", "W0", "(Ljava/lang/String;)V", "b", "getName", "T0", "Ljava/lang/Integer;", "H", "J0", "(Ljava/lang/Integer;)V", "d", "Ljava/util/List;", "P", "()Ljava/util/List;", "O0", "(Ljava/util/List;)V", "Ljava/lang/Boolean;", "J", "L0", "(Ljava/lang/Boolean;)V", "f", "T", "S0", "t0", "a1", "s0", "Z0", "i", "f0", "V0", "Ljava/lang/Byte;", "A0", "f1", "(Ljava/lang/Byte;)V", "y0", "d1", "Lcom/tplink/apps/data/parentalcontrols/athome/model/l;", "i0", "()Lcom/tplink/apps/data/parentalcontrols/athome/model/l;", "Y0", "(Lcom/tplink/apps/data/parentalcontrols/athome/model/l;)V", "Lcom/tplink/apps/data/parentalcontrols/athome/model/d;", "L", "()Lcom/tplink/apps/data/parentalcontrols/athome/model/d;", "M0", "(Lcom/tplink/apps/data/parentalcontrols/athome/model/d;)V", "n", "Lcom/tplink/apps/data/parentalcontrols/athome/model/i;", "V", "()Lcom/tplink/apps/data/parentalcontrols/athome/model/i;", "U0", "(Lcom/tplink/apps/data/parentalcontrols/athome/model/i;)V", "o", "O", "N0", "x0", "c1", "z0", "e1", "Lcom/tplink/apps/data/parentalcontrols/athome/model/j;", "h0", "()Lcom/tplink/apps/data/parentalcontrols/athome/model/j;", "X0", "(Lcom/tplink/apps/data/parentalcontrols/athome/model/j;)V", "Lcom/tplink/apps/data/parentalcontrols/athome/model/o;", "B0", "()Lcom/tplink/apps/data/parentalcontrols/athome/model/o;", "g1", "(Lcom/tplink/apps/data/parentalcontrols/athome/model/o;)V", "Lcom/tplink/apps/data/parentalcontrols/athome/model/b;", "I", "()Lcom/tplink/apps/data/parentalcontrols/athome/model/b;", "K0", "(Lcom/tplink/apps/data/parentalcontrols/athome/model/b;)V", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiFilterCategory;", "S", "()Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiFilterCategory;", "R0", "(Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiFilterCategory;)V", "Lcom/tplink/apps/data/parentalcontrols/athome/model/e;", "R", "()Lcom/tplink/apps/data/parentalcontrols/athome/model/e;", "Q0", "(Lcom/tplink/apps/data/parentalcontrols/athome/model/e;)V", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppAllow;", "Q", "()Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppAllow;", "P0", "(Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppAllow;)V", "Lcom/tplink/apps/data/parentalcontrols/athome/model/m;", "w0", "()Lcom/tplink/apps/data/parentalcontrols/athome/model/m;", "b1", "(Lcom/tplink/apps/data/parentalcontrols/athome/model/m;)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Byte;Ljava/lang/Byte;Lcom/tplink/apps/data/parentalcontrols/athome/model/l;Lcom/tplink/apps/data/parentalcontrols/athome/model/d;Lcom/tplink/apps/data/parentalcontrols/athome/model/i;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/tplink/apps/data/parentalcontrols/athome/model/j;Lcom/tplink/apps/data/parentalcontrols/athome/model/o;Lcom/tplink/apps/data/parentalcontrols/athome/model/b;Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiFilterCategory;Lcom/tplink/apps/data/parentalcontrols/athome/model/e;Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppAllow;Lcom/tplink/apps/data/parentalcontrols/athome/model/m;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class a implements Comparable<a> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f28714a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f28715b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Integer f28716c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private List<String> f28717d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Boolean f28718e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Boolean f28719f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private Integer f28720g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private Integer f28721h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private Integer f28722i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private Byte f28723j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private Byte f28724k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private l f28725l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private d f28726m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private i f28727n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private List<String> f28728o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private List<String> f28729p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private List<String> f28730q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private j f28731r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private o f28732s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private b f28733t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private ProfileDpiFilterCategory f28734u;
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    private e f28735v;
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    private ProfileDpiAppAllow f28736w;
    @Nullable

    /* renamed from: x  reason: collision with root package name */
    private m f28737x;

    @JvmOverloads
    public a() {
        this((String) null, (String) null, (Integer) null, (List) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Byte) null, (Byte) null, (l) null, (d) null, (i) null, (List) null, (List) null, (List) null, (j) null, (o) null, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16777215, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str) {
        this(str, (String) null, (Integer) null, (List) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Byte) null, (Byte) null, (l) null, (d) null, (i) null, (List) null, (List) null, (List) null, (j) null, (o) null, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16777214, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2) {
        this(str, str2, (Integer) null, (List) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Byte) null, (Byte) null, (l) null, (d) null, (i) null, (List) null, (List) null, (List) null, (j) null, (o) null, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16777212, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num) {
        this(str, str2, num, (List) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Byte) null, (Byte) null, (l) null, (d) null, (i) null, (List) null, (List) null, (List) null, (j) null, (o) null, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16777208, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list) {
        this(str, str2, num, list, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Byte) null, (Byte) null, (l) null, (d) null, (i) null, (List) null, (List) null, (List) null, (j) null, (o) null, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16777200, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool) {
        this(str, str2, num, list, bool, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Byte) null, (Byte) null, (l) null, (d) null, (i) null, (List) null, (List) null, (List) null, (j) null, (o) null, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16777184, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2) {
        this(str, str2, num, list, bool, bool2, (Integer) null, (Integer) null, (Integer) null, (Byte) null, (Byte) null, (l) null, (d) null, (i) null, (List) null, (List) null, (List) null, (j) null, (o) null, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16777152, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num2) {
        this(str, str2, num, list, bool, bool2, num2, (Integer) null, (Integer) null, (Byte) null, (Byte) null, (l) null, (d) null, (i) null, (List) null, (List) null, (List) null, (j) null, (o) null, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16777088, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Integer num3) {
        this(str, str2, num, list, bool, bool2, num2, num3, (Integer) null, (Byte) null, (Byte) null, (l) null, (d) null, (i) null, (List) null, (List) null, (List) null, (j) null, (o) null, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16776960, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4) {
        this(str, str2, num, list, bool, bool2, num2, num3, num4, (Byte) null, (Byte) null, (l) null, (d) null, (i) null, (List) null, (List) null, (List) null, (j) null, (o) null, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16776704, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Byte b10) {
        this(str, str2, num, list, bool, bool2, num2, num3, num4, b10, (Byte) null, (l) null, (d) null, (i) null, (List) null, (List) null, (List) null, (j) null, (o) null, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16776192, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Byte b10, @Nullable Byte b11) {
        this(str, str2, num, list, bool, bool2, num2, num3, num4, b10, b11, (l) null, (d) null, (i) null, (List) null, (List) null, (List) null, (j) null, (o) null, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16775168, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Byte b10, @Nullable Byte b11, @Nullable l lVar) {
        this(str, str2, num, list, bool, bool2, num2, num3, num4, b10, b11, lVar, (d) null, (i) null, (List) null, (List) null, (List) null, (j) null, (o) null, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16773120, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Byte b10, @Nullable Byte b11, @Nullable l lVar, @Nullable d dVar) {
        this(str, str2, num, list, bool, bool2, num2, num3, num4, b10, b11, lVar, dVar, (i) null, (List) null, (List) null, (List) null, (j) null, (o) null, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16769024, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Byte b10, @Nullable Byte b11, @Nullable l lVar, @Nullable d dVar, @Nullable i iVar) {
        this(str, str2, num, list, bool, bool2, num2, num3, num4, b10, b11, lVar, dVar, iVar, (List) null, (List) null, (List) null, (j) null, (o) null, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16760832, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Byte b10, @Nullable Byte b11, @Nullable l lVar, @Nullable d dVar, @Nullable i iVar, @Nullable List<String> list2) {
        this(str, str2, num, list, bool, bool2, num2, num3, num4, b10, b11, lVar, dVar, iVar, list2, (List) null, (List) null, (j) null, (o) null, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16744448, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Byte b10, @Nullable Byte b11, @Nullable l lVar, @Nullable d dVar, @Nullable i iVar, @Nullable List<String> list2, @Nullable List<String> list3) {
        this(str, str2, num, list, bool, bool2, num2, num3, num4, b10, b11, lVar, dVar, iVar, list2, list3, (List) null, (j) null, (o) null, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16711680, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Byte b10, @Nullable Byte b11, @Nullable l lVar, @Nullable d dVar, @Nullable i iVar, @Nullable List<String> list2, @Nullable List<String> list3, @Nullable List<String> list4) {
        this(str, str2, num, list, bool, bool2, num2, num3, num4, b10, b11, lVar, dVar, iVar, list2, list3, list4, (j) null, (o) null, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16646144, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Byte b10, @Nullable Byte b11, @Nullable l lVar, @Nullable d dVar, @Nullable i iVar, @Nullable List<String> list2, @Nullable List<String> list3, @Nullable List<String> list4, @Nullable j jVar) {
        this(str, str2, num, list, bool, bool2, num2, num3, num4, b10, b11, lVar, dVar, iVar, list2, list3, list4, jVar, (o) null, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16515072, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Byte b10, @Nullable Byte b11, @Nullable l lVar, @Nullable d dVar, @Nullable i iVar, @Nullable List<String> list2, @Nullable List<String> list3, @Nullable List<String> list4, @Nullable j jVar, @Nullable o oVar) {
        this(str, str2, num, list, bool, bool2, num2, num3, num4, b10, b11, lVar, dVar, iVar, list2, list3, list4, jVar, oVar, (b) null, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 16252928, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Byte b10, @Nullable Byte b11, @Nullable l lVar, @Nullable d dVar, @Nullable i iVar, @Nullable List<String> list2, @Nullable List<String> list3, @Nullable List<String> list4, @Nullable j jVar, @Nullable o oVar, @Nullable b bVar) {
        this(str, str2, num, list, bool, bool2, num2, num3, num4, b10, b11, lVar, dVar, iVar, list2, list3, list4, jVar, oVar, bVar, (ProfileDpiFilterCategory) null, (e) null, (ProfileDpiAppAllow) null, (m) null, 15728640, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Byte b10, @Nullable Byte b11, @Nullable l lVar, @Nullable d dVar, @Nullable i iVar, @Nullable List<String> list2, @Nullable List<String> list3, @Nullable List<String> list4, @Nullable j jVar, @Nullable o oVar, @Nullable b bVar, @Nullable ProfileDpiFilterCategory profileDpiFilterCategory) {
        this(str, str2, num, list, bool, bool2, num2, num3, num4, b10, b11, lVar, dVar, iVar, list2, list3, list4, jVar, oVar, bVar, profileDpiFilterCategory, (e) null, (ProfileDpiAppAllow) null, (m) null, 14680064, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Byte b10, @Nullable Byte b11, @Nullable l lVar, @Nullable d dVar, @Nullable i iVar, @Nullable List<String> list2, @Nullable List<String> list3, @Nullable List<String> list4, @Nullable j jVar, @Nullable o oVar, @Nullable b bVar, @Nullable ProfileDpiFilterCategory profileDpiFilterCategory, @Nullable e eVar) {
        this(str, str2, num, list, bool, bool2, num2, num3, num4, b10, b11, lVar, dVar, iVar, list2, list3, list4, jVar, oVar, bVar, profileDpiFilterCategory, eVar, (ProfileDpiAppAllow) null, (m) null, 12582912, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Byte b10, @Nullable Byte b11, @Nullable l lVar, @Nullable d dVar, @Nullable i iVar, @Nullable List<String> list2, @Nullable List<String> list3, @Nullable List<String> list4, @Nullable j jVar, @Nullable o oVar, @Nullable b bVar, @Nullable ProfileDpiFilterCategory profileDpiFilterCategory, @Nullable e eVar, @Nullable ProfileDpiAppAllow profileDpiAppAllow) {
        this(str, str2, num, list, bool, bool2, num2, num3, num4, b10, b11, lVar, dVar, iVar, list2, list3, list4, jVar, oVar, bVar, profileDpiFilterCategory, eVar, profileDpiAppAllow, (m) null, 8388608, (u) null);
    }

    @JvmOverloads
    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Byte b10, @Nullable Byte b11, @Nullable l lVar, @Nullable d dVar, @Nullable i iVar, @Nullable List<String> list2, @Nullable List<String> list3, @Nullable List<String> list4, @Nullable j jVar, @Nullable o oVar, @Nullable b bVar, @Nullable ProfileDpiFilterCategory profileDpiFilterCategory, @Nullable e eVar, @Nullable ProfileDpiAppAllow profileDpiAppAllow, @Nullable m mVar) {
        this.f28714a = str;
        this.f28715b = str2;
        this.f28716c = num;
        this.f28717d = list;
        this.f28718e = bool;
        this.f28719f = bool2;
        this.f28720g = num2;
        this.f28721h = num3;
        this.f28722i = num4;
        this.f28723j = b10;
        this.f28724k = b11;
        this.f28725l = lVar;
        this.f28726m = dVar;
        this.f28727n = iVar;
        this.f28728o = list2;
        this.f28729p = list3;
        this.f28730q = list4;
        this.f28731r = jVar;
        this.f28732s = oVar;
        this.f28733t = bVar;
        this.f28734u = profileDpiFilterCategory;
        this.f28735v = eVar;
        this.f28736w = profileDpiAppAllow;
        this.f28737x = mVar;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ a(java.lang.String r26, java.lang.String r27, java.lang.Integer r28, java.util.List r29, java.lang.Boolean r30, java.lang.Boolean r31, java.lang.Integer r32, java.lang.Integer r33, java.lang.Integer r34, java.lang.Byte r35, java.lang.Byte r36, com.tplink.apps.data.parentalcontrols.athome.model.l r37, com.tplink.apps.data.parentalcontrols.athome.model.d r38, com.tplink.apps.data.parentalcontrols.athome.model.i r39, java.util.List r40, java.util.List r41, java.util.List r42, com.tplink.apps.data.parentalcontrols.athome.model.j r43, com.tplink.apps.data.parentalcontrols.athome.model.o r44, com.tplink.apps.data.parentalcontrols.athome.model.b r45, com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiFilterCategory r46, com.tplink.apps.data.parentalcontrols.athome.model.e r47, com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppAllow r48, com.tplink.apps.data.parentalcontrols.athome.model.m r49, int r50, kotlin.jvm.internal.u r51) {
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
            r5 = 0
            goto L_0x0022
        L_0x0020:
            r5 = r29
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = 0
            goto L_0x002a
        L_0x0028:
            r6 = r30
        L_0x002a:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0030
            r7 = 0
            goto L_0x0032
        L_0x0030:
            r7 = r31
        L_0x0032:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0038
            r8 = 0
            goto L_0x003a
        L_0x0038:
            r8 = r32
        L_0x003a:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0040
            r9 = 0
            goto L_0x0042
        L_0x0040:
            r9 = r33
        L_0x0042:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0048
            r10 = 0
            goto L_0x004a
        L_0x0048:
            r10 = r34
        L_0x004a:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x0050
            r11 = 0
            goto L_0x0052
        L_0x0050:
            r11 = r35
        L_0x0052:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0058
            r12 = 0
            goto L_0x005a
        L_0x0058:
            r12 = r36
        L_0x005a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0060
            r13 = 0
            goto L_0x0062
        L_0x0060:
            r13 = r37
        L_0x0062:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0068
            r14 = 0
            goto L_0x006a
        L_0x0068:
            r14 = r38
        L_0x006a:
            r15 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r15 == 0) goto L_0x0070
            r15 = 0
            goto L_0x0072
        L_0x0070:
            r15 = r39
        L_0x0072:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L_0x0078
            r2 = 0
            goto L_0x007a
        L_0x0078:
            r2 = r40
        L_0x007a:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L_0x0084
            r16 = 0
            goto L_0x0086
        L_0x0084:
            r16 = r41
        L_0x0086:
            r17 = 65536(0x10000, float:9.18355E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L_0x008f
            r17 = 0
            goto L_0x0091
        L_0x008f:
            r17 = r42
        L_0x0091:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L_0x009a
            r18 = 0
            goto L_0x009c
        L_0x009a:
            r18 = r43
        L_0x009c:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto L_0x00a5
            r19 = 0
            goto L_0x00a7
        L_0x00a5:
            r19 = r44
        L_0x00a7:
            r20 = 524288(0x80000, float:7.34684E-40)
            r20 = r0 & r20
            if (r20 == 0) goto L_0x00b0
            r20 = 0
            goto L_0x00b2
        L_0x00b0:
            r20 = r45
        L_0x00b2:
            r21 = 1048576(0x100000, float:1.469368E-39)
            r21 = r0 & r21
            if (r21 == 0) goto L_0x00bb
            r21 = 0
            goto L_0x00bd
        L_0x00bb:
            r21 = r46
        L_0x00bd:
            r22 = 2097152(0x200000, float:2.938736E-39)
            r22 = r0 & r22
            if (r22 == 0) goto L_0x00c6
            r22 = 0
            goto L_0x00c8
        L_0x00c6:
            r22 = r47
        L_0x00c8:
            r23 = 4194304(0x400000, float:5.877472E-39)
            r23 = r0 & r23
            if (r23 == 0) goto L_0x00d1
            r23 = 0
            goto L_0x00d3
        L_0x00d1:
            r23 = r48
        L_0x00d3:
            r24 = 8388608(0x800000, float:1.17549435E-38)
            r0 = r0 & r24
            if (r0 == 0) goto L_0x00db
            r0 = 0
            goto L_0x00dd
        L_0x00db:
            r0 = r49
        L_0x00dd:
            r26 = r25
            r27 = r1
            r28 = r3
            r29 = r4
            r30 = r5
            r31 = r6
            r32 = r7
            r33 = r8
            r34 = r9
            r35 = r10
            r36 = r11
            r37 = r12
            r38 = r13
            r39 = r14
            r40 = r15
            r41 = r2
            r42 = r16
            r43 = r17
            r44 = r18
            r45 = r19
            r46 = r20
            r47 = r21
            r48 = r22
            r49 = r23
            r50 = r0
            r26.<init>(r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.parentalcontrols.athome.model.a.<init>(java.lang.String, java.lang.String, java.lang.Integer, java.util.List, java.lang.Boolean, java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Byte, java.lang.Byte, com.tplink.apps.data.parentalcontrols.athome.model.l, com.tplink.apps.data.parentalcontrols.athome.model.d, com.tplink.apps.data.parentalcontrols.athome.model.i, java.util.List, java.util.List, java.util.List, com.tplink.apps.data.parentalcontrols.athome.model.j, com.tplink.apps.data.parentalcontrols.athome.model.o, com.tplink.apps.data.parentalcontrols.athome.model.b, com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiFilterCategory, com.tplink.apps.data.parentalcontrols.athome.model.e, com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppAllow, com.tplink.apps.data.parentalcontrols.athome.model.m, int, kotlin.jvm.internal.u):void");
    }

    private final boolean C0(List<String> list, List<String> list2) {
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            Collection collection2 = list2;
            if (collection2 == null || collection2.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ a G(a aVar, String str, String str2, Integer num, List list, Boolean bool, Boolean bool2, Integer num2, Integer num3, Integer num4, Byte b10, Byte b11, l lVar, d dVar, i iVar, List list2, List list3, List list4, j jVar, o oVar, b bVar, ProfileDpiFilterCategory profileDpiFilterCategory, e eVar, ProfileDpiAppAllow profileDpiAppAllow, m mVar, int i10, Object obj) {
        a aVar2 = aVar;
        int i11 = i10;
        return aVar.F((i11 & 1) != 0 ? aVar2.f28714a : str, (i11 & 2) != 0 ? aVar2.f28715b : str2, (i11 & 4) != 0 ? aVar2.f28716c : num, (i11 & 8) != 0 ? aVar2.f28717d : list, (i11 & 16) != 0 ? aVar2.f28718e : bool, (i11 & 32) != 0 ? aVar2.f28719f : bool2, (i11 & 64) != 0 ? aVar2.f28720g : num2, (i11 & 128) != 0 ? aVar2.f28721h : num3, (i11 & 256) != 0 ? aVar2.f28722i : num4, (i11 & 512) != 0 ? aVar2.f28723j : b10, (i11 & 1024) != 0 ? aVar2.f28724k : b11, (i11 & 2048) != 0 ? aVar2.f28725l : lVar, (i11 & 4096) != 0 ? aVar2.f28726m : dVar, (i11 & 8192) != 0 ? aVar2.f28727n : iVar, (i11 & 16384) != 0 ? aVar2.f28728o : list2, (i11 & 32768) != 0 ? aVar2.f28729p : list3, (i11 & 65536) != 0 ? aVar2.f28730q : list4, (i11 & 131072) != 0 ? aVar2.f28731r : jVar, (i11 & 262144) != 0 ? aVar2.f28732s : oVar, (i11 & 524288) != 0 ? aVar2.f28733t : bVar, (i11 & 1048576) != 0 ? aVar2.f28734u : profileDpiFilterCategory, (i11 & 2097152) != 0 ? aVar2.f28735v : eVar, (i11 & 4194304) != 0 ? aVar2.f28736w : profileDpiAppAllow, (i11 & 8388608) != 0 ? aVar2.f28737x : mVar);
    }

    @Nullable
    public final Boolean A() {
        return this.f28718e;
    }

    @Nullable
    public final Byte A0() {
        return this.f28723j;
    }

    @Nullable
    public final Boolean B() {
        return this.f28719f;
    }

    @Nullable
    public final o B0() {
        return this.f28732s;
    }

    @Nullable
    public final Integer C() {
        return this.f28720g;
    }

    @Nullable
    public final Integer D() {
        return this.f28721h;
    }

    public final boolean D0() {
        Boolean l10;
        d dVar = this.f28726m;
        if (dVar == null || (l10 = dVar.l()) == null) {
            return false;
        }
        return l10.booleanValue();
    }

    @Nullable
    public final Integer E() {
        return this.f28722i;
    }

    public final boolean E0() {
        boolean z10 = false;
        if (f0.g(this.f28718e, Boolean.FALSE)) {
            return false;
        }
        d dVar = this.f28726m;
        List<String> list = null;
        if (dVar != null ? f0.g(dVar.l(), Boolean.TRUE) : false) {
            d dVar2 = this.f28726m;
            if (!f0.g("daily", dVar2 != null ? dVar2.m() : null)) {
                return true;
            }
        }
        l lVar = this.f28725l;
        if (lVar != null ? f0.g(Boolean.TRUE, lVar.o()) : false) {
            return true;
        }
        i iVar = this.f28727n;
        if (iVar != null ? f0.g(Boolean.TRUE, iVar.o()) : false) {
            return true;
        }
        j jVar = this.f28731r;
        if (jVar != null && true == jVar.d()) {
            return true;
        }
        o oVar = this.f28732s;
        if (oVar != null && true == oVar.d()) {
            return true;
        }
        e eVar = this.f28735v;
        if (eVar != null) {
            z10 = f0.g(Boolean.TRUE, eVar.e());
        }
        if (z10) {
            return true;
        }
        ProfileDpiAppAllow profileDpiAppAllow = this.f28736w;
        List<String> categoryList = profileDpiAppAllow != null ? profileDpiAppAllow.getCategoryList() : null;
        ProfileDpiAppAllow profileDpiAppAllow2 = this.f28736w;
        if (C0(categoryList, profileDpiAppAllow2 != null ? profileDpiAppAllow2.getAppList() : null)) {
            return true;
        }
        ProfileDpiFilterCategory profileDpiFilterCategory = this.f28734u;
        List<String> categoryList2 = profileDpiFilterCategory != null ? profileDpiFilterCategory.getCategoryList() : null;
        ProfileDpiFilterCategory profileDpiFilterCategory2 = this.f28734u;
        if (profileDpiFilterCategory2 != null) {
            list = profileDpiFilterCategory2.getAppList();
        }
        return C0(categoryList2, list);
    }

    @NotNull
    public final a F(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Byte b10, @Nullable Byte b11, @Nullable l lVar, @Nullable d dVar, @Nullable i iVar, @Nullable List<String> list2, @Nullable List<String> list3, @Nullable List<String> list4, @Nullable j jVar, @Nullable o oVar, @Nullable b bVar, @Nullable ProfileDpiFilterCategory profileDpiFilterCategory, @Nullable e eVar, @Nullable ProfileDpiAppAllow profileDpiAppAllow, @Nullable m mVar) {
        return new a(str, str2, num, list, bool, bool2, num2, num3, num4, b10, b11, lVar, dVar, iVar, list2, list3, list4, jVar, oVar, bVar, profileDpiFilterCategory, eVar, profileDpiAppAllow, mVar);
    }

    public final boolean F0() {
        Boolean o10;
        i iVar = this.f28727n;
        if (iVar == null || (o10 = iVar.o()) == null) {
            return false;
        }
        return o10.booleanValue();
    }

    public final boolean G0() {
        j jVar = this.f28731r;
        if (jVar != null) {
            return jVar.d();
        }
        return false;
    }

    @Nullable
    public final Integer H() {
        return this.f28716c;
    }

    public final boolean H0() {
        Boolean o10;
        l lVar = this.f28725l;
        if (lVar == null || (o10 = lVar.o()) == null) {
            return false;
        }
        return o10.booleanValue();
    }

    @Nullable
    public final b I() {
        return this.f28733t;
    }

    public final boolean I0() {
        o oVar = this.f28732s;
        if (oVar != null) {
            return oVar.d();
        }
        return false;
    }

    @Nullable
    public final Boolean J() {
        return this.f28718e;
    }

    public final void J0(@Nullable Integer num) {
        this.f28716c = num;
    }

    public final boolean K() {
        Boolean bool = this.f28718e;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final void K0(@Nullable b bVar) {
        this.f28733t = bVar;
    }

    @Nullable
    public final d L() {
        return this.f28726m;
    }

    public final void L0(@Nullable Boolean bool) {
        this.f28718e = bool;
    }

    @Nullable
    public final Boolean M() {
        d dVar = this.f28726m;
        if (dVar != null) {
            return dVar.l();
        }
        return null;
    }

    public final void M0(@Nullable d dVar) {
        this.f28726m = dVar;
    }

    @Nullable
    public final String N() {
        d dVar = this.f28726m;
        if (dVar != null) {
            return dVar.m();
        }
        return null;
    }

    public final void N0(@Nullable List<String> list) {
        this.f28728o = list;
    }

    @Nullable
    public final List<String> O() {
        return this.f28728o;
    }

    public final void O0(@Nullable List<String> list) {
        this.f28717d = list;
    }

    @Nullable
    public final List<String> P() {
        return this.f28717d;
    }

    public final void P0(@Nullable ProfileDpiAppAllow profileDpiAppAllow) {
        this.f28736w = profileDpiAppAllow;
    }

    @Nullable
    public final ProfileDpiAppAllow Q() {
        return this.f28736w;
    }

    public final void Q0(@Nullable e eVar) {
        this.f28735v = eVar;
    }

    @Nullable
    public final e R() {
        return this.f28735v;
    }

    public final void R0(@Nullable ProfileDpiFilterCategory profileDpiFilterCategory) {
        this.f28734u = profileDpiFilterCategory;
    }

    @Nullable
    public final ProfileDpiFilterCategory S() {
        return this.f28734u;
    }

    public final void S0(@Nullable Boolean bool) {
        this.f28719f = bool;
    }

    @Nullable
    public final Boolean T() {
        return this.f28719f;
    }

    public final void T0(@Nullable String str) {
        this.f28715b = str;
    }

    public final boolean U() {
        Boolean bool = this.f28719f;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void U0(@Nullable i iVar) {
        this.f28727n = iVar;
    }

    @Nullable
    public final i V() {
        return this.f28727n;
    }

    public final void V0(@Nullable Integer num) {
        this.f28722i = num;
    }

    @Nullable
    public final Byte W() {
        i iVar = this.f28727n;
        if (iVar != null) {
            return iVar.p();
        }
        return null;
    }

    public final void W0(@Nullable String str) {
        this.f28714a = str;
    }

    @Nullable
    public final List<List<Short>> X() {
        i iVar = this.f28727n;
        if (iVar != null) {
            return iVar.l();
        }
        return null;
    }

    public final void X0(@Nullable j jVar) {
        this.f28731r = jVar;
    }

    @Nullable
    public final List<Short> Y() {
        i iVar = this.f28727n;
        if (iVar != null) {
            return iVar.n();
        }
        return null;
    }

    public final void Y0(@Nullable l lVar) {
        this.f28725l = lVar;
    }

    @Nullable
    public final Boolean Z() {
        i iVar = this.f28727n;
        if (iVar != null) {
            return iVar.o();
        }
        return null;
    }

    public final void Z0(@Nullable Integer num) {
        this.f28721h = num;
    }

    /* renamed from: a */
    public int compareTo(@NotNull a aVar) {
        f0.p(aVar, "other");
        String str = this.f28715b;
        String str2 = aVar.f28715b;
        if (str == null && str2 != null) {
            return 1;
        }
        if (str2 == null && str != null) {
            return -1;
        }
        if (!f0.g(str, str2)) {
            f0.m(str);
            f0.m(str2);
            return str.compareTo(str2);
        } else if (v0() != aVar.v0()) {
            return aVar.v0() - v0();
        } else {
            if (f0.g(this.f28718e, aVar.f28718e)) {
                String str3 = this.f28714a;
                String str4 = aVar.f28714a;
                if (str3 == null && str4 == null) {
                    return 0;
                }
                if (str3 == null) {
                    return 1;
                }
                if (str4 == null) {
                    return -1;
                }
                return str3.compareTo(str4);
            }
            Boolean bool = this.f28718e;
            f0.m(bool);
            boolean booleanValue = bool.booleanValue();
            Boolean bool2 = aVar.f28718e;
            f0.m(bool2);
            return Boolean.compare(booleanValue, bool2.booleanValue());
        }
    }

    @Nullable
    public final String a0() {
        i iVar = this.f28727n;
        if (iVar != null) {
            return iVar.s();
        }
        return null;
    }

    public final void a1(@Nullable Integer num) {
        this.f28720g = num;
    }

    @Nullable
    public final Boolean b0() {
        i iVar = this.f28727n;
        if (iVar != null) {
            return iVar.q();
        }
        return null;
    }

    public final void b1(@Nullable m mVar) {
        this.f28737x = mVar;
    }

    @Nullable
    public final String c() {
        return this.f28714a;
    }

    @Nullable
    public final List<Short> c0() {
        i iVar = this.f28727n;
        if (iVar != null) {
            return iVar.t();
        }
        return null;
    }

    public final void c1(@Nullable List<String> list) {
        this.f28729p = list;
    }

    @Nullable
    public final Boolean d0() {
        i iVar = this.f28727n;
        if (iVar != null) {
            return iVar.r();
        }
        return null;
    }

    public final void d1(@Nullable Byte b10) {
        this.f28724k = b10;
    }

    @Nullable
    public final Byte e() {
        return this.f28723j;
    }

    @Nullable
    public final List<Short> e0() {
        i iVar = this.f28727n;
        if (iVar != null) {
            return iVar.u();
        }
        return null;
    }

    public final void e1(@Nullable List<String> list) {
        this.f28730q = list;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f28714a, aVar.f28714a) && f0.g(this.f28715b, aVar.f28715b) && f0.g(this.f28716c, aVar.f28716c) && f0.g(this.f28717d, aVar.f28717d) && f0.g(this.f28718e, aVar.f28718e) && f0.g(this.f28719f, aVar.f28719f) && f0.g(this.f28720g, aVar.f28720g) && f0.g(this.f28721h, aVar.f28721h) && f0.g(this.f28722i, aVar.f28722i) && f0.g(this.f28723j, aVar.f28723j) && f0.g(this.f28724k, aVar.f28724k) && f0.g(this.f28725l, aVar.f28725l) && f0.g(this.f28726m, aVar.f28726m) && f0.g(this.f28727n, aVar.f28727n) && f0.g(this.f28728o, aVar.f28728o) && f0.g(this.f28729p, aVar.f28729p) && f0.g(this.f28730q, aVar.f28730q) && f0.g(this.f28731r, aVar.f28731r) && f0.g(this.f28732s, aVar.f28732s) && f0.g(this.f28733t, aVar.f28733t) && f0.g(this.f28734u, aVar.f28734u) && f0.g(this.f28735v, aVar.f28735v) && f0.g(this.f28736w, aVar.f28736w) && f0.g(this.f28737x, aVar.f28737x);
    }

    @Nullable
    public final Integer f0() {
        return this.f28722i;
    }

    public final void f1(@Nullable Byte b10) {
        this.f28723j = b10;
    }

    @Nullable
    public final Byte g() {
        return this.f28724k;
    }

    @Nullable
    public final String g0() {
        return this.f28714a;
    }

    public final void g1(@Nullable o oVar) {
        this.f28732s = oVar;
    }

    @Nullable
    public final String getName() {
        return this.f28715b;
    }

    @Nullable
    public final l h() {
        return this.f28725l;
    }

    @Nullable
    public final j h0() {
        return this.f28731r;
    }

    public int hashCode() {
        String str = this.f28714a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f28715b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f28716c;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list = this.f28717d;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.f28718e;
        int hashCode5 = (hashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f28719f;
        int hashCode6 = (hashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num2 = this.f28720g;
        int hashCode7 = (hashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f28721h;
        int hashCode8 = (hashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.f28722i;
        int hashCode9 = (hashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Byte b10 = this.f28723j;
        int hashCode10 = (hashCode9 + (b10 == null ? 0 : b10.hashCode())) * 31;
        Byte b11 = this.f28724k;
        int hashCode11 = (hashCode10 + (b11 == null ? 0 : b11.hashCode())) * 31;
        l lVar = this.f28725l;
        int hashCode12 = (hashCode11 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        d dVar = this.f28726m;
        int hashCode13 = (hashCode12 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        i iVar = this.f28727n;
        int hashCode14 = (hashCode13 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        List<String> list2 = this.f28728o;
        int hashCode15 = (hashCode14 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.f28729p;
        int hashCode16 = (hashCode15 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.f28730q;
        int hashCode17 = (hashCode16 + (list4 == null ? 0 : list4.hashCode())) * 31;
        j jVar = this.f28731r;
        int hashCode18 = (hashCode17 + (jVar == null ? 0 : jVar.hashCode())) * 31;
        o oVar = this.f28732s;
        int hashCode19 = (hashCode18 + (oVar == null ? 0 : oVar.hashCode())) * 31;
        b bVar = this.f28733t;
        int hashCode20 = (hashCode19 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        ProfileDpiFilterCategory profileDpiFilterCategory = this.f28734u;
        int hashCode21 = (hashCode20 + (profileDpiFilterCategory == null ? 0 : profileDpiFilterCategory.hashCode())) * 31;
        e eVar = this.f28735v;
        int hashCode22 = (hashCode21 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        ProfileDpiAppAllow profileDpiAppAllow = this.f28736w;
        int hashCode23 = (hashCode22 + (profileDpiAppAllow == null ? 0 : profileDpiAppAllow.hashCode())) * 31;
        m mVar = this.f28737x;
        if (mVar != null) {
            i10 = mVar.hashCode();
        }
        return hashCode23 + i10;
    }

    @Nullable
    public final l i0() {
        return this.f28725l;
    }

    @Nullable
    public final d j() {
        return this.f28726m;
    }

    @Nullable
    public final Byte j0() {
        l lVar = this.f28725l;
        if (lVar != null) {
            return lVar.p();
        }
        return null;
    }

    @Nullable
    public final i k() {
        return this.f28727n;
    }

    @Nullable
    public final List<Integer> k0() {
        l lVar = this.f28725l;
        if (lVar != null) {
            return lVar.l();
        }
        return null;
    }

    @Nullable
    public final List<String> l() {
        return this.f28728o;
    }

    @Nullable
    public final Integer l0() {
        l lVar = this.f28725l;
        if (lVar != null) {
            return lVar.n();
        }
        return null;
    }

    @Nullable
    public final List<String> m() {
        return this.f28729p;
    }

    @Nullable
    public final Boolean m0() {
        l lVar = this.f28725l;
        if (lVar != null) {
            return lVar.o();
        }
        return null;
    }

    @Nullable
    public final String n0() {
        l lVar = this.f28725l;
        if (lVar != null) {
            return lVar.q();
        }
        return null;
    }

    @Nullable
    public final Integer o0() {
        l lVar = this.f28725l;
        if (lVar != null) {
            return lVar.r();
        }
        return null;
    }

    @Nullable
    public final List<String> p() {
        return this.f28730q;
    }

    @Nullable
    public final Boolean p0() {
        l lVar = this.f28725l;
        if (lVar != null) {
            return lVar.s();
        }
        return null;
    }

    @Nullable
    public final j q() {
        return this.f28731r;
    }

    @Nullable
    public final Integer q0() {
        l lVar = this.f28725l;
        if (lVar != null) {
            return lVar.t();
        }
        return null;
    }

    @Nullable
    public final o r() {
        return this.f28732s;
    }

    @Nullable
    public final Boolean r0() {
        l lVar = this.f28725l;
        if (lVar != null) {
            return lVar.u();
        }
        return null;
    }

    @Nullable
    public final String s() {
        return this.f28715b;
    }

    @Nullable
    public final Integer s0() {
        return this.f28721h;
    }

    @Nullable
    public final b t() {
        return this.f28733t;
    }

    @Nullable
    public final Integer t0() {
        return this.f28720g;
    }

    @NotNull
    public String toString() {
        return "OwnerProfile(ownerId=" + this.f28714a + ", name=" + this.f28715b + ", ageWheelPositon=" + this.f28716c + ", clientList=" + this.f28717d + ", available=" + this.f28718e + ", internetBlocked=" + this.f28719f + ", todayOnlineTime=" + this.f28720g + ", todayAllowMaxTime=" + this.f28721h + ", onlineTimeDiff=" + this.f28722i + ", workday=" + this.f28723j + ", weekend=" + this.f28724k + ", timeLimits=" + this.f28725l + ", bedTime=" + this.f28726m + ", offTime=" + this.f28727n + ", categoriesList=" + this.f28728o + ", websiteList=" + this.f28729p + ", whiteList=" + this.f28730q + ", safeSearch=" + this.f28731r + ", youtubeRestricted=" + this.f28732s + ", appBlock=" + this.f28733t + ", dpiFilterCategory=" + this.f28734u + ", dpiAppLimit=" + this.f28735v + ", dpiAppAllow=" + this.f28736w + ", tpFilterCategory=" + this.f28737x + ')';
    }

    @Nullable
    public final ProfileDpiFilterCategory u() {
        return this.f28734u;
    }

    public final int u0() {
        Integer num = this.f28721h;
        int i10 = 0;
        int intValue = num != null ? num.intValue() : 0;
        Integer num2 = this.f28720g;
        if (num2 != null) {
            i10 = num2.intValue();
        }
        return intValue - i10;
    }

    @Nullable
    public final e v() {
        return this.f28735v;
    }

    public final int v0() {
        Integer num = this.f28720g;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Nullable
    public final ProfileDpiAppAllow w() {
        return this.f28736w;
    }

    @Nullable
    public final m w0() {
        return this.f28737x;
    }

    @Nullable
    public final m x() {
        return this.f28737x;
    }

    @Nullable
    public final List<String> x0() {
        return this.f28729p;
    }

    @Nullable
    public final Integer y() {
        return this.f28716c;
    }

    @Nullable
    public final Byte y0() {
        return this.f28724k;
    }

    @Nullable
    public final List<String> z() {
        return this.f28717d;
    }

    @Nullable
    public final List<String> z0() {
        return this.f28730q;
    }
}
