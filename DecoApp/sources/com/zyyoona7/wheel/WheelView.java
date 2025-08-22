package com.zyyoona7.wheel;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.media.AudioManager;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import android.widget.SeekBar;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.IntRange;
import androidx.annotation.RawRes;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.tplink.design.picker.internal.TPWheelExtViewKt;
import com.tplink.design.util.accessibility.g;
import com.zyyoona7.wheel.adapter.a;
import gm.l;
import gm.p;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.d1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000®\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bF\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u0000 Â\u00032\u00020\u00012\u00020\u00022\u00020\u0003:\fÃ\u0003Ä\u0003Å\u0003Æ\u0003Ç\u0003È\u0003B*\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\t\b\u0002\u0010¿\u0003\u001a\u00020\u000b¢\u0006\u0006\bÀ\u0003\u0010Á\u0003J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0002J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000bH\u0002J\b\u0010\u0016\u001a\u00020\u0004H\u0002J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u001a\u001a\u00020\u0004H\u0002J\b\u0010\u001b\u001a\u00020\u0004H\u0002J\b\u0010\u001c\u001a\u00020\u0004H\u0002J\u0010\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0011H\u0002J\b\u0010\u001f\u001a\u00020\u000bH\u0002J\b\u0010 \u001a\u00020\u0004H\u0002J\b\u0010!\u001a\u00020\u0004H\u0002J\b\u0010\"\u001a\u00020\u0004H\u0002J\b\u0010#\u001a\u00020\u0004H\u0002J\b\u0010$\u001a\u00020\u0004H\u0002J\b\u0010%\u001a\u00020\u0004H\u0002J\u0014\u0010(\u001a\u00020\u000b2\n\u0010'\u001a\u0006\u0012\u0002\b\u00030&H\u0002J\u0014\u0010)\u001a\u00020\u000b2\n\u0010'\u001a\u0006\u0012\u0002\b\u00030&H\u0002J\b\u0010*\u001a\u00020\u0004H\u0002J\b\u0010+\u001a\u00020\u0004H\u0002J\u0010\u0010.\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H\u0002J\u0010\u0010/\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H\u0002J\u0010\u00100\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H\u0002J\u0010\u00101\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H\u0002J\u0010\u00102\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H\u0002J\u0012\u00104\u001a\u00020\u00112\b\u00103\u001a\u0004\u0018\u00010\u0011H\u0002J(\u00108\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,2\u0006\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u000bH\u0002J8\u0010>\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,2\u0006\u00109\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020\u000bH\u0002J(\u0010?\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,2\u0006\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u000bH\u0002JH\u0010C\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,2\u0006\u00109\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00142\u0006\u0010B\u001a\u00020\u00142\u0006\u0010=\u001a\u00020\u000bH\u0002J8\u0010D\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,2\u0006\u00109\u001a\u00020\u00112\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00142\u0006\u0010B\u001a\u00020\u00142\u0006\u0010=\u001a\u00020\u000bH\u0002J\u0010\u0010E\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u000bH\u0002J\u0010\u0010=\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020FH\u0002J\b\u0010H\u001a\u00020\u0004H\u0002J\b\u0010I\u001a\u00020\u0004H\u0002J\b\u0010J\u001a\u00020\u0004H\u0002J\b\u0010K\u001a\u00020\u0004H\u0002J\b\u0010L\u001a\u00020\u0004H\u0002J\u0010\u0010O\u001a\u00020\u00042\u0006\u0010N\u001a\u00020MH\u0002J\u0010\u0010Q\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u0017H\u0002J\u0010\u0010S\u001a\u00020\u00042\u0006\u0010R\u001a\u00020\u000bH\u0002J\u0010\u0010U\u001a\u00020\u00042\u0006\u0010T\u001a\u00020\u000bH\u0002J\b\u0010V\u001a\u00020\u0004H\u0002J\b\u0010W\u001a\u00020\u0017H\u0002J\b\u0010X\u001a\u00020\u0004H\u0002J\b\u0010Y\u001a\u00020\u0004H\u0002J\b\u0010Z\u001a\u00020\u0004H\u0002J\u0014\u0010[\u001a\u00020\u00172\n\u0010'\u001a\u0006\u0012\u0002\b\u00030&H\u0002J\u0010\u0010]\u001a\u00020\u000b2\u0006\u0010\\\u001a\u00020\u000bH\u0002J\u0018\u0010`\u001a\u00020\u000b2\u0006\u0010^\u001a\u00020\u000b2\u0006\u0010_\u001a\u00020\u000bH\u0002J\u0010\u0010b\u001a\u00020\u000b2\u0006\u0010a\u001a\u00020\u000bH\u0002J\b\u0010c\u001a\u00020\u000bH\u0002J\u0010\u0010d\u001a\u00020\u00172\u0006\u0010\\\u001a\u00020\u000bH\u0002J\u0010\u0010e\u001a\u00020\u000b2\u0006\u0010\\\u001a\u00020\u000bH\u0002J\b\u0010f\u001a\u00020\u000bH\u0002J\b\u0010g\u001a\u00020\u0004H\u0002J\u0010\u0010g\u001a\u00020\u00042\u0006\u0010h\u001a\u00020\u0017H\u0002J\b\u0010i\u001a\u00020\u0004H\u0002J\b\u0010j\u001a\u00020\u0004H\u0002J\b\u0010k\u001a\u00020\u0004H\u0002J\b\u0010l\u001a\u00020\u0004H\u0002J\b\u0010m\u001a\u00020\u0004H\u0002J\b\u0010n\u001a\u00020\u0004H\u0002J\u0010\u0010o\u001a\u00020\u00042\u0006\u0010\\\u001a\u00020\u000bH\u0002J\u0010\u0010p\u001a\u00020\u000b2\u0006\u0010\\\u001a\u00020\u000bH\u0002J\b\u0010q\u001a\u00020\u0017H\u0002J\u0010\u0010r\u001a\u00020\u00172\u0006\u0010\\\u001a\u00020\u000bH\u0002J\u001c\u0010s\u001a\u00020\u00172\u0006\u0010\\\u001a\u00020\u000b2\n\u0010'\u001a\u0006\u0012\u0002\b\u00030&H\u0002J\u0010\u0010v\u001a\u00020\u00042\u0006\u0010u\u001a\u00020tH\u0002J\b\u0010w\u001a\u00020\u0004H\u0014J \u0010{\u001a\u00020\u00042\u0006\u0010x\u001a\u00020\u000b2\u0006\u0010y\u001a\u00020\u000b2\u0006\u0010z\u001a\u00020\u000bH\u0004J\u0018\u0010~\u001a\u00020\u00042\u0006\u0010|\u001a\u00020\u000b2\u0006\u0010}\u001a\u00020\u000bH\u0014J\u0010\u0010\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H\u0014J\u0015\u0010\u0001\u001a\u00020\u00172\n\u0010\u0001\u001a\u0005\u0018\u00010\u0001H\u0017J\t\u0010\u0001\u001a\u00020\u0004H\u0016J\t\u0010\u0001\u001a\u00020\u0004H\u0016J\u001e\u0010\u0001\u001a\u00020\u0004\"\u0005\b\u0000\u0010\u00012\u000e\u0010\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0001J\u0013\u0010\u0001\u001a\u00020\u00042\n\u0010'\u001a\u0006\u0012\u0002\b\u00030&J\r\u0010\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010&J\u0011\u0010\u0001\u001a\u00020\u00042\b\u0010\u0001\u001a\u00030\u0001J \u0010\u0001\u001a\u00020\u00042\u0017\u0010\u0001\u001a\u0012\u0012\u0007\u0012\u0005\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00110\u0001J\u0011\u0010\u0001\u001a\u00020\u00042\b\u0010\u0001\u001a\u00030\u0001J*\u0010\u0001\u001a\u00020\u00042!\u0010\u0001\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030&\u0012\u0007\u0012\u0005\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u000b0\u0001J\u0010\u0010\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020\u0014J\u0010\u0010\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020\u0014J\u001e\u0010\u0001\u001a\u00020\u00042\b\u0010\u0001\u001a\u00030\u00012\t\b\u0002\u0010\u0001\u001a\u00020\u0017H\u0007J\u0012\u0010\u0001\u001a\u00020\u00042\t\b\u0001\u0010\u0001\u001a\u00020\u000bJ\u0012\u0010¡\u0001\u001a\u00020\u00042\t\b\u0001\u0010 \u0001\u001a\u00020\u000bJ\u0010\u0010£\u0001\u001a\u00020\u00042\u0007\u0010¢\u0001\u001a\u00020\u0014J\u0010\u0010¥\u0001\u001a\u00020\u00042\u0007\u0010¤\u0001\u001a\u00020\u0014J\u0010\u0010§\u0001\u001a\u00020\u00042\u0007\u0010¦\u0001\u001a\u00020\u0014J\u0007\u0010\u0001\u001a\u00020\u0017J\u0010\u0010©\u0001\u001a\u00020\u00042\u0007\u0010¨\u0001\u001a\u00020\u0014J\u0012\u0010«\u0001\u001a\u00020\u00042\t\b\u0001\u0010ª\u0001\u001a\u00020\u000bJ\u0010\u0010­\u0001\u001a\u00020\u00042\u0007\u0010¬\u0001\u001a\u00020\u0014J\u0010\u0010¯\u0001\u001a\u00020\u00042\u0007\u0010®\u0001\u001a\u00020\u0014J\u0010\u0010±\u0001\u001a\u00020\u00042\u0007\u0010°\u0001\u001a\u00020\u0014J\u0012\u0010³\u0001\u001a\u00020\u00042\t\b\u0001\u0010²\u0001\u001a\u00020\u000bJ\u0010\u0010´\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020\u0014J\u0010\u0010µ\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020\u0014J\u0011\u0010¶\u0001\u001a\u00020\u00042\b\u0010\u0001\u001a\u00030\u0001J\u0011\u0010·\u0001\u001a\u00020\u00042\b\u0010\u0001\u001a\u00030\u0001J\u0012\u0010¹\u0001\u001a\u00020\u00042\t\b\u0001\u0010¸\u0001\u001a\u00020\u000bJ\u0012\u0010»\u0001\u001a\u00020\u00042\t\b\u0001\u0010º\u0001\u001a\u00020\u000bJ\u0010\u0010½\u0001\u001a\u00020\u00042\u0007\u0010¼\u0001\u001a\u00020\u0014J\u0010\u0010¿\u0001\u001a\u00020\u00042\u0007\u0010¾\u0001\u001a\u00020\u0014J'\u0010Â\u0001\u001a\u00020\u00042\u0006\u0010\\\u001a\u00020\u000b2\t\b\u0002\u0010À\u0001\u001a\u00020\u00172\t\b\u0002\u0010Á\u0001\u001a\u00020\u000bH\u0007J\u001f\u0010Å\u0001\u001a\u00020\u00042\t\b\u0003\u0010Ã\u0001\u001a\u00020\u000b2\t\b\u0001\u0010Ä\u0001\u001a\u00020\u000bH\u0007J'\u0010Å\u0001\u001a\u00020\u00042\t\b\u0003\u0010Ã\u0001\u001a\u00020\u000b2\t\b\u0001\u0010Ä\u0001\u001a\u00020\u000b2\u0006\u0010u\u001a\u00020tH\u0007J\u001f\u0010Æ\u0001\u001a\u00020\u00042\t\b\u0003\u0010Ã\u0001\u001a\u00020\u000b2\t\b\u0001\u0010Ä\u0001\u001a\u00020\u000bH\u0007J'\u0010Æ\u0001\u001a\u00020\u00042\t\b\u0003\u0010Ã\u0001\u001a\u00020\u000b2\t\b\u0001\u0010Ä\u0001\u001a\u00020\u000b2\u0006\u0010u\u001a\u00020tH\u0007J\u0007\u0010Ç\u0001\u001a\u00020\u000bJ\u0019\u0010È\u0001\u001a\u0004\u0018\u00018\u0000\"\u0005\b\u0000\u0010\u0001¢\u0006\u0006\bÈ\u0001\u0010É\u0001J!\u0010Ë\u0001\u001a\u0004\u0018\u00018\u0000\"\u0005\b\u0000\u0010Ê\u00012\u0006\u0010\\\u001a\u00020\u000b¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\u0007\u0010Í\u0001\u001a\u00020\u000bJ \u0010Ð\u0001\u001a\u00020\u000b2\n\u0010Î\u0001\u001a\u0005\u0018\u00010\u00012\t\b\u0002\u0010Ï\u0001\u001a\u00020\u0017H\u0017J\u0007\u0010Ñ\u0001\u001a\u00020\u0017J\t\u0010Ò\u0001\u001a\u00020\u000bH\u0004J\u0007\u0010Ó\u0001\u001a\u00020\u0014J\u0010\u0010Õ\u0001\u001a\u00020\u00042\u0007\u0010Ô\u0001\u001a\u00020\u0014J\u0012\u0010×\u0001\u001a\u00020\u00042\t\b\u0001\u0010Ö\u0001\u001a\u00020\u000bJ\u001d\u0010Ø\u0001\u001a\u00020\u00042\n\u0010'\u001a\u0006\u0012\u0002\b\u00030&2\u0006\u0010\\\u001a\u00020\u000bH\u0014J\u0012\u0010Ú\u0001\u001a\u00020\u00042\u0007\u0010Ù\u0001\u001a\u00020\u000bH\u0014J\u0012\u0010Ü\u0001\u001a\u00020\u00042\u0007\u0010Û\u0001\u001a\u00020\u000bH\u0014J\u001d\u0010Ý\u0001\u001a\u00020\u00042\n\u0010'\u001a\u0006\u0012\u0002\b\u00030&2\u0006\u0010\\\u001a\u00020\u000bH\u0014J\u001b\u0010à\u0001\u001a\u00020\u00042\u0007\u0010Þ\u0001\u001a\u00020\u000b2\u0007\u0010ß\u0001\u001a\u00020\u000bH\u0014J\u0013\u0010ã\u0001\u001a\u00020\u00042\n\u0010â\u0001\u001a\u0005\u0018\u00010á\u0001J\u0013\u0010æ\u0001\u001a\u00020\u00042\n\u0010å\u0001\u001a\u0005\u0018\u00010ä\u0001J\u0013\u0010é\u0001\u001a\u00020\u00042\n\u0010è\u0001\u001a\u0005\u0018\u00010ç\u0001J\n\u0010ë\u0001\u001a\u00030ê\u0001H\u0016R\u0017\u0010ì\u0001\u001a\u00020F8\u0002X\u0004¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R\u0018\u0010ï\u0001\u001a\u00030î\u00018\u0002X\u0004¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R\u0018\u0010ñ\u0001\u001a\u00030î\u00018\u0002X\u0004¢\u0006\b\n\u0006\bñ\u0001\u0010ð\u0001R\u0018\u0010ò\u0001\u001a\u00030î\u00018\u0002X\u0004¢\u0006\b\n\u0006\bò\u0001\u0010ð\u0001R\u0018\u0010ô\u0001\u001a\u00030ó\u00018\u0002X\u0004¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R\u0018\u0010ö\u0001\u001a\u00030ó\u00018\u0002X\u0004¢\u0006\b\n\u0006\bö\u0001\u0010õ\u0001R\u0018\u0010÷\u0001\u001a\u00030ó\u00018\u0002X\u0004¢\u0006\b\n\u0006\b÷\u0001\u0010õ\u0001R\u0019\u0010ø\u0001\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bø\u0001\u0010ù\u0001R\u0019\u0010ú\u0001\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bú\u0001\u0010ù\u0001R\u0019\u0010û\u0001\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bû\u0001\u0010ù\u0001R\u0019\u0010ü\u0001\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bü\u0001\u0010ù\u0001R\u0019\u0010ý\u0001\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bý\u0001\u0010ù\u0001R\u0019\u0010þ\u0001\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bþ\u0001\u0010ù\u0001R\u0019\u0010ÿ\u0001\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010ù\u0001R\u0019\u0010\u0002\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010ù\u0001R\u0019\u0010\u0002\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010ù\u0001R\u0019\u0010\u0002\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010ù\u0001R\u0019\u0010\u0002\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010ù\u0001R\u0019\u0010\u0002\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010ù\u0001R\u0019\u0010\u0002\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010ù\u0001R\u0019\u0010\u0002\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010ù\u0001R\u0017\u0010:\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b:\u0010ù\u0001R\u0019\u0010\u0002\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010ù\u0001R\u0017\u0010;\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b;\u0010ù\u0001R\u0018\u0010\u0002\u001a\u00030\u00028\u0002X\u0004¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u0018\u0010\u0002\u001a\u00030\u00028\u0002X\u0004¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u0015\u0010N\u001a\u00020M8\u0002X\u0004¢\u0006\u0007\n\u0005\bN\u0010\u0002R\u0017\u0010\u0002\u001a\u00020M8\u0002X\u0004¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u001c\u0010\u0002\u001a\u0005\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u0019\u0010\u0002\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010ù\u0001R\u0019\u0010\u0002\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010ù\u0001R\u0019\u0010\u0002\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010ù\u0001R\u0019\u0010\u0002\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010ù\u0001R\u0019\u0010Ù\u0001\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010ù\u0001R\u0019\u0010\u0002\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010ù\u0001R\u0019\u0010\u0002\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u001a\u0010\u0002\u001a\u00030\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u0019\u0010\u0002\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u0019\u0010\u0002\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R!\u0010¥\u0002\u001a\u00030 \u00028BX\u0002¢\u0006\u0010\n\u0006\b¡\u0002\u0010¢\u0002\u001a\u0006\b£\u0002\u0010¤\u0002R\u001f\u0010¦\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¦\u0002\u0010§\u0002R\u0019\u0010¨\u0002\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¨\u0002\u0010ù\u0001R\u0019\u0010©\u0002\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b©\u0002\u0010ù\u0001R\u0019\u0010ª\u0002\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bª\u0002\u0010ù\u0001R\u0017\u0010x\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bx\u0010ù\u0001R4\u0010­\u0002\u001a\u00030«\u00022\b\u0010¬\u0002\u001a\u00030«\u00028\u0006@FX\u000e¢\u0006\u0018\n\u0006\b­\u0002\u0010®\u0002\u001a\u0006\b¯\u0002\u0010°\u0002\"\u0006\b±\u0002\u0010²\u0002R2\u0010³\u0002\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\b³\u0002\u0010ù\u0001\u001a\u0006\b´\u0002\u0010µ\u0002\"\u0006\b¶\u0002\u0010·\u0002R2\u0010¸\u0002\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\b¸\u0002\u0010ù\u0001\u001a\u0006\b¹\u0002\u0010µ\u0002\"\u0006\b\u0001\u0010·\u0002R2\u0010º\u0002\u001a\u00020\u00172\u0007\u0010¬\u0002\u001a\u00020\u00178\u0006@FX\u000e¢\u0006\u0018\n\u0006\bº\u0002\u0010\u0002\u001a\u0006\bº\u0002\u0010»\u0002\"\u0006\b¼\u0002\u0010½\u0002R2\u0010¾\u0002\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\b¾\u0002\u0010ù\u0001\u001a\u0006\b¿\u0002\u0010µ\u0002\"\u0006\b\u0001\u0010·\u0002R4\u0010Á\u0002\u001a\u00030À\u00022\b\u0010¬\u0002\u001a\u00030À\u00028\u0006@FX\u000e¢\u0006\u0018\n\u0006\bÁ\u0002\u0010Â\u0002\u001a\u0006\bÃ\u0002\u0010Ä\u0002\"\u0006\bÅ\u0002\u0010Æ\u0002R2\u0010Ç\u0002\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\bÇ\u0002\u0010ù\u0001\u001a\u0006\bÈ\u0002\u0010µ\u0002\"\u0006\bÉ\u0002\u0010·\u0002R2\u0010Ê\u0002\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\bÊ\u0002\u0010ù\u0001\u001a\u0006\bË\u0002\u0010µ\u0002\"\u0006\bÌ\u0002\u0010·\u0002R2\u0010Í\u0002\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\bÍ\u0002\u0010ù\u0001\u001a\u0006\bÎ\u0002\u0010µ\u0002\"\u0006\b¥\u0001\u0010·\u0002R2\u0010Ï\u0002\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\bÏ\u0002\u0010ù\u0001\u001a\u0006\bÐ\u0002\u0010µ\u0002\"\u0006\b§\u0001\u0010·\u0002R\u0019\u0010\u0001\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0002R\u001c\u0010Ñ\u0002\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÑ\u0002\u0010Ò\u0002R\u001c\u0010Ó\u0002\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÓ\u0002\u0010Ò\u0002R2\u0010Ô\u0002\u001a\u00020\u00172\u0007\u0010¬\u0002\u001a\u00020\u00178\u0006@FX\u000e¢\u0006\u0018\n\u0006\bÔ\u0002\u0010\u0002\u001a\u0006\bÕ\u0002\u0010»\u0002\"\u0006\bÖ\u0002\u0010½\u0002R0\u0010\f\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0017\n\u0005\b\f\u0010ù\u0001\u001a\u0006\b×\u0002\u0010µ\u0002\"\u0006\bØ\u0002\u0010·\u0002R2\u0010Ù\u0002\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\bÙ\u0002\u0010ù\u0001\u001a\u0006\bÚ\u0002\u0010µ\u0002\"\u0006\b©\u0001\u0010·\u0002R2\u0010Û\u0002\u001a\u00020\u00172\u0007\u0010¬\u0002\u001a\u00020\u00178\u0006@FX\u000e¢\u0006\u0018\n\u0006\bÛ\u0002\u0010\u0002\u001a\u0006\bÛ\u0002\u0010»\u0002\"\u0006\bÜ\u0002\u0010½\u0002R2\u0010Ý\u0002\u001a\u00020\u00172\u0007\u0010¬\u0002\u001a\u00020\u00178\u0006@FX\u000e¢\u0006\u0018\n\u0006\bÝ\u0002\u0010\u0002\u001a\u0006\bÝ\u0002\u0010»\u0002\"\u0006\bÞ\u0002\u0010½\u0002R4\u0010ß\u0002\u001a\u00020\u000b2\t\b\u0001\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\bß\u0002\u0010ù\u0001\u001a\u0006\bà\u0002\u0010µ\u0002\"\u0006\bá\u0002\u0010·\u0002R2\u0010â\u0002\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\bâ\u0002\u0010ù\u0001\u001a\u0006\bã\u0002\u0010µ\u0002\"\u0006\b­\u0001\u0010·\u0002R4\u0010å\u0002\u001a\u00030ä\u00022\b\u0010¬\u0002\u001a\u00030ä\u00028\u0006@FX\u000e¢\u0006\u0018\n\u0006\bå\u0002\u0010æ\u0002\u001a\u0006\bç\u0002\u0010è\u0002\"\u0006\bé\u0002\u0010ê\u0002R2\u0010ë\u0002\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\bë\u0002\u0010ù\u0001\u001a\u0006\bì\u0002\u0010µ\u0002\"\u0006\b¯\u0001\u0010·\u0002R4\u0010î\u0002\u001a\u00030í\u00022\b\u0010¬\u0002\u001a\u00030í\u00028\u0006@FX\u000e¢\u0006\u0018\n\u0006\bî\u0002\u0010ï\u0002\u001a\u0006\bð\u0002\u0010ñ\u0002\"\u0006\bò\u0002\u0010ó\u0002R2\u0010ô\u0002\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\bô\u0002\u0010ù\u0001\u001a\u0006\bõ\u0002\u0010µ\u0002\"\u0006\b±\u0001\u0010·\u0002R2\u0010ö\u0002\u001a\u00020\u00172\u0007\u0010¬\u0002\u001a\u00020\u00178\u0006@FX\u000e¢\u0006\u0018\n\u0006\bö\u0002\u0010\u0002\u001a\u0006\bö\u0002\u0010»\u0002\"\u0006\b÷\u0002\u0010½\u0002R4\u0010ø\u0002\u001a\u00020\u000b2\t\b\u0001\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\bø\u0002\u0010ù\u0001\u001a\u0006\bù\u0002\u0010µ\u0002\"\u0006\bú\u0002\u0010·\u0002R2\u0010û\u0002\u001a\u00020\u00172\u0007\u0010¬\u0002\u001a\u00020\u00178\u0006@FX\u000e¢\u0006\u0018\n\u0006\bû\u0002\u0010\u0002\u001a\u0006\bû\u0002\u0010»\u0002\"\u0006\bü\u0002\u0010½\u0002R4\u0010þ\u0002\u001a\u00030ý\u00022\b\u0010¬\u0002\u001a\u00030ý\u00028\u0006@FX\u000e¢\u0006\u0018\n\u0006\bþ\u0002\u0010ÿ\u0002\u001a\u0006\b\u0003\u0010\u0003\"\u0006\b\u0003\u0010\u0003R2\u0010\u0003\u001a\u00020\u00142\u0007\u0010¬\u0002\u001a\u00020\u00148\u0006@FX\u000e¢\u0006\u0018\n\u0006\b\u0003\u0010\u0002\u001a\u0006\b\u0003\u0010\u0003\"\u0006\b\u0003\u0010\u0003R2\u0010\u0003\u001a\u00020\u00142\u0007\u0010¬\u0002\u001a\u00020\u00148\u0006@FX\u000e¢\u0006\u0018\n\u0006\b\u0003\u0010\u0002\u001a\u0006\b\u0003\u0010\u0003\"\u0006\b\u0003\u0010\u0003R2\u0010\u0003\u001a\u00020\u00172\u0007\u0010¬\u0002\u001a\u00020\u00178\u0006@FX\u000e¢\u0006\u0018\n\u0006\b\u0003\u0010\u0002\u001a\u0006\b\u0003\u0010»\u0002\"\u0006\b\u0003\u0010½\u0002R)\u0010\u0003\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0003\u0010\u0002\u001a\u0006\b\u0003\u0010»\u0002\"\u0006\b\u0003\u0010½\u0002R\u0017\u0010z\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bz\u0010ù\u0001R\u0017\u0010y\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\by\u0010ù\u0001R\u0019\u0010\u0003\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0003\u0010\u0002R\u0019\u0010\u0003\u001a\u00020t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0003\u0010\u0003R4\u0010\u0003\u001a\u00030ê\u00012\b\u0010¬\u0002\u001a\u00030ê\u00018\u0006@FX\u000e¢\u0006\u0018\n\u0006\b\u0003\u0010\u0003\u001a\u0006\b\u0003\u0010\u0003\"\u0006\b\u0003\u0010\u0003R4\u0010\u0003\u001a\u00030ê\u00012\b\u0010¬\u0002\u001a\u00030ê\u00018\u0006@FX\u000e¢\u0006\u0018\n\u0006\b\u0003\u0010\u0003\u001a\u0006\b\u0003\u0010\u0003\"\u0006\b\u0003\u0010\u0003R2\u0010\u0003\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\b\u0003\u0010ù\u0001\u001a\u0006\b\u0003\u0010µ\u0002\"\u0006\b´\u0001\u0010·\u0002R2\u0010\u0003\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\b\u0003\u0010ù\u0001\u001a\u0006\b\u0003\u0010µ\u0002\"\u0006\bµ\u0001\u0010·\u0002R2\u0010 \u0003\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\b \u0003\u0010ù\u0001\u001a\u0006\b¡\u0003\u0010µ\u0002\"\u0006\b½\u0001\u0010·\u0002R2\u0010¢\u0003\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\b¢\u0003\u0010ù\u0001\u001a\u0006\b£\u0003\u0010µ\u0002\"\u0006\b¿\u0001\u0010·\u0002R2\u0010¤\u0003\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\b¤\u0003\u0010ù\u0001\u001a\u0006\b¥\u0003\u0010µ\u0002\"\u0006\b¦\u0003\u0010·\u0002R2\u0010§\u0003\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\b§\u0003\u0010ù\u0001\u001a\u0006\b¨\u0003\u0010µ\u0002\"\u0006\b©\u0003\u0010·\u0002R2\u0010ª\u0003\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\bª\u0003\u0010ù\u0001\u001a\u0006\b«\u0003\u0010µ\u0002\"\u0006\b¬\u0003\u0010·\u0002R2\u0010­\u0003\u001a\u00020\u000b2\u0007\u0010¬\u0002\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0018\n\u0006\b­\u0003\u0010ù\u0001\u001a\u0006\b®\u0003\u0010µ\u0002\"\u0006\b¯\u0003\u0010·\u0002R\u001c\u0010â\u0001\u001a\u0005\u0018\u00010á\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010°\u0003R\u001c\u0010è\u0001\u001a\u0005\u0018\u00010ç\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bè\u0001\u0010±\u0003R\u001c\u0010å\u0001\u001a\u0005\u0018\u00010ä\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bå\u0001\u0010²\u0003R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010³\u0003R+\u0010\u0001\u001a\u0014\u0012\u0007\u0012\u0005\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010´\u0003R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010µ\u0003R5\u0010¶\u0003\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030&\u0012\u0007\u0012\u0005\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¶\u0003\u0010·\u0003R'\u0010¼\u0003\u001a\t\u0012\u0004\u0012\u00020\u00140¸\u00038BX\u0002¢\u0006\u0010\n\u0006\b¹\u0003\u0010¢\u0002\u001a\u0006\bº\u0003\u0010»\u0003R\u0017\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0018\u0010\u0002R\u001b\u0010½\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b½\u0003\u0010¾\u0003¨\u0006É\u0003"}, d2 = {"Lcom/zyyoona7/wheel/WheelView;", "Landroid/view/View;", "Ljava/lang/Runnable;", "Lcom/zyyoona7/wheel/adapter/a$a;", "Lkotlin/d1;", "initAccessibility", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "initAttrsAndDefault", "", "visibleItems", "adjustVisibleItems", "initValue", "initDefaultVolume", "remeasureTextSizeForAutoFit", "", "measureText", "textWidth", "", "resizeTextSize", "calculateTopAndBottomLimit", "", "isDataSetChanged", "calculateTextSizeAndItemHeight", "calculateLeftTextWidth", "calculateRightTextWidth", "calculateMaxTextWidth", "itemText", "calculateMainTextMaxWidthBySameWidthWithNum", "calculateMaxWidthNum", "calculateTextRect", "calculateLeftTextRect", "calculateRightTextRect", "calculateItemHeight", "calculateDrawStart", "calculateLimitY", "Lcom/zyyoona7/wheel/adapter/a;", "adapter", "maxScrollPosition", "minScrollPosition", "calculateScrollOffsetY", "updateTextAlign", "Landroid/graphics/Canvas;", "canvas", "drawCurtainRect", "drawDivider", "drawExtraText", "drawExtraLeftText", "drawExtraRightText", "oriText", "checkEllipseText", "index", "scrolledOffset", "scrolledItem", "drawNormalItem", "text", "clipTop", "clipBottom", "item2CenterOffsetY", "centerToBaselineY", "clipAndDrawNormalText", "drawCurvedItem", "rotateX", "offsetY", "offsetZ", "clipAndDrawCurvedText", "drawCurvedText", "getCenterToBaselineY", "Landroid/graphics/Paint;", "paint", "changeTypefaceIfBoldForSelectedItem", "resetTypefaceIfBoldForSelectedItem", "initVelocityTracker", "recycleVelocityTracker", "checkFinishedSelectedPosition", "Landroid/widget/OverScroller;", "scroller", "updateScrollOffsetY", "isAnimate", "adjustScrollOffsetY", "deltaY", "adjustScroll", "distance", "doScroll", "correctScrollBoundary", "isScrollYInvalid", "invalidateIfYChanged", "observeItemChanged", "playScrollSoundEffect", "checkSelectedPositionInRange", "position", "calculateItemDistance", "dataHeight", "deltaDistance", "calculateCyclicDeltaDistance", "remainder", "calculateDistanceToEndPoint", "getCurrentPosition", "isScrollOffsetYInRange", "getShouldScrollOffsetY", "dividedItemHeight", "forceFinishScroll", "isMarkForceFinish", "abortFinishScroll", "checkResetPosition", "notifyChanged", "notifyDataSetChanged", "notifyTextAlignChanged", "notifyCyclicChanged", "postSelectedPosition", "checkPositionInSelectedRange", "isSelectedRangeInvalid", "isLessThanMinSelected", "isMoreThanMaxSelected", "Lcom/zyyoona7/wheel/WheelView$OverRangeMode;", "overRangeMode", "resetAdapterDataRange", "onDetachedFromWindow", "selectedPosition", "minSelectedPosition", "maxSelectedPosition", "initSelectedPositionAndRange", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "onDraw", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "run", "onFinishScroll", "T", "", "data", "setData", "setAdapter", "getAdapter", "Lcom/zyyoona7/wheel/formatter/c;", "textFormatter", "setTextFormatter", "Lkotlin/Function1;", "", "formatterBlock", "Lcom/zyyoona7/wheel/adapter/b;", "itemIndexer", "setItemIndexer", "Lkotlin/Function2;", "indexerBlock", "textSizeSp", "setTextSize", "minTextSizeSp", "setMinTextSize", "Landroid/graphics/Typeface;", "typeface", "isBoldForSelectedItem", "setTypeface", "normalColorRes", "setNormalTextColorRes", "selectedColorRes", "setSelectedTextColorRes", "textPaddingDp", "setTextPadding", "textPaddingLeftDp", "setTextPaddingLeft", "textPaddingRightDp", "setTextPaddingRight", "lineSpacingDp", "setLineSpacing", "dividerColorRes", "setDividerColorRes", "dividerHeightDp", "setDividerHeight", "dividerPaddingDp", "setDividerPadding", "offsetYDp", "setDividerOffsetY", "curtainColorRes", "setCurtainColorRes", "setLeftTextSize", "setRightTextSize", "setLeftTypeface", "setRightTypeface", "leftTextColorRes", "setLeftTextColorRes", "rightTextColorRes", "setRightTextColorRes", "marginRightDp", "setLeftTextMarginRight", "marginLeftDp", "setRightTextMarginLeft", "isSmoothScroll", "smoothDuration", "setSelectedPosition", "min", "max", "setSelectedRange", "setSelectableRange", "getSelectedPosition", "getSelectedItem", "()Ljava/lang/Object;", "V", "getItem", "(I)Ljava/lang/Object;", "getItemCount", "item", "isCompareFormatText", "indexOf", "hasItemIndexer", "getItemHeight", "getSoundVolume", "playVolume", "setSoundVolume", "soundRes", "setSoundResource", "updateContentDescription", "scrollOffsetY", "onWheelScrollChanged", "state", "onWheelScrollStateChanged", "onItemSelected", "oldPosition", "newPosition", "onItemChanged", "Lvk/b;", "itemSelectedListener", "setOnItemSelectedListener", "Lvk/a;", "itemPositionChangedListener", "setOnItemPositionChangedListener", "Lvk/c;", "scrollChangedListener", "setOnScrollChangedListener", "", "getAccessibilityClassName", "normalPaint", "Landroid/graphics/Paint;", "Landroid/text/TextPaint;", "mainTextPaint", "Landroid/text/TextPaint;", "leftTextPaint", "rightTextPaint", "Landroid/graphics/Rect;", "mainTextRect", "Landroid/graphics/Rect;", "leftTextRect", "rightTextRect", "mainTextMaxWidth", "I", "originTextMaxWidth", "leftTextWidth", "rightTextWidth", "itemHeight", "mainTextHeight", "leftTextHeight", "rightTextHeight", "curvedArcWidth", "textDrawStartX", "centerY", "selectedItemTopLimit", "selectedItemBottomLimit", "clipLeft", "clipRight", "Landroid/graphics/Camera;", "cameraForCurved", "Landroid/graphics/Camera;", "Landroid/graphics/Matrix;", "matrixForCurved", "Landroid/graphics/Matrix;", "Landroid/widget/OverScroller;", "adjustScroller", "Landroid/view/VelocityTracker;", "velocityTracker", "Landroid/view/VelocityTracker;", "maxFlingVelocity", "minFlingVelocity", "minScrollY", "maxScrollY", "scrolledY", "lastTouchY", "F", "", "downStartTime", "J", "isForceFinishScroll", "Z", "isFlingScroll", "Lwk/a;", "soundHelper$delegate", "Lkotlin/p;", "getSoundHelper", "()Lwk/a;", "soundHelper", "wheelAdapter", "Lcom/zyyoona7/wheel/adapter/a;", "currentScrollPosition", "itemChangedPosition", "currentScrollState", "Lcom/zyyoona7/wheel/WheelView$MeasureType;", "value", "maxTextWidthMeasureType", "Lcom/zyyoona7/wheel/WheelView$MeasureType;", "getMaxTextWidthMeasureType", "()Lcom/zyyoona7/wheel/WheelView$MeasureType;", "setMaxTextWidthMeasureType", "(Lcom/zyyoona7/wheel/WheelView$MeasureType;)V", "gravity", "getGravity", "()I", "setGravity", "(I)V", "textSize", "getTextSize", "isAutoFitTextSize", "()Z", "setAutoFitTextSize", "(Z)V", "minTextSize", "getMinTextSize", "Landroid/graphics/Paint$Align;", "textAlign", "Landroid/graphics/Paint$Align;", "getTextAlign", "()Landroid/graphics/Paint$Align;", "setTextAlign", "(Landroid/graphics/Paint$Align;)V", "normalTextColor", "getNormalTextColor", "setNormalTextColor", "selectedTextColor", "getSelectedTextColor", "setSelectedTextColor", "textPaddingLeft", "getTextPaddingLeft", "textPaddingRight", "getTextPaddingRight", "normalTypeface", "Landroid/graphics/Typeface;", "boldTypeface", "drawDebugRectEnabled", "getDrawDebugRectEnabled", "setDrawDebugRectEnabled", "getVisibleItems", "setVisibleItems", "lineSpacing", "getLineSpacing", "isCyclic", "setCyclic", "isShowDivider", "setShowDivider", "dividerColor", "getDividerColor", "setDividerColor", "dividerHeight", "getDividerHeight", "Lcom/zyyoona7/wheel/WheelView$DividerType;", "dividerType", "Lcom/zyyoona7/wheel/WheelView$DividerType;", "getDividerType", "()Lcom/zyyoona7/wheel/WheelView$DividerType;", "setDividerType", "(Lcom/zyyoona7/wheel/WheelView$DividerType;)V", "dividerPadding", "getDividerPadding", "Landroid/graphics/Paint$Cap;", "dividerCap", "Landroid/graphics/Paint$Cap;", "getDividerCap", "()Landroid/graphics/Paint$Cap;", "setDividerCap", "(Landroid/graphics/Paint$Cap;)V", "dividerOffsetY", "getDividerOffsetY", "isShowCurtain", "setShowCurtain", "curtainColor", "getCurtainColor", "setCurtainColor", "isCurved", "setCurved", "Lcom/zyyoona7/wheel/WheelView$CurvedArcDirection;", "curvedArcDirection", "Lcom/zyyoona7/wheel/WheelView$CurvedArcDirection;", "getCurvedArcDirection", "()Lcom/zyyoona7/wheel/WheelView$CurvedArcDirection;", "setCurvedArcDirection", "(Lcom/zyyoona7/wheel/WheelView$CurvedArcDirection;)V", "curvedArcDirectionFactor", "getCurvedArcDirectionFactor", "()F", "setCurvedArcDirectionFactor", "(F)V", "refractRatio", "getRefractRatio", "setRefractRatio", "isSoundEffect", "setSoundEffect", "isResetSelectedPosition", "setResetSelectedPosition", "isHideOverRangeItem", "mOverRangeMode", "Lcom/zyyoona7/wheel/WheelView$OverRangeMode;", "leftText", "Ljava/lang/CharSequence;", "getLeftText", "()Ljava/lang/CharSequence;", "setLeftText", "(Ljava/lang/CharSequence;)V", "rightText", "getRightText", "setRightText", "leftTextSize", "getLeftTextSize", "rightTextSize", "getRightTextSize", "leftTextMarginRight", "getLeftTextMarginRight", "rightTextMarginLeft", "getRightTextMarginLeft", "leftTextColor", "getLeftTextColor", "setLeftTextColor", "rightTextColor", "getRightTextColor", "setRightTextColor", "leftTextGravity", "getLeftTextGravity", "setLeftTextGravity", "rightTextGravity", "getRightTextGravity", "setRightTextGravity", "Lvk/b;", "Lvk/c;", "Lvk/a;", "Lcom/zyyoona7/wheel/formatter/c;", "Lgm/l;", "Lcom/zyyoona7/wheel/adapter/b;", "itemIndexerBlock", "Lgm/p;", "Landroid/util/SparseArray;", "resizeArray$delegate", "getResizeArray", "()Landroid/util/SparseArray;", "resizeArray", "selectedPositionRunnable", "Ljava/lang/Runnable;", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", "a", "CurvedArcDirection", "DividerType", "MeasureType", "OverRangeMode", "b", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class WheelView extends View implements Runnable, a.C0528a {
    public static final int CURVED_ARC_DIRECTION_CENTER = 1;
    public static final int CURVED_ARC_DIRECTION_LEFT = 0;
    public static final int CURVED_ARC_DIRECTION_RIGHT = 2;
    @NotNull
    public static final a Companion = new a((u) null);
    public static final long DEFAULT_CLICK_CONFIRM = 120;
    public static final float DEFAULT_CURVED_FACTOR = 0.75f;
    /* access modifiers changed from: private */
    public static final int DEFAULT_DIVIDER_HEIGHT = dp2px(1.0f);
    /* access modifiers changed from: private */
    public static final int DEFAULT_LINE_SPACING = dp2px(2.0f);
    /* access modifiers changed from: private */
    public static final int DEFAULT_MIN_TEXT_SIZE = sp2px(6.0f);
    public static final int DEFAULT_NORMAL_TEXT_COLOR = -12303292;
    public static final float DEFAULT_REFRACT_RATIO = 1.0f;
    public static final int DEFAULT_SCROLL_DURATION = 250;
    public static final int DEFAULT_SELECTED_TEXT_COLOR = -16777216;
    /* access modifiers changed from: private */
    public static final int DEFAULT_TEXT_PADDING = dp2px(2.0f);
    /* access modifiers changed from: private */
    public static final int DEFAULT_TEXT_SIZE = sp2px(15.0f);
    public static final int DEFAULT_VISIBLE_ITEM = 5;
    public static final int DIVIDER_FILL = 0;
    public static final int DIVIDER_WRAP = 1;
    public static final int DIVIDER_WRAP_ALL = 2;
    public static final int MEASURED_BY_DEFAULT = 3;
    public static final int MEASURED_BY_MAX_LENGTH = 2;
    public static final int MEASURED_BY_MAX_LENGTH_WITH_NUM = 5;
    public static final int MEASURED_BY_SAME_WIDTH = 1;
    public static final int MEASURED_BY_SAME_WIDTH_WITH_NUM = 4;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SCROLLING = 2;
    @NotNull
    private static final String TAG = "WheelView";
    public static final int TEXT_ALIGN_CENTER = 1;
    public static final int TEXT_ALIGN_LEFT = 0;
    public static final int TEXT_ALIGN_RIGHT = 2;
    @NotNull
    private final OverScroller adjustScroller;
    @Nullable
    private Typeface boldTypeface;
    @NotNull
    private final Camera cameraForCurved;
    private int centerY;
    private int clipBottom;
    private int clipLeft;
    private int clipRight;
    private int clipTop;
    private int currentScrollPosition;
    private int currentScrollState;
    @ColorInt
    private int curtainColor;
    @NotNull
    private CurvedArcDirection curvedArcDirection;
    private float curvedArcDirectionFactor;
    private int curvedArcWidth;
    @NotNull
    private Paint.Cap dividerCap;
    private int dividerColor;
    private int dividerHeight;
    private int dividerOffsetY;
    private int dividerPadding;
    @NotNull
    private DividerType dividerType;
    private long downStartTime;
    private boolean drawDebugRectEnabled;
    @Nullable
    private l<Object, String> formatterBlock;
    private int gravity;
    private boolean isAutoFitTextSize;
    private boolean isBoldForSelectedItem;
    private boolean isCurved;
    private boolean isCyclic;
    private boolean isDataSetChanged;
    private boolean isFlingScroll;
    private boolean isForceFinishScroll;
    private boolean isHideOverRangeItem;
    private boolean isResetSelectedPosition;
    private boolean isShowCurtain;
    private boolean isShowDivider;
    private boolean isSoundEffect;
    private int itemChangedPosition;
    private int itemHeight;
    @Nullable
    private com.zyyoona7.wheel.adapter.b itemIndexer;
    @Nullable
    private p<? super com.zyyoona7.wheel.adapter.a<?>, Object, Integer> itemIndexerBlock;
    @Nullable
    private vk.a itemPositionChangedListener;
    @Nullable
    private vk.b itemSelectedListener;
    private float lastTouchY;
    @NotNull
    private CharSequence leftText;
    private int leftTextColor;
    private int leftTextGravity;
    private int leftTextHeight;
    private int leftTextMarginRight;
    @NotNull
    private final TextPaint leftTextPaint;
    @NotNull
    private final Rect leftTextRect;
    private int leftTextSize;
    private int leftTextWidth;
    private int lineSpacing;
    @NotNull
    private OverRangeMode mOverRangeMode;
    private int mainTextHeight;
    private int mainTextMaxWidth;
    @NotNull
    private final TextPaint mainTextPaint;
    @NotNull
    private final Rect mainTextRect;
    @NotNull
    private final Matrix matrixForCurved;
    private int maxFlingVelocity;
    private int maxScrollY;
    private int maxSelectedPosition;
    @NotNull
    private MeasureType maxTextWidthMeasureType;
    private int minFlingVelocity;
    private int minScrollY;
    private int minSelectedPosition;
    private int minTextSize;
    @NotNull
    private final Paint normalPaint;
    @ColorInt
    private int normalTextColor;
    @Nullable
    private Typeface normalTypeface;
    private int originTextMaxWidth;
    private float refractRatio;
    @NotNull
    private final kotlin.p resizeArray$delegate;
    @NotNull
    private CharSequence rightText;
    private int rightTextColor;
    private int rightTextGravity;
    private int rightTextHeight;
    private int rightTextMarginLeft;
    @NotNull
    private final TextPaint rightTextPaint;
    @NotNull
    private final Rect rightTextRect;
    private int rightTextSize;
    private int rightTextWidth;
    @Nullable
    private vk.c scrollChangedListener;
    private int scrollOffsetY;
    private int scrolledY;
    @NotNull
    private final OverScroller scroller;
    private int selectedItemBottomLimit;
    private int selectedItemTopLimit;
    private int selectedPosition;
    @Nullable
    private Runnable selectedPositionRunnable;
    @ColorInt
    private int selectedTextColor;
    @NotNull
    private final kotlin.p soundHelper$delegate;
    @NotNull
    private Paint.Align textAlign;
    private int textDrawStartX;
    @Nullable
    private com.zyyoona7.wheel.formatter.c textFormatter;
    private int textPaddingLeft;
    private int textPaddingRight;
    private int textSize;
    @Nullable
    private VelocityTracker velocityTracker;
    private int visibleItems;
    /* access modifiers changed from: private */
    @Nullable
    public com.zyyoona7.wheel.adapter.a<?> wheelAdapter;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/zyyoona7/wheel/WheelView$CurvedArcDirection;", "", "(Ljava/lang/String;I)V", "LEFT", "CENTER", "RIGHT", "libtpdesign_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum CurvedArcDirection {
        LEFT,
        CENTER,
        RIGHT
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/zyyoona7/wheel/WheelView$DividerType;", "", "(Ljava/lang/String;I)V", "FILL", "WRAP", "WRAP_ALL", "libtpdesign_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum DividerType {
        FILL,
        WRAP,
        WRAP_ALL
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/zyyoona7/wheel/WheelView$MeasureType;", "", "(Ljava/lang/String;I)V", "SAME_WIDTH", "MAX_LENGTH", "DEFAULT", "SAME_WIDTH_WITH_NUM", "MAX_LENGTH_WITH_NUM", "libtpdesign_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum MeasureType {
        SAME_WIDTH,
        MAX_LENGTH,
        DEFAULT,
        SAME_WIDTH_WITH_NUM,
        MAX_LENGTH_WITH_NUM
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/zyyoona7/wheel/WheelView$OverRangeMode;", "", "(Ljava/lang/String;I)V", "NORMAL", "CANT_SCROLL", "HIDE_ITEM", "libtpdesign_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum OverRangeMode {
        NORMAL,
        CANT_SCROLL,
        HIDE_ITEM
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b?\u0010@J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0005J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0005J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0007J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0007J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0006H\u0007J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0006H\u0007R\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0019\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u001b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\u001d\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018R\u0017\u0010\u001f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\u0018R\u0014\u0010!\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b!\u0010\u0016R\u0014\u0010\"\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\"\u0010\u0016R\u0014\u0010#\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b#\u0010\u0016R\u0014\u0010%\u001a\u00020$8\u0006XT¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b)\u0010\u0016R\u0014\u0010*\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010+\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b+\u0010\u0016R\u0014\u0010,\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b,\u0010\u0016R\u0014\u0010-\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b-\u0010\u0016R\u0014\u0010.\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b.\u0010\u0016R\u0014\u0010/\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b/\u0010\u0016R\u0014\u00100\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b0\u0010\u0016R\u0014\u00101\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b1\u0010\u0016R\u0014\u00102\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b2\u0010\u0016R\u0014\u00103\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b3\u0010\u0016R\u0014\u00104\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b4\u0010\u0016R\u0014\u00105\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b5\u0010\u0016R\u0014\u00106\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b6\u0010\u0016R\u0014\u00107\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b7\u0010\u0016R\u0014\u00108\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b8\u0010\u0016R\u0014\u0010:\u001a\u0002098\u0002XT¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b<\u0010\u0016R\u0014\u0010=\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b=\u0010\u0016R\u0014\u0010>\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b>\u0010\u0016¨\u0006A"}, d2 = {"Lcom/zyyoona7/wheel/WheelView$a;", "", "Lkotlin/d1;", "l", "", "dp", "", "f", "sp", "m", "gravity", "e", "align", "Landroid/graphics/Paint$Align;", "d", "direction", "Lcom/zyyoona7/wheel/WheelView$CurvedArcDirection;", "b", "dividerType", "Lcom/zyyoona7/wheel/WheelView$DividerType;", "c", "DEFAULT_LINE_SPACING", "I", "h", "()I", "DEFAULT_TEXT_SIZE", "k", "DEFAULT_MIN_TEXT_SIZE", "i", "DEFAULT_TEXT_PADDING", "j", "DEFAULT_DIVIDER_HEIGHT", "g", "CURVED_ARC_DIRECTION_CENTER", "CURVED_ARC_DIRECTION_LEFT", "CURVED_ARC_DIRECTION_RIGHT", "", "DEFAULT_CLICK_CONFIRM", "J", "DEFAULT_CURVED_FACTOR", "F", "DEFAULT_NORMAL_TEXT_COLOR", "DEFAULT_REFRACT_RATIO", "DEFAULT_SCROLL_DURATION", "DEFAULT_SELECTED_TEXT_COLOR", "DEFAULT_VISIBLE_ITEM", "DIVIDER_FILL", "DIVIDER_WRAP", "DIVIDER_WRAP_ALL", "MEASURED_BY_DEFAULT", "MEASURED_BY_MAX_LENGTH", "MEASURED_BY_MAX_LENGTH_WITH_NUM", "MEASURED_BY_SAME_WIDTH", "MEASURED_BY_SAME_WIDTH_WITH_NUM", "SCROLL_STATE_DRAGGING", "SCROLL_STATE_IDLE", "SCROLL_STATE_SCROLLING", "", "TAG", "Ljava/lang/String;", "TEXT_ALIGN_CENTER", "TEXT_ALIGN_LEFT", "TEXT_ALIGN_RIGHT", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        /* access modifiers changed from: private */
        public final void l() {
            Log.e(WheelView.TAG, "the WheelView adapter is null.");
        }

        @JvmStatic
        @NotNull
        public final CurvedArcDirection b(int i10) {
            return i10 != 0 ? i10 != 2 ? CurvedArcDirection.CENTER : CurvedArcDirection.RIGHT : CurvedArcDirection.LEFT;
        }

        @JvmStatic
        @NotNull
        public final DividerType c(int i10) {
            return i10 != 1 ? i10 != 2 ? DividerType.FILL : DividerType.WRAP_ALL : DividerType.WRAP;
        }

        @JvmStatic
        @NotNull
        public final Paint.Align d(int i10) {
            return i10 != 0 ? i10 != 2 ? Paint.Align.CENTER : Paint.Align.RIGHT : Paint.Align.LEFT;
        }

        @JvmStatic
        public final int e(int i10) {
            if (i10 != 1) {
                return i10 != 2 ? 17 : 80;
            }
            return 48;
        }

        /* access modifiers changed from: protected */
        @JvmStatic
        public final int f(float f10) {
            return (int) TypedValue.applyDimension(1, f10, Resources.getSystem().getDisplayMetrics());
        }

        public final int g() {
            return WheelView.DEFAULT_DIVIDER_HEIGHT;
        }

        public final int h() {
            return WheelView.DEFAULT_LINE_SPACING;
        }

        public final int i() {
            return WheelView.DEFAULT_MIN_TEXT_SIZE;
        }

        public final int j() {
            return WheelView.DEFAULT_TEXT_PADDING;
        }

        public final int k() {
            return WheelView.DEFAULT_TEXT_SIZE;
        }

        /* access modifiers changed from: protected */
        @JvmStatic
        public final int m(float f10) {
            return (int) TypedValue.applyDimension(2, f10, Resources.getSystem().getDisplayMetrics());
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"Lcom/zyyoona7/wheel/WheelView$b;", "Landroid/view/animation/Interpolator;", "", "input", "getInterpolation", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements Interpolator {
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f80186a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f80187b;

        /* renamed from: c  reason: collision with root package name */
        public static final /* synthetic */ int[] f80188c;

        /* JADX WARNING: Can't wrap try/catch for region: R(15:0|(2:1|2)|3|(2:5|6)|7|9|10|(2:11|12)|13|15|16|17|18|19|21) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0043 */
        static {
            /*
                android.graphics.Paint$Align[] r0 = android.graphics.Paint.Align.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                android.graphics.Paint$Align r2 = android.graphics.Paint.Align.LEFT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                android.graphics.Paint$Align r3 = android.graphics.Paint.Align.RIGHT     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f80186a = r0
                com.zyyoona7.wheel.WheelView$DividerType[] r0 = com.zyyoona7.wheel.WheelView.DividerType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.zyyoona7.wheel.WheelView$DividerType r3 = com.zyyoona7.wheel.WheelView.DividerType.WRAP     // Catch:{ NoSuchFieldError -> 0x002a }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002a }
                r0[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002a }
            L_0x002a:
                com.zyyoona7.wheel.WheelView$DividerType r3 = com.zyyoona7.wheel.WheelView.DividerType.WRAP_ALL     // Catch:{ NoSuchFieldError -> 0x0032 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0032 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0032 }
            L_0x0032:
                f80187b = r0
                com.zyyoona7.wheel.WheelView$CurvedArcDirection[] r0 = com.zyyoona7.wheel.WheelView.CurvedArcDirection.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.zyyoona7.wheel.WheelView$CurvedArcDirection r3 = com.zyyoona7.wheel.WheelView.CurvedArcDirection.LEFT     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r0[r3] = r1     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                com.zyyoona7.wheel.WheelView$CurvedArcDirection r1 = com.zyyoona7.wheel.WheelView.CurvedArcDirection.RIGHT     // Catch:{ NoSuchFieldError -> 0x004b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004b }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004b }
            L_0x004b:
                f80188c = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zyyoona7.wheel.WheelView.c.<clinit>():void");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WheelView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WheelView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WheelView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.normalPaint = new Paint(1);
        this.mainTextPaint = new TextPaint(1);
        TextPaint textPaint = new TextPaint(1);
        this.leftTextPaint = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.rightTextPaint = textPaint2;
        this.mainTextRect = new Rect();
        this.leftTextRect = new Rect();
        this.rightTextRect = new Rect();
        this.cameraForCurved = new Camera();
        this.matrixForCurved = new Matrix();
        this.scroller = new OverScroller(context, new b());
        this.adjustScroller = new OverScroller(context, new DecelerateInterpolator(2.5f));
        this.minScrollY = -1;
        this.maxScrollY = -1;
        this.soundHelper$delegate = r.a(WheelView$soundHelper$2.f80190a);
        this.itemChangedPosition = -1;
        this.maxTextWidthMeasureType = MeasureType.DEFAULT;
        this.gravity = 17;
        int i11 = DEFAULT_TEXT_SIZE;
        this.textSize = i11;
        this.minTextSize = DEFAULT_MIN_TEXT_SIZE;
        this.textAlign = Paint.Align.CENTER;
        this.normalTextColor = DEFAULT_NORMAL_TEXT_COLOR;
        this.selectedTextColor = -16777216;
        int i12 = DEFAULT_TEXT_PADDING;
        this.textPaddingLeft = i12;
        this.textPaddingRight = i12;
        this.visibleItems = 5;
        this.lineSpacing = DEFAULT_LINE_SPACING;
        this.dividerColor = -16777216;
        this.dividerHeight = DEFAULT_DIVIDER_HEIGHT;
        this.dividerType = DividerType.FILL;
        this.dividerCap = Paint.Cap.ROUND;
        this.isCurved = true;
        this.curvedArcDirection = CurvedArcDirection.CENTER;
        this.curvedArcDirectionFactor = 0.75f;
        this.refractRatio = 1.0f;
        this.maxSelectedPosition = -1;
        this.minSelectedPosition = -1;
        this.mOverRangeMode = OverRangeMode.NORMAL;
        this.leftText = "";
        this.rightText = "";
        this.leftTextSize = i11;
        this.rightTextSize = i11;
        this.leftTextColor = -16777216;
        this.rightTextColor = -16777216;
        this.leftTextGravity = 17;
        this.rightTextGravity = 17;
        this.resizeArray$delegate = r.a(WheelView$resizeArray$2.f80189a);
        initValue(context);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint2.setTextAlign(Paint.Align.CENTER);
        if (attributeSet != null) {
            initAttrsAndDefault(context, attributeSet);
        }
        initAccessibility();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WheelView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void abortFinishScroll() {
        this.isFlingScroll = false;
        if (!this.scroller.isFinished()) {
            this.scroller.abortAnimation();
            updateScrollOffsetY(this.scroller);
            adjustScrollOffsetY(false);
        }
        if (!this.adjustScroller.isFinished()) {
            this.adjustScroller.abortAnimation();
            updateScrollOffsetY(this.adjustScroller);
            adjustScrollOffsetY(false);
        }
    }

    private final void adjustScroll(int i10) {
        this.adjustScroller.startScroll(0, this.scrollOffsetY, 0, i10, 250);
    }

    private final void adjustScrollOffsetY(boolean z10) {
        int dividedItemHeight = this.scrollOffsetY % dividedItemHeight();
        if (dividedItemHeight != 0) {
            int calculateDistanceToEndPoint = calculateDistanceToEndPoint(dividedItemHeight);
            if (z10) {
                adjustScroll(calculateDistanceToEndPoint);
            } else {
                this.scrollOffsetY += calculateDistanceToEndPoint;
            }
        }
        invalidateIfYChanged();
    }

    private final int adjustVisibleItems(int i10) {
        return Math.abs(((i10 / 2) * 2) + 1);
    }

    private final int calculateCyclicDeltaDistance(int i10, int i11) {
        if (Math.abs(i11) < i10 / 2) {
            return i11;
        }
        int abs = i10 - Math.abs(i11);
        return i11 < 0 ? abs : -abs;
    }

    private final int calculateDistanceToEndPoint(int i10) {
        int abs = Math.abs(i10);
        int i11 = this.itemHeight;
        return abs > i11 / 2 ? this.scrollOffsetY < 0 ? (-i11) - i10 : i11 - i10 : -i10;
    }

    private final void calculateDrawStart() {
        int i10 = c.f80186a[this.textAlign.ordinal()];
        this.textDrawStartX = i10 != 1 ? i10 != 2 ? this.mainTextRect.centerX() : this.mainTextRect.right : this.mainTextRect.left;
    }

    private final int calculateItemDistance(int i10) {
        if (!this.isCyclic) {
            return (i10 * this.itemHeight) - this.scrollOffsetY;
        }
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        int g10 = aVar != null ? aVar.g() : 0;
        int i11 = this.itemHeight;
        int i12 = g10 * i11;
        int i13 = this.scrollOffsetY;
        int i14 = i13 % (i12 == 0 ? 1 : i12);
        int i15 = i10 * i11;
        if (i13 < 0 && i14 != 0) {
            i15 = -(i12 - i15);
        }
        return calculateCyclicDeltaDistance(i12, i15 - i14);
    }

    private final void calculateItemHeight() {
        this.itemHeight = (int) ((this.mainTextPaint.getFontMetrics().bottom - this.mainTextPaint.getFontMetrics().top) + ((float) this.lineSpacing));
    }

    private final void calculateLeftTextRect() {
        int i10;
        int i11;
        int i12;
        if (!(this.leftText.length() == 0)) {
            Rect rect = this.mainTextRect;
            int i13 = (rect.left - this.leftTextMarginRight) - this.leftTextWidth;
            int i14 = this.leftTextGravity;
            if (i14 != 48) {
                if (i14 != 80) {
                    i12 = rect.centerY();
                    i11 = this.leftTextHeight / 2;
                } else {
                    i12 = rect.bottom;
                    i11 = this.leftTextHeight;
                }
                i10 = i12 - i11;
            } else {
                i10 = rect.top;
            }
            this.leftTextRect.set(i13, i10, this.leftTextWidth + i13, this.leftTextHeight + i10);
        }
    }

    private final void calculateLeftTextWidth() {
        if (this.leftText.length() == 0) {
            this.leftTextWidth = 0;
            this.leftTextHeight = 0;
            return;
        }
        this.leftTextPaint.setTextSize((float) this.leftTextSize);
        this.leftTextWidth = (int) this.leftTextPaint.measureText(this.leftText.toString());
        this.leftTextHeight = (int) (this.leftTextPaint.getFontMetrics().bottom - this.leftTextPaint.getFontMetrics().top);
    }

    private final void calculateLimitY() {
        d1 d1Var;
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        if (aVar != null) {
            this.minScrollY = this.isCyclic ? Integer.MIN_VALUE : minScrollPosition(aVar) * this.itemHeight;
            this.maxScrollY = this.isCyclic ? Integer.MAX_VALUE : maxScrollPosition(aVar) * this.itemHeight;
            d1Var = d1.f92397a;
        } else {
            d1Var = null;
        }
        if (d1Var == null) {
            Companion.l();
        }
    }

    private final int calculateMainTextMaxWidthBySameWidthWithNum(String str) {
        return d.L0(this.mainTextPaint.measureText(new Regex("\\d").replace((CharSequence) str, String.valueOf(calculateMaxWidthNum()))));
    }

    private final void calculateMaxTextWidth() {
        d1 d1Var;
        int calculateMainTextMaxWidthBySameWidthWithNum;
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        if (aVar == null) {
            d1Var = null;
        } else if (aVar.b() != 0) {
            this.mainTextMaxWidth = 0;
            this.mainTextPaint.setTextSize((float) this.textSize);
            MeasureType measureType = this.maxTextWidthMeasureType;
            if (measureType == MeasureType.SAME_WIDTH) {
                calculateMainTextMaxWidthBySameWidthWithNum = (int) this.mainTextPaint.measureText(aVar.d(aVar.c(0)));
            } else if (measureType == MeasureType.SAME_WIDTH_WITH_NUM) {
                calculateMainTextMaxWidthBySameWidthWithNum = calculateMainTextMaxWidthBySameWidthWithNum(aVar.d(aVar.c(0)));
            } else {
                int b10 = aVar.b();
                int i10 = -1;
                for (int i11 = 0; i11 < b10; i11++) {
                    String d10 = aVar.d(aVar.c(i11));
                    MeasureType measureType2 = this.maxTextWidthMeasureType;
                    if ((measureType2 != MeasureType.MAX_LENGTH && measureType2 != MeasureType.MAX_LENGTH_WITH_NUM) || d10.length() > i10) {
                        i10 = d10.length();
                        if (this.maxTextWidthMeasureType == MeasureType.MAX_LENGTH_WITH_NUM) {
                            d10 = new Regex("\\d").replace((CharSequence) d10, String.valueOf(calculateMaxWidthNum()));
                        }
                        this.mainTextMaxWidth = Math.max((int) this.mainTextPaint.measureText(d10), this.mainTextMaxWidth);
                    }
                }
                this.originTextMaxWidth = this.mainTextMaxWidth;
                this.mainTextHeight = (int) (this.mainTextPaint.getFontMetrics().bottom - this.mainTextPaint.getFontMetrics().top);
                d1Var = d1.f92397a;
            }
            this.mainTextMaxWidth = calculateMainTextMaxWidthBySameWidthWithNum;
            this.originTextMaxWidth = this.mainTextMaxWidth;
            this.mainTextHeight = (int) (this.mainTextPaint.getFontMetrics().bottom - this.mainTextPaint.getFontMetrics().top);
            d1Var = d1.f92397a;
        } else {
            return;
        }
        if (d1Var == null) {
            Companion.l();
        }
    }

    private final int calculateMaxWidthNum() {
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < 10; i12++) {
            int L0 = d.L0(this.mainTextPaint.measureText(String.valueOf(i12)));
            if (L0 > i11) {
                i10 = i12;
                i11 = L0;
            }
        }
        return i10;
    }

    private final void calculateRightTextRect() {
        int i10;
        int i11;
        int i12;
        if (!(this.rightText.length() == 0)) {
            Rect rect = this.mainTextRect;
            int i13 = rect.left + this.mainTextMaxWidth + this.rightTextMarginLeft;
            int i14 = this.rightTextGravity;
            if (i14 != 48) {
                if (i14 != 80) {
                    i12 = rect.centerY();
                    i11 = this.rightTextHeight / 2;
                } else {
                    i12 = rect.bottom;
                    i11 = this.rightTextHeight;
                }
                i10 = i12 - i11;
            } else {
                i10 = rect.top;
            }
            this.rightTextRect.set(i13, i10, this.rightTextWidth + i13, this.rightTextHeight + i10);
        }
    }

    private final void calculateRightTextWidth() {
        if (this.rightText.length() == 0) {
            this.rightTextWidth = 0;
            this.rightTextHeight = 0;
            return;
        }
        this.rightTextPaint.setTextSize((float) this.rightTextSize);
        this.rightTextWidth = (int) this.rightTextPaint.measureText(this.rightText.toString());
        this.rightTextHeight = (int) (this.rightTextPaint.getFontMetrics().bottom - this.rightTextPaint.getFontMetrics().top);
    }

    private final void calculateScrollOffsetY() {
        this.scrollOffsetY = this.selectedPosition * this.itemHeight;
    }

    private final void calculateTextRect() {
        int measuredHeight = getMeasuredHeight() / 2;
        int i10 = 0;
        int i11 = this.leftText.length() == 0 ? 0 : this.leftTextWidth + this.leftTextMarginRight;
        if (!(this.rightText.length() == 0)) {
            i10 = this.rightTextWidth + this.rightTextMarginLeft;
        }
        int measuredWidth = this.gravity == 1 ? ((((getMeasuredWidth() - i11) - this.mainTextMaxWidth) - i10) / 2) + i11 : (getMeasuredWidth() / 2) - (this.mainTextMaxWidth / 2);
        int i12 = this.mainTextHeight;
        int i13 = measuredHeight - (i12 / 2);
        this.mainTextRect.set(measuredWidth, i13, this.mainTextMaxWidth + measuredWidth, i12 + i13);
        calculateLeftTextRect();
        calculateRightTextRect();
        calculateDrawStart();
    }

    private final void calculateTextSizeAndItemHeight(boolean z10) {
        int i10;
        calculateLeftTextWidth();
        calculateRightTextWidth();
        if (z10 || (i10 = this.mainTextMaxWidth) <= 0 || this.originTextMaxWidth != i10) {
            calculateMaxTextWidth();
        }
        calculateItemHeight();
    }

    private final void calculateTopAndBottomLimit() {
        int i10 = this.centerY;
        int i11 = this.itemHeight;
        int i12 = this.dividerOffsetY;
        this.selectedItemTopLimit = (i10 - (i11 / 2)) - i12;
        this.selectedItemBottomLimit = i10 + (i11 / 2) + i12;
    }

    private final int centerToBaselineY(Paint paint) {
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f10 = fontMetrics.ascent;
        return (int) (f10 + ((fontMetrics.descent - f10) / ((float) 2)));
    }

    private final void changeTypefaceIfBoldForSelectedItem() {
        if (this.isBoldForSelectedItem) {
            this.mainTextPaint.setTypeface(this.normalTypeface);
        }
    }

    private final String checkEllipseText(String str) {
        String obj;
        if (str == null) {
            return "";
        }
        if (StringsKt__StringsKt.E5(str).toString().length() == 0) {
            return "";
        }
        if (this.isAutoFitTextSize) {
            return str;
        }
        CharSequence ellipsize = TextUtils.ellipsize(str, this.mainTextPaint, (float) this.mainTextMaxWidth, TextUtils.TruncateAt.END);
        return (ellipsize == null || (obj = ellipsize.toString()) == null) ? "" : obj;
    }

    private final void checkFinishedSelectedPosition() {
        if (this.scroller.isFinished() && this.adjustScroller.isFinished() && !this.isForceFinishScroll && !this.isFlingScroll && this.itemHeight != 0) {
            this.currentScrollState = 0;
            onWheelScrollStateChanged(0);
            vk.c cVar = this.scrollChangedListener;
            if (cVar != null) {
                cVar.g(this, 0);
            }
            int currentPosition = getCurrentPosition();
            if (currentPosition != this.selectedPosition) {
                this.selectedPosition = currentPosition;
                this.currentScrollPosition = currentPosition;
                com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
                if (aVar != null) {
                    aVar.E(currentPosition);
                    if (checkSelectedPositionInRange(aVar)) {
                        vk.b bVar = this.itemSelectedListener;
                        if (bVar != null) {
                            bVar.b(this, aVar, this.selectedPosition);
                        }
                        onItemSelected(aVar, this.selectedPosition);
                    }
                }
            }
        }
    }

    private final int checkPositionInSelectedRange(int i10) {
        if (isSelectedRangeInvalid()) {
            return i10;
        }
        if (this.mOverRangeMode == OverRangeMode.HIDE_ITEM) {
            int i11 = this.minSelectedPosition;
            int i12 = this.maxSelectedPosition;
            boolean z10 = false;
            if (i10 <= i12 && i11 <= i10) {
                z10 = true;
            }
            return z10 ? i10 - i11 : i10 < i11 ? i11 : i12;
        } else if (isLessThanMinSelected(i10)) {
            return this.minSelectedPosition;
        } else {
            com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
            return (aVar == null || !isMoreThanMaxSelected(i10, aVar)) ? i10 : this.maxSelectedPosition;
        }
    }

    private final void checkResetPosition() {
        d1 d1Var;
        int i10;
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        if (aVar != null) {
            if (this.isResetSelectedPosition || aVar.b() <= 0) {
                i10 = 0;
            } else {
                if (this.selectedPosition >= aVar.b()) {
                    i10 = aVar.b() - 1;
                }
                updateContentDescription(aVar, this.selectedPosition);
                d1Var = d1.f92397a;
            }
            this.selectedPosition = i10;
            this.currentScrollPosition = i10;
            aVar.E(i10);
            updateContentDescription(aVar, this.selectedPosition);
            d1Var = d1.f92397a;
        } else {
            d1Var = null;
        }
        if (d1Var == null) {
            Companion.l();
        }
    }

    private final boolean checkSelectedPositionInRange(com.zyyoona7.wheel.adapter.a<?> aVar) {
        int i10;
        if (!isSelectedRangeInvalid() && this.mOverRangeMode != OverRangeMode.HIDE_ITEM) {
            if (isLessThanMinSelected(this.selectedPosition)) {
                i10 = this.minSelectedPosition;
            } else if (isMoreThanMaxSelected(this.selectedPosition, aVar)) {
                i10 = this.maxSelectedPosition;
            }
            setSelectedPosition$default(this, i10, false, 0, 6, (Object) null);
            return false;
        }
        return true;
    }

    private final void clipAndDrawCurvedText(Canvas canvas, String str, int i10, int i11, float f10, float f11, float f12, int i12) {
        canvas.save();
        canvas.clipRect(this.clipLeft, i10, this.clipRight, i11);
        drawCurvedText(canvas, str, f10, f11, f12, i12);
        canvas.restore();
    }

    private final void clipAndDrawNormalText(Canvas canvas, String str, int i10, int i11, int i12, int i13) {
        canvas.save();
        canvas.clipRect(this.clipLeft, i10, this.clipRight, i11);
        canvas.drawText(str, 0, str.length(), (float) this.textDrawStartX, (float) ((this.centerY + i12) - i13), this.mainTextPaint);
        canvas.restore();
    }

    @JvmStatic
    @NotNull
    public static final CurvedArcDirection convertCurvedArcDirection(int i10) {
        return Companion.b(i10);
    }

    @JvmStatic
    @NotNull
    public static final DividerType convertDividerType(int i10) {
        return Companion.c(i10);
    }

    @JvmStatic
    @NotNull
    public static final Paint.Align convertTextAlign(int i10) {
        return Companion.d(i10);
    }

    private final void correctScrollBoundary() {
        if (!isScrollYInvalid() && !this.isCyclic) {
            int i10 = this.scrollOffsetY;
            int i11 = this.minScrollY;
            if (i10 < i11 || i10 > (i11 = this.maxScrollY)) {
                this.scrollOffsetY = i11;
            }
        }
    }

    @JvmStatic
    public static final int covertExtraGravity(int i10) {
        return Companion.e(i10);
    }

    private final int dividedItemHeight() {
        int i10 = this.itemHeight;
        if (i10 > 0) {
            return i10;
        }
        return 1;
    }

    private final void doScroll(int i10) {
        this.scrollOffsetY += i10;
        correctScrollBoundary();
    }

    @JvmStatic
    protected static final int dp2px(float f10) {
        return Companion.f(f10);
    }

    private final void drawCurtainRect(Canvas canvas) {
        if (this.isShowCurtain) {
            this.normalPaint.setColor(this.curtainColor);
            canvas.drawRect((float) this.clipLeft, (float) this.selectedItemTopLimit, (float) this.clipRight, (float) this.selectedItemBottomLimit, this.normalPaint);
        }
    }

    private final void drawCurvedItem(Canvas canvas, int i10, int i11, int i12) {
        float textSize2;
        int centerToBaselineY;
        int i13;
        int i14;
        WheelView wheelView;
        Canvas canvas2;
        String str;
        float f10;
        float f11;
        float f12;
        int i15 = i10;
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        String checkEllipseText = checkEllipseText(aVar != null ? aVar.e(i15) : null);
        if (!(StringsKt__StringsKt.E5(checkEllipseText).toString().length() == 0)) {
            int i16 = ((i15 - i12) * this.itemHeight) - i11;
            double height = (double) (((getHeight() - getPaddingTop()) - getPaddingBottom()) / 2);
            if (((double) Math.abs(i16)) <= (3.141592653589793d * height) / ((double) 2)) {
                double d10 = ((double) i16) / height;
                float degrees = (float) Math.toDegrees(-d10);
                float sin = (float) (Math.sin(d10) * height);
                float cos = (float) ((((double) 1) - Math.cos(d10)) * height);
                int cos2 = (int) (Math.cos(d10) * ((double) 255));
                int i17 = this.textDrawStartX;
                int centerToBaselineY2 = getCenterToBaselineY(i15);
                if (Math.abs(i16) <= 0) {
                    this.mainTextPaint.setColor(this.selectedTextColor);
                    this.mainTextPaint.setAlpha(255);
                    clipAndDrawCurvedText(canvas, checkEllipseText, this.selectedItemTopLimit, this.selectedItemBottomLimit, degrees, sin, cos, centerToBaselineY2);
                } else {
                    if (1 <= i16 && i16 < this.itemHeight) {
                        this.mainTextPaint.setColor(this.selectedTextColor);
                        this.mainTextPaint.setAlpha(255);
                        str = checkEllipseText;
                        f10 = degrees;
                        f11 = sin;
                        f12 = cos;
                        clipAndDrawCurvedText(canvas, str, this.selectedItemTopLimit, this.selectedItemBottomLimit, f10, f11, f12, centerToBaselineY2);
                        this.mainTextPaint.setColor(this.normalTextColor);
                        this.mainTextPaint.setAlpha(cos2);
                        textSize2 = this.mainTextPaint.getTextSize();
                        this.mainTextPaint.setTextSize(this.refractRatio * textSize2);
                        changeTypefaceIfBoldForSelectedItem();
                        centerToBaselineY = centerToBaselineY(this.mainTextPaint);
                        i13 = this.selectedItemBottomLimit;
                        i14 = this.clipBottom;
                    } else if (i16 >= 0 || i16 <= (-this.itemHeight)) {
                        this.mainTextPaint.setColor(this.normalTextColor);
                        this.mainTextPaint.setAlpha(cos2);
                        textSize2 = this.mainTextPaint.getTextSize();
                        this.mainTextPaint.setTextSize(this.refractRatio * textSize2);
                        changeTypefaceIfBoldForSelectedItem();
                        centerToBaselineY = centerToBaselineY(this.mainTextPaint);
                        i13 = this.clipTop;
                        i14 = this.clipBottom;
                        wheelView = this;
                        canvas2 = canvas;
                        str = checkEllipseText;
                        f10 = degrees;
                        f11 = sin;
                        f12 = cos;
                        wheelView.clipAndDrawCurvedText(canvas2, str, i13, i14, f10, f11, f12, centerToBaselineY);
                        this.mainTextPaint.setTextSize(textSize2);
                        resetTypefaceIfBoldForSelectedItem();
                    } else {
                        this.mainTextPaint.setColor(this.selectedTextColor);
                        this.mainTextPaint.setAlpha(255);
                        str = checkEllipseText;
                        f10 = degrees;
                        f11 = sin;
                        f12 = cos;
                        clipAndDrawCurvedText(canvas, str, this.selectedItemTopLimit, this.selectedItemBottomLimit, f10, f11, f12, centerToBaselineY2);
                        this.mainTextPaint.setColor(this.normalTextColor);
                        this.mainTextPaint.setAlpha(cos2);
                        textSize2 = this.mainTextPaint.getTextSize();
                        this.mainTextPaint.setTextSize(this.refractRatio * textSize2);
                        changeTypefaceIfBoldForSelectedItem();
                        centerToBaselineY = centerToBaselineY(this.mainTextPaint);
                        i13 = this.clipTop;
                        i14 = this.selectedItemTopLimit;
                    }
                    wheelView = this;
                    canvas2 = canvas;
                    wheelView.clipAndDrawCurvedText(canvas2, str, i13, i14, f10, f11, f12, centerToBaselineY);
                    this.mainTextPaint.setTextSize(textSize2);
                    resetTypefaceIfBoldForSelectedItem();
                }
                if (this.isAutoFitTextSize) {
                    this.mainTextPaint.setTextSize((float) this.textSize);
                    this.textDrawStartX = i17;
                }
            }
        }
    }

    private final void drawCurvedText(Canvas canvas, String str, float f10, float f11, float f12, int i10) {
        float f13;
        float f14;
        this.cameraForCurved.save();
        this.cameraForCurved.translate(0.0f, 0.0f, f12);
        this.cameraForCurved.rotateX(f10);
        this.cameraForCurved.getMatrix(this.matrixForCurved);
        this.cameraForCurved.restore();
        int centerX = this.mainTextRect.centerX();
        int i11 = c.f80188c[this.curvedArcDirection.ordinal()];
        if (i11 != 1) {
            f13 = (float) centerX;
            if (i11 == 2) {
                f14 = ((float) 1) - this.curvedArcDirectionFactor;
            }
            float f15 = ((float) this.centerY) + f11;
            this.matrixForCurved.preTranslate(-f13, -f15);
            this.matrixForCurved.postTranslate(f13, f15);
            canvas.concat(this.matrixForCurved);
            canvas.drawText(str, 0, str.length(), (float) this.textDrawStartX, f15 - ((float) i10), this.mainTextPaint);
        }
        f13 = (float) centerX;
        f14 = ((float) 1) + this.curvedArcDirectionFactor;
        f13 *= f14;
        float f152 = ((float) this.centerY) + f11;
        this.matrixForCurved.preTranslate(-f13, -f152);
        this.matrixForCurved.postTranslate(f13, f152);
        canvas.concat(this.matrixForCurved);
        canvas.drawText(str, 0, str.length(), (float) this.textDrawStartX, f152 - ((float) i10), this.mainTextPaint);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0061, code lost:
        if (r1 > r3) goto L_0x0063;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0065, code lost:
        r1 = (float) r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x007a, code lost:
        if (r1 > r3) goto L_0x0063;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void drawDivider(android.graphics.Canvas r11) {
        /*
            r10 = this;
            boolean r0 = r10.isShowDivider
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            android.graphics.Paint r0 = r10.normalPaint
            int r1 = r10.dividerColor
            r0.setColor(r1)
            android.graphics.Paint r0 = r10.normalPaint
            float r0 = r0.getStrokeWidth()
            android.graphics.Paint r1 = r10.normalPaint
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.ROUND
            r1.setStrokeJoin(r2)
            android.graphics.Paint r1 = r10.normalPaint
            android.graphics.Paint$Cap r2 = r10.dividerCap
            r1.setStrokeCap(r2)
            android.graphics.Paint r1 = r10.normalPaint
            int r2 = r10.dividerHeight
            float r2 = (float) r2
            r1.setStrokeWidth(r2)
            com.zyyoona7.wheel.WheelView$DividerType r1 = r10.dividerType
            int[] r2 = com.zyyoona7.wheel.WheelView.c.f80187b
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            if (r1 == r2) goto L_0x0067
            r2 = 2
            if (r1 == r2) goto L_0x0042
            int r1 = r10.clipLeft
            float r1 = (float) r1
            int r2 = r10.clipRight
            float r2 = (float) r2
            r9 = r2
            r2 = r1
            r1 = r9
            goto L_0x007d
        L_0x0042:
            android.graphics.Rect r1 = r10.mainTextRect
            int r2 = r1.left
            int r3 = r10.leftTextWidth
            int r2 = r2 - r3
            int r3 = r10.leftTextMarginRight
            int r2 = r2 - r3
            int r3 = r10.dividerPadding
            int r2 = r2 - r3
            int r1 = r1.right
            int r4 = r10.rightTextWidth
            int r1 = r1 + r4
            int r4 = r10.rightTextMarginLeft
            int r1 = r1 + r4
            int r1 = r1 + r3
            int r3 = r10.clipLeft
            if (r2 >= r3) goto L_0x005e
            float r2 = (float) r3
            goto L_0x005f
        L_0x005e:
            float r2 = (float) r2
        L_0x005f:
            int r3 = r10.clipRight
            if (r1 <= r3) goto L_0x0065
        L_0x0063:
            float r1 = (float) r3
            goto L_0x007d
        L_0x0065:
            float r1 = (float) r1
            goto L_0x007d
        L_0x0067:
            android.graphics.Rect r1 = r10.mainTextRect
            int r2 = r1.left
            int r3 = r10.dividerPadding
            int r2 = r2 - r3
            int r1 = r1.right
            int r1 = r1 + r3
            int r3 = r10.clipLeft
            if (r2 >= r3) goto L_0x0077
            float r2 = (float) r3
            goto L_0x0078
        L_0x0077:
            float r2 = (float) r2
        L_0x0078:
            int r3 = r10.clipRight
            if (r1 <= r3) goto L_0x0065
            goto L_0x0063
        L_0x007d:
            int r3 = r10.selectedItemTopLimit
            float r5 = (float) r3
            float r7 = (float) r3
            android.graphics.Paint r8 = r10.normalPaint
            r3 = r11
            r4 = r2
            r6 = r1
            r3.drawLine(r4, r5, r6, r7, r8)
            int r3 = r10.selectedItemBottomLimit
            float r5 = (float) r3
            float r7 = (float) r3
            android.graphics.Paint r8 = r10.normalPaint
            r3 = r11
            r3.drawLine(r4, r5, r6, r7, r8)
            android.graphics.Paint r11 = r10.normalPaint
            r11.setStrokeWidth(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zyyoona7.wheel.WheelView.drawDivider(android.graphics.Canvas):void");
    }

    private final void drawExtraLeftText(Canvas canvas) {
        if (!(this.leftText.length() == 0)) {
            this.leftTextPaint.setTextSize((float) this.leftTextSize);
            this.leftTextPaint.setColor(this.leftTextColor);
            int centerToBaselineY = centerToBaselineY(this.leftTextPaint);
            CharSequence charSequence = this.leftText;
            canvas.drawText(charSequence, 0, charSequence.length(), (float) this.leftTextRect.centerX(), (float) (this.leftTextRect.centerY() - centerToBaselineY), this.leftTextPaint);
        }
    }

    private final void drawExtraRightText(Canvas canvas) {
        if (!(this.rightText.length() == 0)) {
            this.rightTextPaint.setTextSize((float) this.rightTextSize);
            this.rightTextPaint.setColor(this.rightTextColor);
            int centerToBaselineY = centerToBaselineY(this.rightTextPaint);
            CharSequence charSequence = this.rightText;
            canvas.drawText(charSequence, 0, charSequence.length(), (float) this.rightTextRect.centerX(), (float) (this.rightTextRect.centerY() - centerToBaselineY), this.rightTextPaint);
        }
    }

    private final void drawExtraText(Canvas canvas) {
        if (this.drawDebugRectEnabled) {
            int color = this.leftTextPaint.getColor();
            this.leftTextPaint.setColor(-16776961);
            canvas.drawRect(this.mainTextRect, this.leftTextPaint);
            this.leftTextPaint.setColor(v.a.f16446c);
            canvas.drawRect(this.leftTextRect, this.leftTextPaint);
            this.leftTextPaint.setColor(-16711936);
            canvas.drawRect(this.rightTextRect, this.leftTextPaint);
            this.leftTextPaint.setColor(color);
        }
        drawExtraLeftText(canvas);
        drawExtraRightText(canvas);
    }

    private final void drawNormalItem(Canvas canvas, int i10, int i11, int i12) {
        float textSize2;
        int i13;
        int i14;
        WheelView wheelView;
        Canvas canvas2;
        String str;
        int i15;
        int i16;
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        String checkEllipseText = checkEllipseText(aVar != null ? aVar.e(i10) : null);
        boolean z10 = true;
        if (!(StringsKt__StringsKt.E5(checkEllipseText).toString().length() == 0)) {
            int i17 = ((i10 - i12) * this.itemHeight) - i11;
            int i18 = this.textDrawStartX;
            int centerToBaselineY = getCenterToBaselineY(i10);
            if (Math.abs(i17) <= 0) {
                this.mainTextPaint.setColor(this.selectedTextColor);
                clipAndDrawNormalText(canvas, checkEllipseText, this.selectedItemTopLimit, this.selectedItemBottomLimit, i17, centerToBaselineY);
            } else {
                if (1 > i17 || i17 >= this.itemHeight) {
                    z10 = false;
                }
                if (z10) {
                    this.mainTextPaint.setColor(this.selectedTextColor);
                    str = checkEllipseText;
                    i15 = i17;
                    i16 = centerToBaselineY;
                    clipAndDrawNormalText(canvas, str, this.selectedItemTopLimit, this.selectedItemBottomLimit, i15, i16);
                    this.mainTextPaint.setColor(this.normalTextColor);
                    textSize2 = this.mainTextPaint.getTextSize();
                    this.mainTextPaint.setTextSize(this.refractRatio * textSize2);
                    changeTypefaceIfBoldForSelectedItem();
                    i13 = this.selectedItemBottomLimit;
                    i14 = this.clipBottom;
                } else if (i17 >= 0 || i17 <= (-this.itemHeight)) {
                    this.mainTextPaint.setColor(this.normalTextColor);
                    textSize2 = this.mainTextPaint.getTextSize();
                    this.mainTextPaint.setTextSize(this.refractRatio * textSize2);
                    changeTypefaceIfBoldForSelectedItem();
                    i13 = this.clipTop;
                    i14 = this.clipBottom;
                    wheelView = this;
                    canvas2 = canvas;
                    str = checkEllipseText;
                    i15 = i17;
                    i16 = centerToBaselineY;
                    wheelView.clipAndDrawNormalText(canvas2, str, i13, i14, i15, i16);
                    this.mainTextPaint.setTextSize(textSize2);
                    resetTypefaceIfBoldForSelectedItem();
                } else {
                    this.mainTextPaint.setColor(this.selectedTextColor);
                    str = checkEllipseText;
                    i15 = i17;
                    i16 = centerToBaselineY;
                    clipAndDrawNormalText(canvas, str, this.selectedItemTopLimit, this.selectedItemBottomLimit, i15, i16);
                    this.mainTextPaint.setColor(this.normalTextColor);
                    textSize2 = this.mainTextPaint.getTextSize();
                    this.mainTextPaint.setTextSize(this.refractRatio * textSize2);
                    changeTypefaceIfBoldForSelectedItem();
                    i13 = this.clipTop;
                    i14 = this.selectedItemTopLimit;
                }
                wheelView = this;
                canvas2 = canvas;
                wheelView.clipAndDrawNormalText(canvas2, str, i13, i14, i15, i16);
                this.mainTextPaint.setTextSize(textSize2);
                resetTypefaceIfBoldForSelectedItem();
            }
            if (this.isAutoFitTextSize) {
                this.mainTextPaint.setTextSize((float) this.textSize);
                this.textDrawStartX = i18;
            }
        }
    }

    private final void forceFinishScroll() {
        forceFinishScroll(false);
    }

    private final void forceFinishScroll(boolean z10) {
        this.isFlingScroll = false;
        if (!this.scroller.isFinished()) {
            this.scroller.forceFinished(true);
            updateScrollOffsetY(this.scroller);
            adjustScrollOffsetY(false);
        }
        if (!this.adjustScroller.isFinished()) {
            this.adjustScroller.forceFinished(true);
            updateScrollOffsetY(this.adjustScroller);
            adjustScrollOffsetY(false);
        }
        if (z10) {
            this.isForceFinishScroll = true;
        }
    }

    private final int getCenterToBaselineY(int i10) {
        Float f10;
        if (this.isAutoFitTextSize && (f10 = getResizeArray().get(i10)) != null) {
            this.mainTextPaint.setTextSize(f10.floatValue());
        }
        return centerToBaselineY(this.mainTextPaint);
    }

    /* access modifiers changed from: private */
    public final int getCurrentPosition() {
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        if (aVar == null) {
            Companion.l();
            return -1;
        } else if (aVar.b() == 0) {
            return -1;
        } else {
            int i10 = this.scrollOffsetY;
            int i11 = this.itemHeight / 2;
            int dividedItemHeight = ((i10 < 0 ? i10 - i11 : i10 + i11) / dividedItemHeight()) % aVar.b();
            return dividedItemHeight < 0 ? dividedItemHeight + aVar.b() : dividedItemHeight;
        }
    }

    private final SparseArray<Float> getResizeArray() {
        return (SparseArray) this.resizeArray$delegate.getValue();
    }

    private final int getShouldScrollOffsetY(int i10) {
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        if (aVar == null) {
            Companion.l();
            return 0;
        } else if (aVar.b() == 0) {
            return 0;
        } else {
            int b10 = aVar.b();
            if (this.scrollOffsetY < 0) {
                i10 -= b10;
            }
            if (Math.abs(i10) < b10) {
                i10 %= aVar.b();
            }
            return i10 * this.itemHeight;
        }
    }

    private final wk.a getSoundHelper() {
        return (wk.a) this.soundHelper$delegate.getValue();
    }

    public static /* synthetic */ int indexOf$default(WheelView wheelView, Object obj, boolean z10, int i10, Object obj2) {
        if (obj2 == null) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return wheelView.indexOf(obj, z10);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
    }

    private final void initAccessibility() {
        ViewCompat.R1(this, 1);
        g.g(this).c(new WheelView$initAccessibility$1(this)).j(new WheelView$initAccessibility$2(this));
    }

    private final void initAttrsAndDefault(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.q.WheelView);
        f0.o(obtainStyledAttributes, "context.obtainStyledAttr…s, R.styleable.WheelView)");
        int i10 = b.q.WheelView_wv_textSize;
        int i11 = DEFAULT_TEXT_SIZE;
        setTextSize(obtainStyledAttributes.getDimensionPixelSize(i10, i11));
        setAutoFitTextSize(obtainStyledAttributes.getBoolean(b.q.WheelView_wv_autoFitTextSize, false));
        setMinTextSize(obtainStyledAttributes.getDimensionPixelSize(b.q.WheelView_wv_minTextSize, DEFAULT_MIN_TEXT_SIZE));
        a aVar = Companion;
        setTextAlign(aVar.d(obtainStyledAttributes.getInt(b.q.WheelView_wv_textAlign, 1)));
        int i12 = b.q.WheelView_wv_textPadding;
        int i13 = DEFAULT_TEXT_PADDING;
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(i12, i13);
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(b.q.WheelView_wv_textPaddingLeft, i13);
        int dimensionPixelSize3 = obtainStyledAttributes.getDimensionPixelSize(b.q.WheelView_wv_textPaddingRight, i13);
        if (dimensionPixelSize > 0) {
            setTextPaddingLeft(dimensionPixelSize);
            setTextPaddingRight(dimensionPixelSize);
        } else {
            setTextPaddingLeft(dimensionPixelSize2);
            setTextPaddingRight(dimensionPixelSize3);
        }
        String string = obtainStyledAttributes.getString(b.q.WheelView_wv_leftText);
        String str = "";
        if (string == null) {
            string = str;
        }
        setLeftText(string);
        String string2 = obtainStyledAttributes.getString(b.q.WheelView_wv_rightText);
        if (string2 != null) {
            str = string2;
        }
        setRightText(str);
        setLeftTextSize(obtainStyledAttributes.getDimensionPixelSize(b.q.WheelView_wv_leftTextSize, i11));
        setRightTextSize(obtainStyledAttributes.getDimensionPixelSize(b.q.WheelView_wv_rightTextSize, i11));
        setLeftTextMarginRight(obtainStyledAttributes.getDimensionPixelSize(b.q.WheelView_wv_leftTextMarginRight, i13));
        setRightTextMarginLeft(obtainStyledAttributes.getDimensionPixelSize(b.q.WheelView_wv_rightTextMarginLeft, i13));
        setLeftTextColor(obtainStyledAttributes.getColor(b.q.WheelView_wv_leftTextColor, -16777216));
        setRightTextColor(obtainStyledAttributes.getColor(b.q.WheelView_wv_rightTextColor, -16777216));
        int i14 = obtainStyledAttributes.getInt(b.q.WheelView_wv_leftTextGravity, 0);
        int i15 = obtainStyledAttributes.getInt(b.q.WheelView_wv_rightTextGravity, 0);
        setLeftTextGravity(aVar.e(i14));
        setRightTextGravity(aVar.e(i15));
        setGravity(obtainStyledAttributes.getInt(b.q.WheelView_android_gravity, 17));
        setNormalTextColor(obtainStyledAttributes.getColor(b.q.WheelView_wv_normalTextColor, DEFAULT_NORMAL_TEXT_COLOR));
        setSelectedTextColor(obtainStyledAttributes.getColor(b.q.WheelView_wv_selectedTextColor, -16777216));
        setLineSpacing(obtainStyledAttributes.getDimensionPixelSize(b.q.WheelView_wv_lineSpacing, DEFAULT_LINE_SPACING));
        setVisibleItems(obtainStyledAttributes.getInt(b.q.WheelView_wv_visibleItems, 5));
        setVisibleItems(adjustVisibleItems(this.visibleItems));
        initSelectedPositionAndRange(obtainStyledAttributes.getInt(b.q.WheelView_wv_selectedPosition, 0), obtainStyledAttributes.getInt(b.q.WheelView_wv_minSelectedPosition, -1), obtainStyledAttributes.getInt(b.q.WheelView_wv_maxSelectedPosition, -1));
        setCyclic(obtainStyledAttributes.getBoolean(b.q.WheelView_wv_cyclic, false));
        setShowDivider(obtainStyledAttributes.getBoolean(b.q.WheelView_wv_showDivider, false));
        setDividerType(aVar.c(obtainStyledAttributes.getInt(b.q.WheelView_wv_dividerType, 0)));
        setDividerHeight(obtainStyledAttributes.getDimensionPixelSize(b.q.WheelView_wv_dividerHeight, DEFAULT_DIVIDER_HEIGHT));
        setDividerColor(obtainStyledAttributes.getColor(b.q.WheelView_wv_dividerColor, -16777216));
        setDividerPadding(obtainStyledAttributes.getDimensionPixelSize(b.q.WheelView_wv_dividerPadding, i13));
        setDividerOffsetY(obtainStyledAttributes.getDimensionPixelSize(b.q.WheelView_wv_dividerOffsetY, 0));
        setShowCurtain(obtainStyledAttributes.getBoolean(b.q.WheelView_wv_isShowCurtain, false));
        setCurtainColor(obtainStyledAttributes.getColor(b.q.WheelView_wv_curtainColor, 0));
        setCurved(obtainStyledAttributes.getBoolean(b.q.WheelView_wv_curved, true));
        setCurvedArcDirection(aVar.b(obtainStyledAttributes.getInt(b.q.WheelView_wv_curvedArcDirection, 1)));
        setCurvedArcDirectionFactor(obtainStyledAttributes.getFloat(b.q.WheelView_wv_curvedArcDirectionFactor, 0.75f));
        setRefractRatio(obtainStyledAttributes.getFloat(b.q.WheelView_wv_refractRatio, 1.0f));
        float f10 = this.refractRatio;
        if (f10 > 1.0f || f10 < 0.0f) {
            setRefractRatio(1.0f);
        }
        obtainStyledAttributes.recycle();
    }

    private final void initDefaultVolume() {
        d1 d1Var;
        AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
        if (audioManager != null) {
            getSoundHelper().f((((float) audioManager.getStreamVolume(3)) * 1.0f) / ((float) audioManager.getStreamMaxVolume(3)));
            d1Var = d1.f92397a;
        } else {
            d1Var = null;
        }
        if (d1Var == null) {
            getSoundHelper().f(0.3f);
        }
    }

    private final void initValue(Context context) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.maxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.minFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        updateTextAlign();
    }

    private final void initVelocityTracker() {
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
    }

    private final void invalidateIfYChanged() {
        int i10 = this.scrollOffsetY;
        if (i10 != this.scrolledY) {
            onWheelScrollChanged(i10);
            vk.c cVar = this.scrollChangedListener;
            if (cVar != null) {
                cVar.a(this, this.scrollOffsetY);
            }
            observeItemChanged();
            invalidate();
        }
    }

    private final boolean isLessThanMinSelected(int i10) {
        int i11 = this.minSelectedPosition;
        return i11 >= 0 && i10 < i11;
    }

    private final boolean isMoreThanMaxSelected(int i10, com.zyyoona7.wheel.adapter.a<?> aVar) {
        int i11 = this.maxSelectedPosition;
        return i11 >= 0 && i11 < aVar.b() && i10 > this.maxSelectedPosition;
    }

    private final boolean isScrollOffsetYInRange(int i10) {
        if (this.wheelAdapter == null) {
            return false;
        }
        int shouldScrollOffsetY = getShouldScrollOffsetY(i10);
        int i11 = this.itemHeight / 6;
        int i12 = this.scrollOffsetY;
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        f0.m(aVar);
        int b10 = i12 % (aVar.b() * this.itemHeight);
        return b10 <= shouldScrollOffsetY + i11 && shouldScrollOffsetY - i11 <= b10;
    }

    private final boolean isScrollYInvalid() {
        return this.minScrollY == -1 || this.maxScrollY == -1;
    }

    private final boolean isSelectedRangeInvalid() {
        return this.maxSelectedPosition < 0 && this.minSelectedPosition < 0;
    }

    private final int maxScrollPosition(com.zyyoona7.wheel.adapter.a<?> aVar) {
        int i10 = this.maxSelectedPosition;
        return (i10 < 0 || i10 >= aVar.b() || this.mOverRangeMode != OverRangeMode.CANT_SCROLL) ? aVar.b() - 1 : this.maxSelectedPosition;
    }

    private final int minScrollPosition(com.zyyoona7.wheel.adapter.a<?> aVar) {
        int i10 = this.maxSelectedPosition;
        int i11 = this.minSelectedPosition;
        if (!(i11 >= 0 && i11 < i10) || i10 >= aVar.b() || this.mOverRangeMode != OverRangeMode.CANT_SCROLL) {
            return 0;
        }
        return this.minSelectedPosition;
    }

    private final void notifyChanged() {
        if (this.wheelAdapter != null) {
            forceFinishScroll();
            requestLayout();
            invalidate();
        }
    }

    private final void notifyCyclicChanged() {
        forceFinishScroll();
        calculateLimitY();
        calculateScrollOffsetY();
        if (this.mOverRangeMode == OverRangeMode.HIDE_ITEM) {
            this.isDataSetChanged = true;
            requestLayout();
        }
        invalidate();
    }

    private final void notifyDataSetChanged() {
        if (this.wheelAdapter != null) {
            this.isDataSetChanged = true;
            forceFinishScroll();
            requestLayout();
            invalidate();
        }
    }

    private final void notifyTextAlignChanged() {
        updateTextAlign();
        calculateDrawStart();
        invalidate();
    }

    private final void observeItemChanged() {
        int i10 = this.currentScrollPosition;
        int currentPosition = getCurrentPosition();
        if (i10 != currentPosition && isScrollOffsetYInRange(currentPosition) && this.itemChangedPosition != currentPosition) {
            onItemChanged(i10, currentPosition);
            vk.a aVar = this.itemPositionChangedListener;
            if (aVar != null) {
                aVar.a(this, i10, currentPosition);
            }
            playScrollSoundEffect();
            this.currentScrollPosition = currentPosition;
            this.itemChangedPosition = currentPosition;
        }
    }

    private final void playScrollSoundEffect() {
        if (this.isSoundEffect) {
            getSoundHelper().d();
        }
    }

    /* access modifiers changed from: private */
    public final void postSelectedPosition(int i10) {
        removeCallbacks(this.selectedPositionRunnable);
        a aVar = new a(this, i10);
        this.selectedPositionRunnable = aVar;
        post(aVar);
    }

    /* access modifiers changed from: private */
    public static final void postSelectedPosition$lambda$25(WheelView wheelView, int i10) {
        f0.p(wheelView, "this$0");
        wheelView.setSelectedPosition(i10, false, 0);
    }

    private final void recycleVelocityTracker() {
        VelocityTracker velocityTracker2 = this.velocityTracker;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
        }
        this.velocityTracker = null;
    }

    private final void remeasureTextSizeForAutoFit() {
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        if (aVar != null) {
            getResizeArray().clear();
            int b10 = aVar.b();
            for (int i10 = 0; i10 < b10; i10++) {
                String d10 = aVar.d(aVar.c(i10));
                int measureText = (int) this.mainTextPaint.measureText(d10);
                if (measureText > this.mainTextMaxWidth) {
                    getResizeArray().put(i10, Float.valueOf(resizeTextSize(d10, measureText)));
                }
            }
            this.mainTextPaint.setTextSize((float) this.textSize);
        }
    }

    private final void resetAdapterDataRange(OverRangeMode overRangeMode) {
        OverRangeMode overRangeMode2 = this.mOverRangeMode;
        if (overRangeMode2 == OverRangeMode.HIDE_ITEM || overRangeMode != overRangeMode2) {
            com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
            if (aVar != null) {
                aVar.l(-1, -1);
            }
            notifyDataSetChanged();
        }
        this.mOverRangeMode = overRangeMode;
    }

    private final void resetTypefaceIfBoldForSelectedItem() {
        if (this.isBoldForSelectedItem) {
            this.mainTextPaint.setTypeface(this.boldTypeface);
        }
    }

    private final float resizeTextSize(String str, int i10) {
        float f10;
        float f11 = ((((float) this.mainTextMaxWidth) * 1.0f) / ((float) i10)) * ((float) this.textSize);
        int i11 = this.minTextSize;
        if (f11 < ((float) i11)) {
            return (float) i11;
        }
        boolean z10 = true;
        while (true) {
            this.mainTextPaint.setTextSize(f11);
            float measureText = this.mainTextPaint.measureText(str);
            if (!z10) {
                f11 -= (float) 1;
                int i12 = this.minTextSize;
                if (f11 < ((float) i12)) {
                    f10 = (float) i12;
                    break;
                }
            }
            if (measureText <= ((float) this.mainTextMaxWidth)) {
                f10 = f11;
                break;
            }
            z10 = false;
        }
        this.mainTextPaint.setTextSize((float) this.textSize);
        return f10;
    }

    public static /* synthetic */ void setSelectableRange$default(WheelView wheelView, int i10, int i11, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            wheelView.setSelectableRange(i10, i11);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelectableRange");
    }

    public static /* synthetic */ void setSelectableRange$default(WheelView wheelView, int i10, int i11, OverRangeMode overRangeMode, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            wheelView.setSelectableRange(i10, i11, overRangeMode);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelectableRange");
    }

    public static /* synthetic */ void setSelectedPosition$default(WheelView wheelView, int i10, boolean z10, int i11, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 2) != 0) {
                z10 = false;
            }
            if ((i12 & 4) != 0) {
                i11 = 250;
            }
            wheelView.setSelectedPosition(i10, z10, i11);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelectedPosition");
    }

    public static /* synthetic */ void setSelectedRange$default(WheelView wheelView, int i10, int i11, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            wheelView.setSelectedRange(i10, i11);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelectedRange");
    }

    public static /* synthetic */ void setSelectedRange$default(WheelView wheelView, int i10, int i11, OverRangeMode overRangeMode, int i12, Object obj) {
        if (obj == null) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            wheelView.setSelectedRange(i10, i11, overRangeMode);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSelectedRange");
    }

    public static /* synthetic */ void setTypeface$default(WheelView wheelView, Typeface typeface, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            wheelView.setTypeface(typeface, z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTypeface");
    }

    @JvmStatic
    protected static final int sp2px(float f10) {
        return Companion.m(f10);
    }

    private final void updateScrollOffsetY(OverScroller overScroller) {
        int i10 = this.scrollOffsetY;
        int currY = overScroller.getCurrY();
        this.scrollOffsetY = currY;
        if (i10 != currY) {
            this.currentScrollState = 2;
            onWheelScrollStateChanged(2);
            vk.c cVar = this.scrollChangedListener;
            if (cVar != null) {
                cVar.g(this, 2);
            }
        }
        invalidateIfYChanged();
    }

    private final void updateTextAlign() {
        this.mainTextPaint.setTextAlign(this.textAlign);
    }

    @NotNull
    public CharSequence getAccessibilityClassName() {
        String name = SeekBar.class.getName();
        f0.o(name, "SeekBar::class.java.name");
        return name;
    }

    @Nullable
    public final com.zyyoona7.wheel.adapter.a<?> getAdapter() {
        return this.wheelAdapter;
    }

    public final int getCurtainColor() {
        return this.curtainColor;
    }

    @NotNull
    public final CurvedArcDirection getCurvedArcDirection() {
        return this.curvedArcDirection;
    }

    public final float getCurvedArcDirectionFactor() {
        return this.curvedArcDirectionFactor;
    }

    @NotNull
    public final Paint.Cap getDividerCap() {
        return this.dividerCap;
    }

    public final int getDividerColor() {
        return this.dividerColor;
    }

    public final int getDividerHeight() {
        return this.dividerHeight;
    }

    public final int getDividerOffsetY() {
        return this.dividerOffsetY;
    }

    public final int getDividerPadding() {
        return this.dividerPadding;
    }

    @NotNull
    public final DividerType getDividerType() {
        return this.dividerType;
    }

    public final boolean getDrawDebugRectEnabled() {
        return this.drawDebugRectEnabled;
    }

    public final int getGravity() {
        return this.gravity;
    }

    @Nullable
    public final <V> V getItem(int i10) {
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        if (aVar != null) {
            return aVar.p(i10);
        }
        return null;
    }

    public final int getItemCount() {
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        if (aVar != null) {
            return aVar.b();
        }
        return 0;
    }

    /* access modifiers changed from: protected */
    public final int getItemHeight() {
        return this.itemHeight;
    }

    @NotNull
    public final CharSequence getLeftText() {
        return this.leftText;
    }

    public final int getLeftTextColor() {
        return this.leftTextColor;
    }

    public final int getLeftTextGravity() {
        return this.leftTextGravity;
    }

    public final int getLeftTextMarginRight() {
        return this.leftTextMarginRight;
    }

    public final int getLeftTextSize() {
        return this.leftTextSize;
    }

    public final int getLineSpacing() {
        return this.lineSpacing;
    }

    @NotNull
    public final MeasureType getMaxTextWidthMeasureType() {
        return this.maxTextWidthMeasureType;
    }

    public final int getMinTextSize() {
        return this.minTextSize;
    }

    public final int getNormalTextColor() {
        return this.normalTextColor;
    }

    public final float getRefractRatio() {
        return this.refractRatio;
    }

    @NotNull
    public final CharSequence getRightText() {
        return this.rightText;
    }

    public final int getRightTextColor() {
        return this.rightTextColor;
    }

    public final int getRightTextGravity() {
        return this.rightTextGravity;
    }

    public final int getRightTextMarginLeft() {
        return this.rightTextMarginLeft;
    }

    public final int getRightTextSize() {
        return this.rightTextSize;
    }

    @Nullable
    public final <T> T getSelectedItem() {
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        if (aVar != null) {
            return aVar.s();
        }
        return null;
    }

    public final int getSelectedPosition() {
        onFinishScroll();
        if (this.mOverRangeMode != OverRangeMode.HIDE_ITEM) {
            return this.selectedPosition;
        }
        int i10 = this.minSelectedPosition;
        int i11 = this.maxSelectedPosition;
        int i12 = this.selectedPosition;
        boolean z10 = false;
        if (i10 <= i12 && i12 <= i11) {
            z10 = true;
        }
        return z10 ? i10 + i12 : i12 < i10 ? i10 : i11;
    }

    public final int getSelectedTextColor() {
        return this.selectedTextColor;
    }

    public final float getSoundVolume() {
        return getSoundHelper().a();
    }

    @NotNull
    public final Paint.Align getTextAlign() {
        return this.textAlign;
    }

    public final int getTextPaddingLeft() {
        return this.textPaddingLeft;
    }

    public final int getTextPaddingRight() {
        return this.textPaddingRight;
    }

    public final int getTextSize() {
        return this.textSize;
    }

    public final int getVisibleItems() {
        return this.visibleItems;
    }

    public final boolean hasItemIndexer() {
        return (this.itemIndexer == null && this.itemIndexerBlock == null) ? false : true;
    }

    @JvmOverloads
    public final int indexOf(@Nullable Object obj) {
        return indexOf$default(this, obj, false, 2, (Object) null);
    }

    @JvmOverloads
    public int indexOf(@Nullable Object obj, boolean z10) {
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        if (aVar != null) {
            return aVar.x(obj, z10);
        }
        return -1;
    }

    /* access modifiers changed from: protected */
    public final void initSelectedPositionAndRange(int i10, int i11, int i12) {
        this.minSelectedPosition = i11;
        this.maxSelectedPosition = i12;
        int checkPositionInSelectedRange = checkPositionInSelectedRange(i10);
        this.selectedPosition = checkPositionInSelectedRange;
        this.currentScrollPosition = checkPositionInSelectedRange;
    }

    public final boolean isAutoFitTextSize() {
        return this.isAutoFitTextSize;
    }

    public final boolean isBoldForSelectedItem() {
        return this.isBoldForSelectedItem;
    }

    public final boolean isCurved() {
        return this.isCurved;
    }

    public final boolean isCyclic() {
        return this.isCyclic;
    }

    public final boolean isResetSelectedPosition() {
        return this.isResetSelectedPosition;
    }

    public final boolean isShowCurtain() {
        return this.isShowCurtain;
    }

    public final boolean isShowDivider() {
        return this.isShowDivider;
    }

    public final boolean isSoundEffect() {
        return this.isSoundEffect;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSoundHelper().e();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        int i10;
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        drawCurtainRect(canvas);
        drawDivider(canvas);
        drawExtraText(canvas);
        int dividedItemHeight = this.scrollOffsetY / dividedItemHeight();
        int dividedItemHeight2 = this.scrollOffsetY % dividedItemHeight();
        this.scrolledY = this.scrollOffsetY;
        int i11 = (this.visibleItems + 1) / 2;
        int i12 = dividedItemHeight - i11;
        if (dividedItemHeight2 < 0) {
            i12--;
            i10 = i11 + dividedItemHeight;
        } else {
            i10 = i11 + dividedItemHeight;
            if (dividedItemHeight2 > 0) {
                i10++;
            }
        }
        while (i12 < i10) {
            if (this.isCurved) {
                drawCurvedItem(canvas, i12, dividedItemHeight2, dividedItemHeight);
            } else {
                drawNormalItem(canvas, i12, dividedItemHeight2, dividedItemHeight);
            }
            i12++;
        }
    }

    public void onFinishScroll() {
        forceFinishScroll();
        checkFinishedSelectedPosition();
    }

    /* access modifiers changed from: protected */
    public void onItemChanged(int i10, int i11) {
    }

    /* access modifiers changed from: protected */
    public void onItemSelected(@NotNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10) {
        f0.p(aVar, "adapter");
        updateContentDescription(aVar, i10);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        CurvedArcDirection curvedArcDirection2;
        calculateTextSizeAndItemHeight(this.isDataSetChanged);
        int paddingTop = this.isCurved ? (int) ((((double) ((this.itemHeight * this.visibleItems) * 2)) / 3.141592653589793d) + ((double) getPaddingTop()) + ((double) getPaddingBottom())) : (this.itemHeight * this.visibleItems) + getPaddingTop() + getPaddingBottom();
        int i12 = this.leftText.length() == 0 ? 0 : this.leftTextWidth + this.leftTextMarginRight;
        int i13 = this.rightText.length() == 0 ? 0 : this.rightTextWidth + this.rightTextMarginLeft;
        int max = this.gravity == 1 ? i12 + i13 : Math.max(i12, i13) * 2;
        int paddingLeft = this.mainTextMaxWidth + max + this.textPaddingLeft + this.textPaddingRight + getPaddingLeft() + getPaddingRight();
        if (this.isCurved && ((curvedArcDirection2 = this.curvedArcDirection) == CurvedArcDirection.LEFT || curvedArcDirection2 == CurvedArcDirection.RIGHT)) {
            int sin = (int) (Math.sin(0.06544984694978735d) * ((double) paddingTop) * ((double) this.curvedArcDirectionFactor));
            if (paddingLeft <= this.mainTextMaxWidth + sin) {
                paddingLeft += sin;
                this.curvedArcWidth = sin;
            } else {
                this.curvedArcWidth = 0;
            }
        }
        int resolveSize = View.resolveSize(paddingLeft, i10);
        if (resolveSize > 0 && paddingLeft > resolveSize) {
            this.mainTextMaxWidth = (((((resolveSize - this.textPaddingLeft) - this.textPaddingRight) - max) - getPaddingLeft()) - getPaddingRight()) - this.curvedArcWidth;
            this.isDataSetChanged = true;
        }
        setMeasuredDimension(resolveSize, View.resolveSize(paddingTop, i11));
        this.centerY = getMeasuredHeight() / 2;
        this.clipLeft = getPaddingLeft();
        this.clipTop = getPaddingTop();
        this.clipRight = getMeasuredWidth() - getPaddingRight();
        this.clipBottom = getMeasuredHeight() - getPaddingBottom();
        if (this.isAutoFitTextSize && this.isDataSetChanged) {
            remeasureTextSizeForAutoFit();
        }
        calculateTopAndBottomLimit();
        calculateTextRect();
        calculateLimitY();
        calculateScrollOffsetY();
        correctScrollBoundary();
        this.isDataSetChanged = false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0033, code lost:
        if (r0 != 3) goto L_0x0107;
     */
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(@org.jetbrains.annotations.Nullable android.view.MotionEvent r15) {
        /*
            r14 = this;
            boolean r0 = r14.isEnabled()
            if (r0 == 0) goto L_0x0108
            com.zyyoona7.wheel.adapter.a<?> r0 = r14.wheelAdapter
            if (r0 == 0) goto L_0x0108
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0016
            int r0 = r0.b()
            if (r0 != 0) goto L_0x0016
            r0 = r2
            goto L_0x0017
        L_0x0016:
            r0 = r1
        L_0x0017:
            if (r0 != 0) goto L_0x0108
            if (r15 != 0) goto L_0x001d
            goto L_0x0108
        L_0x001d:
            r14.initVelocityTracker()
            android.view.VelocityTracker r0 = r14.velocityTracker
            if (r0 == 0) goto L_0x0027
            r0.addMovement(r15)
        L_0x0027:
            int r0 = r15.getActionMasked()
            if (r0 == 0) goto L_0x00e9
            if (r0 == r2) goto L_0x0067
            r3 = 2
            if (r0 == r3) goto L_0x003c
            r15 = 3
            if (r0 == r15) goto L_0x0037
            goto L_0x0107
        L_0x0037:
            r14.recycleVelocityTracker()
            goto L_0x0107
        L_0x003c:
            float r15 = r15.getY()
            float r0 = r14.lastTouchY
            float r0 = r15 - r0
            r14.currentScrollState = r2
            r14.onWheelScrollStateChanged(r2)
            vk.c r3 = r14.scrollChangedListener
            if (r3 == 0) goto L_0x0050
            r3.g(r14, r2)
        L_0x0050:
            float r3 = java.lang.Math.abs(r0)
            r4 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L_0x005b
            return r1
        L_0x005b:
            float r0 = -r0
            int r0 = (int) r0
            r14.doScroll(r0)
            r14.lastTouchY = r15
            r14.invalidateIfYChanged()
            goto L_0x0107
        L_0x0067:
            r14.isForceFinishScroll = r1
            android.view.VelocityTracker r0 = r14.velocityTracker
            if (r0 == 0) goto L_0x0075
            int r3 = r14.maxFlingVelocity
            float r3 = (float) r3
            r4 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r4, r3)
        L_0x0075:
            android.view.VelocityTracker r0 = r14.velocityTracker
            if (r0 == 0) goto L_0x007f
            float r0 = r0.getYVelocity()
            int r0 = (int) r0
            goto L_0x0081
        L_0x007f:
            int r0 = r14.minFlingVelocity
        L_0x0081:
            int r3 = java.lang.Math.abs(r0)
            int r4 = r14.minFlingVelocity
            if (r3 <= r4) goto L_0x009f
            r14.forceFinishScroll()
            r14.isFlingScroll = r2
            android.widget.OverScroller r5 = r14.scroller
            r6 = 0
            int r7 = r14.scrollOffsetY
            r8 = 0
            int r9 = -r0
            r10 = 0
            r11 = 0
            int r12 = r14.minScrollY
            int r13 = r14.maxScrollY
            r5.fling(r6, r7, r8, r9, r10, r11, r12, r13)
            goto L_0x00e1
        L_0x009f:
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r5 = r14.downStartTime
            long r3 = r3 - r5
            r5 = 120(0x78, double:5.93E-322)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 > 0) goto L_0x00b6
            float r15 = r15.getY()
            int r0 = r14.centerY
            float r0 = (float) r0
            float r15 = r15 - r0
            int r15 = (int) r15
            goto L_0x00b7
        L_0x00b6:
            r15 = r1
        L_0x00b7:
            int r0 = r14.scrollOffsetY
            int r0 = r0 + r15
            int r3 = r14.dividedItemHeight()
            int r0 = r0 % r3
            int r0 = r14.calculateDistanceToEndPoint(r0)
            int r15 = r15 + r0
            if (r15 >= 0) goto L_0x00cf
            int r0 = r14.scrollOffsetY
            int r0 = r0 + r15
            int r3 = r14.minScrollY
            if (r0 < r3) goto L_0x00cf
            r0 = r2
            goto L_0x00d0
        L_0x00cf:
            r0 = r1
        L_0x00d0:
            if (r15 <= 0) goto L_0x00da
            int r3 = r14.scrollOffsetY
            int r3 = r3 + r15
            int r4 = r14.maxScrollY
            if (r3 > r4) goto L_0x00da
            r1 = r2
        L_0x00da:
            if (r0 != 0) goto L_0x00de
            if (r1 == 0) goto L_0x00e1
        L_0x00de:
            r14.adjustScroll(r15)
        L_0x00e1:
            r14.invalidateIfYChanged()
            androidx.core.view.ViewCompat.p1(r14, r14)
            goto L_0x0037
        L_0x00e9:
            android.view.ViewParent r0 = r14.getParent()
            if (r0 == 0) goto L_0x00f6
            android.view.ViewParent r0 = r14.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
        L_0x00f6:
            r14.forceFinishScroll(r2)
            r14.isFlingScroll = r1
            float r15 = r15.getY()
            r14.lastTouchY = r15
            long r0 = android.os.SystemClock.elapsedRealtime()
            r14.downStartTime = r0
        L_0x0107:
            return r2
        L_0x0108:
            boolean r15 = super.onTouchEvent(r15)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zyyoona7.wheel.WheelView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* access modifiers changed from: protected */
    public void onWheelScrollChanged(int i10) {
    }

    /* access modifiers changed from: protected */
    public void onWheelScrollStateChanged(int i10) {
    }

    public void run() {
        OverScroller overScroller = this.scroller;
        if (overScroller.isFinished()) {
            overScroller = this.adjustScroller;
        }
        checkFinishedSelectedPosition();
        if (overScroller.computeScrollOffset()) {
            updateScrollOffsetY(overScroller);
        } else if (this.isFlingScroll) {
            this.isFlingScroll = false;
            adjustScrollOffsetY(true);
        } else {
            return;
        }
        ViewCompat.p1(this, this);
    }

    public final void setAdapter(@NotNull com.zyyoona7.wheel.adapter.a<?> aVar) {
        f0.p(aVar, "adapter");
        this.wheelAdapter = aVar;
        if (aVar != null) {
            aVar.F(this.textFormatter);
            aVar.B(this.formatterBlock);
            aVar.j(this.isCyclic);
            aVar.E(this.selectedPosition);
            aVar.A(this);
            checkResetPosition();
            notifyDataSetChanged();
        }
    }

    public final void setAutoFitTextSize(boolean z10) {
        this.isAutoFitTextSize = z10;
        notifyDataSetChanged();
    }

    public final void setCurtainColor(@ColorInt int i10) {
        if (i10 != this.curtainColor) {
            this.curtainColor = i10;
            if (this.isShowCurtain) {
                invalidate();
            }
        }
    }

    public final void setCurtainColorRes(@ColorRes int i10) {
        setCurtainColor(ContextCompat.getColor(getContext(), i10));
    }

    public final void setCurved(boolean z10) {
        if (z10 != this.isCurved) {
            this.isCurved = z10;
            calculateItemHeight();
            requestLayout();
        }
    }

    public final void setCurvedArcDirection(@NotNull CurvedArcDirection curvedArcDirection2) {
        f0.p(curvedArcDirection2, "value");
        if (curvedArcDirection2 != this.curvedArcDirection) {
            this.curvedArcDirection = curvedArcDirection2;
            if (this.isCurved) {
                requestLayout();
                invalidate();
            }
        }
    }

    public final void setCurvedArcDirectionFactor(float f10) {
        if (!(f10 == this.curvedArcDirectionFactor)) {
            this.curvedArcDirectionFactor = Math.min(1.0f, Math.max(0.0f, f10));
            if (this.isCurved) {
                requestLayout();
                invalidate();
            }
        }
    }

    public final void setCyclic(boolean z10) {
        if (z10 != this.isCyclic) {
            this.isCyclic = z10;
            com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
            if (aVar != null) {
                aVar.j(z10);
            }
            notifyCyclicChanged();
        }
    }

    public final <T> void setData(@NotNull List<? extends T> list) {
        f0.p(list, "data");
        setAdapter(new com.zyyoona7.wheel.adapter.a(list));
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        if (aVar != null) {
            updateContentDescription(aVar, this.selectedPosition);
        }
    }

    public final void setDividerCap(@NotNull Paint.Cap cap) {
        f0.p(cap, "value");
        if (cap != this.dividerCap) {
            this.dividerCap = cap;
            if (this.isShowDivider) {
                invalidate();
            }
        }
    }

    public final void setDividerColor(@ColorInt int i10) {
        if (i10 != this.dividerColor) {
            this.dividerColor = i10;
            if (this.isShowDivider) {
                invalidate();
            }
        }
    }

    public final void setDividerColorRes(@ColorRes int i10) {
        setDividerColor(ContextCompat.getColor(getContext(), i10));
    }

    public final void setDividerHeight(float f10) {
        setDividerHeight(dp2px(f10));
    }

    public final void setDividerHeight(int i10) {
        if (i10 != this.dividerHeight) {
            this.dividerHeight = i10;
            if (this.isShowDivider) {
                invalidate();
            }
        }
    }

    public final void setDividerOffsetY(float f10) {
        setDividerOffsetY(dp2px(f10));
    }

    public final void setDividerOffsetY(int i10) {
        if (i10 != this.dividerOffsetY) {
            this.dividerOffsetY = i10;
            if (this.isShowDivider) {
                calculateTopAndBottomLimit();
                invalidate();
            }
        }
    }

    public final void setDividerPadding(float f10) {
        setDividerPadding(dp2px(f10));
    }

    public final void setDividerPadding(int i10) {
        if (i10 != this.dividerPadding) {
            this.dividerPadding = i10;
            if (this.isShowDivider) {
                invalidate();
            }
        }
    }

    public final void setDividerType(@NotNull DividerType dividerType2) {
        f0.p(dividerType2, "value");
        if (dividerType2 != this.dividerType) {
            this.dividerType = dividerType2;
            if (this.isShowDivider) {
                invalidate();
            }
        }
    }

    public final void setDrawDebugRectEnabled(boolean z10) {
        if (z10 != this.drawDebugRectEnabled) {
            this.drawDebugRectEnabled = z10;
            invalidate();
        }
    }

    public final void setGravity(int i10) {
        if (i10 != this.gravity) {
            this.gravity = i10;
            notifyDataSetChanged();
        }
    }

    public final void setItemIndexer(@NotNull com.zyyoona7.wheel.adapter.b bVar) {
        f0.p(bVar, "itemIndexer");
        this.itemIndexer = bVar;
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        if (aVar != null) {
            aVar.C(bVar);
        }
    }

    public final void setItemIndexer(@NotNull p<? super com.zyyoona7.wheel.adapter.a<?>, Object, Integer> pVar) {
        f0.p(pVar, "indexerBlock");
        this.itemIndexerBlock = pVar;
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        if (aVar != null) {
            aVar.D(pVar);
        }
    }

    public final void setLeftText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, "value");
        if (!f0.g(charSequence, this.leftText)) {
            this.leftText = charSequence;
            notifyChanged();
        }
    }

    public final void setLeftTextColor(int i10) {
        if (i10 != this.leftTextColor) {
            this.leftTextColor = i10;
            invalidate();
        }
    }

    public final void setLeftTextColorRes(@ColorRes int i10) {
        setLeftTextColor(ContextCompat.getColor(getContext(), i10));
    }

    public final void setLeftTextGravity(int i10) {
        if (i10 != this.leftTextGravity) {
            this.leftTextGravity = i10;
            calculateLeftTextRect();
            invalidate();
        }
    }

    public final void setLeftTextMarginRight(float f10) {
        setLeftTextMarginRight(dp2px(f10));
    }

    public final void setLeftTextMarginRight(int i10) {
        if (i10 != this.leftTextMarginRight) {
            this.leftTextMarginRight = i10;
            notifyChanged();
        }
    }

    public final void setLeftTextSize(float f10) {
        setLeftTextSize(sp2px(f10));
    }

    public final void setLeftTextSize(int i10) {
        if (i10 != this.leftTextSize) {
            this.leftTextSize = i10;
            notifyChanged();
        }
    }

    public final void setLeftTypeface(@NotNull Typeface typeface) {
        f0.p(typeface, "typeface");
        if (!f0.g(typeface, this.leftTextPaint.getTypeface())) {
            this.leftTextPaint.setTypeface(typeface);
            notifyChanged();
        }
    }

    public final void setLineSpacing(float f10) {
        setLineSpacing(dp2px(f10));
    }

    public final void setLineSpacing(int i10) {
        if (i10 != this.lineSpacing) {
            this.lineSpacing = i10;
            notifyChanged();
        }
    }

    public final void setMaxTextWidthMeasureType(@NotNull MeasureType measureType) {
        f0.p(measureType, "value");
        if (measureType != this.maxTextWidthMeasureType) {
            this.maxTextWidthMeasureType = measureType;
            notifyChanged();
        }
    }

    public final void setMinTextSize(float f10) {
        setMinTextSize(sp2px(f10));
    }

    public final void setMinTextSize(int i10) {
        if (i10 != this.minTextSize) {
            this.minTextSize = i10;
            notifyChanged();
        }
    }

    public final void setNormalTextColor(int i10) {
        if (i10 != this.normalTextColor) {
            this.normalTextColor = i10;
            invalidate();
        }
    }

    public final void setNormalTextColorRes(@ColorRes int i10) {
        setNormalTextColor(ContextCompat.getColor(getContext(), i10));
    }

    public final void setOnItemPositionChangedListener(@Nullable vk.a aVar) {
        this.itemPositionChangedListener = aVar;
    }

    public final void setOnItemSelectedListener(@Nullable vk.b bVar) {
        this.itemSelectedListener = bVar;
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        if (aVar != null) {
            updateContentDescription(aVar, this.selectedPosition);
        }
    }

    public final void setOnScrollChangedListener(@Nullable vk.c cVar) {
        this.scrollChangedListener = cVar;
    }

    public final void setRefractRatio(float f10) {
        if (!(f10 == this.refractRatio)) {
            this.refractRatio = Math.min(1.0f, Math.max(0.0f, f10));
            invalidate();
        }
    }

    public final void setResetSelectedPosition(boolean z10) {
        this.isResetSelectedPosition = z10;
    }

    public final void setRightText(@NotNull CharSequence charSequence) {
        f0.p(charSequence, "value");
        if (!f0.g(charSequence, this.rightText)) {
            this.rightText = charSequence;
            notifyChanged();
        }
    }

    public final void setRightTextColor(int i10) {
        if (i10 != this.rightTextColor) {
            this.rightTextColor = i10;
            invalidate();
        }
    }

    public final void setRightTextColorRes(@ColorRes int i10) {
        setRightTextColor(ContextCompat.getColor(getContext(), i10));
    }

    public final void setRightTextGravity(int i10) {
        if (i10 != this.rightTextGravity) {
            this.rightTextGravity = i10;
            calculateRightTextRect();
            invalidate();
        }
    }

    public final void setRightTextMarginLeft(float f10) {
        setRightTextMarginLeft(dp2px(f10));
    }

    public final void setRightTextMarginLeft(int i10) {
        if (i10 != this.rightTextMarginLeft) {
            this.rightTextMarginLeft = i10;
            notifyChanged();
        }
    }

    public final void setRightTextSize(float f10) {
        setRightTextSize(sp2px(f10));
    }

    public final void setRightTextSize(int i10) {
        if (i10 != this.rightTextSize) {
            this.rightTextSize = i10;
            notifyChanged();
        }
    }

    public final void setRightTypeface(@NotNull Typeface typeface) {
        f0.p(typeface, "typeface");
        if (!f0.g(typeface, this.rightTextPaint.getTypeface())) {
            this.rightTextPaint.setTypeface(typeface);
            notifyChanged();
        }
    }

    @JvmOverloads
    public final void setSelectableRange(@IntRange(from = 0) int i10) {
        setSelectableRange$default(this, 0, i10, 1, (Object) null);
    }

    @JvmOverloads
    public final void setSelectableRange(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        setSelectableRange(i10, i11, OverRangeMode.NORMAL);
    }

    @JvmOverloads
    public final void setSelectableRange(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11, @NotNull OverRangeMode overRangeMode) {
        f0.p(overRangeMode, "overRangeMode");
        if (i11 < i10) {
            i11 = i10;
        }
        if (i10 >= 0 || i11 >= 0) {
            this.minSelectedPosition = Math.max(0, i10);
            com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
            if (aVar != null && i11 >= aVar.g()) {
                i11 = aVar.g() - 1;
            }
            this.maxSelectedPosition = i11;
            resetAdapterDataRange(overRangeMode);
            if (overRangeMode == OverRangeMode.HIDE_ITEM) {
                com.zyyoona7.wheel.adapter.a<?> aVar2 = this.wheelAdapter;
                if (aVar2 != null) {
                    aVar2.l(this.minSelectedPosition, this.maxSelectedPosition);
                }
                notifyDataSetChanged();
            }
            int i12 = this.selectedPosition;
            int i13 = this.minSelectedPosition;
            if (i12 < i13) {
                setSelectedPosition$default(this, i13, false, 0, 6, (Object) null);
            } else {
                int i14 = this.maxSelectedPosition;
                if (i12 > i14) {
                    setSelectedPosition$default(this, i14, false, 0, 6, (Object) null);
                }
            }
            calculateLimitY();
            return;
        }
        this.minSelectedPosition = -1;
        this.maxSelectedPosition = -1;
        resetAdapterDataRange(overRangeMode);
        calculateLimitY();
    }

    @JvmOverloads
    public final void setSelectableRange(@IntRange(from = 0) int i10, @NotNull OverRangeMode overRangeMode) {
        f0.p(overRangeMode, "overRangeMode");
        setSelectableRange$default(this, 0, i10, overRangeMode, 1, (Object) null);
    }

    @JvmOverloads
    public final void setSelectedPosition(int i10) {
        setSelectedPosition$default(this, i10, false, 0, 6, (Object) null);
    }

    @JvmOverloads
    public final void setSelectedPosition(int i10, boolean z10) {
        setSelectedPosition$default(this, i10, z10, 0, 4, (Object) null);
    }

    @JvmOverloads
    public final void setSelectedPosition(int i10, boolean z10, int i11) {
        d1 d1Var;
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        if (aVar != null) {
            boolean z11 = false;
            if (i10 >= 0 && i10 < aVar.g()) {
                z11 = true;
            }
            if (z11) {
                d1Var = d1.f92397a;
            } else {
                return;
            }
        } else {
            d1Var = null;
        }
        if (d1Var != null) {
            abortFinishScroll();
            int checkPositionInSelectedRange = checkPositionInSelectedRange(i10);
            int calculateItemDistance = calculateItemDistance(checkPositionInSelectedRange);
            if (calculateItemDistance == 0) {
                if (isScrollYInvalid()) {
                    postSelectedPosition(i10);
                }
            } else if (z10) {
                OverScroller overScroller = this.scroller;
                int i12 = this.scrollOffsetY;
                if (i11 <= 0) {
                    i11 = 250;
                }
                overScroller.startScroll(0, i12, 0, calculateItemDistance, i11);
                invalidateIfYChanged();
                ViewCompat.p1(this, this);
            } else if (isScrollYInvalid()) {
                postSelectedPosition(i10);
            } else {
                doScroll(calculateItemDistance);
                this.selectedPosition = checkPositionInSelectedRange;
                this.currentScrollPosition = checkPositionInSelectedRange;
                com.zyyoona7.wheel.adapter.a<?> aVar2 = this.wheelAdapter;
                if (aVar2 != null) {
                    aVar2.E(checkPositionInSelectedRange);
                    vk.b bVar = this.itemSelectedListener;
                    if (bVar != null) {
                        bVar.b(this, aVar2, this.selectedPosition);
                    }
                    onItemSelected(aVar2, this.selectedPosition);
                }
                invalidateIfYChanged();
            }
        }
    }

    @Deprecated(message = "renamed to setSelectableRange", replaceWith = @ReplaceWith(expression = "setSelectableRange(min,max)", imports = {}))
    @JvmOverloads
    public final void setSelectedRange(@IntRange(from = 0) int i10) {
        setSelectedRange$default(this, 0, i10, 1, (Object) null);
    }

    @Deprecated(message = "renamed to setSelectableRange", replaceWith = @ReplaceWith(expression = "setSelectableRange(min,max)", imports = {}))
    @JvmOverloads
    public final void setSelectedRange(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        setSelectableRange(i10, i11);
    }

    @Deprecated(message = "renamed to setSelectableRange", replaceWith = @ReplaceWith(expression = "setSelectableRange(min,max,selectableRangeMode)", imports = {}))
    @JvmOverloads
    public final void setSelectedRange(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11, @NotNull OverRangeMode overRangeMode) {
        f0.p(overRangeMode, "overRangeMode");
        setSelectableRange(i10, i11, overRangeMode);
    }

    @Deprecated(message = "renamed to setSelectableRange", replaceWith = @ReplaceWith(expression = "setSelectableRange(min,max,selectableRangeMode)", imports = {}))
    @JvmOverloads
    public final void setSelectedRange(@IntRange(from = 0) int i10, @NotNull OverRangeMode overRangeMode) {
        f0.p(overRangeMode, "overRangeMode");
        setSelectedRange$default(this, 0, i10, overRangeMode, 1, (Object) null);
    }

    public final void setSelectedTextColor(int i10) {
        if (i10 != this.selectedTextColor) {
            this.selectedTextColor = i10;
            invalidate();
        }
    }

    public final void setSelectedTextColorRes(@ColorRes int i10) {
        setSelectedTextColor(ContextCompat.getColor(getContext(), i10));
    }

    public final void setShowCurtain(boolean z10) {
        if (z10 != this.isShowCurtain) {
            this.isShowCurtain = z10;
            invalidate();
        }
    }

    public final void setShowDivider(boolean z10) {
        if (z10 != this.isShowDivider) {
            this.isShowDivider = z10;
            if (this.dividerOffsetY > 0) {
                calculateTopAndBottomLimit();
            }
            invalidate();
        }
    }

    public final void setSoundEffect(boolean z10) {
        this.isSoundEffect = z10;
        if (getSoundHelper().a() == 0.0f) {
            initDefaultVolume();
        }
    }

    public final void setSoundResource(@RawRes int i10) {
        wk.a soundHelper = getSoundHelper();
        Context context = getContext();
        f0.o(context, "context");
        soundHelper.b(context, i10);
    }

    public final void setSoundVolume(float f10) {
        getSoundHelper().f(Math.min(1.0f, Math.max(0.0f, f10)));
    }

    public final void setTextAlign(@NotNull Paint.Align align) {
        f0.p(align, "value");
        if (align != this.textAlign) {
            this.textAlign = align;
            notifyTextAlignChanged();
        }
    }

    public final void setTextFormatter(@NotNull com.zyyoona7.wheel.formatter.c cVar) {
        f0.p(cVar, "textFormatter");
        this.textFormatter = cVar;
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        if (aVar != null) {
            aVar.F(cVar);
            checkResetPosition();
            notifyDataSetChanged();
        }
    }

    public final void setTextFormatter(@NotNull l<Object, String> lVar) {
        f0.p(lVar, "formatterBlock");
        this.formatterBlock = lVar;
        com.zyyoona7.wheel.adapter.a<?> aVar = this.wheelAdapter;
        if (aVar != null) {
            aVar.B(lVar);
            checkResetPosition();
            notifyDataSetChanged();
        }
    }

    public final void setTextPadding(float f10) {
        int dp2px = dp2px(f10);
        setTextPaddingLeft(dp2px);
        setTextPaddingRight(dp2px);
    }

    public final void setTextPaddingLeft(float f10) {
        setTextPaddingLeft(dp2px(f10));
    }

    public final void setTextPaddingLeft(int i10) {
        if (i10 != this.textPaddingLeft) {
            this.textPaddingLeft = i10;
            requestLayout();
        }
    }

    public final void setTextPaddingRight(float f10) {
        setTextPaddingRight(dp2px(f10));
    }

    public final void setTextPaddingRight(int i10) {
        if (i10 != this.textPaddingRight) {
            this.textPaddingRight = i10;
            requestLayout();
        }
    }

    public final void setTextSize(float f10) {
        setTextSize(sp2px(f10));
    }

    public final void setTextSize(int i10) {
        if (i10 != this.textSize) {
            this.textSize = i10;
            notifyDataSetChanged();
        }
    }

    @JvmOverloads
    public final void setTypeface(@NotNull Typeface typeface) {
        f0.p(typeface, "typeface");
        setTypeface$default(this, typeface, false, 2, (Object) null);
    }

    @JvmOverloads
    public final void setTypeface(@NotNull Typeface typeface, boolean z10) {
        f0.p(typeface, "typeface");
        if (!f0.g(typeface, this.mainTextPaint.getTypeface()) || z10 != this.isBoldForSelectedItem) {
            this.isBoldForSelectedItem = z10;
            if (z10) {
                if (typeface.isBold()) {
                    this.normalTypeface = Typeface.create(typeface, 0);
                } else {
                    this.normalTypeface = typeface;
                    typeface = Typeface.create(typeface, 1);
                }
                this.boldTypeface = typeface;
                this.mainTextPaint.setTypeface(this.boldTypeface);
            } else {
                this.mainTextPaint.setTypeface(typeface);
            }
            notifyChanged();
        }
    }

    public final void setVisibleItems(int i10) {
        int adjustVisibleItems = adjustVisibleItems(i10);
        if (adjustVisibleItems != this.visibleItems) {
            this.visibleItems = adjustVisibleItems;
            notifyChanged();
        }
    }

    /* access modifiers changed from: protected */
    public void updateContentDescription(@NotNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10) {
        String str;
        f0.p(aVar, "adapter");
        vk.b bVar = this.itemSelectedListener;
        if (bVar != null) {
            f0.m(bVar);
            if (bVar.h(this, aVar, i10).length() > 0) {
                vk.b bVar2 = this.itemSelectedListener;
                f0.m(bVar2);
                str = bVar2.h(this, aVar, i10);
                setContentDescription(str);
            }
        }
        str = g.t(new String[]{this.leftText.toString(), TPWheelExtViewKt.a(aVar.e(i10)), this.rightText.toString()}, Boolean.TRUE);
        setContentDescription(str);
    }
}
