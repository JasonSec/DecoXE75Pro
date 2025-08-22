package com.tplink.design.bottomsheet;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import androidx.core.widget.TextViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.n;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.topbar.TPTopBar;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001:\t¢\u0002£\u0002IQ¤\u0002UB\b¢\u0006\u0005\b¡\u0002\u0010jJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002J\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0002J3\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J9\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0015H\u0002J\b\u0010\u001e\u001a\u00020\u0002H\u0002J\u0010\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u0015H\u0002J\u0012\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u000f\u001a\u00020\"H\u0002J\b\u0010%\u001a\u00020\bH\u0002J\b\u0010&\u001a\u00020\bH\u0002J\b\u0010'\u001a\u00020\bH\u0002J\u0012\u0010*\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010(H\u0002J\b\u0010+\u001a\u00020\u0002H\u0002J\n\u0010-\u001a\u0004\u0018\u00010,H\u0002J\u001a\u0010/\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u00152\b\u0010)\u001a\u0004\u0018\u00010(H\u0016J\b\u00100\u001a\u00020\u0005H\u0014J\u0012\u00101\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010(H\u0016J$\u00105\u001a\u0004\u0018\u00010\u00152\u0006\u00103\u001a\u0002022\b\u00104\u001a\u0004\u0018\u00010\"2\b\u0010)\u001a\u0004\u0018\u00010(J\u0018\u00106\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u00152\b\u0010)\u001a\u0004\u0018\u00010(J\u0012\u00108\u001a\u0002072\b\u0010)\u001a\u0004\u0018\u00010(H\u0016J\u0010\u0010;\u001a\u00020\u00022\u0006\u0010:\u001a\u000209H\u0016J\b\u0010<\u001a\u00020\u0002H\u0016J\u001a\u0010A\u001a\u00020\u00022\u0006\u0010>\u001a\u00020=2\b\u0010@\u001a\u0004\u0018\u00010?H\u0016J\b\u0010B\u001a\u00020\u0002H\u0016J\u0010\u0010C\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u000e\u0010D\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0015J\b\u0010E\u001a\u00020\u0002H\u0007J\b\u0010F\u001a\u00020\u0002H\u0016J\u0012\u0010G\u001a\u00020\u00022\b\u0010.\u001a\u0004\u0018\u00010\u0015H\u0016R$\u0010O\u001a\u0004\u0018\u00010H8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010\u0019\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010VR$\u0010]\u001a\u0004\u0018\u00010\b8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R$\u0010e\u001a\u0004\u0018\u00010^8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR*\u0010k\u001a\u0004\u0018\u00010\b8\u0004@\u0004X\u000e¢\u0006\u0018\n\u0004\bf\u0010X\u0012\u0004\bi\u0010j\u001a\u0004\bg\u0010Z\"\u0004\bh\u0010\\R\"\u0010r\u001a\u00020\u00058\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR*\u0010w\u001a\u00020\u00052\u0006\u0010s\u001a\u00020\u00058\u0004@DX\u000e¢\u0006\u0012\n\u0004\bt\u0010m\u001a\u0004\bu\u0010o\"\u0004\bv\u0010qR*\u0010{\u001a\u00020\u00052\u0006\u0010s\u001a\u00020\u00058\u0004@DX\u000e¢\u0006\u0012\n\u0004\bx\u0010m\u001a\u0004\by\u0010o\"\u0004\bz\u0010qR2\u0010\u0001\u001a\u0004\u0018\u00010|2\b\u0010s\u001a\u0004\u0018\u00010|8\u0004@DX\u000e¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u0010\u0001\"\u0006\b\u0001\u0010\u0001R2\u0010\u0001\u001a\u0004\u0018\u00010\b2\b\u0010s\u001a\u0004\u0018\u00010\b8\u0004@DX\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010X\u001a\u0005\b\u0001\u0010Z\"\u0005\b\u0001\u0010\\R4\u0010\u0001\u001a\u0004\u0018\u00010?2\b\u0010s\u001a\u0004\u0018\u00010?8\u0004@DX\u000e¢\u0006\u0017\n\u0005\b0\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R2\u0010\u0001\u001a\u0004\u0018\u00010\b2\b\u0010s\u001a\u0004\u0018\u00010\b8\u0004@DX\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010X\u001a\u0005\b\u0001\u0010Z\"\u0005\b\u0001\u0010\\R5\u0010\u0001\u001a\u0004\u0018\u00010?2\b\u0010s\u001a\u0004\u0018\u00010?8\u0004@DX\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R.\u0010\u0001\u001a\u00020\u00052\u0006\u0010s\u001a\u00020\u00058\u0004@DX\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010m\u001a\u0005\b\u0001\u0010o\"\u0005\b\u0001\u0010qR2\u0010\u0001\u001a\u0004\u0018\u00010\b2\b\u0010s\u001a\u0004\u0018\u00010\b8\u0004@DX\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010X\u001a\u0005\b\u0001\u0010Z\"\u0005\b\u0001\u0010\\R5\u0010¡\u0001\u001a\u0004\u0018\u00010?2\b\u0010s\u001a\u0004\u0018\u00010?8\u0004@DX\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b \u0001\u0010\u0001R2\u0010¥\u0001\u001a\u0004\u0018\u00010\b2\b\u0010s\u001a\u0004\u0018\u00010\b8\u0004@DX\u000e¢\u0006\u0015\n\u0005\b¢\u0001\u0010X\u001a\u0005\b£\u0001\u0010Z\"\u0005\b¤\u0001\u0010\\R7\u0010­\u0001\u001a\u0005\u0018\u00010¦\u00012\t\u0010s\u001a\u0005\u0018\u00010¦\u00018\u0004@DX\u000e¢\u0006\u0018\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R2\u0010±\u0001\u001a\u0004\u0018\u00010\b2\b\u0010s\u001a\u0004\u0018\u00010\b8\u0004@DX\u000e¢\u0006\u0015\n\u0005\b®\u0001\u0010X\u001a\u0005\b¯\u0001\u0010Z\"\u0005\b°\u0001\u0010\\R5\u0010¸\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010s\u001a\u0004\u0018\u00010\u00058\u0004@DX\u000e¢\u0006\u0018\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R5\u0010¼\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010s\u001a\u0004\u0018\u00010\u00058\u0004@DX\u000e¢\u0006\u0018\n\u0006\b¹\u0001\u0010³\u0001\u001a\u0006\bº\u0001\u0010µ\u0001\"\u0006\b»\u0001\u0010·\u0001R2\u0010À\u0001\u001a\u0004\u0018\u00010\b2\b\u0010s\u001a\u0004\u0018\u00010\b8\u0004@DX\u000e¢\u0006\u0015\n\u0005\b½\u0001\u0010X\u001a\u0005\b¾\u0001\u0010Z\"\u0005\b¿\u0001\u0010\\R5\u0010Ä\u0001\u001a\u0004\u0018\u00010?2\b\u0010s\u001a\u0004\u0018\u00010?8\u0004@DX\u000e¢\u0006\u0018\n\u0006\bÁ\u0001\u0010\u0001\u001a\u0006\bÂ\u0001\u0010\u0001\"\u0006\bÃ\u0001\u0010\u0001R2\u0010È\u0001\u001a\u0004\u0018\u00010\b2\b\u0010s\u001a\u0004\u0018\u00010\b8\u0004@DX\u000e¢\u0006\u0015\n\u0005\bÅ\u0001\u0010X\u001a\u0005\bÆ\u0001\u0010Z\"\u0005\bÇ\u0001\u0010\\R5\u0010Ì\u0001\u001a\u0004\u0018\u00010?2\b\u0010s\u001a\u0004\u0018\u00010?8\u0004@DX\u000e¢\u0006\u0018\n\u0006\bÉ\u0001\u0010\u0001\u001a\u0006\bÊ\u0001\u0010\u0001\"\u0006\bË\u0001\u0010\u0001R2\u0010Ð\u0001\u001a\u0004\u0018\u00010\b2\b\u0010s\u001a\u0004\u0018\u00010\b8\u0004@DX\u000e¢\u0006\u0015\n\u0005\bÍ\u0001\u0010X\u001a\u0005\bÎ\u0001\u0010Z\"\u0005\bÏ\u0001\u0010\\R7\u0010Ô\u0001\u001a\u0005\u0018\u00010¦\u00012\t\u0010s\u001a\u0005\u0018\u00010¦\u00018\u0004@DX\u000e¢\u0006\u0018\n\u0006\bÑ\u0001\u0010¨\u0001\u001a\u0006\bÒ\u0001\u0010ª\u0001\"\u0006\bÓ\u0001\u0010¬\u0001R2\u0010Ø\u0001\u001a\u0004\u0018\u00010\b2\b\u0010s\u001a\u0004\u0018\u00010\b8\u0004@DX\u000e¢\u0006\u0015\n\u0005\bÕ\u0001\u0010X\u001a\u0005\bÖ\u0001\u0010Z\"\u0005\b×\u0001\u0010\\R5\u0010Ü\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010s\u001a\u0004\u0018\u00010\u00058\u0004@DX\u000e¢\u0006\u0018\n\u0006\bÙ\u0001\u0010³\u0001\u001a\u0006\bÚ\u0001\u0010µ\u0001\"\u0006\bÛ\u0001\u0010·\u0001R5\u0010à\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010s\u001a\u0004\u0018\u00010\u00058\u0004@DX\u000e¢\u0006\u0018\n\u0006\bÝ\u0001\u0010³\u0001\u001a\u0006\bÞ\u0001\u0010µ\u0001\"\u0006\bß\u0001\u0010·\u0001R2\u0010ä\u0001\u001a\u0004\u0018\u00010\b2\b\u0010s\u001a\u0004\u0018\u00010\b8\u0004@DX\u000e¢\u0006\u0015\n\u0005\bá\u0001\u0010X\u001a\u0005\bâ\u0001\u0010Z\"\u0005\bã\u0001\u0010\\R5\u0010è\u0001\u001a\u0004\u0018\u00010?2\b\u0010s\u001a\u0004\u0018\u00010?8\u0004@DX\u000e¢\u0006\u0018\n\u0006\bå\u0001\u0010\u0001\u001a\u0006\bæ\u0001\u0010\u0001\"\u0006\bç\u0001\u0010\u0001R3\u0010ñ\u0001\u001a\u0005\u0018\u00010é\u00018\u0004@\u0004X\u000e¢\u0006\u001f\n\u0006\bê\u0001\u0010ë\u0001\u0012\u0005\bð\u0001\u0010j\u001a\u0006\bì\u0001\u0010í\u0001\"\u0006\bî\u0001\u0010ï\u0001R3\u0010ú\u0001\u001a\u0005\u0018\u00010ò\u00018\u0004@\u0004X\u000e¢\u0006\u001f\n\u0006\bó\u0001\u0010ô\u0001\u0012\u0005\bù\u0001\u0010j\u001a\u0006\bõ\u0001\u0010ö\u0001\"\u0006\b÷\u0001\u0010ø\u0001R,\u0010\u0002\u001a\u0005\u0018\u00010û\u00018\u0004@\u0004X\u000e¢\u0006\u0018\n\u0006\bü\u0001\u0010ý\u0001\u001a\u0006\bþ\u0001\u0010ÿ\u0001\"\u0006\b\u0002\u0010\u0002R,\u0010\u0002\u001a\u0005\u0018\u00010\u00028\u0004@\u0004X\u000e¢\u0006\u0018\n\u0006\b\u0002\u0010\u0002\u001a\u0006\b\u0002\u0010\u0002\"\u0006\b\u0002\u0010\u0002R5\u0010\u0002\u001a\u0004\u0018\u00010\u00052\b\u0010s\u001a\u0004\u0018\u00010\u00058\u0004@DX\u000e¢\u0006\u0018\n\u0006\b\u0002\u0010³\u0001\u001a\u0006\b\u0002\u0010µ\u0001\"\u0006\b\u0002\u0010·\u0001R&\u0010\u0002\u001a\u00020\u00058\u0004@\u0004X\u000e¢\u0006\u0015\n\u0005\b\u0002\u0010m\u001a\u0005\b\u0002\u0010o\"\u0005\b\u0002\u0010qR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0002\u0010XR(\u0010\u0002\u001a\u0004\u0018\u00010\b8\u0004@\u0004X\u000e¢\u0006\u0015\n\u0005\b\u0002\u0010X\u001a\u0005\b\u0002\u0010Z\"\u0005\b\u0002\u0010\\R,\u0010 \u0002\u001a\u0005\u0018\u00010\u00028\u0004@\u0004X\u000e¢\u0006\u0018\n\u0006\b\u0002\u0010\u0002\u001a\u0006\b\u0002\u0010\u0002\"\u0006\b\u0002\u0010\u0002¨\u0006¥\u0002"}, d2 = {"Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lkotlin/d1;", "z0", "B0", "", "configChange", "y0", "", "specifyHeight", "A0", "sheetMaxHeight", "extraHeight", "A1", "Landroidx/core/widget/NestedScrollView;", "customView", "customMaxHeight", "customMinHeight", "exactlyContentHeight", "F1", "(Landroidx/core/widget/NestedScrollView;ILjava/lang/Integer;Ljava/lang/Integer;)V", "Landroid/view/View;", "D1", "(Landroid/view/View;ILjava/lang/Integer;Ljava/lang/Integer;)V", "B1", "contentView", "definitePostMeasure", "N1", "(Landroid/view/View;Landroid/view/View;Ljava/lang/Integer;IZ)Z", "O1", "I1", "bottomSheet", "Lcom/google/android/material/shape/MaterialShapeDrawable;", "E0", "Landroid/view/ViewGroup;", "Landroidx/recyclerview/widget/RecyclerView;", "F0", "G0", "N0", "L0", "Landroid/os/Bundle;", "savedInstanceState", "H1", "F2", "Landroid/content/res/ColorStateList;", "X0", "view", "L1", "m", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "container", "onCreateView", "onViewCreated", "Landroid/app/Dialog;", "onCreateDialog", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "onStart", "Landroidx/fragment/app/FragmentManager;", "manager", "", "tag", "show", "dismiss", "D0", "Q1", "c2", "K1", "C0", "Lcom/tplink/design/topbar/TPTopBar;", "b", "Lcom/tplink/design/topbar/TPTopBar;", "W0", "()Lcom/tplink/design/topbar/TPTopBar;", "e2", "(Lcom/tplink/design/topbar/TPTopBar;)V", "topBar", "Lcom/tplink/design/divider/MaterialDivider;", "c", "Lcom/tplink/design/divider/MaterialDivider;", "topBarDivider", "Landroid/widget/FrameLayout;", "d", "Landroid/widget/FrameLayout;", "e", "Ljava/lang/Integer;", "T0", "()Ljava/lang/Integer;", "Z1", "(Ljava/lang/Integer;)V", "sheetTheme", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$ScreenType;", "f", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$ScreenType;", "S0", "()Lcom/tplink/design/bottomsheet/TPModalBottomSheet$ScreenType;", "Y1", "(Lcom/tplink/design/bottomsheet/TPModalBottomSheet$ScreenType;)V", "screenType", "g", "P0", "W1", "getHeight$annotations", "()V", "height", "h", "Z", "U0", "()Z", "a2", "(Z)V", "slideEnable", "value", "i", "I0", "R1", "canceledOnTouchOutside", "j", "R0", "X1", "mShowTopBar", "Lcom/tplink/design/topbar/TPTopBar$TitleViewType;", "k", "Lcom/tplink/design/topbar/TPTopBar$TitleViewType;", "z1", "()Lcom/tplink/design/topbar/TPTopBar$TitleViewType;", "E2", "(Lcom/tplink/design/topbar/TPTopBar$TitleViewType;)V", "topBarTitleViewType", "l", "x1", "C2", "topBarTitleId", "Ljava/lang/String;", "y1", "()Ljava/lang/String;", "D2", "(Ljava/lang/String;)V", "topBarTitleText", "n", "w1", "B2", "topBarTitleDescId", "o", "v1", "A2", "topBarTitleDesc", "p", "u1", "z2", "topBarStartTickColorDefault", "q", "t1", "y2", "topBarStartTextId", "r", "s1", "x2", "topBarStartText", "s", "o1", "u2", "topBarStartIconId", "Landroid/graphics/drawable/Drawable;", "t", "Landroid/graphics/drawable/Drawable;", "n1", "()Landroid/graphics/drawable/Drawable;", "t2", "(Landroid/graphics/drawable/Drawable;)V", "topBarStartIconDrawable", "u", "p1", "v2", "topBarStartIconTintId", "v", "Ljava/lang/Boolean;", "m1", "()Ljava/lang/Boolean;", "s2", "(Ljava/lang/Boolean;)V", "topBarStartHide", "w", "l1", "r2", "topBarStartEnable", "x", "k1", "q2", "topBarStartDescId", "y", "j1", "p2", "topBarStartDesc", "z", "i1", "o2", "topBarEndTextId", "A", "h1", "n2", "topBarEndText", "B", "d1", "k2", "topBarEndIconId", "C", "c1", "j2", "topBarEndIconDrawable", "D", "e1", "l2", "topBarEndIconTintId", "E", "b1", "i2", "topBarEndHide", "F", "a1", "h2", "topBarEndEnable", "G", "Z0", "g2", "topBarEndDescId", "H", "Y0", "f2", "topBarEndDesc", "Lcom/tplink/design/topbar/TPTopBar$e;", "I", "Lcom/tplink/design/topbar/TPTopBar$e;", "q1", "()Lcom/tplink/design/topbar/TPTopBar$e;", "w2", "(Lcom/tplink/design/topbar/TPTopBar$e;)V", "getTopBarStartListener$annotations", "topBarStartListener", "Lcom/tplink/design/topbar/TPTopBar$d;", "J", "Lcom/tplink/design/topbar/TPTopBar$d;", "f1", "()Lcom/tplink/design/topbar/TPTopBar$d;", "m2", "(Lcom/tplink/design/topbar/TPTopBar$d;)V", "getTopBarEndListener$annotations", "topBarEndListener", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$c;", "K", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$c;", "V0", "()Lcom/tplink/design/bottomsheet/TPModalBottomSheet$c;", "b2", "(Lcom/tplink/design/bottomsheet/TPModalBottomSheet$c;)V", "startActionListener", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "L", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "O0", "()Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "V1", "(Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;)V", "endActionListener", "M", "M0", "U1", "dividerEnable", "P", "H0", "P1", "autoScrollEnable", "Q", "contentLayoutHeightValue", "S", "J0", "S1", "contentLayoutId", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$a;", "W", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$a;", "K0", "()Lcom/tplink/design/bottomsheet/TPModalBottomSheet$a;", "T1", "(Lcom/tplink/design/bottomsheet/TPModalBottomSheet$a;)V", "contentLayoutListener", "<init>", "Builder", "a", "ScreenType", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPModalBottomSheet extends BottomSheetDialogFragment {
    @Nullable
    private String A;
    @Nullable
    @DrawableRes
    private Integer B;
    @Nullable
    private Drawable C;
    @Nullable
    private Integer D;
    @Nullable
    private Boolean E;
    @Nullable
    private Boolean F;
    @Nullable
    @StringRes
    private Integer G;
    @Nullable
    private String H;
    @Nullable
    private TPTopBar.e I;
    @Nullable
    private TPTopBar.d J;
    @Nullable
    private c K;
    @Nullable
    private b L;
    @Nullable
    private Boolean M = Boolean.FALSE;
    private boolean P = true;
    @Nullable
    private Integer Q;
    @Nullable
    @LayoutRes
    private Integer S;
    @Nullable
    private a W;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private TPTopBar f45990b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private MaterialDivider f45991c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private FrameLayout f45992d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Integer f45993e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private ScreenType f45994f = ScreenType.FULL_SCREEN;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private Integer f45995g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f45996h = true;

    /* renamed from: i  reason: collision with root package name */
    private boolean f45997i = true;

    /* renamed from: j  reason: collision with root package name */
    private boolean f45998j = true;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private TPTopBar.TitleViewType f45999k;
    @Nullable
    @StringRes

    /* renamed from: l  reason: collision with root package name */
    private Integer f46000l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private String f46001m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private Integer f46002n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private String f46003o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f46004p;
    @Nullable
    @StringRes

    /* renamed from: q  reason: collision with root package name */
    private Integer f46005q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private String f46006r;
    @Nullable
    @DrawableRes

    /* renamed from: s  reason: collision with root package name */
    private Integer f46007s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private Drawable f46008t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private Integer f46009u;
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    private Boolean f46010v;
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    private Boolean f46011w;
    @Nullable
    @StringRes

    /* renamed from: x  reason: collision with root package name */
    private Integer f46012x;
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    private String f46013y;
    @Nullable
    @StringRes

    /* renamed from: z  reason: collision with root package name */
    private Integer f46014z;

    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\bP\u0010QJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bJ\u0010\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0005H\u0007J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0002J\u0010\u0010\u0011\u001a\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0005J\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0002J\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0002J\u0010\u0010\u001f\u001a\u00020\u00002\b\b\u0001\u0010\u001e\u001a\u00020\u0005J\u000e\u0010!\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0012J\u0010\u0010#\u001a\u00020\u00002\b\b\u0001\u0010\"\u001a\u00020\u0005J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020$J\u000e\u0010(\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u0005J\u000e\u0010*\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u0005J\u0010\u0010,\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010\u0012J\u0010\u0010-\u001a\u00020\u00002\b\b\u0001\u0010\u001e\u001a\u00020\u0005J\u000e\u0010.\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0012J\u0010\u0010/\u001a\u00020\u00002\b\b\u0001\u0010\"\u001a\u00020\u0005J\u000e\u00100\u001a\u00020\u00002\u0006\u0010%\u001a\u00020$J\u000e\u00101\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u0005J\u000e\u00103\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u0005J\u0010\u00105\u001a\u00020\u00002\b\u00104\u001a\u0004\u0018\u00010\u0012J\u0010\u00108\u001a\u00020\u00002\u0006\u00107\u001a\u000206H\u0007J\u0010\u0010:\u001a\u00020\u00002\u0006\u00107\u001a\u000209H\u0007J\u000e\u0010<\u001a\u00020\u00002\u0006\u00107\u001a\u00020;J\u000e\u0010>\u001a\u00020\u00002\u0006\u00107\u001a\u00020=J\u000e\u0010?\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010@\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010A\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0002J\u0010\u0010C\u001a\u00020\u00002\b\b\u0001\u0010B\u001a\u00020\u0005J\u0010\u0010E\u001a\u00020\u00002\b\u00107\u001a\u0004\u0018\u00010DJ\u0016\u0010J\u001a\u00020I2\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020\u0012R\u001b\u0010O\u001a\u00020K8BX\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bL\u0010N¨\u0006R"}, d2 = {"Lcom/tplink/design/bottomsheet/TPModalBottomSheet$Builder;", "", "", "show", "M", "", "theme", "F", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$ScreenType;", "type", "u", "height", "r", "enable", "v", "e", "id", "G", "", "title", "H", "titleDescId", "I", "titleDesc", "J", "z", "l", "hide", "c", "b", "resId", "D", "text", "E", "iconId", "A", "Landroid/graphics/drawable/Drawable;", "drawable", "B", "tintId", "C", "startDescId", "x", "startDesc", "y", "p", "q", "m", "n", "o", "endDescId", "j", "endDesc", "k", "Lcom/tplink/design/topbar/TPTopBar$e;", "listener", "w", "Lcom/tplink/design/topbar/TPTopBar$d;", "i", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$c;", "t", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "s", "h", "K", "d", "contentLayoutId", "f", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$a;", "g", "Landroidx/fragment/app/FragmentManager;", "manager", "tag", "Landroidx/fragment/app/DialogFragment;", "L", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "a", "Lkotlin/p;", "()Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "mModal", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class Builder {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final p f46015a = r.a(TPModalBottomSheet$Builder$mModal$2.f46016a);

        private final TPModalBottomSheet a() {
            return (TPModalBottomSheet) this.f46015a.getValue();
        }

        @NotNull
        public final Builder A(@DrawableRes int i10) {
            a().u2(Integer.valueOf(i10));
            return this;
        }

        @NotNull
        public final Builder B(@NotNull Drawable drawable) {
            f0.p(drawable, "drawable");
            a().t2(drawable);
            return this;
        }

        @NotNull
        public final Builder C(int i10) {
            a().v2(Integer.valueOf(i10));
            return this;
        }

        @NotNull
        public final Builder D(@StringRes int i10) {
            a().y2(Integer.valueOf(i10));
            return this;
        }

        @NotNull
        public final Builder E(@NotNull String str) {
            f0.p(str, org.bouncycastle.i18n.e.f16351i);
            a().x2(str);
            return this;
        }

        @NotNull
        public final Builder F(int i10) {
            a().Z1(Integer.valueOf(i10));
            return this;
        }

        @NotNull
        public final Builder G(@StringRes int i10) {
            a().C2(Integer.valueOf(i10));
            return this;
        }

        @NotNull
        public final Builder H(@NotNull String str) {
            f0.p(str, "title");
            a().D2(str);
            return this;
        }

        @NotNull
        public final Builder I(int i10) {
            a().B2(Integer.valueOf(i10));
            return this;
        }

        @NotNull
        public final Builder J(@Nullable String str) {
            a().A2(str);
            return this;
        }

        @NotNull
        public final Builder K(boolean z10) {
            a().z2(z10);
            return this;
        }

        @NotNull
        public final DialogFragment L(@NotNull FragmentManager fragmentManager, @NotNull String str) {
            f0.p(fragmentManager, "manager");
            f0.p(str, "tag");
            TPModalBottomSheet a10 = a();
            a10.show(fragmentManager, str);
            return a10;
        }

        @NotNull
        public final Builder M(boolean z10) {
            a().X1(z10);
            return this;
        }

        @NotNull
        public final Builder b(boolean z10) {
            a().i2(Boolean.valueOf(z10));
            return this;
        }

        @NotNull
        public final Builder c(boolean z10) {
            a().s2(Boolean.valueOf(z10));
            return this;
        }

        @NotNull
        public final Builder d(boolean z10) {
            a().P1(z10);
            return this;
        }

        @NotNull
        public final Builder e(boolean z10) {
            a().R1(z10);
            return this;
        }

        @NotNull
        public final Builder f(@LayoutRes int i10) {
            a().S1(Integer.valueOf(i10));
            return this;
        }

        @NotNull
        public final Builder g(@Nullable a aVar) {
            a().T1(aVar);
            return this;
        }

        @NotNull
        public final Builder h(boolean z10) {
            a().U1(Boolean.valueOf(z10));
            return this;
        }

        @NotNull
        @Deprecated(message = "Use setOnModalEndActionListener instead.")
        public final Builder i(@NotNull TPTopBar.d dVar) {
            f0.p(dVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            a().m2(dVar);
            return this;
        }

        @NotNull
        public final Builder j(int i10) {
            a().g2(Integer.valueOf(i10));
            return this;
        }

        @NotNull
        public final Builder k(@Nullable String str) {
            a().f2(str);
            return this;
        }

        @NotNull
        public final Builder l(boolean z10) {
            a().h2(Boolean.valueOf(z10));
            return this;
        }

        @NotNull
        public final Builder m(@DrawableRes int i10) {
            a().k2(Integer.valueOf(i10));
            return this;
        }

        @NotNull
        public final Builder n(@NotNull Drawable drawable) {
            f0.p(drawable, "drawable");
            a().j2(drawable);
            return this;
        }

        @NotNull
        public final Builder o(int i10) {
            a().l2(Integer.valueOf(i10));
            return this;
        }

        @NotNull
        public final Builder p(@StringRes int i10) {
            a().o2(Integer.valueOf(i10));
            return this;
        }

        @NotNull
        public final Builder q(@NotNull String str) {
            f0.p(str, org.bouncycastle.i18n.e.f16351i);
            a().n2(str);
            return this;
        }

        @NotNull
        @Deprecated(message = "不再推荐手动设置固定高度，建议通过 [AUTO_HEIGHT_SCREEN] 适配自适应高度")
        public final Builder r(int i10) {
            a().W1(Integer.valueOf(i10));
            return this;
        }

        @NotNull
        public final Builder s(@NotNull b bVar) {
            f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            a().V1(bVar);
            return this;
        }

        @NotNull
        public final Builder t(@NotNull c cVar) {
            f0.p(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            a().b2(cVar);
            return this;
        }

        @NotNull
        public final Builder u(@NotNull ScreenType screenType) {
            f0.p(screenType, "type");
            a().Y1(screenType);
            return this;
        }

        @NotNull
        public final Builder v(boolean z10) {
            a().a2(z10);
            return this;
        }

        @NotNull
        @Deprecated(message = "Use setOnModalStartActionListener instead.")
        public final Builder w(@NotNull TPTopBar.e eVar) {
            f0.p(eVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            a().w2(eVar);
            return this;
        }

        @NotNull
        public final Builder x(int i10) {
            a().q2(Integer.valueOf(i10));
            return this;
        }

        @NotNull
        public final Builder y(@Nullable String str) {
            a().p2(str);
            return this;
        }

        @NotNull
        public final Builder z(boolean z10) {
            a().r2(Boolean.valueOf(z10));
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/design/bottomsheet/TPModalBottomSheet$ScreenType;", "", "(Ljava/lang/String;I)V", "FULL_SCREEN", "HALF_SCREEN", "NO_TITLE_FULL_SCREEN", "CARD_SCREEN", "AUTO_HEIGHT_SCREEN", "libtpdesign_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum ScreenType {
        FULL_SCREEN,
        HALF_SCREEN,
        NO_TITLE_FULL_SCREEN,
        CARD_SCREEN,
        AUTO_HEIGHT_SCREEN
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/design/bottomsheet/TPModalBottomSheet$a;", "", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "tpModalBottomSheet", "Landroid/view/View;", "view", "Lkotlin/d1;", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@NotNull TPModalBottomSheet tPModalBottomSheet, @NotNull View view);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "Lkotlin/d1;", "i0", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void i0(@NotNull TPModalBottomSheet tPModalBottomSheet);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/design/bottomsheet/TPModalBottomSheet$c;", "", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "Lkotlin/d1;", "x", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public interface c {
        void x(@NotNull TPModalBottomSheet tPModalBottomSheet);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\r"}, d2 = {"Lcom/tplink/design/bottomsheet/TPModalBottomSheet$d;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;", "Landroid/view/View;", "bottomSheet", "", "newState", "Lkotlin/d1;", "c", "", "slideOffset", "b", "<init>", "(Lcom/tplink/design/bottomsheet/TPModalBottomSheet;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public final class d extends BottomSheetBehavior.f {
        public d() {
        }

        public void b(@NotNull View view, float f10) {
            f0.p(view, "bottomSheet");
            BottomSheetBehavior r02 = BottomSheetBehavior.r0(view);
            f0.o(r02, "from(bottomSheet)");
            if (r02.getState() != 1 && view.getTop() - r02.t0() <= view.getHeight() / 2) {
                BottomSheetBehavior.r0(view).b(3);
            }
        }

        public void c(@NotNull View view, int i10) {
            f0.p(view, "bottomSheet");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f46018a;

        /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|3|4|5|6|7|8|9|10|11|13) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.tplink.design.bottomsheet.TPModalBottomSheet$ScreenType[] r0 = com.tplink.design.bottomsheet.TPModalBottomSheet.ScreenType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.design.bottomsheet.TPModalBottomSheet$ScreenType r1 = com.tplink.design.bottomsheet.TPModalBottomSheet.ScreenType.NO_TITLE_FULL_SCREEN     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.design.bottomsheet.TPModalBottomSheet$ScreenType r1 = com.tplink.design.bottomsheet.TPModalBottomSheet.ScreenType.CARD_SCREEN     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.design.bottomsheet.TPModalBottomSheet$ScreenType r1 = com.tplink.design.bottomsheet.TPModalBottomSheet.ScreenType.HALF_SCREEN     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.tplink.design.bottomsheet.TPModalBottomSheet$ScreenType r1 = com.tplink.design.bottomsheet.TPModalBottomSheet.ScreenType.FULL_SCREEN     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.tplink.design.bottomsheet.TPModalBottomSheet$ScreenType r1 = com.tplink.design.bottomsheet.TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                f46018a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.bottomsheet.TPModalBottomSheet.e.<clinit>():void");
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/design/bottomsheet/TPModalBottomSheet$f", "Lcom/tplink/design/topbar/TPTopBar$e;", "Lkotlin/d1;", "b", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements TPTopBar.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPModalBottomSheet f46019a;

        f(TPModalBottomSheet tPModalBottomSheet) {
            this.f46019a = tPModalBottomSheet;
        }

        public void b() {
            this.f46019a.dismiss();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/design/bottomsheet/TPModalBottomSheet$g", "Lcom/tplink/design/topbar/TPTopBar$d;", "Lkotlin/d1;", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class g implements TPTopBar.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPModalBottomSheet f46020a;

        g(TPModalBottomSheet tPModalBottomSheet) {
            this.f46020a = tPModalBottomSheet;
        }

        public void a() {
            this.f46020a.dismiss();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/design/bottomsheet/TPModalBottomSheet$h", "Lcom/tplink/design/topbar/TPTopBar$e;", "Lkotlin/d1;", "b", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class h implements TPTopBar.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f46021a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TPModalBottomSheet f46022b;

        h(c cVar, TPModalBottomSheet tPModalBottomSheet) {
            this.f46021a = cVar;
            this.f46022b = tPModalBottomSheet;
        }

        public void b() {
            this.f46021a.x(this.f46022b);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/design/bottomsheet/TPModalBottomSheet$i", "Lcom/tplink/design/topbar/TPTopBar$d;", "Lkotlin/d1;", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class i implements TPTopBar.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f46023a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TPModalBottomSheet f46024b;

        i(b bVar, TPModalBottomSheet tPModalBottomSheet) {
            this.f46023a = bVar;
            this.f46024b = tPModalBottomSheet;
        }

        public void a() {
            this.f46023a.i0(this.f46024b);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/design/bottomsheet/TPModalBottomSheet$j", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;", "Landroid/view/View;", "bottomSheet", "", "newState", "Lkotlin/d1;", "c", "", "slideOffset", "b", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class j extends BottomSheetBehavior.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPModalBottomSheet f46025a;

        j(TPModalBottomSheet tPModalBottomSheet) {
            this.f46025a = tPModalBottomSheet;
        }

        public void b(@NotNull View view, float f10) {
            f0.p(view, "bottomSheet");
        }

        public void c(@NotNull View view, int i10) {
            f0.p(view, "bottomSheet");
            this.f46025a.Q1(view);
        }
    }

    private final void A0(int i10) {
        FrameLayout frameLayout = this.f45992d;
        if (getContext() != null && isAdded() && frameLayout != null) {
            ViewParent parent = frameLayout.getParent();
            f0.n(parent, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            ((ConstraintLayout) parent).setMaxHeight(i10);
            I1();
            View childAt = frameLayout.getChildAt(0);
            if (childAt != null) {
                int G0 = i10 - (G0() + N0());
                int O1 = G0 - O1(childAt);
                if (childAt instanceof NestedScrollView) {
                    F1((NestedScrollView) childAt, O1, (Integer) null, Integer.valueOf(G0));
                    return;
                }
                Integer num = this.Q;
                Integer valueOf = Integer.valueOf(G0);
                if (num != null) {
                    D1(childAt, O1, (Integer) null, valueOf);
                } else {
                    B1(childAt, O1, (Integer) null, valueOf);
                }
            }
        }
    }

    private final void A1(int i10, int i11) {
        FrameLayout frameLayout = this.f45992d;
        if (getContext() != null && isAdded() && frameLayout != null) {
            I1();
            int i12 = i10 - i11;
            int dimensionPixelSize = getResources().getDimensionPixelSize(b.f.tpds_all_dp_210) - i11;
            View childAt = frameLayout.getChildAt(0);
            if (childAt != null) {
                int O1 = O1(childAt);
                int i13 = i12 - O1;
                int i14 = dimensionPixelSize - O1;
                if (childAt instanceof NestedScrollView) {
                    F1((NestedScrollView) childAt, i13, Integer.valueOf(i14), (Integer) null);
                } else if (this.Q != null) {
                    D1(childAt, i13, Integer.valueOf(i14), (Integer) null);
                } else {
                    B1(childAt, i13, Integer.valueOf(i14), (Integer) null);
                }
            }
        }
    }

    private final void B0() {
        Dialog dialog;
        FrameLayout frameLayout = this.f45992d;
        if (getContext() != null && isAdded() && frameLayout != null && (dialog = getDialog()) != null) {
            dialog.setCanceledOnTouchOutside(false);
            View findViewById = dialog.findViewById(b.h.design_bottom_sheet);
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            f0.n(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            CoordinatorLayout.e eVar = (CoordinatorLayout.e) layoutParams;
            eVar.height = -1;
            eVar.width = -1;
            findViewById.setLayoutParams(eVar);
            if (dialog.getWindow() != null) {
                Window window = dialog.getWindow();
                f0.m(window);
                window.clearFlags(131080);
                Window window2 = dialog.getWindow();
                f0.m(window2);
                window2.setSoftInputMode(35);
            }
            BottomSheetBehavior r02 = BottomSheetBehavior.r0(findViewById);
            f0.o(r02, "from(bottomSheet)");
            r02.c1(false);
            r02.W0(false);
            r02.g1(-1);
            r02.b(3);
            int G0 = G0() + N0();
            ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
            f0.n(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams2;
            bVar.height = -1;
            bVar.topMargin = G0;
            frameLayout.setLayoutParams(bVar);
            frameLayout.requestLayout();
        }
    }

    private final void B1(View view, int i10, Integer num, Integer num2) {
        FrameLayout frameLayout = this.f45992d;
        Context context = getContext();
        if (context != null && isAdded() && frameLayout != null && !N1(frameLayout, view, num2, i10, true)) {
            view.post(new d(view, i10, this, context, frameLayout, num, num2));
        }
    }

    /* access modifiers changed from: private */
    public static final void C1(View view, int i10, TPModalBottomSheet tPModalBottomSheet, Context context, FrameLayout frameLayout, Integer num, Integer num2) {
        boolean z10;
        ViewGroup.LayoutParams layoutParams;
        f0.p(view, "$customView");
        f0.p(tPModalBottomSheet, "this$0");
        int height = view.getHeight();
        boolean z11 = true;
        if (height > i10) {
            if (!tPModalBottomSheet.P || tPModalBottomSheet.F0((ViewGroup) view) != null) {
                tPModalBottomSheet.Q = Integer.valueOf(view.getLayoutParams().height);
                layoutParams = view.getLayoutParams();
            } else {
                NestedScrollView nestedScrollView = new NestedScrollView(context);
                nestedScrollView.setId(b.h.tpds_modal_bottom_sheet_custom_scroll_view);
                nestedScrollView.setFillViewport(true);
                frameLayout.removeAllViews();
                frameLayout.addView(nestedScrollView);
                nestedScrollView.addView(view);
                layoutParams = nestedScrollView.getLayoutParams();
            }
            layoutParams.height = i10;
            z10 = true;
        } else {
            z10 = false;
        }
        if (num != null && height < num.intValue()) {
            tPModalBottomSheet.Q = Integer.valueOf(view.getLayoutParams().height);
            view.getLayoutParams().height = num.intValue();
            z10 = true;
        }
        if (num2 == null || height >= i10) {
            z11 = z10;
        } else {
            frameLayout.getLayoutParams().height = num2.intValue();
        }
        if (z11) {
            view.requestLayout();
        }
    }

    private final void D1(View view, int i10, Integer num, Integer num2) {
        FrameLayout frameLayout = this.f45992d;
        if (getContext() != null && isAdded() && frameLayout != null) {
            int i11 = view.getLayoutParams().height;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Integer num3 = this.Q;
            f0.n(num3, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = num3.intValue();
            if (!N1(frameLayout, view, num2, i10, false)) {
                view.post(new h(view, i11, i10, num, num2, frameLayout, this));
            }
        }
    }

    private final MaterialShapeDrawable E0(View view) {
        n m10 = n.b(getContext(), 0, b.p.ShapeAppearanceOverlay_TPDesign_BottomSheet).m();
        f0.o(m10, "builder(context, 0, R.st…sign_BottomSheet).build()");
        Drawable background = view.getBackground();
        MaterialShapeDrawable materialShapeDrawable = background != null ? (MaterialShapeDrawable) background : null;
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(m10);
        materialShapeDrawable2.Z(getContext());
        if (materialShapeDrawable != null) {
            materialShapeDrawable2.o0(materialShapeDrawable.y());
            materialShapeDrawable2.setTintList(materialShapeDrawable.R());
            materialShapeDrawable2.n0(materialShapeDrawable.x());
            materialShapeDrawable2.I0(materialShapeDrawable.Q());
            materialShapeDrawable2.F0(materialShapeDrawable.N());
        }
        return materialShapeDrawable2;
    }

    /* access modifiers changed from: private */
    public static final void E1(View view, int i10, int i11, Integer num, Integer num2, FrameLayout frameLayout, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(view, "$customView");
        f0.p(tPModalBottomSheet, "this$0");
        int height = view.getHeight();
        if (i10 == height) {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(i11, Integer.MIN_VALUE));
            height = view.getMeasuredHeight();
        }
        Integer valueOf = height > i11 ? Integer.valueOf(i11) : null;
        if (num == null || height >= num.intValue()) {
            num = valueOf;
        }
        if (num2 != null && height < i11) {
            frameLayout.getLayoutParams().height = num2.intValue();
        }
        if (num != null) {
            view.getLayoutParams().height = num.intValue();
        } else {
            tPModalBottomSheet.Q = null;
        }
        view.requestLayout();
    }

    private final RecyclerView F0(ViewGroup viewGroup) {
        if (viewGroup instanceof RecyclerView) {
            return (RecyclerView) viewGroup;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (viewGroup.getChildAt(i10) instanceof RecyclerView) {
                View childAt = viewGroup.getChildAt(i10);
                f0.n(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                return (RecyclerView) childAt;
            }
            if (viewGroup.getChildAt(i10) instanceof ViewGroup) {
                View childAt2 = viewGroup.getChildAt(i10);
                f0.n(childAt2, "null cannot be cast to non-null type android.view.ViewGroup");
                RecyclerView F0 = F0((ViewGroup) childAt2);
                if (F0 != null) {
                    return F0;
                }
            }
        }
        return null;
    }

    private final void F1(NestedScrollView nestedScrollView, int i10, Integer num, Integer num2) {
        FrameLayout frameLayout = this.f45992d;
        if (getContext() != null && isAdded() && frameLayout != null) {
            if (nestedScrollView.getId() == -1) {
                nestedScrollView.setId(b.h.tpds_modal_bottom_sheet_custom_scroll_view);
            }
            nestedScrollView.setFillViewport(true);
            nestedScrollView.getLayoutParams().height = -1;
            if (!N1(frameLayout, nestedScrollView, num2, i10, false)) {
                View childAt = nestedScrollView.getChildAt(0);
                childAt.post(new i(childAt, i10, num, nestedScrollView, num2, frameLayout));
            }
        }
    }

    private final void F2() {
        ColorStateList colorStateList;
        TPTopBar tPTopBar;
        if (this.f46004p) {
            tPTopBar = this.f45990b;
            if (tPTopBar != null) {
                colorStateList = X0();
            } else {
                return;
            }
        } else {
            tPTopBar = this.f45990b;
            if (tPTopBar != null) {
                colorStateList = null;
            } else {
                return;
            }
        }
        tPTopBar.setStartOptionIconTint(colorStateList);
    }

    private final int G0() {
        TPTopBar tPTopBar;
        Context context = getContext();
        if (context == null || !isAdded() || (tPTopBar = this.f45990b) == null) {
            return 0;
        }
        if (!(tPTopBar.getVisibility() == 0)) {
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(16843499, typedValue, true);
        return TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics());
    }

    /* access modifiers changed from: private */
    public static final void G1(View view, int i10, Integer num, NestedScrollView nestedScrollView, Integer num2, FrameLayout frameLayout) {
        f0.p(nestedScrollView, "$customView");
        int height = view.getHeight();
        int i11 = height > i10 ? i10 : height;
        if (num != null && height < num.intValue()) {
            i11 = num.intValue();
        }
        nestedScrollView.getLayoutParams().height = i11;
        if (num2 != null && height < i10) {
            frameLayout.getLayoutParams().height = num2.intValue();
        }
        nestedScrollView.requestLayout();
    }

    private final void H1(Bundle bundle) {
        int i10;
        K1();
        MaterialDivider materialDivider = this.f45991c;
        if (materialDivider != null) {
            Boolean bool = this.M;
            if (bool != null) {
                f0.m(bool);
                if (bool.booleanValue()) {
                    i10 = 0;
                    materialDivider.setVisibility(i10);
                }
            }
            i10 = 8;
            materialDivider.setVisibility(i10);
        }
        Integer num = this.S;
        if (num != null) {
            View inflate = getLayoutInflater().inflate(num.intValue(), this.f45992d, false);
            FrameLayout frameLayout = this.f45992d;
            if (frameLayout != null) {
                frameLayout.addView(inflate);
            }
            f0.o(inflate, "childView");
            L1(inflate, bundle);
            a aVar = this.W;
            if (aVar != null) {
                aVar.a(this, inflate);
            }
        }
    }

    private final void I1() {
        Dialog dialog;
        if (getContext() != null && (dialog = getDialog()) != null) {
            dialog.setCanceledOnTouchOutside(this.f45997i);
            View findViewById = dialog.findViewById(b.h.design_bottom_sheet);
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            f0.n(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            CoordinatorLayout.e eVar = (CoordinatorLayout.e) layoutParams;
            eVar.width = L0();
            if (this.f45994f == ScreenType.CARD_SCREEN) {
                eVar.f8051c = 49;
            } else {
                findViewById.post(new e(this, findViewById));
            }
            findViewById.setLayoutParams(eVar);
            BottomSheetBehavior r02 = BottomSheetBehavior.r0(findViewById);
            f0.o(r02, "from(it)");
            r02.g1(-1);
            r02.k1(true);
            if (this.f45996h) {
                r02.d0(new d());
            }
            r02.c1(this.f45996h);
            r02.W0(this.f45996h);
            r02.b(3);
        }
    }

    /* access modifiers changed from: private */
    public static final void J1(TPModalBottomSheet tPModalBottomSheet, View view) {
        f0.p(tPModalBottomSheet, "this$0");
        f0.o(view, "bottomSheet");
        tPModalBottomSheet.Q1(view);
    }

    private final int L0() {
        if (getContext() == null) {
            return 0;
        }
        return Math.min(getResources().getDimensionPixelOffset(b.f.material_bottom_sheet_max_width), getResources().getDisplayMetrics().widthPixels);
    }

    /* access modifiers changed from: private */
    public static final boolean M1(TPModalBottomSheet tPModalBottomSheet, DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        f0.p(tPModalBottomSheet, "this$0");
        f0.p(keyEvent, NotificationCompat.f8192u0);
        if (i10 == 4 && keyEvent.getAction() == 1) {
            return tPModalBottomSheet.m();
        }
        return false;
    }

    private final int N0() {
        MaterialDivider materialDivider;
        Context context = getContext();
        if (context == null || (materialDivider = this.f45991c) == null) {
            return 0;
        }
        if (materialDivider.getVisibility() == 0) {
            return (int) ((((float) 1) * context.getResources().getDisplayMetrics().density) + 0.5f);
        }
        return 0;
    }

    private final boolean N1(View view, View view2, Integer num, int i10, boolean z10) {
        if (view.getLayoutParams().height != -2) {
            view.getLayoutParams().height = -2;
        }
        if (num == null || z10 || view2.getLayoutParams().height != -1) {
            return false;
        }
        view2.getLayoutParams().height = i10;
        view2.requestLayout();
        return true;
    }

    private final int O1(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i10 = marginLayoutParams.topMargin;
        int i11 = marginLayoutParams.bottomMargin;
        marginLayoutParams.topMargin = 0;
        marginLayoutParams.bottomMargin = 0;
        view.setLayoutParams(marginLayoutParams);
        FrameLayout frameLayout = this.f45992d;
        if (frameLayout != null) {
            i10 += frameLayout.getPaddingTop();
            i11 += frameLayout.getPaddingBottom();
            frameLayout.setPadding(frameLayout.getPaddingLeft(), i10, frameLayout.getPaddingRight(), i11);
        }
        return i10 + i11;
    }

    @Deprecated(message = "不再推荐手动设置固定高度，建议通过 [AUTO_HEIGHT_SCREEN] 适配自适应高度")
    protected static /* synthetic */ void Q0() {
    }

    private final ColorStateList X0() {
        Context context = getContext();
        Integer num = this.f45993e;
        if (context == null || num == null) {
            return null;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(num.intValue(), new int[]{b.c.tickColor});
        f0.o(obtainStyledAttributes, "context.obtainStyledAttributes(themeStyle, attr)");
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        if (color == 0) {
            return null;
        }
        return ColorStateList.valueOf(color);
    }

    /* access modifiers changed from: private */
    public static final void d2(View view) {
        ViewParent parent = view.getParent();
        f0.n(parent, "null cannot be cast to non-null type android.view.View");
        BottomSheetBehavior r02 = BottomSheetBehavior.r0((View) parent);
        f0.o(r02, "from(parent)");
        r02.b(3);
        r02.c1(false);
    }

    @Deprecated(message = "Use endActionListener instead.")
    protected static /* synthetic */ void g1() {
    }

    @Deprecated(message = "Use startActionListener instead.")
    protected static /* synthetic */ void r1() {
    }

    private final void y0(boolean z10) {
        FrameLayout frameLayout;
        if (getContext() != null && isAdded() && (frameLayout = this.f45992d) != null) {
            ViewParent parent = frameLayout != null ? frameLayout.getParent() : null;
            f0.n(parent, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            int G0 = G0() + N0();
            int i10 = getResources().getDisplayMetrics().heightPixels - ((int) ((((float) 48) * getResources().getDisplayMetrics().density) + 0.5f));
            ((ConstraintLayout) parent).setMaxHeight(i10);
            A1(i10, G0);
        }
    }

    private final void z0() {
        if (getContext() != null && isAdded()) {
            FrameLayout frameLayout = this.f45992d;
            ViewParent parent = frameLayout != null ? frameLayout.getParent() : null;
            f0.n(parent, "null cannot be cast to non-null type com.tplink.design.card.TPConstraintCardView");
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) parent;
            ViewGroup.LayoutParams layoutParams = tPConstraintCardView.getLayoutParams();
            f0.n(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i10 = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            int G0 = G0() + N0();
            int i11 = getResources().getDisplayMetrics().heightPixels - ((int) ((((float) 48) * getResources().getDisplayMetrics().density) + 0.5f));
            tPConstraintCardView.setMaxHeight(i11 - i10);
            A1(i11, i10 + G0);
        }
    }

    /* access modifiers changed from: protected */
    public final void A2(@Nullable String str) {
        this.f46003o = str;
        TPTopBar tPTopBar = this.f45990b;
        if (tPTopBar != null) {
            tPTopBar.setTitleContentDescription(str);
        }
    }

    /* access modifiers changed from: protected */
    public final void B2(@Nullable Integer num) {
        TPTopBar tPTopBar;
        this.f46002n = num;
        if (num != null && (tPTopBar = this.f45990b) != null) {
            tPTopBar.setTitleContentDescription(num.intValue());
        }
    }

    public void C0(@Nullable View view) {
        com.tplink.design.util.accessibility.g.x(this.f45990b, view);
    }

    /* access modifiers changed from: protected */
    public final void C2(@Nullable Integer num) {
        TPTopBar tPTopBar;
        this.f46000l = num;
        if (num != null && (tPTopBar = this.f45990b) != null) {
            tPTopBar.setTitle(num.intValue());
        }
    }

    public void D0(boolean z10) {
        if (getContext() != null && isAdded()) {
            ScreenType screenType = this.f45994f;
            int i10 = -1;
            int i11 = screenType == null ? -1 : e.f46018a[screenType.ordinal()];
            if (i11 == 1) {
                B0();
            } else if (i11 == 2) {
                z0();
            } else if (i11 != 5) {
                ScreenType screenType2 = this.f45994f;
                if (screenType2 != null) {
                    i10 = e.f46018a[screenType2.ordinal()];
                }
                int i12 = i10 != 3 ? i10 != 4 ? getResources().getDisplayMetrics().heightPixels : getResources().getDisplayMetrics().heightPixels - ((int) ((((float) 48) * getResources().getDisplayMetrics().density) + 0.5f)) : (getResources().getDisplayMetrics().heightPixels * 2) / 3;
                Integer num = this.f45995g;
                if (num != null) {
                    i12 = num.intValue();
                }
                A0(i12);
            } else {
                y0(z10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public final void D2(@Nullable String str) {
        this.f46001m = str;
        TPTopBar tPTopBar = this.f45990b;
        if (tPTopBar != null) {
            tPTopBar.setTitle(str);
        }
    }

    /* access modifiers changed from: protected */
    public final void E2(@Nullable TPTopBar.TitleViewType titleViewType) {
        TPTopBar tPTopBar;
        this.f45999k = titleViewType;
        if (titleViewType != null && (tPTopBar = this.f45990b) != null) {
            tPTopBar.setTitleViewType(titleViewType);
        }
    }

    /* access modifiers changed from: protected */
    public final boolean H0() {
        return this.P;
    }

    /* access modifiers changed from: protected */
    public final boolean I0() {
        return this.f45997i;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Integer J0() {
        return this.S;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final a K0() {
        return this.W;
    }

    public void K1() {
        TPTopBar tPTopBar;
        TPTopBar tPTopBar2;
        TPTopBar tPTopBar3;
        TPTopBar tPTopBar4;
        TPTopBar tPTopBar5;
        TPTopBar tPTopBar6;
        TPTopBar tPTopBar7;
        TPTopBar tPTopBar8;
        TPTopBar tPTopBar9;
        TPTopBar tPTopBar10;
        TPTopBar tPTopBar11;
        TPTopBar tPTopBar12;
        TPTopBar tPTopBar13;
        TextView titleView;
        com.tplink.design.util.accessibility.d g10;
        TextView titleView2;
        TPTopBar tPTopBar14 = this.f45990b;
        if (tPTopBar14 != null) {
            tPTopBar14.setVisibility(this.f45998j ? 0 : 8);
        }
        if (this.f45994f == ScreenType.CARD_SCREEN) {
            E2(TPTopBar.TitleViewType.TITLE_START);
            TPTopBar tPTopBar15 = this.f45990b;
            if (!(tPTopBar15 == null || (titleView2 = tPTopBar15.getTitleView()) == null)) {
                TextViewCompat.E(titleView2, b.p.Widget_TPDesign_TextView_Secondary_Subtitle1_Fixed);
            }
        }
        TPTopBar tPTopBar16 = this.f45990b;
        if (!(tPTopBar16 == null || (titleView = tPTopBar16.getTitleView()) == null || (g10 = com.tplink.design.util.accessibility.g.g(titleView)) == null)) {
            g10.t();
        }
        TPTopBar.TitleViewType titleViewType = this.f45999k;
        if (!(titleViewType == null || (tPTopBar13 = this.f45990b) == null)) {
            tPTopBar13.setTitleViewType(titleViewType);
        }
        TPTopBar tPTopBar17 = this.f45990b;
        if (tPTopBar17 != null) {
            tPTopBar17.setStartActionListener(new f(this));
        }
        TPTopBar tPTopBar18 = this.f45990b;
        if (tPTopBar18 != null) {
            tPTopBar18.setEndActionListener(new g(this));
        }
        TPTopBar.e eVar = this.I;
        if (!(eVar == null || (tPTopBar12 = this.f45990b) == null)) {
            tPTopBar12.setStartActionListener(eVar);
        }
        TPTopBar.d dVar = this.J;
        if (!(dVar == null || (tPTopBar11 = this.f45990b) == null)) {
            tPTopBar11.setEndActionListener(dVar);
        }
        c cVar = this.K;
        if (!(cVar == null || (tPTopBar10 = this.f45990b) == null)) {
            tPTopBar10.setStartActionListener(new h(cVar, this));
        }
        b bVar = this.L;
        if (!(bVar == null || (tPTopBar9 = this.f45990b) == null)) {
            tPTopBar9.setEndActionListener(new i(bVar, this));
        }
        String str = this.f46001m;
        if (!(str == null || (tPTopBar8 = this.f45990b) == null)) {
            tPTopBar8.setTitle(str);
        }
        Integer num = this.f46000l;
        if (num != null) {
            int intValue = num.intValue();
            TPTopBar tPTopBar19 = this.f45990b;
            if (tPTopBar19 != null) {
                tPTopBar19.setTitle(intValue);
            }
        }
        String str2 = this.f46003o;
        if (!(str2 == null || (tPTopBar7 = this.f45990b) == null)) {
            tPTopBar7.setTitleContentDescription(str2);
        }
        Integer num2 = this.f46002n;
        if (num2 != null) {
            int intValue2 = num2.intValue();
            TPTopBar tPTopBar20 = this.f45990b;
            if (tPTopBar20 != null) {
                tPTopBar20.setTitleContentDescription(intValue2);
            }
        }
        Boolean bool = this.f46011w;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            TPTopBar tPTopBar21 = this.f45990b;
            if (tPTopBar21 != null) {
                tPTopBar21.setStartOptionEnable(booleanValue);
            }
        }
        Boolean bool2 = this.F;
        if (bool2 != null) {
            boolean booleanValue2 = bool2.booleanValue();
            TPTopBar tPTopBar22 = this.f45990b;
            if (tPTopBar22 != null) {
                tPTopBar22.setEndOptionEnable(booleanValue2);
            }
        }
        String str3 = this.f46006r;
        if (!(str3 == null || (tPTopBar6 = this.f45990b) == null)) {
            tPTopBar6.setStartOptionText(str3);
        }
        Integer num3 = this.f46005q;
        if (num3 != null) {
            int intValue3 = num3.intValue();
            TPTopBar tPTopBar23 = this.f45990b;
            if (tPTopBar23 != null) {
                tPTopBar23.setStartOptionText(intValue3);
            }
        }
        Integer num4 = this.f46007s;
        if (num4 != null) {
            int intValue4 = num4.intValue();
            TPTopBar tPTopBar24 = this.f45990b;
            if (tPTopBar24 != null) {
                tPTopBar24.setStartOptionIcon(intValue4);
            }
        }
        Drawable drawable = this.f46008t;
        if (!(drawable == null || (tPTopBar5 = this.f45990b) == null)) {
            tPTopBar5.setStartOptionIcon(drawable);
        }
        Integer num5 = this.f46009u;
        if (num5 != null) {
            int intValue5 = num5.intValue();
            TPTopBar tPTopBar25 = this.f45990b;
            if (tPTopBar25 != null) {
                tPTopBar25.setStartOptionIconTint(intValue5);
            }
        }
        String str4 = this.A;
        if (!(str4 == null || (tPTopBar4 = this.f45990b) == null)) {
            tPTopBar4.setEndOptionText(str4);
        }
        Integer num6 = this.f46014z;
        if (num6 != null) {
            int intValue6 = num6.intValue();
            TPTopBar tPTopBar26 = this.f45990b;
            if (tPTopBar26 != null) {
                tPTopBar26.setEndOptionText(intValue6);
            }
        }
        Integer num7 = this.B;
        if (num7 != null) {
            int intValue7 = num7.intValue();
            TPTopBar tPTopBar27 = this.f45990b;
            if (tPTopBar27 != null) {
                tPTopBar27.setEndOptionIcon(intValue7);
            }
        }
        Drawable drawable2 = this.C;
        if (!(drawable2 == null || (tPTopBar3 = this.f45990b) == null)) {
            tPTopBar3.setEndOptionIcon(drawable2);
        }
        Integer num8 = this.D;
        if (num8 != null) {
            int intValue8 = num8.intValue();
            TPTopBar tPTopBar28 = this.f45990b;
            if (tPTopBar28 != null) {
                tPTopBar28.setEndOptionIconTint(intValue8);
            }
        }
        Boolean bool3 = this.f46010v;
        if (bool3 != null) {
            boolean booleanValue3 = bool3.booleanValue();
            TPTopBar tPTopBar29 = this.f45990b;
            if (tPTopBar29 != null) {
                tPTopBar29.setStartOptionVisible(!booleanValue3);
            }
        }
        Boolean bool4 = this.E;
        if (bool4 != null) {
            boolean booleanValue4 = bool4.booleanValue();
            TPTopBar tPTopBar30 = this.f45990b;
            if (tPTopBar30 != null) {
                tPTopBar30.setEndOptionVisible(!booleanValue4);
            }
        }
        String str5 = this.f46013y;
        if (!(str5 == null || (tPTopBar2 = this.f45990b) == null)) {
            tPTopBar2.setStartContentDescription(str5);
        }
        Integer num9 = this.f46012x;
        if (num9 != null) {
            int intValue9 = num9.intValue();
            TPTopBar tPTopBar31 = this.f45990b;
            if (tPTopBar31 != null) {
                tPTopBar31.setStartContentDescription(intValue9);
            }
        }
        String str6 = this.H;
        if (!(str6 == null || (tPTopBar = this.f45990b) == null)) {
            tPTopBar.setEndContentDescription(str6);
        }
        Integer num10 = this.G;
        if (num10 != null) {
            int intValue10 = num10.intValue();
            TPTopBar tPTopBar32 = this.f45990b;
            if (tPTopBar32 != null) {
                tPTopBar32.setEndContentDescription(intValue10);
            }
        }
        F2();
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Boolean M0() {
        return this.M;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final b O0() {
        return this.L;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Integer P0() {
        return this.f45995g;
    }

    /* access modifiers changed from: protected */
    public final void P1(boolean z10) {
        this.P = z10;
    }

    public final void Q1(@NotNull View view) {
        f0.p(view, "bottomSheet");
        if (getContext() != null && isAdded() && this.f45992d != null) {
            ViewCompat.I1(view, E0(view));
        }
    }

    /* access modifiers changed from: protected */
    public final boolean R0() {
        return this.f45998j;
    }

    /* access modifiers changed from: protected */
    public final void R1(boolean z10) {
        this.f45997i = z10;
        if (getDialog() != null) {
            Dialog dialog = getDialog();
            f0.m(dialog);
            dialog.setCanceledOnTouchOutside(z10);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final ScreenType S0() {
        return this.f45994f;
    }

    /* access modifiers changed from: protected */
    public final void S1(@Nullable Integer num) {
        this.S = num;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Integer T0() {
        return this.f45993e;
    }

    /* access modifiers changed from: protected */
    public final void T1(@Nullable a aVar) {
        this.W = aVar;
    }

    /* access modifiers changed from: protected */
    public final boolean U0() {
        return this.f45996h;
    }

    /* access modifiers changed from: protected */
    public final void U1(@Nullable Boolean bool) {
        this.M = bool;
        MaterialDivider materialDivider = this.f45991c;
        if (materialDivider != null) {
            materialDivider.setVisibility((bool == null || !bool.booleanValue()) ? 8 : 0);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final c V0() {
        return this.K;
    }

    /* access modifiers changed from: protected */
    public final void V1(@Nullable b bVar) {
        this.L = bVar;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final TPTopBar W0() {
        return this.f45990b;
    }

    /* access modifiers changed from: protected */
    public final void W1(@Nullable Integer num) {
        this.f45995g = num;
    }

    /* access modifiers changed from: protected */
    public final void X1(boolean z10) {
        this.f45998j = z10;
        TPTopBar tPTopBar = this.f45990b;
        if (tPTopBar != null) {
            tPTopBar.setVisibility(z10 ? 0 : 8);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final String Y0() {
        return this.H;
    }

    /* access modifiers changed from: protected */
    public final void Y1(@Nullable ScreenType screenType) {
        this.f45994f = screenType;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Integer Z0() {
        return this.G;
    }

    /* access modifiers changed from: protected */
    public final void Z1(@Nullable Integer num) {
        this.f45993e = num;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Boolean a1() {
        return this.F;
    }

    /* access modifiers changed from: protected */
    public final void a2(boolean z10) {
        this.f45996h = z10;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Boolean b1() {
        return this.E;
    }

    /* access modifiers changed from: protected */
    public final void b2(@Nullable c cVar) {
        this.K = cVar;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Drawable c1() {
        return this.C;
    }

    @Deprecated(message = "当前 behavior.state 默认为 STATE_EXPANDED；behavior.isHideable 请通过全局 [slideEnable] 属性设置")
    public final void c2() {
        setCancelable(false);
        R1(false);
        View view = getView();
        if (view != null) {
            view.post(new f(view));
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Integer d1() {
        return this.B;
    }

    public void dismiss() {
        FragmentManager fragmentManager = getFragmentManager();
        if (isAdded() && fragmentManager != null && !fragmentManager.d1()) {
            super.dismiss();
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Integer e1() {
        return this.D;
    }

    /* access modifiers changed from: protected */
    public final void e2(@Nullable TPTopBar tPTopBar) {
        this.f45990b = tPTopBar;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final TPTopBar.d f1() {
        return this.J;
    }

    /* access modifiers changed from: protected */
    public final void f2(@Nullable String str) {
        this.H = str;
        TPTopBar tPTopBar = this.f45990b;
        if (tPTopBar != null) {
            tPTopBar.setEndContentDescription(str);
        }
    }

    /* access modifiers changed from: protected */
    public final void g2(@Nullable Integer num) {
        TPTopBar tPTopBar;
        this.G = num;
        if (num != null && (tPTopBar = this.f45990b) != null) {
            tPTopBar.setEndContentDescription(num.intValue());
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final String h1() {
        return this.A;
    }

    /* access modifiers changed from: protected */
    public final void h2(@Nullable Boolean bool) {
        TPTopBar tPTopBar;
        this.F = bool;
        if (bool != null && (tPTopBar = this.f45990b) != null) {
            tPTopBar.setEndOptionEnable(bool.booleanValue());
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Integer i1() {
        return this.f46014z;
    }

    /* access modifiers changed from: protected */
    public final void i2(@Nullable Boolean bool) {
        TPTopBar tPTopBar;
        this.E = bool;
        if (bool != null && (tPTopBar = this.f45990b) != null) {
            tPTopBar.setEndOptionVisible(!bool.booleanValue());
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final String j1() {
        return this.f46013y;
    }

    /* access modifiers changed from: protected */
    public final void j2(@Nullable Drawable drawable) {
        this.C = drawable;
        TPTopBar tPTopBar = this.f45990b;
        if (tPTopBar != null) {
            tPTopBar.setEndOptionIcon(drawable);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Integer k1() {
        return this.f46012x;
    }

    /* access modifiers changed from: protected */
    public final void k2(@Nullable Integer num) {
        TPTopBar tPTopBar;
        this.B = num;
        if (num != null && (tPTopBar = this.f45990b) != null) {
            tPTopBar.setEndOptionIcon(num.intValue());
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Boolean l1() {
        return this.f46011w;
    }

    /* access modifiers changed from: protected */
    public final void l2(@Nullable Integer num) {
        TPTopBar tPTopBar;
        this.D = num;
        if (num != null && (tPTopBar = this.f45990b) != null) {
            tPTopBar.setEndOptionIconTint(num.intValue());
        }
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        dismiss();
        return true;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Boolean m1() {
        return this.f46010v;
    }

    /* access modifiers changed from: protected */
    public final void m2(@Nullable TPTopBar.d dVar) {
        this.J = dVar;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Drawable n1() {
        return this.f46008t;
    }

    /* access modifiers changed from: protected */
    public final void n2(@Nullable String str) {
        this.A = str;
        TPTopBar tPTopBar = this.f45990b;
        if (tPTopBar != null) {
            tPTopBar.setEndOptionText(str);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Integer o1() {
        return this.f46007s;
    }

    /* access modifiers changed from: protected */
    public final void o2(@Nullable Integer num) {
        TPTopBar tPTopBar;
        this.f46014z = num;
        if (num != null && (tPTopBar = this.f45990b) != null) {
            tPTopBar.setEndOptionText(num.intValue());
        }
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
        f0.p(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        if (isAdded() && isVisible()) {
            D0(true);
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (this.f45993e == null) {
            ScreenType screenType = this.f45994f;
            int i10 = screenType == null ? -1 : e.f46018a[screenType.ordinal()];
            this.f45993e = Integer.valueOf(i10 != 1 ? i10 != 2 ? b.p.ThemeOverlay_TPDesign_BottomSheetDialog : b.p.ThemeOverlay_TPDesign_BottomSheetDialog_CardDialog : b.p.ThemeOverlay_TPDesign_BottomSheetDialog_FullScreen);
        }
        ScreenType screenType2 = this.f45994f;
        ScreenType screenType3 = ScreenType.NO_TITLE_FULL_SCREEN;
        int i11 = screenType2 == screenType3 ? 1 : 0;
        Integer num = this.f45993e;
        if (num != null) {
            int intValue = num.intValue();
            if (yb.g.f53357a.f()) {
                TypedArray obtainStyledAttributes = requireContext().obtainStyledAttributes(intValue, new int[]{b.c.highContrastThemeOverlay});
                f0.o(obtainStyledAttributes, "requireContext().obtainS…verlay)\n                )");
                int resourceId = obtainStyledAttributes.getResourceId(0, 0);
                obtainStyledAttributes.recycle();
                if (resourceId > 0) {
                    this.f45993e = Integer.valueOf(resourceId);
                    setStyle(i11, resourceId);
                }
            }
            setStyle(i11, intValue);
        }
        if (this.f45994f == screenType3) {
            setCancelable(false);
            R1(false);
            this.f45996h = false;
        }
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        f0.o(onCreateDialog, "super.onCreateDialog(savedInstanceState)");
        ScreenType screenType = this.f45994f;
        if (!(screenType == ScreenType.NO_TITLE_FULL_SCREEN || screenType == ScreenType.CARD_SCREEN)) {
            ((com.google.android.material.bottomsheet.a) onCreateDialog).q().d0(new j(this));
        }
        onCreateDialog.setOnKeyListener(new g(this));
        return onCreateDialog;
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        return layoutInflater.inflate(this.f45994f == ScreenType.CARD_SCREEN ? b.k.tpds_layout_bottomsheet_card_dialog : b.k.tpds_layout_modal_bottom_sheet, viewGroup, false);
    }

    public void onStart() {
        super.onStart();
        D0(false);
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        super.onViewCreated(view, bundle);
        this.f45990b = (TPTopBar) view.findViewById(b.h.bottom_sheet_topbar);
        this.f45991c = (MaterialDivider) view.findViewById(b.h.bottom_sheet_divider);
        this.f45992d = (FrameLayout) view.findViewById(b.h.bottom_sheet_content_view);
        H1(bundle);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Integer p1() {
        return this.f46009u;
    }

    /* access modifiers changed from: protected */
    public final void p2(@Nullable String str) {
        this.f46013y = str;
        TPTopBar tPTopBar = this.f45990b;
        if (tPTopBar != null) {
            tPTopBar.setStartContentDescription(str);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final TPTopBar.e q1() {
        return this.I;
    }

    /* access modifiers changed from: protected */
    public final void q2(@Nullable Integer num) {
        TPTopBar tPTopBar;
        this.f46012x = num;
        if (num != null && (tPTopBar = this.f45990b) != null) {
            tPTopBar.setStartContentDescription(num.intValue());
        }
    }

    /* access modifiers changed from: protected */
    public final void r2(@Nullable Boolean bool) {
        TPTopBar tPTopBar;
        this.f46011w = bool;
        if (bool != null && (tPTopBar = this.f45990b) != null) {
            tPTopBar.setStartOptionEnable(bool.booleanValue());
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final String s1() {
        return this.f46006r;
    }

    /* access modifiers changed from: protected */
    public final void s2(@Nullable Boolean bool) {
        TPTopBar tPTopBar;
        this.f46010v = bool;
        if (bool != null && (tPTopBar = this.f45990b) != null) {
            tPTopBar.setStartOptionVisible(!bool.booleanValue());
        }
    }

    public void show(@NotNull FragmentManager fragmentManager, @Nullable String str) {
        f0.p(fragmentManager, "manager");
        if (!fragmentManager.d1()) {
            super.show(fragmentManager, str);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Integer t1() {
        return this.f46005q;
    }

    /* access modifiers changed from: protected */
    public final void t2(@Nullable Drawable drawable) {
        this.f46008t = drawable;
        TPTopBar tPTopBar = this.f45990b;
        if (tPTopBar != null) {
            tPTopBar.setStartOptionIcon(drawable);
        }
    }

    /* access modifiers changed from: protected */
    public final boolean u1() {
        return this.f46004p;
    }

    /* access modifiers changed from: protected */
    public final void u2(@Nullable Integer num) {
        TPTopBar tPTopBar;
        this.f46007s = num;
        if (num != null && (tPTopBar = this.f45990b) != null) {
            tPTopBar.setStartOptionIcon(num.intValue());
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final String v1() {
        return this.f46003o;
    }

    /* access modifiers changed from: protected */
    public final void v2(@Nullable Integer num) {
        TPTopBar tPTopBar;
        this.f46009u = num;
        if (num != null && (tPTopBar = this.f45990b) != null) {
            tPTopBar.setStartOptionIconTint(num.intValue());
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Integer w1() {
        return this.f46002n;
    }

    /* access modifiers changed from: protected */
    public final void w2(@Nullable TPTopBar.e eVar) {
        this.I = eVar;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final Integer x1() {
        return this.f46000l;
    }

    /* access modifiers changed from: protected */
    public final void x2(@Nullable String str) {
        this.f46006r = str;
        TPTopBar tPTopBar = this.f45990b;
        if (tPTopBar != null) {
            tPTopBar.setStartOptionText(str);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final String y1() {
        return this.f46001m;
    }

    /* access modifiers changed from: protected */
    public final void y2(@Nullable Integer num) {
        TPTopBar tPTopBar;
        this.f46005q = num;
        if (num != null && (tPTopBar = this.f45990b) != null) {
            tPTopBar.setStartOptionText(num.intValue());
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final TPTopBar.TitleViewType z1() {
        return this.f45999k;
    }

    /* access modifiers changed from: protected */
    public final void z2(boolean z10) {
        this.f46004p = z10;
        F2();
    }
}
