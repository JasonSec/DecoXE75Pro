package androidx.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.l;
import androidx.annotation.CallSuper;
import androidx.annotation.IdRes;
import androidx.annotation.MainThread;
import androidx.annotation.NavigationRes;
import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.a1;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import androidx.lifecycle.z0;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import androidx.navigation.Navigator;
import androidx.navigation.s;
import androidx.navigation.w;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.collections.i;
import kotlin.d1;
import kotlin.j0;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000î\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0016\u0018\u0000 þ\u00012\u00020\u0001:\u0006\u0001\u0002\u0001B\u0013\u0012\b\u0010\u0001\u001a\u00030\u0001¢\u0006\u0006\b\u0002\u0010\u0002J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J[\u0010\u0014\u001a\u00020\u0005*\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2#\b\u0002\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00050\u000fH\u0002JI\u0010\u0018\u001a\u00020\u0005*\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00072\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162#\b\u0002\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00050\u000fH\u0002J$\u0010\u001c\u001a\u00020\u00162\b\b\u0001\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0003J*\u0010 \u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002J\u0012\u0010!\u001a\u00020\u00162\b\b\u0001\u0010\u001a\u001a\u00020\u0019H\u0003J\b\u0010\"\u001a\u00020\u0016H\u0002J\b\u0010#\u001a\u00020\u0016H\u0002J\b\u0010$\u001a\u00020\u0016H\u0002J\u0012\u0010'\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010%H\u0003J\u0012\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010)\u001a\u00020(H\u0002J\u0018\u0010,\u001a\u0004\u0018\u00010\b*\u00020\b2\b\b\u0001\u0010\u001a\u001a\u00020\u0019H\u0002J.\u0010/\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\b2\b\u0010.\u001a\u0004\u0018\u00010%2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0003J.\u00101\u001a\u00020\u00162\u0006\u00100\u001a\u00020\u00192\b\u0010.\u001a\u0004\u0018\u00010%2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002J\u001e\u00103\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u000e\u00102\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0002J2\u00106\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u00010%2\u0006\u0010\u0012\u001a\u00020\u00022\u000e\b\u0002\u00105\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0002J\b\u00107\u001a\u00020\u0005H\u0002J\u0019\u00108\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b8\u00109J\u0010\u0010<\u001a\u00020\u00052\u0006\u0010;\u001a\u00020:H\u0016J\u0010\u0010=\u001a\u00020\u00052\u0006\u0010;\u001a\u00020:H\u0016J\b\u0010>\u001a\u00020\u0016H\u0017J\u001a\u0010?\u001a\u00020\u00162\b\b\u0001\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0016H\u0017J\"\u0010@\u001a\u00020\u00162\b\b\u0001\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0017J\"\u0010B\u001a\u00020\u00162\u0006\u0010A\u001a\u00020*2\u0006\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007J%\u0010E\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00022\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050CH\u0000¢\u0006\u0004\bE\u0010FJ\u0010\u0010G\u001a\u00020\u00162\u0006\u0010A\u001a\u00020*H\u0007J\u0012\u0010H\u001a\u00020\u00162\b\b\u0001\u0010\u001a\u001a\u00020\u0019H\u0007J\b\u0010I\u001a\u00020\u0016H\u0017J\u000f\u0010J\u001a\u00020\u0005H\u0000¢\u0006\u0004\bJ\u0010KJ\u0015\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0000¢\u0006\u0004\bL\u0010MJ\u0012\u0010O\u001a\u00020\u00052\b\b\u0001\u0010N\u001a\u00020\u0019H\u0017J\u001c\u0010P\u001a\u00020\u00052\b\b\u0001\u0010N\u001a\u00020\u00192\b\u0010&\u001a\u0004\u0018\u00010%H\u0017J\u001a\u0010S\u001a\u00020\u00052\u0006\u0010R\u001a\u00020Q2\b\u0010&\u001a\u0004\u0018\u00010%H\u0017J\u0012\u0010V\u001a\u00020\u00162\b\u0010U\u001a\u0004\u0018\u00010TH\u0017J\u0014\u0010W\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u001a\u001a\u00020\u0019H\u0007J\u0012\u0010Y\u001a\u0004\u0018\u00010\b2\u0006\u0010X\u001a\u00020*H\u0007J\u0012\u0010[\u001a\u00020\u00052\b\b\u0001\u0010Z\u001a\u00020\u0019H\u0017J\u001c\u0010\\\u001a\u00020\u00052\b\b\u0001\u0010Z\u001a\u00020\u00192\b\u0010.\u001a\u0004\u0018\u00010%H\u0017J&\u0010]\u001a\u00020\u00052\b\b\u0001\u0010Z\u001a\u00020\u00192\b\u0010.\u001a\u0004\u0018\u00010%2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0017J0\u0010^\u001a\u00020\u00052\b\b\u0001\u0010Z\u001a\u00020\u00192\b\u0010.\u001a\u0004\u0018\u00010%2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0017J\u0010\u0010`\u001a\u00020\u00052\u0006\u0010)\u001a\u00020_H\u0017J\u001a\u0010a\u001a\u00020\u00052\u0006\u0010)\u001a\u00020_2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0017J$\u0010b\u001a\u00020\u00052\u0006\u0010)\u001a\u00020_2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0017J\u0010\u0010e\u001a\u00020\u00052\u0006\u0010d\u001a\u00020cH\u0017J\u001a\u0010f\u001a\u00020\u00052\u0006\u0010d\u001a\u00020c2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0017J$\u0010g\u001a\u00020\u00052\u0006\u0010d\u001a\u00020c2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0017J\u0010\u0010j\u001a\u00020\u00052\u0006\u0010i\u001a\u00020hH\u0017J\u001a\u0010k\u001a\u00020\u00052\u0006\u0010i\u001a\u00020h2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0017J\u0018\u0010l\u001a\u00020\u00052\u0006\u0010i\u001a\u00020h2\u0006\u0010\u000e\u001a\u00020\rH\u0017J'\u0010p\u001a\u00020\u00052\u0006\u0010A\u001a\u00020*2\u0017\u0010o\u001a\u0013\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\u00050\u000f¢\u0006\u0002\bnJ(\u0010q\u001a\u00020\u00052\u0006\u0010A\u001a\u00020*2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007J\b\u0010s\u001a\u00020rH\u0016J\n\u0010t\u001a\u0004\u0018\u00010%H\u0017J\u0012\u0010v\u001a\u00020\u00052\b\u0010u\u001a\u0004\u0018\u00010%H\u0017J\u0010\u0010y\u001a\u00020\u00052\u0006\u0010x\u001a\u00020wH\u0017J\u0010\u0010|\u001a\u00020\u00052\u0006\u0010{\u001a\u00020zH\u0017J\u0010\u0010~\u001a\u00020\u00052\u0006\u0010}\u001a\u00020\u0016H\u0017J\u0012\u0010\u0001\u001a\u00020\u00052\u0007\u0010\u0001\u001a\u00020H\u0017J\u0015\u0010\u0001\u001a\u00030\u00012\t\b\u0001\u0010\u0001\u001a\u00020\u0019H\u0016J\u0013\u0010\u0001\u001a\u00020\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u0019H\u0016J\u000f\u0010\u0001\u001a\u00020\u00022\u0006\u0010A\u001a\u00020*R\u001d\u0010\u0001\u001a\u00030\u00018\u0007¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001b\u0010\u0001\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R#\u0010\u0001\u001a\f\u0012\u0005\u0012\u00030\u0001\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010¡\u0001\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b \u0001\u0010`R%\u0010¦\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d8WX\u0004¢\u0006\u0010\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001R$\u0010ª\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t0§\u00018\u0002X\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R)\u0010°\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t0«\u00018\u0006¢\u0006\u0010\n\u0006\b¬\u0001\u0010­\u0001\u001a\u0006\b®\u0001\u0010¯\u0001R$\u0010´\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020±\u00018\u0002X\u0004¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R%\u0010·\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0005\u0012\u00030µ\u00010±\u00018\u0002X\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010³\u0001R&\u0010¹\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010*0±\u00018\u0002X\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010³\u0001R*\u0010»\u0001\u001a\u0015\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0±\u00018\u0002X\u0004¢\u0006\b\n\u0006\bº\u0001\u0010³\u0001R\u001a\u0010½\u0001\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b6\u0010¼\u0001R\u001b\u0010À\u0001\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u001b\u0010Ã\u0001\u001a\u0005\u0018\u00010Á\u00018\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b<\u0010Â\u0001R\u001d\u0010Æ\u0001\u001a\t\u0012\u0004\u0012\u00020:0Ä\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\bH\u0010Å\u0001R)\u0010Í\u0001\u001a\u00030Ç\u00018@@\u0000X\u000e¢\u0006\u0017\n\u0005\bG\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010Ì\u0001R\u0017\u0010Ð\u0001\u001a\u00030Î\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\b!\u0010Ï\u0001R\u0017\u0010Ó\u0001\u001a\u00030Ñ\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\bs\u0010Ò\u0001R\u0017\u0010Ô\u0001\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010`R\u001a\u0010Ø\u0001\u001a\u00030Õ\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R0\u0010Ú\u0001\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\u0012\t\u0012\u00070Ù\u0001R\u00020\u00000±\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\b~\u0010³\u0001R5\u0010Ü\u0001\u001a\u001f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bW\u0010Û\u0001R5\u0010Ý\u0001\u001a\u001f\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b,\u0010Û\u0001R#\u0010Þ\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00160±\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\bY\u0010³\u0001R\u0018\u0010à\u0001\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b+\u0010ß\u0001R\u001e\u0010ã\u0001\u001a\t\u0012\u0004\u0012\u00020\u00020á\u00018\u0002X\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010â\u0001R!\u0010ç\u0001\u001a\u00030\u00018VX\u0002¢\u0006\u0010\n\u0006\b\u0001\u0010ä\u0001\u001a\u0006\bå\u0001\u0010æ\u0001R\u001e\u0010ê\u0001\u001a\t\u0012\u0004\u0012\u00020\u00020è\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010é\u0001R#\u0010ï\u0001\u001a\t\u0012\u0004\u0012\u00020\u00020ë\u00018\u0006¢\u0006\u0010\n\u0006\b\u0001\u0010ì\u0001\u001a\u0006\bí\u0001\u0010î\u0001R\u0017\u0010ò\u0001\u001a\u00020\u00198BX\u0004¢\u0006\b\u001a\u0006\bð\u0001\u0010ñ\u0001R(\u0010R\u001a\u00020Q2\u0006\u0010R\u001a\u00020Q8W@WX\u000e¢\u0006\u0010\u001a\u0006\bó\u0001\u0010ô\u0001\"\u0006\bõ\u0001\u0010ö\u0001R,\u0010÷\u0001\u001a\u00030Õ\u00012\b\u0010÷\u0001\u001a\u00030Õ\u00018V@WX\u000e¢\u0006\u0010\u001a\u0006\bø\u0001\u0010ù\u0001\"\u0006\bú\u0001\u0010û\u0001R\u0019\u0010ý\u0001\u001a\u0004\u0018\u00010\b8VX\u0004¢\u0006\b\u001a\u0006\bß\u0001\u0010ü\u0001R\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00028VX\u0004¢\u0006\b\u001a\u0006\bþ\u0001\u0010ÿ\u0001R\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00028VX\u0004¢\u0006\b\u001a\u0006\b\u0002\u0010ÿ\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/NavController;", "", "Landroidx/navigation/NavBackStackEntry;", "child", "parent", "Lkotlin/d1;", "U", "Landroidx/navigation/Navigator;", "Landroidx/navigation/NavDestination;", "", "entries", "Landroidx/navigation/h0;", "navOptions", "Landroidx/navigation/Navigator$a;", "navigatorExtras", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "backStackEntry", "handler", "o0", "popUpTo", "", "saveState", "z0", "", "destinationId", "inclusive", "A0", "Lkotlin/collections/i;", "Landroidx/navigation/NavBackStackEntryState;", "savedState", "D0", "t", "T0", "U0", "v", "Landroid/os/Bundle;", "startDestinationArgs", "r0", "", "deepLink", "", "B", "z", "node", "args", "f0", "id", "I0", "backStackState", "S", "finalArgs", "restoredEntries", "o", "X0", "V0", "(Landroidx/navigation/NavBackStackEntry;)Landroidx/navigation/NavBackStackEntry;", "Landroidx/navigation/NavController$b;", "listener", "q", "G0", "s0", "t0", "u0", "route", "w0", "Lkotlin/Function0;", "onComplete", "y0", "(Landroidx/navigation/NavBackStackEntry;Lgm/a;)V", "s", "r", "q0", "W0", "()V", "F0", "()Ljava/util/List;", "graphResId", "K0", "L0", "Landroidx/navigation/NavGraph;", "graph", "N0", "Landroid/content/Intent;", "intent", "R", "y", "destinationRoute", "A", "resId", "V", "W", "X", "Y", "Landroid/net/Uri;", "Z", "a0", "b0", "Landroidx/navigation/w;", "request", "c0", "d0", "e0", "Landroidx/navigation/y;", "directions", "g0", "h0", "i0", "Landroidx/navigation/NavOptionsBuilder;", "Lkotlin/ExtensionFunctionType;", "builder", "m0", "l0", "Landroidx/navigation/t;", "u", "J0", "navState", "H0", "Landroidx/lifecycle/x;", "owner", "P0", "Landroidx/activity/OnBackPressedDispatcher;", "dispatcher", "R0", "enabled", "x", "Landroidx/lifecycle/z0;", "viewModelStore", "S0", "navGraphId", "Landroidx/lifecycle/a1;", "P", "D", "E", "Landroid/content/Context;", "a", "Landroid/content/Context;", "F", "()Landroid/content/Context;", "context", "Landroid/app/Activity;", "b", "Landroid/app/Activity;", "activity", "Landroidx/navigation/g0;", "c", "Landroidx/navigation/g0;", "inflater", "d", "Landroidx/navigation/NavGraph;", "_graph", "e", "Landroid/os/Bundle;", "navigatorStateToRestore", "", "Landroid/os/Parcelable;", "f", "[Landroid/os/Parcelable;", "backStackToRestore", "g", "deepLinkHandled", "h", "Lkotlin/collections/i;", "C", "()Lkotlin/collections/i;", "backQueue", "Lkotlinx/coroutines/flow/MutableStateFlow;", "i", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_visibleEntries", "Lkotlinx/coroutines/flow/StateFlow;", "j", "Lkotlinx/coroutines/flow/StateFlow;", "Q", "()Lkotlinx/coroutines/flow/StateFlow;", "visibleEntries", "", "k", "Ljava/util/Map;", "childToParentEntries", "Ljava/util/concurrent/atomic/AtomicInteger;", "l", "parentToChildCount", "m", "backStackMap", "n", "backStackStates", "Landroidx/lifecycle/x;", "lifecycleOwner", "p", "Landroidx/activity/OnBackPressedDispatcher;", "onBackPressedDispatcher", "Landroidx/navigation/s;", "Landroidx/navigation/s;", "viewModel", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onDestinationChangedListeners", "Landroidx/lifecycle/Lifecycle$State;", "Landroidx/lifecycle/Lifecycle$State;", "L", "()Landroidx/lifecycle/Lifecycle$State;", "O0", "(Landroidx/lifecycle/Lifecycle$State;)V", "hostLifecycleState", "Landroidx/lifecycle/w;", "Landroidx/lifecycle/w;", "lifecycleObserver", "Landroidx/activity/l;", "Landroidx/activity/l;", "onBackPressedCallback", "enableOnBackPressedCallback", "Landroidx/navigation/n0;", "w", "Landroidx/navigation/n0;", "_navigatorProvider", "Landroidx/navigation/NavController$NavControllerNavigatorState;", "navigatorState", "Lgm/l;", "addToBackStackHandler", "popFromBackStackHandler", "entrySavedState", "I", "dispatchReentrantCount", "", "Ljava/util/List;", "backStackEntriesToDispatch", "Lkotlin/p;", "M", "()Landroidx/navigation/g0;", "navInflater", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_currentBackStackEntryFlow", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/Flow;", "H", "()Lkotlinx/coroutines/flow/Flow;", "currentBackStackEntryFlow", "J", "()I", "destinationCountOnBackStack", "K", "()Landroidx/navigation/NavGraph;", "M0", "(Landroidx/navigation/NavGraph;)V", "navigatorProvider", "N", "()Landroidx/navigation/n0;", "Q0", "(Landroidx/navigation/n0;)V", "()Landroidx/navigation/NavDestination;", "currentDestination", "G", "()Landroidx/navigation/NavBackStackEntry;", "currentBackStackEntry", "O", "previousBackStackEntry", "<init>", "(Landroid/content/Context;)V", "NavControllerNavigatorState", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
public class NavController {
    @NotNull
    public static final a G = new a((u) null);
    @NotNull
    private static final String H = "NavController";
    @NotNull
    private static final String I = "android-support-nav:controller:navigatorState";
    @NotNull
    private static final String J = "android-support-nav:controller:navigatorState:names";
    @NotNull
    private static final String K = "android-support-nav:controller:backStack";
    @NotNull
    private static final String L = "android-support-nav:controller:backStackDestIds";
    @NotNull
    private static final String M = "android-support-nav:controller:backStackIds";
    @NotNull
    private static final String N = "android-support-nav:controller:backStackStates";
    @NotNull
    private static final String O = "android-support-nav:controller:backStackStates:";
    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final String P = "android-support-nav:controller:deepLinkIds";
    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final String Q = "android-support-nav:controller:deepLinkArgs";
    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final String R = "android-support-nav:controller:deepLinkExtras";
    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final String S = "android-support-nav:controller:deepLinkHandled";
    @NotNull
    public static final String T = "android-support-nav:controller:deepLinkIntent";
    /* access modifiers changed from: private */
    public static boolean U = true;
    /* access modifiers changed from: private */
    @NotNull
    public final Map<NavBackStackEntry, Boolean> A;
    private int B;
    @NotNull
    private final List<NavBackStackEntry> C;
    @NotNull
    private final p D;
    @NotNull
    private final MutableSharedFlow<NavBackStackEntry> E;
    @NotNull
    private final Flow<NavBackStackEntry> F;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f12493a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Activity f12494b;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public g0 f12495c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private NavGraph f12496d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Bundle f12497e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Parcelable[] f12498f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f12499g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final i<NavBackStackEntry> f12500h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final MutableStateFlow<List<NavBackStackEntry>> f12501i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final StateFlow<List<NavBackStackEntry>> f12502j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final Map<NavBackStackEntry, NavBackStackEntry> f12503k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final Map<NavBackStackEntry, AtomicInteger> f12504l;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public final Map<Integer, String> f12505m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final Map<String, i<NavBackStackEntryState>> f12506n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private x f12507o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private OnBackPressedDispatcher f12508p;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    public s f12509q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final CopyOnWriteArrayList<b> f12510r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private Lifecycle.State f12511s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final w f12512t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final l f12513u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f12514v;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    public n0 f12515w;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    public final Map<Navigator<? extends NavDestination>, NavControllerNavigatorState> f12516x;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    public gm.l<? super NavBackStackEntry, d1> f12517y;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: z  reason: collision with root package name */
    public gm.l<? super NavBackStackEntry, d1> f12518z;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u001a\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0002H\u0016R\u001f\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00138\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Landroidx/navigation/NavController$NavControllerNavigatorState;", "Landroidx/navigation/p0;", "Landroidx/navigation/NavBackStackEntry;", "backStackEntry", "Lkotlin/d1;", "i", "m", "Landroidx/navigation/NavDestination;", "destination", "Landroid/os/Bundle;", "arguments", "a", "popUpTo", "", "saveState", "g", "h", "entry", "e", "Landroidx/navigation/Navigator;", "Landroidx/navigation/Navigator;", "n", "()Landroidx/navigation/Navigator;", "navigator", "<init>", "(Landroidx/navigation/NavController;Landroidx/navigation/Navigator;)V", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
    private final class NavControllerNavigatorState extends p0 {
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        private final Navigator<? extends NavDestination> f12519g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ NavController f12520h;

        public NavControllerNavigatorState(@NotNull NavController navController, Navigator<? extends NavDestination> navigator) {
            f0.p(navigator, "navigator");
            this.f12520h = navController;
            this.f12519g = navigator;
        }

        @NotNull
        public NavBackStackEntry a(@NotNull NavDestination navDestination, @Nullable Bundle bundle) {
            f0.p(navDestination, RtspHeaders.Values.DESTINATION);
            return NavBackStackEntry.a.b(NavBackStackEntry.f12473n, this.f12520h.F(), navDestination, bundle, this.f12520h.L(), this.f12520h.f12509q, (String) null, (Bundle) null, 96, (Object) null);
        }

        public void e(@NotNull NavBackStackEntry navBackStackEntry) {
            s j10;
            f0.p(navBackStackEntry, "entry");
            boolean g10 = f0.g(this.f12520h.A.get(navBackStackEntry), Boolean.TRUE);
            super.e(navBackStackEntry);
            this.f12520h.A.remove(navBackStackEntry);
            if (!this.f12520h.C().contains(navBackStackEntry)) {
                this.f12520h.V0(navBackStackEntry);
                if (navBackStackEntry.getLifecycle().b().isAtLeast(Lifecycle.State.CREATED)) {
                    navBackStackEntry.m(Lifecycle.State.DESTROYED);
                }
                i<NavBackStackEntry> C = this.f12520h.C();
                boolean z10 = true;
                if (!(C instanceof Collection) || !C.isEmpty()) {
                    Iterator<T> it2 = C.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (f0.g(((NavBackStackEntry) it2.next()).g(), navBackStackEntry.g())) {
                                z10 = false;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                if (z10 && !g10 && (j10 = this.f12520h.f12509q) != null) {
                    j10.c(navBackStackEntry.g());
                }
            } else if (d()) {
                return;
            }
            this.f12520h.W0();
            this.f12520h.f12501i.tryEmit(this.f12520h.F0());
        }

        public void g(@NotNull NavBackStackEntry navBackStackEntry, boolean z10) {
            f0.p(navBackStackEntry, "popUpTo");
            Navigator f10 = this.f12520h.f12515w.f(navBackStackEntry.f().G());
            if (f0.g(f10, this.f12519g)) {
                gm.l i10 = this.f12520h.f12518z;
                if (i10 != null) {
                    i10.invoke(navBackStackEntry);
                    super.g(navBackStackEntry, z10);
                    return;
                }
                this.f12520h.y0(navBackStackEntry, new NavController$NavControllerNavigatorState$pop$1(this, navBackStackEntry, z10));
                return;
            }
            Object obj = this.f12520h.f12516x.get(f10);
            f0.m(obj);
            ((NavControllerNavigatorState) obj).g(navBackStackEntry, z10);
        }

        public void h(@NotNull NavBackStackEntry navBackStackEntry, boolean z10) {
            f0.p(navBackStackEntry, "popUpTo");
            super.h(navBackStackEntry, z10);
            this.f12520h.A.put(navBackStackEntry, Boolean.valueOf(z10));
        }

        public void i(@NotNull NavBackStackEntry navBackStackEntry) {
            f0.p(navBackStackEntry, "backStackEntry");
            Navigator f10 = this.f12520h.f12515w.f(navBackStackEntry.f().G());
            if (f0.g(f10, this.f12519g)) {
                gm.l c10 = this.f12520h.f12517y;
                if (c10 != null) {
                    c10.invoke(navBackStackEntry);
                    m(navBackStackEntry);
                    return;
                }
                Log.i(NavController.H, "Ignoring add of destination " + navBackStackEntry.f() + " outside of the call to navigate(). ");
                return;
            }
            Object obj = this.f12520h.f12516x.get(f10);
            if (obj != null) {
                ((NavControllerNavigatorState) obj).i(navBackStackEntry);
                return;
            }
            throw new IllegalStateException(("NavigatorBackStack for " + navBackStackEntry.f().G() + " should already be created").toString());
        }

        public final void m(@NotNull NavBackStackEntry navBackStackEntry) {
            f0.p(navBackStackEntry, "backStackEntry");
            super.i(navBackStackEntry);
        }

        @NotNull
        public final Navigator<? extends NavDestination> n() {
            return this.f12519g;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\bR\u001a\u0010\u000e\u001a\u00020\u00068\u0006XT¢\u0006\f\n\u0004\b\u000e\u0010\b\u0012\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\bR\u0014\u0010\u0012\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\bR\u0014\u0010\u0013\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0013\u0010\bR\u0014\u0010\u0014\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\bR\u0014\u0010\u0015\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\bR\u0014\u0010\u0016\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0016\u0010\bR\u0016\u0010\u0017\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/navigation/NavController$a;", "", "", "saveState", "Lkotlin/d1;", "a", "", "KEY_BACK_STACK", "Ljava/lang/String;", "KEY_BACK_STACK_DEST_IDS", "KEY_BACK_STACK_IDS", "KEY_BACK_STACK_STATES_IDS", "KEY_BACK_STACK_STATES_PREFIX", "KEY_DEEP_LINK_ARGS", "KEY_DEEP_LINK_EXTRAS", "getKEY_DEEP_LINK_EXTRAS$annotations", "()V", "KEY_DEEP_LINK_HANDLED", "KEY_DEEP_LINK_IDS", "KEY_DEEP_LINK_INTENT", "KEY_NAVIGATOR_STATE", "KEY_NAVIGATOR_STATE_NAMES", "TAG", "deepLinkSaveState", "Z", "<init>", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public static /* synthetic */ void b() {
        }

        @JvmStatic
        @NavDeepLinkSaveStateControl
        public final void a(boolean z10) {
            NavController.U = z10;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¨\u0006\n"}, d2 = {"Landroidx/navigation/NavController$b;", "", "Landroidx/navigation/NavController;", "controller", "Landroidx/navigation/NavDestination;", "destination", "Landroid/os/Bundle;", "arguments", "Lkotlin/d1;", "a", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
    public interface b {
        void a(@NotNull NavController navController, @NotNull NavDestination navDestination, @Nullable Bundle bundle);
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"androidx/navigation/NavController$c", "Landroidx/activity/l;", "Lkotlin/d1;", "e", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
    public static final class c extends l {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ NavController f12522d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(NavController navController) {
            super(false);
            this.f12522d = navController;
        }

        public void e() {
            this.f12522d.s0();
        }
    }

    public NavController(@NotNull Context context) {
        Object obj;
        f0.p(context, "context");
        this.f12493a = context;
        Iterator it2 = SequencesKt__SequencesKt.n(context, NavController$activity$1.f12521a).iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (((Context) obj) instanceof Activity) {
                break;
            }
        }
        this.f12494b = (Activity) obj;
        this.f12500h = new i<>();
        MutableStateFlow<List<NavBackStackEntry>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.F());
        this.f12501i = MutableStateFlow;
        this.f12502j = FlowKt.asStateFlow(MutableStateFlow);
        this.f12503k = new LinkedHashMap();
        this.f12504l = new LinkedHashMap();
        this.f12505m = new LinkedHashMap();
        this.f12506n = new LinkedHashMap();
        this.f12510r = new CopyOnWriteArrayList<>();
        this.f12511s = Lifecycle.State.INITIALIZED;
        this.f12512t = new q(this);
        this.f12513u = new c(this);
        this.f12514v = true;
        this.f12515w = new n0();
        this.f12516x = new LinkedHashMap();
        this.A = new LinkedHashMap();
        n0 n0Var = this.f12515w;
        n0Var.b(new c0(n0Var));
        this.f12515w.b(new ActivityNavigator(this.f12493a));
        this.C = new ArrayList();
        this.D = r.a(new NavController$navInflater$2(this));
        MutableSharedFlow<NavBackStackEntry> MutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2, (Object) null);
        this.E = MutableSharedFlow$default;
        this.F = FlowKt.asSharedFlow(MutableSharedFlow$default);
    }

    @MainThread
    private final boolean A0(@IdRes int i10, boolean z10, boolean z11) {
        NavDestination navDestination;
        int i11 = i10;
        boolean z12 = z11;
        if (C().isEmpty()) {
            return false;
        }
        ArrayList<Navigator> arrayList = new ArrayList<>();
        Iterator it2 = CollectionsKt___CollectionsKt.S4(C()).iterator();
        while (true) {
            if (!it2.hasNext()) {
                navDestination = null;
                break;
            }
            NavDestination f10 = ((NavBackStackEntry) it2.next()).f();
            Navigator f11 = this.f12515w.f(f10.G());
            if (z10 || f10.w() != i11) {
                arrayList.add(f11);
            }
            if (f10.w() == i11) {
                navDestination = f10;
                break;
            }
        }
        if (navDestination == null) {
            String b10 = NavDestination.f12551j.b(this.f12493a, i11);
            Log.i(H, "Ignoring popBackStack to destination " + b10 + " as it was not found on the current back stack");
            return false;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        i iVar = new i();
        for (Navigator z02 : arrayList) {
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            NavController$popBackStackInternal$2 navController$popBackStackInternal$2 = r0;
            NavController$popBackStackInternal$2 navController$popBackStackInternal$22 = new NavController$popBackStackInternal$2(booleanRef2, booleanRef, this, z11, iVar);
            z0(z02, C().t(), z12, navController$popBackStackInternal$2);
            if (!booleanRef2.element) {
                break;
            }
        }
        if (z12) {
            if (!z10) {
                for (NavDestination w10 : SequencesKt___SequencesKt.Z2(SequencesKt__SequencesKt.n(navDestination, NavController$popBackStackInternal$3.f12527a), new NavController$popBackStackInternal$4(this))) {
                    Map<Integer, String> map = this.f12505m;
                    Integer valueOf = Integer.valueOf(w10.w());
                    NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) iVar.m();
                    map.put(valueOf, navBackStackEntryState != null ? navBackStackEntryState.d() : null);
                }
            }
            if (!iVar.isEmpty()) {
                NavBackStackEntryState navBackStackEntryState2 = (NavBackStackEntryState) iVar.k();
                for (NavDestination w11 : SequencesKt___SequencesKt.Z2(SequencesKt__SequencesKt.n(y(navBackStackEntryState2.c()), NavController$popBackStackInternal$6.f12528a), new NavController$popBackStackInternal$7(this))) {
                    this.f12505m.put(Integer.valueOf(w11.w()), navBackStackEntryState2.d());
                }
                this.f12506n.put(navBackStackEntryState2.d(), iVar);
            }
        }
        X0();
        return booleanRef.element;
    }

    private final String B(int[] iArr) {
        NavGraph navGraph;
        NavGraph navGraph2 = this.f12496d;
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            NavDestination navDestination = null;
            if (i10 >= length) {
                return null;
            }
            int i11 = iArr[i10];
            if (i10 == 0) {
                NavGraph navGraph3 = this.f12496d;
                f0.m(navGraph3);
                if (navGraph3.w() == i11) {
                    navDestination = this.f12496d;
                }
            } else {
                f0.m(navGraph2);
                navDestination = navGraph2.j0(i11);
            }
            if (navDestination == null) {
                return NavDestination.f12551j.b(this.f12493a, i11);
            }
            if (i10 != iArr.length - 1 && (navDestination instanceof NavGraph)) {
                while (true) {
                    navGraph = (NavGraph) navDestination;
                    f0.m(navGraph);
                    if (!(navGraph.j0(navGraph.r0()) instanceof NavGraph)) {
                        break;
                    }
                    navDestination = navGraph.j0(navGraph.r0());
                }
                navGraph2 = navGraph;
            }
            i10++;
        }
    }

    static /* synthetic */ void B0(NavController navController, Navigator navigator, NavBackStackEntry navBackStackEntry, boolean z10, gm.l lVar, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 4) != 0) {
                lVar = NavController$popBackStackInternal$1.f12526a;
            }
            navController.z0(navigator, navBackStackEntry, z10, lVar);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStackInternal");
    }

    static /* synthetic */ boolean C0(NavController navController, int i10, boolean z10, boolean z11, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 4) != 0) {
                z11 = false;
            }
            return navController.A0(i10, z10, z11);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStackInternal");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0039, code lost:
        r4 = (r4 = r4.c()).getValue();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void D0(androidx.navigation.NavBackStackEntry r4, boolean r5, kotlin.collections.i<androidx.navigation.NavBackStackEntryState> r6) {
        /*
            r3 = this;
            kotlin.collections.i r0 = r3.C()
            java.lang.Object r0 = r0.t()
            androidx.navigation.NavBackStackEntry r0 = (androidx.navigation.NavBackStackEntry) r0
            boolean r1 = kotlin.jvm.internal.f0.g(r0, r4)
            if (r1 == 0) goto L_0x0091
            kotlin.collections.i r4 = r3.C()
            r4.removeLast()
            androidx.navigation.n0 r4 = r3.N()
            androidx.navigation.NavDestination r1 = r0.f()
            java.lang.String r1 = r1.G()
            androidx.navigation.Navigator r4 = r4.f(r1)
            java.util.Map<androidx.navigation.Navigator<? extends androidx.navigation.NavDestination>, androidx.navigation.NavController$NavControllerNavigatorState> r1 = r3.f12516x
            java.lang.Object r4 = r1.get(r4)
            androidx.navigation.NavController$NavControllerNavigatorState r4 = (androidx.navigation.NavController.NavControllerNavigatorState) r4
            r1 = 1
            r2 = 0
            if (r4 == 0) goto L_0x0049
            kotlinx.coroutines.flow.StateFlow r4 = r4.c()
            if (r4 == 0) goto L_0x0049
            java.lang.Object r4 = r4.getValue()
            java.util.Set r4 = (java.util.Set) r4
            if (r4 == 0) goto L_0x0049
            boolean r4 = r4.contains(r0)
            if (r4 != r1) goto L_0x0049
            r4 = r1
            goto L_0x004a
        L_0x0049:
            r4 = r2
        L_0x004a:
            if (r4 != 0) goto L_0x0056
            java.util.Map<androidx.navigation.NavBackStackEntry, java.util.concurrent.atomic.AtomicInteger> r4 = r3.f12504l
            boolean r4 = r4.containsKey(r0)
            if (r4 == 0) goto L_0x0055
            goto L_0x0056
        L_0x0055:
            r1 = r2
        L_0x0056:
            androidx.lifecycle.Lifecycle r4 = r0.getLifecycle()
            androidx.lifecycle.Lifecycle$State r4 = r4.b()
            androidx.lifecycle.Lifecycle$State r2 = androidx.lifecycle.Lifecycle.State.CREATED
            boolean r4 = r4.isAtLeast(r2)
            if (r4 == 0) goto L_0x0081
            if (r5 == 0) goto L_0x0073
            r0.m(r2)
            androidx.navigation.NavBackStackEntryState r4 = new androidx.navigation.NavBackStackEntryState
            r4.<init>((androidx.navigation.NavBackStackEntry) r0)
            r6.addFirst(r4)
        L_0x0073:
            if (r1 != 0) goto L_0x007e
            androidx.lifecycle.Lifecycle$State r4 = androidx.lifecycle.Lifecycle.State.DESTROYED
            r0.m(r4)
            r3.V0(r0)
            goto L_0x0081
        L_0x007e:
            r0.m(r2)
        L_0x0081:
            if (r5 != 0) goto L_0x0090
            if (r1 != 0) goto L_0x0090
            androidx.navigation.s r4 = r3.f12509q
            if (r4 == 0) goto L_0x0090
            java.lang.String r5 = r0.g()
            r4.c(r5)
        L_0x0090:
            return
        L_0x0091:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Attempted to pop "
            r5.append(r6)
            androidx.navigation.NavDestination r4 = r4.f()
            r5.append(r4)
            java.lang.String r4 = ", which is not the top of the back stack ("
            r5.append(r4)
            androidx.navigation.NavDestination r4 = r0.f()
            r5.append(r4)
            r4 = 41
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.D0(androidx.navigation.NavBackStackEntry, boolean, kotlin.collections.i):void");
    }

    static /* synthetic */ void E0(NavController navController, NavBackStackEntry navBackStackEntry, boolean z10, i iVar, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            if ((i10 & 4) != 0) {
                iVar = new i();
            }
            navController.D0(navBackStackEntry, z10, iVar);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popEntryFromBackStack");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0084, code lost:
        r5 = (r5 = (androidx.navigation.NavBackStackEntry) kotlin.collections.CollectionsKt___CollectionsKt.k3(r4)).f();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean I0(int r12, android.os.Bundle r13, androidx.navigation.h0 r14, androidx.navigation.Navigator.a r15) {
        /*
            r11 = this;
            java.util.Map<java.lang.Integer, java.lang.String> r0 = r11.f12505m
            java.lang.Integer r1 = java.lang.Integer.valueOf(r12)
            boolean r0 = r0.containsKey(r1)
            r1 = 0
            if (r0 != 0) goto L_0x000e
            return r1
        L_0x000e:
            java.util.Map<java.lang.Integer, java.lang.String> r0 = r11.f12505m
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Object r12 = r0.get(r12)
            java.lang.String r12 = (java.lang.String) r12
            java.util.Map<java.lang.Integer, java.lang.String> r0 = r11.f12505m
            java.util.Collection r0 = r0.values()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            androidx.navigation.NavController$restoreStateInternal$1 r2 = new androidx.navigation.NavController$restoreStateInternal$1
            r2.<init>(r12)
            boolean unused = kotlin.collections.z.D0(r0, r2)
            java.util.Map<java.lang.String, kotlin.collections.i<androidx.navigation.NavBackStackEntryState>> r0 = r11.f12506n
            java.util.Map r0 = kotlin.jvm.internal.t0.k(r0)
            java.lang.Object r12 = r0.remove(r12)
            kotlin.collections.i r12 = (kotlin.collections.i) r12
            java.util.List r12 = r11.S(r12)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2 = r12
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x004b:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0064
            java.lang.Object r4 = r2.next()
            r5 = r4
            androidx.navigation.NavBackStackEntry r5 = (androidx.navigation.NavBackStackEntry) r5
            androidx.navigation.NavDestination r5 = r5.f()
            boolean r5 = r5 instanceof androidx.navigation.NavGraph
            if (r5 != 0) goto L_0x004b
            r3.add(r4)
            goto L_0x004b
        L_0x0064:
            java.util.Iterator r2 = r3.iterator()
        L_0x0068:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x00b1
            java.lang.Object r3 = r2.next()
            androidx.navigation.NavBackStackEntry r3 = (androidx.navigation.NavBackStackEntry) r3
            java.lang.Object r4 = kotlin.collections.CollectionsKt___CollectionsKt.q3(r0)
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L_0x008f
            java.lang.Object r5 = kotlin.collections.CollectionsKt___CollectionsKt.k3(r4)
            androidx.navigation.NavBackStackEntry r5 = (androidx.navigation.NavBackStackEntry) r5
            if (r5 == 0) goto L_0x008f
            androidx.navigation.NavDestination r5 = r5.f()
            if (r5 == 0) goto L_0x008f
            java.lang.String r5 = r5.G()
            goto L_0x0090
        L_0x008f:
            r5 = 0
        L_0x0090:
            androidx.navigation.NavDestination r6 = r3.f()
            java.lang.String r6 = r6.G()
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r6)
            if (r5 == 0) goto L_0x00a4
            java.util.Collection r4 = (java.util.Collection) r4
            r4.add(r3)
            goto L_0x0068
        L_0x00a4:
            r4 = 1
            androidx.navigation.NavBackStackEntry[] r4 = new androidx.navigation.NavBackStackEntry[r4]
            r4[r1] = r3
            java.util.List r3 = kotlin.collections.CollectionsKt__CollectionsKt.Q(r4)
            r0.add(r3)
            goto L_0x0068
        L_0x00b1:
            kotlin.jvm.internal.Ref$BooleanRef r1 = new kotlin.jvm.internal.Ref$BooleanRef
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x00ba:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x00f4
            java.lang.Object r2 = r0.next()
            r8 = r2
            java.util.List r8 = (java.util.List) r8
            androidx.navigation.n0 r2 = r11.f12515w
            java.lang.Object r3 = kotlin.collections.CollectionsKt___CollectionsKt.w2(r8)
            androidx.navigation.NavBackStackEntry r3 = (androidx.navigation.NavBackStackEntry) r3
            androidx.navigation.NavDestination r3 = r3.f()
            java.lang.String r3 = r3.G()
            androidx.navigation.Navigator r9 = r2.f(r3)
            kotlin.jvm.internal.Ref$IntRef r5 = new kotlin.jvm.internal.Ref$IntRef
            r5.<init>()
            androidx.navigation.NavController$restoreStateInternal$4 r10 = new androidx.navigation.NavController$restoreStateInternal$4
            r2 = r10
            r3 = r1
            r4 = r12
            r6 = r11
            r7 = r13
            r2.<init>(r3, r4, r5, r6, r7)
            r3 = r11
            r4 = r9
            r5 = r8
            r6 = r14
            r7 = r15
            r8 = r10
            r3.o0(r4, r5, r6, r7, r8)
            goto L_0x00ba
        L_0x00f4:
            boolean r12 = r1.element
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.I0(int, android.os.Bundle, androidx.navigation.h0, androidx.navigation.Navigator$a):boolean");
    }

    private final int J() {
        i<NavBackStackEntry> C2 = C();
        int i10 = 0;
        if (!(C2 instanceof Collection) || !C2.isEmpty()) {
            for (NavBackStackEntry f10 : C2) {
                if ((!(f10.f() instanceof NavGraph)) && (i10 = i10 + 1) < 0) {
                    CollectionsKt__CollectionsKt.W();
                }
            }
        }
        return i10;
    }

    private final List<NavBackStackEntry> S(i<NavBackStackEntryState> iVar) {
        NavDestination navDestination;
        ArrayList arrayList = new ArrayList();
        NavBackStackEntry u10 = C().u();
        if (u10 == null || (navDestination = u10.f()) == null) {
            navDestination = K();
        }
        if (iVar != null) {
            for (NavBackStackEntryState navBackStackEntryState : iVar) {
                NavDestination z10 = z(navDestination, navBackStackEntryState.c());
                if (z10 != null) {
                    arrayList.add(navBackStackEntryState.i(this.f12493a, z10, L(), this.f12509q));
                    navDestination = z10;
                } else {
                    String b10 = NavDestination.f12551j.b(this.f12493a, navBackStackEntryState.c());
                    throw new IllegalStateException(("Restore State failed: destination " + b10 + " cannot be found from the current destination " + navDestination).toString());
                }
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final void T(NavController navController, x xVar, Lifecycle.Event event) {
        f0.p(navController, "this$0");
        f0.p(xVar, "<anonymous parameter 0>");
        f0.p(event, NotificationCompat.f8192u0);
        Lifecycle.State targetState = event.getTargetState();
        f0.o(targetState, "event.targetState");
        navController.f12511s = targetState;
        if (navController.f12496d != null) {
            Iterator<NavBackStackEntry> it2 = navController.C().iterator();
            while (it2.hasNext()) {
                it2.next().j(event);
            }
        }
    }

    private final boolean T0() {
        int i10 = 0;
        if (!this.f12499g) {
            return false;
        }
        Activity activity = this.f12494b;
        f0.m(activity);
        Intent intent = activity.getIntent();
        Bundle extras = intent.getExtras();
        f0.m(extras);
        int[] intArray = extras.getIntArray(P);
        f0.m(intArray);
        List sz = ArraysKt___ArraysKt.sz(intArray);
        ArrayList parcelableArrayList = extras.getParcelableArrayList(Q);
        int intValue = ((Number) z.L0(sz)).intValue();
        if (parcelableArrayList != null) {
            Bundle bundle = (Bundle) z.L0(parcelableArrayList);
        }
        if (sz.isEmpty()) {
            return false;
        }
        NavDestination z10 = z(K(), intValue);
        if (z10 instanceof NavGraph) {
            intValue = NavGraph.f12568p.a((NavGraph) z10).w();
        }
        NavDestination I2 = I();
        if (!(I2 != null && intValue == I2.w())) {
            return false;
        }
        t u10 = u();
        Bundle b10 = androidx.core.os.c.b(j0.a(T, intent));
        Bundle bundle2 = extras.getBundle(R);
        if (bundle2 != null) {
            b10.putAll(bundle2);
        }
        u10.k(b10);
        for (Object next : sz) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt__CollectionsKt.X();
            }
            u10.b(((Number) next).intValue(), parcelableArrayList != null ? (Bundle) parcelableArrayList.get(i10) : null);
            i10 = i11;
        }
        u10.h().v();
        Activity activity2 = this.f12494b;
        if (activity2 != null) {
            activity2.finish();
        }
        return true;
    }

    private final void U(NavBackStackEntry navBackStackEntry, NavBackStackEntry navBackStackEntry2) {
        this.f12503k.put(navBackStackEntry, navBackStackEntry2);
        if (this.f12504l.get(navBackStackEntry2) == null) {
            this.f12504l.put(navBackStackEntry2, new AtomicInteger(0));
        }
        AtomicInteger atomicInteger = this.f12504l.get(navBackStackEntry2);
        f0.m(atomicInteger);
        atomicInteger.incrementAndGet();
    }

    private final boolean U0() {
        int w10;
        NavGraph H2;
        int r02;
        NavDestination I2 = I();
        f0.m(I2);
        NavGraph navGraph = I2;
        do {
            w10 = navGraph.w();
            H2 = navGraph.H();
            if (H2 == null) {
                return false;
            }
            r02 = H2.r0();
            navGraph = H2;
        } while (r02 == w10);
        Bundle bundle = new Bundle();
        Activity activity = this.f12494b;
        if (activity != null) {
            f0.m(activity);
            if (activity.getIntent() != null) {
                Activity activity2 = this.f12494b;
                f0.m(activity2);
                if (activity2.getIntent().getData() != null) {
                    Activity activity3 = this.f12494b;
                    f0.m(activity3);
                    bundle.putParcelable(T, activity3.getIntent());
                    NavGraph navGraph2 = this.f12496d;
                    f0.m(navGraph2);
                    Activity activity4 = this.f12494b;
                    f0.m(activity4);
                    Intent intent = activity4.getIntent();
                    f0.o(intent, "activity!!.intent");
                    NavDestination.a Q2 = navGraph2.Q(new w(intent));
                    if (Q2 != null) {
                        bundle.putAll(Q2.c().k(Q2.e()));
                    }
                }
            }
        }
        t.r(new t(this), H2.w(), (Bundle) null, 2, (Object) null).k(bundle).h().v();
        Activity activity5 = this.f12494b;
        if (activity5 == null) {
            return true;
        }
        activity5.finish();
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000b, code lost:
        if (J() > 1) goto L_0x000f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void X0() {
        /*
            r3 = this;
            androidx.activity.l r0 = r3.f12513u
            boolean r1 = r3.f12514v
            if (r1 == 0) goto L_0x000e
            int r1 = r3.J()
            r2 = 1
            if (r1 <= r2) goto L_0x000e
            goto L_0x000f
        L_0x000e:
            r2 = 0
        L_0x000f:
            r0.i(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.X0():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x011d A[LOOP:1: B:42:0x0117->B:44:0x011d, LOOP_END] */
    @androidx.annotation.MainThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void f0(androidx.navigation.NavDestination r21, android.os.Bundle r22, androidx.navigation.h0 r23, androidx.navigation.Navigator.a r24) {
        /*
            r20 = this;
            r6 = r20
            r3 = r23
            java.util.Map<androidx.navigation.Navigator<? extends androidx.navigation.NavDestination>, androidx.navigation.NavController$NavControllerNavigatorState> r0 = r6.f12516x
            java.util.Collection r0 = r0.values()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0010:
            boolean r1 = r0.hasNext()
            r2 = 1
            if (r1 == 0) goto L_0x0021
            java.lang.Object r1 = r0.next()
            androidx.navigation.NavController$NavControllerNavigatorState r1 = (androidx.navigation.NavController.NavControllerNavigatorState) r1
            r1.k(r2)
            goto L_0x0010
        L_0x0021:
            kotlin.jvm.internal.Ref$BooleanRef r7 = new kotlin.jvm.internal.Ref$BooleanRef
            r7.<init>()
            r8 = 0
            if (r3 == 0) goto L_0x0042
            int r0 = r23.f()
            r1 = -1
            if (r0 == r1) goto L_0x0042
            int r0 = r23.f()
            boolean r1 = r23.h()
            boolean r4 = r23.j()
            boolean r0 = r6.A0(r0, r1, r4)
            r9 = r0
            goto L_0x0043
        L_0x0042:
            r9 = r8
        L_0x0043:
            android.os.Bundle r0 = r21.k(r22)
            if (r3 == 0) goto L_0x0051
            boolean r1 = r23.k()
            if (r1 != r2) goto L_0x0051
            r1 = r2
            goto L_0x0052
        L_0x0051:
            r1 = r8
        L_0x0052:
            if (r1 == 0) goto L_0x0072
            java.util.Map<java.lang.Integer, java.lang.String> r1 = r6.f12505m
            int r4 = r21.w()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            boolean r1 = r1.containsKey(r4)
            if (r1 == 0) goto L_0x0072
            int r1 = r21.w()
            r4 = r24
            boolean r0 = r6.I0(r1, r0, r3, r4)
            r7.element = r0
            goto L_0x0107
        L_0x0072:
            r4 = r24
            androidx.navigation.NavBackStackEntry r1 = r20.G()
            androidx.navigation.n0 r5 = r6.f12515w
            java.lang.String r10 = r21.G()
            androidx.navigation.Navigator r5 = r5.f(r10)
            if (r3 == 0) goto L_0x008c
            boolean r10 = r23.i()
            if (r10 != r2) goto L_0x008c
            r10 = r2
            goto L_0x008d
        L_0x008c:
            r10 = r8
        L_0x008d:
            if (r10 == 0) goto L_0x00d8
            if (r1 == 0) goto L_0x00a3
            androidx.navigation.NavDestination r10 = r1.f()
            if (r10 == 0) goto L_0x00a3
            int r11 = r21.w()
            int r10 = r10.w()
            if (r11 != r10) goto L_0x00a3
            r10 = r2
            goto L_0x00a4
        L_0x00a3:
            r10 = r8
        L_0x00a4:
            if (r10 == 0) goto L_0x00d8
            kotlin.collections.i r3 = r20.C()
            java.lang.Object r3 = r3.removeLast()
            androidx.navigation.NavBackStackEntry r3 = (androidx.navigation.NavBackStackEntry) r3
            r6.V0(r3)
            androidx.navigation.NavBackStackEntry r3 = new androidx.navigation.NavBackStackEntry
            r3.<init>(r1, r0)
            kotlin.collections.i r0 = r20.C()
            r0.addLast(r3)
            androidx.navigation.NavDestination r0 = r3.f()
            androidx.navigation.NavGraph r0 = r0.H()
            if (r0 == 0) goto L_0x00d4
            int r0 = r0.w()
            androidx.navigation.NavBackStackEntry r0 = r6.D(r0)
            r6.U(r3, r0)
        L_0x00d4:
            r5.g(r3)
            goto L_0x0108
        L_0x00d8:
            androidx.navigation.NavBackStackEntry$a r10 = androidx.navigation.NavBackStackEntry.f12473n
            android.content.Context r11 = r6.f12493a
            androidx.lifecycle.Lifecycle$State r14 = r20.L()
            androidx.navigation.s r15 = r6.f12509q
            r16 = 0
            r17 = 0
            r18 = 96
            r19 = 0
            r12 = r21
            r13 = r0
            androidx.navigation.NavBackStackEntry r1 = androidx.navigation.NavBackStackEntry.a.b(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            java.util.List r2 = kotlin.collections.u.l(r1)
            androidx.navigation.NavController$navigate$4 r10 = new androidx.navigation.NavController$navigate$4
            r1 = r21
            r10.<init>(r7, r6, r1, r0)
            r0 = r20
            r1 = r5
            r3 = r23
            r4 = r24
            r5 = r10
            r0.o0(r1, r2, r3, r4, r5)
        L_0x0107:
            r2 = r8
        L_0x0108:
            r20.X0()
            java.util.Map<androidx.navigation.Navigator<? extends androidx.navigation.NavDestination>, androidx.navigation.NavController$NavControllerNavigatorState> r0 = r6.f12516x
            java.util.Collection r0 = r0.values()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0117:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0127
            java.lang.Object r1 = r0.next()
            androidx.navigation.NavController$NavControllerNavigatorState r1 = (androidx.navigation.NavController.NavControllerNavigatorState) r1
            r1.k(r8)
            goto L_0x0117
        L_0x0127:
            if (r9 != 0) goto L_0x0134
            boolean r0 = r7.element
            if (r0 != 0) goto L_0x0134
            if (r2 == 0) goto L_0x0130
            goto L_0x0134
        L_0x0130:
            r20.W0()
            goto L_0x0137
        L_0x0134:
            r20.v()
        L_0x0137:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.f0(androidx.navigation.NavDestination, android.os.Bundle, androidx.navigation.h0, androidx.navigation.Navigator$a):void");
    }

    public static /* synthetic */ void n0(NavController navController, String str, h0 h0Var, Navigator.a aVar, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                h0Var = null;
            }
            if ((i10 & 4) != 0) {
                aVar = null;
            }
            navController.l0(str, h0Var, aVar);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigate");
    }

    /* access modifiers changed from: private */
    public final void o(NavDestination navDestination, Bundle bundle, NavBackStackEntry navBackStackEntry, List<NavBackStackEntry> list) {
        NavDestination navDestination2;
        Bundle bundle2;
        List<NavBackStackEntry> list2;
        i<NavBackStackEntry> iVar;
        NavBackStackEntry navBackStackEntry2;
        NavBackStackEntry navBackStackEntry3;
        NavGraph navGraph;
        NavBackStackEntry navBackStackEntry4;
        Bundle bundle3;
        List<NavBackStackEntry> list3;
        NavDestination navDestination3 = navDestination;
        Bundle bundle4 = bundle;
        NavBackStackEntry navBackStackEntry5 = navBackStackEntry;
        List<NavBackStackEntry> list4 = list;
        NavDestination f10 = navBackStackEntry.f();
        if (!(f10 instanceof g)) {
            while (!C().isEmpty() && (C().t().f() instanceof g)) {
                if (!C0(this, C().t().f().w(), true, false, 4, (Object) null)) {
                    break;
                }
            }
        }
        i iVar2 = new i();
        NavBackStackEntry navBackStackEntry6 = null;
        if (navDestination3 instanceof NavGraph) {
            NavGraph navGraph2 = f10;
            while (true) {
                f0.m(navGraph2);
                NavGraph H2 = navGraph2.H();
                if (H2 != null) {
                    ListIterator<NavBackStackEntry> listIterator = list4.listIterator(list.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            navBackStackEntry4 = null;
                            break;
                        }
                        navBackStackEntry4 = listIterator.previous();
                        if (f0.g(navBackStackEntry4.f(), H2)) {
                            break;
                        }
                    }
                    NavBackStackEntry navBackStackEntry7 = navBackStackEntry4;
                    if (navBackStackEntry7 == null) {
                        navDestination2 = f10;
                        list3 = list4;
                        bundle3 = bundle4;
                        navBackStackEntry2 = navBackStackEntry5;
                        navBackStackEntry7 = NavBackStackEntry.a.b(NavBackStackEntry.f12473n, this.f12493a, H2, bundle, L(), this.f12509q, (String) null, (Bundle) null, 96, (Object) null);
                    } else {
                        navDestination2 = f10;
                        list3 = list4;
                        navBackStackEntry2 = navBackStackEntry5;
                        bundle3 = bundle4;
                    }
                    iVar2.addFirst(navBackStackEntry7);
                    if (!(!C().isEmpty()) || C().t().f() != H2) {
                        list2 = list3;
                        bundle2 = bundle3;
                        navGraph = H2;
                        iVar = iVar2;
                    } else {
                        list2 = list3;
                        bundle2 = bundle3;
                        navGraph = H2;
                        iVar = iVar2;
                        E0(this, C().t(), false, (i) null, 6, (Object) null);
                    }
                } else {
                    navGraph = H2;
                    iVar = iVar2;
                    navDestination2 = f10;
                    list2 = list4;
                    navBackStackEntry2 = navBackStackEntry5;
                    bundle2 = bundle4;
                }
                if (navGraph == null || navGraph == navDestination3) {
                    break;
                }
                navBackStackEntry5 = navBackStackEntry2;
                navGraph2 = navGraph;
                iVar2 = iVar;
                bundle4 = bundle2;
                list4 = list2;
                f10 = navDestination2;
            }
        } else {
            iVar = iVar2;
            navDestination2 = f10;
            list2 = list4;
            navBackStackEntry2 = navBackStackEntry5;
            bundle2 = bundle4;
        }
        NavDestination f11 = iVar.isEmpty() ? navDestination2 : ((NavBackStackEntry) iVar.k()).f();
        while (f11 != null && y(f11.w()) == null) {
            f11 = f11.H();
            if (f11 != null) {
                ListIterator<NavBackStackEntry> listIterator2 = list2.listIterator(list.size());
                while (true) {
                    if (!listIterator2.hasPrevious()) {
                        navBackStackEntry3 = null;
                        break;
                    }
                    navBackStackEntry3 = listIterator2.previous();
                    if (f0.g(navBackStackEntry3.f(), f11)) {
                        break;
                    }
                }
                NavBackStackEntry navBackStackEntry8 = navBackStackEntry3;
                if (navBackStackEntry8 == null) {
                    navBackStackEntry8 = NavBackStackEntry.a.b(NavBackStackEntry.f12473n, this.f12493a, f11, f11.k(bundle2), L(), this.f12509q, (String) null, (Bundle) null, 96, (Object) null);
                }
                iVar.addFirst(navBackStackEntry8);
            }
        }
        if (!iVar.isEmpty()) {
            navDestination2 = ((NavBackStackEntry) iVar.k()).f();
        }
        while (!C().isEmpty() && (C().t().f() instanceof NavGraph) && ((NavGraph) C().t().f()).k0(navDestination2.w(), false) == null) {
            E0(this, C().t(), false, (i) null, 6, (Object) null);
        }
        NavBackStackEntry m10 = C().m();
        if (m10 == null) {
            m10 = (NavBackStackEntry) iVar.m();
        }
        if (!f0.g(m10 != null ? m10.f() : null, this.f12496d)) {
            ListIterator<NavBackStackEntry> listIterator3 = list2.listIterator(list.size());
            while (true) {
                if (!listIterator3.hasPrevious()) {
                    break;
                }
                NavBackStackEntry previous = listIterator3.previous();
                NavDestination f12 = previous.f();
                NavGraph navGraph3 = this.f12496d;
                f0.m(navGraph3);
                if (f0.g(f12, navGraph3)) {
                    navBackStackEntry6 = previous;
                    break;
                }
            }
            NavBackStackEntry navBackStackEntry9 = navBackStackEntry6;
            if (navBackStackEntry9 == null) {
                NavBackStackEntry.a aVar = NavBackStackEntry.f12473n;
                Context context = this.f12493a;
                NavGraph navGraph4 = this.f12496d;
                f0.m(navGraph4);
                NavGraph navGraph5 = this.f12496d;
                f0.m(navGraph5);
                navBackStackEntry9 = NavBackStackEntry.a.b(aVar, context, navGraph4, navGraph5.k(bundle2), L(), this.f12509q, (String) null, (Bundle) null, 96, (Object) null);
            }
            iVar.addFirst(navBackStackEntry9);
        }
        for (NavBackStackEntry navBackStackEntry10 : iVar) {
            NavControllerNavigatorState navControllerNavigatorState = this.f12516x.get(this.f12515w.f(navBackStackEntry10.f().G()));
            if (navControllerNavigatorState != null) {
                navControllerNavigatorState.m(navBackStackEntry10);
            } else {
                throw new IllegalStateException(("NavigatorBackStack for " + navDestination.G() + " should already be created").toString());
            }
        }
        C().addAll(iVar);
        C().add(navBackStackEntry2);
        for (NavBackStackEntry navBackStackEntry11 : CollectionsKt___CollectionsKt.z4(iVar, navBackStackEntry2)) {
            NavGraph H3 = navBackStackEntry11.f().H();
            if (H3 != null) {
                U(navBackStackEntry11, D(H3.w()));
            }
        }
    }

    private final void o0(Navigator<? extends NavDestination> navigator, List<NavBackStackEntry> list, h0 h0Var, Navigator.a aVar, gm.l<? super NavBackStackEntry, d1> lVar) {
        this.f12517y = lVar;
        navigator.e(list, h0Var, aVar);
        this.f12517y = null;
    }

    static /* synthetic */ void p(NavController navController, NavDestination navDestination, Bundle bundle, NavBackStackEntry navBackStackEntry, List list, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 8) != 0) {
                list = CollectionsKt__CollectionsKt.F();
            }
            navController.o(navDestination, bundle, navBackStackEntry, list);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addEntryToBackStack");
    }

    static /* synthetic */ void p0(NavController navController, Navigator navigator, List list, h0 h0Var, Navigator.a aVar, gm.l lVar, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 8) != 0) {
                lVar = NavController$navigateInternal$1.f12525a;
            }
            navController.o0(navigator, list, h0Var, aVar, lVar);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateInternal");
    }

    @MainThread
    private final void r0(Bundle bundle) {
        Activity activity;
        ArrayList<String> stringArrayList;
        Bundle bundle2 = this.f12497e;
        if (!(bundle2 == null || (stringArrayList = bundle2.getStringArrayList(J)) == null)) {
            Iterator<String> it2 = stringArrayList.iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                n0 n0Var = this.f12515w;
                f0.o(next, "name");
                Navigator f10 = n0Var.f(next);
                Bundle bundle3 = bundle2.getBundle(next);
                if (bundle3 != null) {
                    f10.h(bundle3);
                }
            }
        }
        Parcelable[] parcelableArr = this.f12498f;
        boolean z10 = false;
        if (parcelableArr != null) {
            int length = parcelableArr.length;
            int i10 = 0;
            while (i10 < length) {
                NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) parcelableArr[i10];
                NavDestination y10 = y(navBackStackEntryState.c());
                if (y10 != null) {
                    NavBackStackEntry i11 = navBackStackEntryState.i(this.f12493a, y10, L(), this.f12509q);
                    Navigator f11 = this.f12515w.f(y10.G());
                    Map<Navigator<? extends NavDestination>, NavControllerNavigatorState> map = this.f12516x;
                    NavControllerNavigatorState navControllerNavigatorState = map.get(f11);
                    if (navControllerNavigatorState == null) {
                        navControllerNavigatorState = new NavControllerNavigatorState(this, f11);
                        map.put(f11, navControllerNavigatorState);
                    }
                    C().add(i11);
                    navControllerNavigatorState.m(i11);
                    NavGraph H2 = i11.f().H();
                    if (H2 != null) {
                        U(i11, D(H2.w()));
                    }
                    i10++;
                } else {
                    throw new IllegalStateException("Restoring the Navigation back stack failed: destination " + NavDestination.f12551j.b(this.f12493a, navBackStackEntryState.c()) + " cannot be found from the current destination " + I());
                }
            }
            X0();
            this.f12498f = null;
        }
        ArrayList<Navigator> arrayList = new ArrayList<>();
        for (Object next2 : this.f12515w.g().values()) {
            if (!((Navigator) next2).c()) {
                arrayList.add(next2);
            }
        }
        for (Navigator navigator : arrayList) {
            Map<Navigator<? extends NavDestination>, NavControllerNavigatorState> map2 = this.f12516x;
            NavControllerNavigatorState navControllerNavigatorState2 = map2.get(navigator);
            if (navControllerNavigatorState2 == null) {
                navControllerNavigatorState2 = new NavControllerNavigatorState(this, navigator);
                map2.put(navigator, navControllerNavigatorState2);
            }
            navigator.f(navControllerNavigatorState2);
        }
        if (this.f12496d == null || !C().isEmpty()) {
            v();
            return;
        }
        if (!this.f12499g && (activity = this.f12494b) != null) {
            f0.m(activity);
            if (R(activity.getIntent())) {
                z10 = true;
            }
        }
        if (!z10) {
            NavGraph navGraph = this.f12496d;
            f0.m(navGraph);
            f0(navGraph, bundle, (h0) null, (Navigator.a) null);
        }
    }

    @MainThread
    private final boolean t(@IdRes int i10) {
        for (NavControllerNavigatorState k10 : this.f12516x.values()) {
            k10.k(true);
        }
        boolean I0 = I0(i10, (Bundle) null, (h0) null, (Navigator.a) null);
        for (NavControllerNavigatorState k11 : this.f12516x.values()) {
            k11.k(false);
        }
        return I0 && A0(i10, true, false);
    }

    private final boolean v() {
        while (!C().isEmpty() && (C().t().f() instanceof NavGraph)) {
            E0(this, C().t(), false, (i) null, 6, (Object) null);
        }
        NavBackStackEntry u10 = C().u();
        if (u10 != null) {
            this.C.add(u10);
        }
        this.B++;
        W0();
        int i10 = this.B - 1;
        this.B = i10;
        if (i10 == 0) {
            List<NavBackStackEntry> T5 = CollectionsKt___CollectionsKt.T5(this.C);
            this.C.clear();
            for (NavBackStackEntry navBackStackEntry : T5) {
                Iterator<b> it2 = this.f12510r.iterator();
                while (it2.hasNext()) {
                    it2.next().a(this, navBackStackEntry.f(), navBackStackEntry.d());
                }
                this.E.tryEmit(navBackStackEntry);
            }
            this.f12501i.tryEmit(F0());
        }
        return u10 != null;
    }

    @JvmStatic
    @NavDeepLinkSaveStateControl
    public static final void w(boolean z10) {
        G.a(z10);
    }

    public static /* synthetic */ boolean x0(NavController navController, String str, boolean z10, boolean z11, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 4) != 0) {
                z11 = false;
            }
            return navController.w0(str, z10, z11);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStack");
    }

    private final NavDestination z(NavDestination navDestination, @IdRes int i10) {
        NavGraph navGraph;
        if (navDestination.w() == i10) {
            return navDestination;
        }
        if (navDestination instanceof NavGraph) {
            navGraph = (NavGraph) navDestination;
        } else {
            navGraph = navDestination.H();
            f0.m(navGraph);
        }
        return navGraph.j0(i10);
    }

    private final void z0(Navigator<? extends NavDestination> navigator, NavBackStackEntry navBackStackEntry, boolean z10, gm.l<? super NavBackStackEntry, d1> lVar) {
        this.f12518z = lVar;
        navigator.j(navBackStackEntry, z10);
        this.f12518z = null;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final NavDestination A(@NotNull String str) {
        NavDestination navDestination;
        NavGraph navGraph;
        f0.p(str, "destinationRoute");
        NavGraph navGraph2 = this.f12496d;
        if (navGraph2 == null) {
            return null;
        }
        f0.m(navGraph2);
        if (f0.g(navGraph2.J(), str)) {
            return this.f12496d;
        }
        NavBackStackEntry u10 = C().u();
        if (u10 == null || (navDestination = u10.f()) == null) {
            navDestination = this.f12496d;
            f0.m(navDestination);
        }
        if (navDestination instanceof NavGraph) {
            navGraph = (NavGraph) navDestination;
        } else {
            navGraph = navDestination.H();
            f0.m(navGraph);
        }
        return navGraph.l0(str);
    }

    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public i<NavBackStackEntry> C() {
        return this.f12500h;
    }

    @NotNull
    public NavBackStackEntry D(@IdRes int i10) {
        NavBackStackEntry navBackStackEntry;
        boolean z10;
        i<NavBackStackEntry> C2 = C();
        ListIterator<NavBackStackEntry> listIterator = C2.listIterator(C2.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                navBackStackEntry = null;
                break;
            }
            navBackStackEntry = listIterator.previous();
            if (navBackStackEntry.f().w() == i10) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                break;
            }
        }
        NavBackStackEntry navBackStackEntry2 = navBackStackEntry;
        if (navBackStackEntry2 != null) {
            return navBackStackEntry2;
        }
        throw new IllegalArgumentException(("No destination with ID " + i10 + " is on the NavController's back stack. The current destination is " + I()).toString());
    }

    @NotNull
    public final NavBackStackEntry E(@NotNull String str) {
        NavBackStackEntry navBackStackEntry;
        f0.p(str, "route");
        i<NavBackStackEntry> C2 = C();
        ListIterator<NavBackStackEntry> listIterator = C2.listIterator(C2.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                navBackStackEntry = null;
                break;
            }
            navBackStackEntry = listIterator.previous();
            if (f0.g(navBackStackEntry.f().J(), str)) {
                break;
            }
        }
        NavBackStackEntry navBackStackEntry2 = navBackStackEntry;
        if (navBackStackEntry2 != null) {
            return navBackStackEntry2;
        }
        throw new IllegalArgumentException(("No destination with route " + str + " is on the NavController's back stack. The current destination is " + I()).toString());
    }

    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final Context F() {
        return this.f12493a;
    }

    @NotNull
    public final List<NavBackStackEntry> F0() {
        ArrayList arrayList = new ArrayList();
        for (NavControllerNavigatorState c10 : this.f12516x.values()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object next : c10.c().getValue()) {
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) next;
                if (!arrayList.contains(navBackStackEntry) && !navBackStackEntry.h().isAtLeast(Lifecycle.State.STARTED)) {
                    arrayList2.add(next);
                }
            }
            boolean unused = z.o0(arrayList, arrayList2);
        }
        i<NavBackStackEntry> C2 = C();
        ArrayList arrayList3 = new ArrayList();
        for (T next2 : C2) {
            NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) next2;
            if (!arrayList.contains(navBackStackEntry2) && navBackStackEntry2.h().isAtLeast(Lifecycle.State.STARTED)) {
                arrayList3.add(next2);
            }
        }
        boolean unused2 = z.o0(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object next3 : arrayList) {
            if (!(((NavBackStackEntry) next3).f() instanceof NavGraph)) {
                arrayList4.add(next3);
            }
        }
        return arrayList4;
    }

    @Nullable
    public NavBackStackEntry G() {
        return C().u();
    }

    public void G0(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f12510r.remove(bVar);
    }

    @NotNull
    public final Flow<NavBackStackEntry> H() {
        return this.F;
    }

    @CallSuper
    public void H0(@Nullable Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(this.f12493a.getClassLoader());
            this.f12497e = bundle.getBundle(I);
            this.f12498f = bundle.getParcelableArray(K);
            this.f12506n.clear();
            int[] intArray = bundle.getIntArray(L);
            ArrayList<String> stringArrayList = bundle.getStringArrayList(M);
            if (!(intArray == null || stringArrayList == null)) {
                int length = intArray.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    this.f12505m.put(Integer.valueOf(intArray[i10]), stringArrayList.get(i11));
                    i10++;
                    i11++;
                }
            }
            ArrayList<String> stringArrayList2 = bundle.getStringArrayList(N);
            if (stringArrayList2 != null) {
                for (String str : stringArrayList2) {
                    Parcelable[] parcelableArray = bundle.getParcelableArray(O + str);
                    if (parcelableArray != null) {
                        Map<String, i<NavBackStackEntryState>> map = this.f12506n;
                        f0.o(str, "id");
                        i iVar = new i(parcelableArray.length);
                        Iterator a10 = h.a(parcelableArray);
                        while (a10.hasNext()) {
                            Parcelable parcelable = (Parcelable) a10.next();
                            if (parcelable != null) {
                                iVar.add((NavBackStackEntryState) parcelable);
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                            }
                        }
                        map.put(str, iVar);
                    }
                }
            }
            this.f12499g = bundle.getBoolean(S);
        }
    }

    @Nullable
    public NavDestination I() {
        NavBackStackEntry G2 = G();
        if (G2 != null) {
            return G2.f();
        }
        return null;
    }

    @CallSuper
    @Nullable
    public Bundle J0() {
        Bundle bundle;
        ArrayList arrayList = new ArrayList();
        Bundle bundle2 = new Bundle();
        for (Map.Entry next : this.f12515w.g().entrySet()) {
            String str = (String) next.getKey();
            Bundle i10 = ((Navigator) next.getValue()).i();
            if (i10 != null) {
                arrayList.add(str);
                bundle2.putBundle(str, i10);
            }
        }
        if (!arrayList.isEmpty()) {
            bundle = new Bundle();
            bundle2.putStringArrayList(J, arrayList);
            bundle.putBundle(I, bundle2);
        } else {
            bundle = null;
        }
        if (!C().isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            Parcelable[] parcelableArr = new Parcelable[C().size()];
            Iterator<NavBackStackEntry> it2 = C().iterator();
            int i11 = 0;
            while (it2.hasNext()) {
                parcelableArr[i11] = new NavBackStackEntryState(it2.next());
                i11++;
            }
            bundle.putParcelableArray(K, parcelableArr);
        }
        if (!this.f12505m.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            int[] iArr = new int[this.f12505m.size()];
            ArrayList arrayList2 = new ArrayList();
            int i12 = 0;
            for (Map.Entry next2 : this.f12505m.entrySet()) {
                iArr[i12] = ((Number) next2.getKey()).intValue();
                arrayList2.add((String) next2.getValue());
                i12++;
            }
            bundle.putIntArray(L, iArr);
            bundle.putStringArrayList(M, arrayList2);
        }
        if (!this.f12506n.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            ArrayList arrayList3 = new ArrayList();
            for (Map.Entry next3 : this.f12506n.entrySet()) {
                String str2 = (String) next3.getKey();
                i iVar = (i) next3.getValue();
                arrayList3.add(str2);
                Parcelable[] parcelableArr2 = new Parcelable[iVar.size()];
                int i13 = 0;
                for (Object next4 : iVar) {
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        CollectionsKt__CollectionsKt.X();
                    }
                    parcelableArr2[i13] = (NavBackStackEntryState) next4;
                    i13 = i14;
                }
                bundle.putParcelableArray(O + str2, parcelableArr2);
            }
            bundle.putStringArrayList(N, arrayList3);
        }
        if (this.f12499g) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean(S, this.f12499g);
        }
        return bundle;
    }

    @NotNull
    @MainThread
    public NavGraph K() {
        NavGraph navGraph = this.f12496d;
        if (navGraph == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()".toString());
        } else if (navGraph != null) {
            return navGraph;
        } else {
            throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavGraph");
        }
    }

    @CallSuper
    @MainThread
    public void K0(@NavigationRes int i10) {
        N0(M().b(i10), (Bundle) null);
    }

    @NotNull
    public final Lifecycle.State L() {
        return this.f12507o == null ? Lifecycle.State.CREATED : this.f12511s;
    }

    @CallSuper
    @MainThread
    public void L0(@NavigationRes int i10, @Nullable Bundle bundle) {
        N0(M().b(i10), bundle);
    }

    @NotNull
    public g0 M() {
        return (g0) this.D.getValue();
    }

    @CallSuper
    @MainThread
    public void M0(@NotNull NavGraph navGraph) {
        f0.p(navGraph, "graph");
        N0(navGraph, (Bundle) null);
    }

    @NotNull
    public n0 N() {
        return this.f12515w;
    }

    @CallSuper
    @MainThread
    public void N0(@NotNull NavGraph navGraph, @Nullable Bundle bundle) {
        f0.p(navGraph, "graph");
        if (!f0.g(this.f12496d, navGraph)) {
            NavGraph navGraph2 = this.f12496d;
            if (navGraph2 != null) {
                for (Integer num : new ArrayList(this.f12505m.keySet())) {
                    f0.o(num, "id");
                    t(num.intValue());
                }
                C0(this, navGraph2.w(), true, false, 4, (Object) null);
            }
            this.f12496d = navGraph;
            r0(bundle);
            return;
        }
        int z10 = navGraph.o0().z();
        for (int i10 = 0; i10 < z10; i10++) {
            NavDestination A2 = navGraph.o0().A(i10);
            NavGraph navGraph3 = this.f12496d;
            f0.m(navGraph3);
            navGraph3.o0().w(i10, A2);
            i<NavBackStackEntry> C2 = C();
            ArrayList<NavBackStackEntry> arrayList = new ArrayList<>();
            for (T next : C2) {
                if (A2 != null && ((NavBackStackEntry) next).f().w() == A2.w()) {
                    arrayList.add(next);
                }
            }
            for (NavBackStackEntry l10 : arrayList) {
                f0.o(A2, "newDestination");
                l10.l(A2);
            }
        }
    }

    @Nullable
    public NavBackStackEntry O() {
        Object obj;
        Iterator it2 = CollectionsKt___CollectionsKt.S4(C()).iterator();
        if (it2.hasNext()) {
            it2.next();
        }
        Iterator it3 = SequencesKt__SequencesKt.e(it2).iterator();
        while (true) {
            if (!it3.hasNext()) {
                obj = null;
                break;
            }
            obj = it3.next();
            if (!(((NavBackStackEntry) obj).f() instanceof NavGraph)) {
                break;
            }
        }
        return (NavBackStackEntry) obj;
    }

    public final void O0(@NotNull Lifecycle.State state) {
        f0.p(state, "<set-?>");
        this.f12511s = state;
    }

    @NotNull
    public a1 P(@IdRes int i10) {
        if (this.f12509q != null) {
            NavBackStackEntry D2 = D(i10);
            if (D2.f() instanceof NavGraph) {
                return D2;
            }
            throw new IllegalArgumentException(("No NavGraph with ID " + i10 + " is on the NavController's back stack").toString());
        }
        throw new IllegalStateException("You must call setViewModelStore() before calling getViewModelStoreOwner().".toString());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void P0(@NotNull x xVar) {
        Lifecycle lifecycle;
        f0.p(xVar, "owner");
        if (!f0.g(xVar, this.f12507o)) {
            x xVar2 = this.f12507o;
            if (!(xVar2 == null || (lifecycle = xVar2.getLifecycle()) == null)) {
                lifecycle.c(this.f12512t);
            }
            this.f12507o = xVar;
            xVar.getLifecycle().a(this.f12512t);
        }
    }

    @NotNull
    public final StateFlow<List<NavBackStackEntry>> Q() {
        return this.f12502j;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void Q0(@NotNull n0 n0Var) {
        f0.p(n0Var, "navigatorProvider");
        if (C().isEmpty()) {
            this.f12515w = n0Var;
            return;
        }
        throw new IllegalStateException("NavigatorProvider must be set before setGraph call".toString());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003e, code lost:
        if ((r2.length == 0) != false) goto L_0x0040;
     */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x006b  */
    @androidx.annotation.MainThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean R(@org.jetbrains.annotations.Nullable android.content.Intent r20) {
        /*
            r19 = this;
            r6 = r19
            r0 = r20
            r7 = 0
            if (r0 != 0) goto L_0x0008
            return r7
        L_0x0008:
            android.os.Bundle r1 = r20.getExtras()
            r8 = 0
            if (r1 == 0) goto L_0x0016
            java.lang.String r2 = "android-support-nav:controller:deepLinkIds"
            int[] r2 = r1.getIntArray(r2)
            goto L_0x0017
        L_0x0016:
            r2 = r8
        L_0x0017:
            if (r1 == 0) goto L_0x0020
            java.lang.String r3 = "android-support-nav:controller:deepLinkArgs"
            java.util.ArrayList r3 = r1.getParcelableArrayList(r3)
            goto L_0x0021
        L_0x0020:
            r3 = r8
        L_0x0021:
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            if (r1 == 0) goto L_0x002f
            java.lang.String r5 = "android-support-nav:controller:deepLinkExtras"
            android.os.Bundle r1 = r1.getBundle(r5)
            goto L_0x0030
        L_0x002f:
            r1 = r8
        L_0x0030:
            if (r1 == 0) goto L_0x0035
            r4.putAll(r1)
        L_0x0035:
            r9 = 1
            if (r2 == 0) goto L_0x0040
            int r1 = r2.length
            if (r1 != 0) goto L_0x003d
            r1 = r9
            goto L_0x003e
        L_0x003d:
            r1 = r7
        L_0x003e:
            if (r1 == 0) goto L_0x0068
        L_0x0040:
            androidx.navigation.NavGraph r1 = r6.f12496d
            kotlin.jvm.internal.f0.m(r1)
            androidx.navigation.w r5 = new androidx.navigation.w
            r5.<init>(r0)
            androidx.navigation.NavDestination$a r1 = r1.Q(r5)
            if (r1 == 0) goto L_0x0068
            androidx.navigation.NavDestination r2 = r1.c()
            int[] r3 = androidx.navigation.NavDestination.o(r2, r8, r9, r8)
            android.os.Bundle r1 = r1.e()
            android.os.Bundle r1 = r2.k(r1)
            if (r1 == 0) goto L_0x0065
            r4.putAll(r1)
        L_0x0065:
            r10 = r3
            r3 = r8
            goto L_0x0069
        L_0x0068:
            r10 = r2
        L_0x0069:
            if (r10 == 0) goto L_0x01e7
            int r1 = r10.length
            if (r1 != 0) goto L_0x0070
            r1 = r9
            goto L_0x0071
        L_0x0070:
            r1 = r7
        L_0x0071:
            if (r1 == 0) goto L_0x0075
            goto L_0x01e7
        L_0x0075:
            java.lang.String r1 = r6.B(r10)
            if (r1 == 0) goto L_0x009a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Could not find destination "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = " in the navigation graph, ignoring the deep link from "
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r1 = "NavController"
            android.util.Log.i(r1, r0)
            return r7
        L_0x009a:
            java.lang.String r1 = "android-support-nav:controller:deepLinkIntent"
            r4.putParcelable(r1, r0)
            int r1 = r10.length
            android.os.Bundle[] r11 = new android.os.Bundle[r1]
            r2 = r7
        L_0x00a3:
            if (r2 >= r1) goto L_0x00bf
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            r5.putAll(r4)
            if (r3 == 0) goto L_0x00ba
            java.lang.Object r12 = r3.get(r2)
            android.os.Bundle r12 = (android.os.Bundle) r12
            if (r12 == 0) goto L_0x00ba
            r5.putAll(r12)
        L_0x00ba:
            r11[r2] = r5
            int r2 = r2 + 1
            goto L_0x00a3
        L_0x00bf:
            int r1 = r20.getFlags()
            r2 = 268435456(0x10000000, float:2.5243549E-29)
            r2 = r2 & r1
            if (r2 == 0) goto L_0x00ee
            r3 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r3
            if (r1 != 0) goto L_0x00ee
            r0.addFlags(r3)
            android.content.Context r1 = r6.f12493a
            androidx.core.app.a5 r1 = androidx.core.app.a5.k(r1)
            androidx.core.app.a5 r0 = r1.c(r0)
            java.lang.String r1 = "create(context)\n        …ntWithParentStack(intent)"
            kotlin.jvm.internal.f0.o(r0, r1)
            r0.v()
            android.app.Activity r0 = r6.f12494b
            if (r0 == 0) goto L_0x00ed
            r0.finish()
            r0.overridePendingTransition(r7, r7)
        L_0x00ed:
            return r9
        L_0x00ee:
            java.lang.String r12 = "Deep Linking failed: destination "
            if (r2 == 0) goto L_0x0155
            kotlin.collections.i r0 = r19.C()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x010e
            androidx.navigation.NavGraph r0 = r6.f12496d
            kotlin.jvm.internal.f0.m(r0)
            int r1 = r0.w()
            r2 = 1
            r3 = 0
            r4 = 4
            r5 = 0
            r0 = r19
            C0(r0, r1, r2, r3, r4, r5)
        L_0x010e:
            int r0 = r10.length
            if (r7 >= r0) goto L_0x0154
            r0 = r10[r7]
            int r1 = r7 + 1
            r2 = r11[r7]
            androidx.navigation.NavDestination r3 = r6.y(r0)
            if (r3 == 0) goto L_0x012b
            androidx.navigation.NavController$handleDeepLink$2 r0 = new androidx.navigation.NavController$handleDeepLink$2
            r0.<init>(r3, r6)
            androidx.navigation.h0 r0 = androidx.navigation.i0.a(r0)
            r6.f0(r3, r2, r0, r8)
            r7 = r1
            goto L_0x010e
        L_0x012b:
            androidx.navigation.NavDestination$Companion r1 = androidx.navigation.NavDestination.f12551j
            android.content.Context r2 = r6.f12493a
            java.lang.String r0 = r1.b(r2, r0)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r12)
            r2.append(r0)
            java.lang.String r0 = " cannot be found from the current destination "
            r2.append(r0)
            androidx.navigation.NavDestination r0 = r19.I()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x0154:
            return r9
        L_0x0155:
            androidx.navigation.NavGraph r0 = r6.f12496d
            int r1 = r10.length
            r2 = r7
        L_0x0159:
            if (r2 >= r1) goto L_0x01e4
            r3 = r10[r2]
            r4 = r11[r2]
            if (r2 != 0) goto L_0x0164
            androidx.navigation.NavGraph r5 = r6.f12496d
            goto L_0x016b
        L_0x0164:
            kotlin.jvm.internal.f0.m(r0)
            androidx.navigation.NavDestination r5 = r0.j0(r3)
        L_0x016b:
            if (r5 == 0) goto L_0x01bf
            int r3 = r10.length
            int r3 = r3 - r9
            if (r2 == r3) goto L_0x0194
            boolean r3 = r5 instanceof androidx.navigation.NavGraph
            if (r3 == 0) goto L_0x01bc
            androidx.navigation.NavGraph r5 = (androidx.navigation.NavGraph) r5
        L_0x0177:
            kotlin.jvm.internal.f0.m(r5)
            int r0 = r5.r0()
            androidx.navigation.NavDestination r0 = r5.j0(r0)
            boolean r0 = r0 instanceof androidx.navigation.NavGraph
            if (r0 == 0) goto L_0x0192
            int r0 = r5.r0()
            androidx.navigation.NavDestination r0 = r5.j0(r0)
            r5 = r0
            androidx.navigation.NavGraph r5 = (androidx.navigation.NavGraph) r5
            goto L_0x0177
        L_0x0192:
            r0 = r5
            goto L_0x01bc
        L_0x0194:
            androidx.navigation.h0$a r13 = new androidx.navigation.h0$a
            r13.<init>()
            androidx.navigation.NavGraph r3 = r6.f12496d
            kotlin.jvm.internal.f0.m(r3)
            int r14 = r3.w()
            r15 = 1
            r16 = 0
            r17 = 4
            r18 = 0
            androidx.navigation.h0$a r3 = androidx.navigation.h0.a.k(r13, r14, r15, r16, r17, r18)
            androidx.navigation.h0$a r3 = r3.b(r7)
            androidx.navigation.h0$a r3 = r3.c(r7)
            androidx.navigation.h0 r3 = r3.a()
            r6.f0(r5, r4, r3, r8)
        L_0x01bc:
            int r2 = r2 + 1
            goto L_0x0159
        L_0x01bf:
            androidx.navigation.NavDestination$Companion r1 = androidx.navigation.NavDestination.f12551j
            android.content.Context r2 = r6.f12493a
            java.lang.String r1 = r1.b(r2, r3)
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r12)
            r3.append(r1)
            java.lang.String r1 = " cannot be found in graph "
            r3.append(r1)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        L_0x01e4:
            r6.f12499g = r9
            return r9
        L_0x01e7:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.R(android.content.Intent):boolean");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void R0(@NotNull OnBackPressedDispatcher onBackPressedDispatcher) {
        f0.p(onBackPressedDispatcher, "dispatcher");
        if (!f0.g(onBackPressedDispatcher, this.f12508p)) {
            x xVar = this.f12507o;
            if (xVar != null) {
                this.f12513u.g();
                this.f12508p = onBackPressedDispatcher;
                onBackPressedDispatcher.c(xVar, this.f12513u);
                Lifecycle lifecycle = xVar.getLifecycle();
                lifecycle.c(this.f12512t);
                lifecycle.a(this.f12512t);
                return;
            }
            throw new IllegalStateException("You must call setLifecycleOwner() before calling setOnBackPressedDispatcher()".toString());
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void S0(@NotNull z0 z0Var) {
        f0.p(z0Var, "viewModelStore");
        s sVar = this.f12509q;
        s.b bVar = s.f12731b;
        if (!f0.g(sVar, bVar.a(z0Var))) {
            if (C().isEmpty()) {
                this.f12509q = bVar.a(z0Var);
                return;
            }
            throw new IllegalStateException("ViewModelStore should be set before setGraph call".toString());
        }
    }

    @MainThread
    public void V(@IdRes int i10) {
        W(i10, (Bundle) null);
    }

    @Nullable
    public final NavBackStackEntry V0(@NotNull NavBackStackEntry navBackStackEntry) {
        f0.p(navBackStackEntry, "child");
        NavBackStackEntry remove = this.f12503k.remove(navBackStackEntry);
        Integer num = null;
        if (remove == null) {
            return null;
        }
        AtomicInteger atomicInteger = this.f12504l.get(remove);
        if (atomicInteger != null) {
            num = Integer.valueOf(atomicInteger.decrementAndGet());
        }
        if (num != null && num.intValue() == 0) {
            NavControllerNavigatorState navControllerNavigatorState = this.f12516x.get(this.f12515w.f(remove.f().G()));
            if (navControllerNavigatorState != null) {
                navControllerNavigatorState.e(remove);
            }
            this.f12504l.remove(remove);
        }
        return remove;
    }

    @MainThread
    public void W(@IdRes int i10, @Nullable Bundle bundle) {
        X(i10, bundle, (h0) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0097, code lost:
        r7 = (r7 = r7.c()).getValue();
     */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0107  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void W0() {
        /*
            r11 = this;
            kotlin.collections.i r0 = r11.C()
            java.util.List r0 = kotlin.collections.CollectionsKt___CollectionsKt.T5(r0)
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x000f
            return
        L_0x000f:
            java.lang.Object r1 = kotlin.collections.CollectionsKt___CollectionsKt.k3(r0)
            androidx.navigation.NavBackStackEntry r1 = (androidx.navigation.NavBackStackEntry) r1
            androidx.navigation.NavDestination r1 = r1.f()
            boolean r2 = r1 instanceof androidx.navigation.g
            r3 = 0
            if (r2 == 0) goto L_0x0042
            r2 = r0
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.List r2 = kotlin.collections.CollectionsKt___CollectionsKt.S4(r2)
            java.util.Iterator r2 = r2.iterator()
        L_0x0029:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0042
            java.lang.Object r4 = r2.next()
            androidx.navigation.NavBackStackEntry r4 = (androidx.navigation.NavBackStackEntry) r4
            androidx.navigation.NavDestination r4 = r4.f()
            boolean r5 = r4 instanceof androidx.navigation.NavGraph
            if (r5 != 0) goto L_0x0029
            boolean r5 = r4 instanceof androidx.navigation.g
            if (r5 != 0) goto L_0x0029
            goto L_0x0043
        L_0x0042:
            r4 = r3
        L_0x0043:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r5 = r0
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.List r5 = kotlin.collections.CollectionsKt___CollectionsKt.S4(r5)
            java.util.Iterator r5 = r5.iterator()
        L_0x0053:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x00fd
            java.lang.Object r6 = r5.next()
            androidx.navigation.NavBackStackEntry r6 = (androidx.navigation.NavBackStackEntry) r6
            androidx.lifecycle.Lifecycle$State r7 = r6.h()
            androidx.navigation.NavDestination r8 = r6.f()
            if (r1 == 0) goto L_0x00d3
            int r9 = r8.w()
            int r10 = r1.w()
            if (r9 != r10) goto L_0x00d3
            androidx.lifecycle.Lifecycle$State r8 = androidx.lifecycle.Lifecycle.State.RESUMED
            if (r7 == r8) goto L_0x00ce
            androidx.navigation.n0 r7 = r11.N()
            androidx.navigation.NavDestination r9 = r6.f()
            java.lang.String r9 = r9.G()
            androidx.navigation.Navigator r7 = r7.f(r9)
            java.util.Map<androidx.navigation.Navigator<? extends androidx.navigation.NavDestination>, androidx.navigation.NavController$NavControllerNavigatorState> r9 = r11.f12516x
            java.lang.Object r7 = r9.get(r7)
            androidx.navigation.NavController$NavControllerNavigatorState r7 = (androidx.navigation.NavController.NavControllerNavigatorState) r7
            if (r7 == 0) goto L_0x00a8
            kotlinx.coroutines.flow.StateFlow r7 = r7.c()
            if (r7 == 0) goto L_0x00a8
            java.lang.Object r7 = r7.getValue()
            java.util.Set r7 = (java.util.Set) r7
            if (r7 == 0) goto L_0x00a8
            boolean r7 = r7.contains(r6)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            goto L_0x00a9
        L_0x00a8:
            r7 = r3
        L_0x00a9:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            boolean r7 = kotlin.jvm.internal.f0.g(r7, r9)
            if (r7 != 0) goto L_0x00c9
            java.util.Map<androidx.navigation.NavBackStackEntry, java.util.concurrent.atomic.AtomicInteger> r7 = r11.f12504l
            java.lang.Object r7 = r7.get(r6)
            java.util.concurrent.atomic.AtomicInteger r7 = (java.util.concurrent.atomic.AtomicInteger) r7
            r9 = 0
            if (r7 == 0) goto L_0x00c3
            int r7 = r7.get()
            if (r7 != 0) goto L_0x00c3
            r9 = 1
        L_0x00c3:
            if (r9 != 0) goto L_0x00c9
            r2.put(r6, r8)
            goto L_0x00ce
        L_0x00c9:
            androidx.lifecycle.Lifecycle$State r7 = androidx.lifecycle.Lifecycle.State.STARTED
            r2.put(r6, r7)
        L_0x00ce:
            androidx.navigation.NavGraph r1 = r1.H()
            goto L_0x0053
        L_0x00d3:
            if (r4 == 0) goto L_0x00f6
            int r8 = r8.w()
            int r9 = r4.w()
            if (r8 != r9) goto L_0x00f6
            androidx.lifecycle.Lifecycle$State r8 = androidx.lifecycle.Lifecycle.State.RESUMED
            if (r7 != r8) goto L_0x00e9
            androidx.lifecycle.Lifecycle$State r7 = androidx.lifecycle.Lifecycle.State.STARTED
            r6.m(r7)
            goto L_0x00f0
        L_0x00e9:
            androidx.lifecycle.Lifecycle$State r8 = androidx.lifecycle.Lifecycle.State.STARTED
            if (r7 == r8) goto L_0x00f0
            r2.put(r6, r8)
        L_0x00f0:
            androidx.navigation.NavGraph r4 = r4.H()
            goto L_0x0053
        L_0x00f6:
            androidx.lifecycle.Lifecycle$State r7 = androidx.lifecycle.Lifecycle.State.CREATED
            r6.m(r7)
            goto L_0x0053
        L_0x00fd:
            java.util.Iterator r0 = r0.iterator()
        L_0x0101:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x011d
            java.lang.Object r1 = r0.next()
            androidx.navigation.NavBackStackEntry r1 = (androidx.navigation.NavBackStackEntry) r1
            java.lang.Object r3 = r2.get(r1)
            androidx.lifecycle.Lifecycle$State r3 = (androidx.lifecycle.Lifecycle.State) r3
            if (r3 == 0) goto L_0x0119
            r1.m(r3)
            goto L_0x0101
        L_0x0119:
            r1.n()
            goto L_0x0101
        L_0x011d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.W0():void");
    }

    @MainThread
    public void X(@IdRes int i10, @Nullable Bundle bundle, @Nullable h0 h0Var) {
        Y(i10, bundle, h0Var, (Navigator.a) null);
    }

    @MainThread
    public void Y(@IdRes int i10, @Nullable Bundle bundle, @Nullable h0 h0Var, @Nullable Navigator.a aVar) {
        int i11;
        NavDestination f10 = C().isEmpty() ? this.f12496d : C().t().f();
        if (f10 != null) {
            j p10 = f10.p(i10);
            Bundle bundle2 = null;
            if (p10 != null) {
                if (h0Var == null) {
                    h0Var = p10.c();
                }
                i11 = p10.b();
                Bundle a10 = p10.a();
                if (a10 != null) {
                    bundle2 = new Bundle();
                    bundle2.putAll(a10);
                }
            } else {
                i11 = i10;
            }
            if (bundle != null) {
                if (bundle2 == null) {
                    bundle2 = new Bundle();
                }
                bundle2.putAll(bundle);
            }
            if (i11 != 0 || h0Var == null || h0Var.f() == -1) {
                boolean z10 = true;
                if (i11 != 0) {
                    NavDestination y10 = y(i11);
                    if (y10 == null) {
                        NavDestination.Companion companion = NavDestination.f12551j;
                        String b10 = companion.b(this.f12493a, i11);
                        if (p10 != null) {
                            z10 = false;
                        }
                        if (!z10) {
                            throw new IllegalArgumentException(("Navigation destination " + b10 + " referenced from action " + companion.b(this.f12493a, i10) + " cannot be found from the current destination " + f10).toString());
                        }
                        throw new IllegalArgumentException("Navigation action/destination " + b10 + " cannot be found from the current destination " + f10);
                    }
                    f0(y10, bundle2, h0Var, aVar);
                    return;
                }
                throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo".toString());
            }
            t0(h0Var.f(), h0Var.h());
            return;
        }
        throw new IllegalStateException("no current navigation node");
    }

    @MainThread
    public void Z(@NotNull Uri uri) {
        f0.p(uri, "deepLink");
        c0(new w(uri, (String) null, (String) null));
    }

    @MainThread
    public void a0(@NotNull Uri uri, @Nullable h0 h0Var) {
        f0.p(uri, "deepLink");
        e0(new w(uri, (String) null, (String) null), h0Var, (Navigator.a) null);
    }

    @MainThread
    public void b0(@NotNull Uri uri, @Nullable h0 h0Var, @Nullable Navigator.a aVar) {
        f0.p(uri, "deepLink");
        e0(new w(uri, (String) null, (String) null), h0Var, aVar);
    }

    @MainThread
    public void c0(@NotNull w wVar) {
        f0.p(wVar, "request");
        d0(wVar, (h0) null);
    }

    @MainThread
    public void d0(@NotNull w wVar, @Nullable h0 h0Var) {
        f0.p(wVar, "request");
        e0(wVar, h0Var, (Navigator.a) null);
    }

    @MainThread
    public void e0(@NotNull w wVar, @Nullable h0 h0Var, @Nullable Navigator.a aVar) {
        f0.p(wVar, "request");
        NavGraph navGraph = this.f12496d;
        f0.m(navGraph);
        NavDestination.a Q2 = navGraph.Q(wVar);
        if (Q2 != null) {
            Bundle k10 = Q2.c().k(Q2.e());
            if (k10 == null) {
                k10 = new Bundle();
            }
            NavDestination c10 = Q2.c();
            Intent intent = new Intent();
            intent.setDataAndType(wVar.c(), wVar.b());
            intent.setAction(wVar.a());
            k10.putParcelable(T, intent);
            f0(c10, k10, h0Var, aVar);
            return;
        }
        throw new IllegalArgumentException("Navigation destination that matches request " + wVar + " cannot be found in the navigation graph " + this.f12496d);
    }

    @MainThread
    public void g0(@NotNull y yVar) {
        f0.p(yVar, "directions");
        X(yVar.c(), yVar.b(), (h0) null);
    }

    @MainThread
    public void h0(@NotNull y yVar, @Nullable h0 h0Var) {
        f0.p(yVar, "directions");
        X(yVar.c(), yVar.b(), h0Var);
    }

    @MainThread
    public void i0(@NotNull y yVar, @NotNull Navigator.a aVar) {
        f0.p(yVar, "directions");
        f0.p(aVar, "navigatorExtras");
        Y(yVar.c(), yVar.b(), (h0) null, aVar);
    }

    @JvmOverloads
    public final void j0(@NotNull String str) {
        f0.p(str, "route");
        n0(this, str, (h0) null, (Navigator.a) null, 6, (Object) null);
    }

    @JvmOverloads
    public final void k0(@NotNull String str, @Nullable h0 h0Var) {
        f0.p(str, "route");
        n0(this, str, h0Var, (Navigator.a) null, 4, (Object) null);
    }

    @JvmOverloads
    public final void l0(@NotNull String str, @Nullable h0 h0Var, @Nullable Navigator.a aVar) {
        f0.p(str, "route");
        w.a.C0116a aVar2 = w.a.f12787d;
        Uri parse = Uri.parse(NavDestination.f12551j.a(str));
        f0.h(parse, "Uri.parse(this)");
        e0(aVar2.c(parse).a(), h0Var, aVar);
    }

    public final void m0(@NotNull String str, @NotNull gm.l<? super NavOptionsBuilder, d1> lVar) {
        f0.p(str, "route");
        f0.p(lVar, "builder");
        n0(this, str, i0.a(lVar), (Navigator.a) null, 4, (Object) null);
    }

    public void q(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f12510r.add(bVar);
        if (!C().isEmpty()) {
            NavBackStackEntry t10 = C().t();
            bVar.a(this, t10.f(), t10.d());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
        r0 = r0.getIntent();
     */
    @androidx.annotation.MainThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean q0() {
        /*
            r2 = this;
            int r0 = r2.J()
            r1 = 1
            if (r0 != r1) goto L_0x002c
            android.app.Activity r0 = r2.f12494b
            r1 = 0
            if (r0 == 0) goto L_0x0017
            android.content.Intent r0 = r0.getIntent()
            if (r0 == 0) goto L_0x0017
            android.os.Bundle r0 = r0.getExtras()
            goto L_0x0018
        L_0x0017:
            r0 = r1
        L_0x0018:
            if (r0 == 0) goto L_0x0020
            java.lang.String r1 = "android-support-nav:controller:deepLinkIds"
            int[] r1 = r0.getIntArray(r1)
        L_0x0020:
            if (r1 == 0) goto L_0x0027
            boolean r0 = r2.T0()
            return r0
        L_0x0027:
            boolean r0 = r2.U0()
            return r0
        L_0x002c:
            boolean r0 = r2.s0()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.q0():boolean");
    }

    @MainThread
    public final boolean r(@IdRes int i10) {
        return t(i10) && v();
    }

    @MainThread
    public final boolean s(@NotNull String str) {
        f0.p(str, "route");
        return r(NavDestination.f12551j.a(str).hashCode());
    }

    @MainThread
    public boolean s0() {
        if (C().isEmpty()) {
            return false;
        }
        NavDestination I2 = I();
        f0.m(I2);
        return t0(I2.w(), true);
    }

    @MainThread
    public boolean t0(@IdRes int i10, boolean z10) {
        return u0(i10, z10, false);
    }

    @NotNull
    public t u() {
        return new t(this);
    }

    @MainThread
    public boolean u0(@IdRes int i10, boolean z10, boolean z11) {
        return A0(i10, z10, z11) && v();
    }

    @MainThread
    @JvmOverloads
    public final boolean v0(@NotNull String str, boolean z10) {
        f0.p(str, "route");
        return x0(this, str, z10, false, 4, (Object) null);
    }

    @MainThread
    @JvmOverloads
    public final boolean w0(@NotNull String str, boolean z10, boolean z11) {
        f0.p(str, "route");
        return u0(NavDestination.f12551j.a(str).hashCode(), z10, z11);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void x(boolean z10) {
        this.f12514v = z10;
        X0();
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final NavDestination y(@IdRes int i10) {
        NavDestination navDestination;
        NavGraph navGraph = this.f12496d;
        if (navGraph == null) {
            return null;
        }
        f0.m(navGraph);
        if (navGraph.w() == i10) {
            return this.f12496d;
        }
        NavBackStackEntry u10 = C().u();
        if (u10 == null || (navDestination = u10.f()) == null) {
            navDestination = this.f12496d;
            f0.m(navDestination);
        }
        return z(navDestination, i10);
    }

    public final void y0(@NotNull NavBackStackEntry navBackStackEntry, @NotNull gm.a<d1> aVar) {
        f0.p(navBackStackEntry, "popUpTo");
        f0.p(aVar, "onComplete");
        int indexOf = C().indexOf(navBackStackEntry);
        if (indexOf < 0) {
            Log.i(H, "Ignoring pop of " + navBackStackEntry + " as it was not found on the current back stack");
            return;
        }
        int i10 = indexOf + 1;
        if (i10 != C().size()) {
            A0(C().get(i10).f().w(), true, false);
        }
        E0(this, navBackStackEntry, false, (i) null, 6, (Object) null);
        aVar.invoke();
        X0();
        v();
    }
}
