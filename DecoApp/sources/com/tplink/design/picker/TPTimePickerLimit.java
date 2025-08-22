package com.tplink.design.picker;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.StringRes;
import com.tplink.design.picker.internal.TPLoopView;
import com.tplink.design.picker.internal.TPWheelExtViewKt;
import com.tplink.design.util.accessibility.g;
import gm.l;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 I2\u00020\u0001:\u0004\u000e\u0014\u0017\u001aB\u0011\b\u0002\u0012\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\bC\u0010DB§\u0001\b\u0012\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010!\u0012\n\b\u0003\u0010(\u001a\u0004\u0018\u00010%\u0012\b\b\u0003\u0010+\u001a\u00020\u001d\u0012\b\b\u0003\u0010-\u001a\u00020\u001d\u0012\n\b\u0003\u0010/\u001a\u0004\u0018\u00010%\u0012\b\b\u0003\u00101\u001a\u00020\u001d\u0012\n\b\u0003\u00103\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000104\u0012\n\b\u0003\u00108\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u000109\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010<\u0012\n\b\u0002\u0010B\u001a\u0004\u0018\u00010@¢\u0006\u0004\bC\u0010EB\u0011\b\u0012\u0012\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bC\u0010HJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\u0012\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\tH\u0002J\u0006\u0010\f\u001a\u00020\u0002R\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00138\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010'R\u0016\u00101\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010*R\u0018\u00103\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010\u001fR\u0018\u00106\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u00105R\u0018\u00108\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u0010\u001fR\u0018\u0010;\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010A¨\u0006J"}, d2 = {"Lcom/tplink/design/picker/TPTimePickerLimit;", "", "Lkotlin/d1;", "v", "", "t", "u", "m", "o", "", "init", "q", "w", "Landroid/content/Context;", "a", "Landroid/content/Context;", "s", "()Landroid/content/Context;", "context", "Lcom/tplink/design/picker/internal/TPLoopView;", "b", "Lcom/tplink/design/picker/internal/TPLoopView;", "hourLoopView", "c", "minuteLoopView", "Landroidx/appcompat/app/c;", "d", "Landroidx/appcompat/app/c;", "materialDialog", "", "e", "Ljava/lang/Integer;", "titleRes", "", "f", "Ljava/lang/CharSequence;", "title", "", "g", "Ljava/lang/Float;", "hour", "h", "I", "hourMax", "i", "hourStep", "j", "minute", "k", "minuteStep", "l", "btnPositiveRes", "Lcom/tplink/design/picker/TPTimePickerLimit$c;", "Lcom/tplink/design/picker/TPTimePickerLimit$c;", "positiveButtonListener", "n", "btnNegativeRes", "Landroid/content/DialogInterface$OnClickListener;", "Landroid/content/DialogInterface$OnClickListener;", "negativeButtonListener", "Lcom/tplink/design/picker/TPTimePickerLimit$d;", "p", "Lcom/tplink/design/picker/TPTimePickerLimit$d;", "onTimeScrolledListener", "Landroid/content/DialogInterface$OnDismissListener;", "Landroid/content/DialogInterface$OnDismissListener;", "onDialogDismissListener", "<init>", "(Landroid/content/Context;)V", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/Float;IILjava/lang/Float;ILjava/lang/Integer;Lcom/tplink/design/picker/TPTimePickerLimit$c;Ljava/lang/Integer;Landroid/content/DialogInterface$OnClickListener;Lcom/tplink/design/picker/TPTimePickerLimit$d;Landroid/content/DialogInterface$OnDismissListener;)V", "Lcom/tplink/design/picker/TPTimePickerLimit$a;", "builder", "(Lcom/tplink/design/picker/TPTimePickerLimit$a;)V", "r", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class TPTimePickerLimit {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final b f46482r = new b((u) null);

    /* renamed from: s  reason: collision with root package name */
    public static final float f46483s = 0.0f;

    /* renamed from: t  reason: collision with root package name */
    public static final float f46484t = 0.0f;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f46485a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public TPLoopView f46486b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public TPLoopView f46487c;

    /* renamed from: d  reason: collision with root package name */
    private androidx.appcompat.app.c f46488d;
    @Nullable
    @StringRes

    /* renamed from: e  reason: collision with root package name */
    private Integer f46489e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private CharSequence f46490f;
    @FloatRange(from = 0.0d, to = 13.0d, toInclusive = false)
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private Float f46491g;
    @IntRange(from = 1, to = 12)

    /* renamed from: h  reason: collision with root package name */
    private int f46492h;
    @IntRange(from = 1, to = 12)

    /* renamed from: i  reason: collision with root package name */
    private int f46493i;
    @FloatRange(from = 0.0d, to = 60.0d, toInclusive = false)
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private Float f46494j;
    @IntRange(from = 1, to = 60)

    /* renamed from: k  reason: collision with root package name */
    private int f46495k;
    @Nullable
    @StringRes

    /* renamed from: l  reason: collision with root package name */
    private Integer f46496l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private c f46497m;
    @Nullable
    @StringRes

    /* renamed from: n  reason: collision with root package name */
    private Integer f46498n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private DialogInterface.OnClickListener f46499o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private d f46500p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private DialogInterface.OnDismissListener f46501q;

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\bO\u0010PJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001f\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010%\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010(\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R$\u0010+\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001a\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010\u001eR\"\u0010.\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010 \u001a\u0004\b,\u0010\"\"\u0004\b-\u0010$R$\u00100\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010\u000b\u001a\u0004\b\u0012\u0010\r\"\u0004\b/\u0010\u000fR$\u00108\u001a\u0004\u0018\u0001018\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010;\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b9\u0010\u000b\u001a\u0004\b\n\u0010\r\"\u0004\b:\u0010\u000fR$\u0010B\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b2\u0010?\"\u0004\b@\u0010AR$\u0010H\u001a\u0004\u0018\u00010C8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b4\u0010D\u001a\u0004\b=\u0010E\"\u0004\bF\u0010GR$\u0010N\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010J\u001a\u0004\b9\u0010K\"\u0004\bL\u0010M¨\u0006Q"}, d2 = {"Lcom/tplink/design/picker/TPTimePickerLimit$a;", "", "Lcom/tplink/design/picker/TPTimePickerLimit;", "a", "Landroid/content/Context;", "Landroid/content/Context;", "d", "()Landroid/content/Context;", "context", "", "b", "Ljava/lang/Integer;", "o", "()Ljava/lang/Integer;", "B", "(Ljava/lang/Integer;)V", "titleRes", "", "c", "Ljava/lang/CharSequence;", "n", "()Ljava/lang/CharSequence;", "A", "(Ljava/lang/CharSequence;)V", "title", "", "Ljava/lang/Float;", "e", "()Ljava/lang/Float;", "r", "(Ljava/lang/Float;)V", "hour", "I", "f", "()I", "s", "(I)V", "hourMax", "g", "t", "hourStep", "h", "u", "minute", "i", "v", "minuteStep", "q", "btnPositiveRes", "Lcom/tplink/design/picker/TPTimePickerLimit$c;", "j", "Lcom/tplink/design/picker/TPTimePickerLimit$c;", "m", "()Lcom/tplink/design/picker/TPTimePickerLimit$c;", "z", "(Lcom/tplink/design/picker/TPTimePickerLimit$c;)V", "positiveButtonListener", "k", "p", "btnNegativeRes", "Landroid/content/DialogInterface$OnClickListener;", "l", "Landroid/content/DialogInterface$OnClickListener;", "()Landroid/content/DialogInterface$OnClickListener;", "w", "(Landroid/content/DialogInterface$OnClickListener;)V", "negativeButtonListener", "Lcom/tplink/design/picker/TPTimePickerLimit$d;", "Lcom/tplink/design/picker/TPTimePickerLimit$d;", "()Lcom/tplink/design/picker/TPTimePickerLimit$d;", "y", "(Lcom/tplink/design/picker/TPTimePickerLimit$d;)V", "onTimeScrolledListener", "Landroid/content/DialogInterface$OnDismissListener;", "Landroid/content/DialogInterface$OnDismissListener;", "()Landroid/content/DialogInterface$OnDismissListener;", "x", "(Landroid/content/DialogInterface$OnDismissListener;)V", "onDialogDismissListener", "<init>", "(Landroid/content/Context;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Context f46502a;
        @Nullable
        @StringRes

        /* renamed from: b  reason: collision with root package name */
        private Integer f46503b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private CharSequence f46504c;
        @FloatRange(from = 0.0d, to = 13.0d, toInclusive = false)
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private Float f46505d;
        @IntRange(from = 1, to = 12)

        /* renamed from: e  reason: collision with root package name */
        private int f46506e = 12;
        @IntRange(from = 1, to = 12)

        /* renamed from: f  reason: collision with root package name */
        private int f46507f = 1;
        @FloatRange(from = 0.0d, to = 60.0d, toInclusive = false)
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private Float f46508g;
        @IntRange(from = 1, to = 60)

        /* renamed from: h  reason: collision with root package name */
        private int f46509h = 1;
        @Nullable
        @StringRes

        /* renamed from: i  reason: collision with root package name */
        private Integer f46510i;
        @Nullable

        /* renamed from: j  reason: collision with root package name */
        private c f46511j;
        @Nullable
        @StringRes

        /* renamed from: k  reason: collision with root package name */
        private Integer f46512k;
        @Nullable

        /* renamed from: l  reason: collision with root package name */
        private DialogInterface.OnClickListener f46513l;
        @Nullable

        /* renamed from: m  reason: collision with root package name */
        private d f46514m;
        @Nullable

        /* renamed from: n  reason: collision with root package name */
        private DialogInterface.OnDismissListener f46515n;

        public a(@NotNull Context context) {
            f0.p(context, "context");
            this.f46502a = context;
        }

        public final void A(@Nullable CharSequence charSequence) {
            this.f46504c = charSequence;
        }

        public final void B(@Nullable Integer num) {
            this.f46503b = num;
        }

        @NotNull
        public final TPTimePickerLimit a() {
            return new TPTimePickerLimit(this, (u) null);
        }

        @Nullable
        public final Integer b() {
            return this.f46512k;
        }

        @Nullable
        public final Integer c() {
            return this.f46510i;
        }

        @NotNull
        public final Context d() {
            return this.f46502a;
        }

        @Nullable
        public final Float e() {
            return this.f46505d;
        }

        public final int f() {
            return this.f46506e;
        }

        public final int g() {
            return this.f46507f;
        }

        @Nullable
        public final Float h() {
            return this.f46508g;
        }

        public final int i() {
            return this.f46509h;
        }

        @Nullable
        public final DialogInterface.OnClickListener j() {
            return this.f46513l;
        }

        @Nullable
        public final DialogInterface.OnDismissListener k() {
            return this.f46515n;
        }

        @Nullable
        public final d l() {
            return this.f46514m;
        }

        @Nullable
        public final c m() {
            return this.f46511j;
        }

        @Nullable
        public final CharSequence n() {
            return this.f46504c;
        }

        @Nullable
        public final Integer o() {
            return this.f46503b;
        }

        public final void p(@Nullable Integer num) {
            this.f46512k = num;
        }

        public final void q(@Nullable Integer num) {
            this.f46510i = num;
        }

        public final void r(@Nullable Float f10) {
            this.f46505d = f10;
        }

        public final void s(int i10) {
            this.f46506e = i10;
        }

        public final void t(int i10) {
            this.f46507f = i10;
        }

        public final void u(@Nullable Float f10) {
            this.f46508g = f10;
        }

        public final void v(int i10) {
            this.f46509h = i10;
        }

        public final void w(@Nullable DialogInterface.OnClickListener onClickListener) {
            this.f46513l = onClickListener;
        }

        public final void x(@Nullable DialogInterface.OnDismissListener onDismissListener) {
            this.f46515n = onDismissListener;
        }

        public final void y(@Nullable d dVar) {
            this.f46514m = dVar;
        }

        public final void z(@Nullable c cVar) {
            this.f46511j = cVar;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u001b\b\u0002\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0002\b\u0007R\u0014\u0010\f\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/design/picker/TPTimePickerLimit$b;", "", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Lcom/tplink/design/picker/TPTimePickerLimit$a;", "Lkotlin/d1;", "Lkotlin/ExtensionFunctionType;", "block", "Lcom/tplink/design/picker/TPTimePickerLimit;", "a", "", "DEFAULT_HOUR", "F", "DEFAULT_MINUTE", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(u uVar) {
            this();
        }

        public static /* synthetic */ TPTimePickerLimit b(b bVar, Context context, l lVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                lVar = null;
            }
            return bVar.a(context, lVar);
        }

        @NotNull
        public final TPTimePickerLimit a(@NotNull Context context, @Nullable l<? super a, d1> lVar) {
            f0.p(context, "context");
            if (lVar == null) {
                return new a(context).a();
            }
            a aVar = new a(context);
            lVar.invoke(aVar);
            return aVar.a();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/tplink/design/picker/TPTimePickerLimit$c;", "", "", "hour", "minute", "Lkotlin/d1;", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public interface c {
        void a(int i10, int i11);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/tplink/design/picker/TPTimePickerLimit$d;", "", "Lcom/tplink/design/picker/internal/TPLoopView;", "hourView", "minuteView", "Lkotlin/d1;", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public interface d {
        void a(@NotNull TPLoopView tPLoopView, @NotNull TPLoopView tPLoopView2);
    }

    private TPTimePickerLimit(Context context) {
        this.f46485a = context;
        this.f46492h = 12;
        this.f46493i = 1;
        this.f46495k = 1;
    }

    private TPTimePickerLimit(Context context, @StringRes Integer num, CharSequence charSequence, @FloatRange(from = 0.0d, to = 13.0d, toInclusive = false) Float f10, @IntRange(from = 1, to = 12) int i10, @IntRange(from = 1, to = 12) int i11, @FloatRange(from = 0.0d, to = 60.0d, toInclusive = false) Float f11, @IntRange(from = 1, to = 60) int i12, @StringRes Integer num2, c cVar, @StringRes Integer num3, DialogInterface.OnClickListener onClickListener, d dVar, DialogInterface.OnDismissListener onDismissListener) {
        this(context);
        this.f46489e = num;
        this.f46490f = charSequence;
        this.f46491g = f10;
        this.f46492h = i10;
        this.f46493i = i11;
        this.f46494j = f11;
        this.f46495k = i12;
        this.f46496l = num2;
        this.f46497m = cVar;
        this.f46498n = num3;
        this.f46499o = onClickListener;
        this.f46500p = dVar;
        this.f46501q = onDismissListener;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    /* synthetic */ TPTimePickerLimit(android.content.Context r15, java.lang.Integer r16, java.lang.CharSequence r17, java.lang.Float r18, int r19, int r20, java.lang.Float r21, int r22, java.lang.Integer r23, com.tplink.design.picker.TPTimePickerLimit.c r24, java.lang.Integer r25, android.content.DialogInterface.OnClickListener r26, com.tplink.design.picker.TPTimePickerLimit.d r27, android.content.DialogInterface.OnDismissListener r28, int r29, kotlin.jvm.internal.u r30) {
        /*
            r14 = this;
            r0 = r29
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000b
        L_0x0009:
            r1 = r16
        L_0x000b:
            r3 = r0 & 4
            if (r3 == 0) goto L_0x0011
            r3 = r2
            goto L_0x0013
        L_0x0011:
            r3 = r17
        L_0x0013:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0019
            r4 = r2
            goto L_0x001b
        L_0x0019:
            r4 = r18
        L_0x001b:
            r5 = r0 & 16
            if (r5 == 0) goto L_0x0022
            r5 = 12
            goto L_0x0024
        L_0x0022:
            r5 = r19
        L_0x0024:
            r6 = r0 & 32
            r7 = 1
            if (r6 == 0) goto L_0x002b
            r6 = r7
            goto L_0x002d
        L_0x002b:
            r6 = r20
        L_0x002d:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0033
            r8 = r2
            goto L_0x0035
        L_0x0033:
            r8 = r21
        L_0x0035:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r7 = r22
        L_0x003c:
            r9 = r0 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L_0x0042
            r9 = r2
            goto L_0x0044
        L_0x0042:
            r9 = r23
        L_0x0044:
            r10 = r0 & 512(0x200, float:7.175E-43)
            if (r10 == 0) goto L_0x004a
            r10 = r2
            goto L_0x004c
        L_0x004a:
            r10 = r24
        L_0x004c:
            r11 = r0 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L_0x0052
            r11 = r2
            goto L_0x0054
        L_0x0052:
            r11 = r25
        L_0x0054:
            r12 = r0 & 2048(0x800, float:2.87E-42)
            if (r12 == 0) goto L_0x005a
            r12 = r2
            goto L_0x005c
        L_0x005a:
            r12 = r26
        L_0x005c:
            r13 = r0 & 4096(0x1000, float:5.74E-42)
            if (r13 == 0) goto L_0x0062
            r13 = r2
            goto L_0x0064
        L_0x0062:
            r13 = r27
        L_0x0064:
            r0 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r0 == 0) goto L_0x0069
            goto L_0x006b
        L_0x0069:
            r2 = r28
        L_0x006b:
            r16 = r14
            r17 = r15
            r18 = r1
            r19 = r3
            r20 = r4
            r21 = r5
            r22 = r6
            r23 = r8
            r24 = r7
            r25 = r9
            r26 = r10
            r27 = r11
            r28 = r12
            r29 = r13
            r30 = r2
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.picker.TPTimePickerLimit.<init>(android.content.Context, java.lang.Integer, java.lang.CharSequence, java.lang.Float, int, int, java.lang.Float, int, java.lang.Integer, com.tplink.design.picker.TPTimePickerLimit$c, java.lang.Integer, android.content.DialogInterface$OnClickListener, com.tplink.design.picker.TPTimePickerLimit$d, android.content.DialogInterface$OnDismissListener, int, kotlin.jvm.internal.u):void");
    }

    private TPTimePickerLimit(a aVar) {
        this(aVar.d(), aVar.o(), aVar.n(), aVar.e(), aVar.f(), aVar.g(), aVar.h(), aVar.i(), aVar.c(), aVar.m(), aVar.b(), aVar.j(), aVar.l(), aVar.k());
    }

    public /* synthetic */ TPTimePickerLimit(a aVar, u uVar) {
        this(aVar);
    }

    /* access modifiers changed from: private */
    public static final void A(TPTimePickerLimit tPTimePickerLimit, int i10) {
        f0.p(tPTimePickerLimit, "this$0");
        TPLoopView tPLoopView = null;
        r(tPTimePickerLimit, false, 1, (Object) null);
        d dVar = tPTimePickerLimit.f46500p;
        if (dVar != null) {
            TPLoopView tPLoopView2 = tPTimePickerLimit.f46486b;
            if (tPLoopView2 == null) {
                f0.S("hourLoopView");
                tPLoopView2 = null;
            }
            TPLoopView tPLoopView3 = tPTimePickerLimit.f46487c;
            if (tPLoopView3 == null) {
                f0.S("minuteLoopView");
            } else {
                tPLoopView = tPLoopView3;
            }
            dVar.a(tPLoopView2, tPLoopView);
        }
    }

    /* access modifiers changed from: private */
    public final void m() {
        TPLoopView tPLoopView = this.f46486b;
        if (tPLoopView == null) {
            f0.S("hourLoopView");
            tPLoopView = null;
        }
        tPLoopView.post(new j(this));
    }

    /* access modifiers changed from: private */
    public static final void n(TPTimePickerLimit tPTimePickerLimit) {
        f0.p(tPTimePickerLimit, "this$0");
        TPLoopView tPLoopView = tPTimePickerLimit.f46486b;
        if (tPLoopView == null) {
            f0.S("hourLoopView");
            tPLoopView = null;
        }
        tPLoopView.announceForAccessibility(tPTimePickerLimit.t());
    }

    /* access modifiers changed from: private */
    public final void o() {
        TPLoopView tPLoopView = this.f46487c;
        if (tPLoopView == null) {
            f0.S("minuteLoopView");
            tPLoopView = null;
        }
        tPLoopView.post(new e(this));
    }

    /* access modifiers changed from: private */
    public static final void p(TPTimePickerLimit tPTimePickerLimit) {
        f0.p(tPTimePickerLimit, "this$0");
        TPLoopView tPLoopView = tPTimePickerLimit.f46487c;
        if (tPLoopView == null) {
            f0.S("minuteLoopView");
            tPLoopView = null;
        }
        tPLoopView.announceForAccessibility(tPTimePickerLimit.u());
    }

    private final void q(boolean z10) {
        int i10;
        int i11;
        float f10 = 0.0f;
        androidx.appcompat.app.c cVar = null;
        if (z10) {
            Float f11 = this.f46491g;
            i10 = (int) (f11 != null ? f11.floatValue() : 0.0f);
        } else {
            TPLoopView tPLoopView = this.f46486b;
            if (tPLoopView == null) {
                f0.S("hourLoopView");
                tPLoopView = null;
            }
            i10 = tPLoopView.getSelectedItemPosition();
        }
        if (z10) {
            Float f12 = this.f46494j;
            if (f12 != null) {
                f10 = f12.floatValue();
            }
            i11 = (int) f10;
        } else {
            TPLoopView tPLoopView2 = this.f46487c;
            if (tPLoopView2 == null) {
                f0.S("minuteLoopView");
                tPLoopView2 = null;
            }
            i11 = tPLoopView2.getSelectedItemPosition();
        }
        androidx.appcompat.app.c cVar2 = this.f46488d;
        if (cVar2 == null) {
            f0.S("materialDialog");
        } else {
            cVar = cVar2;
        }
        cVar.l(-1).setEnabled((i10 == 0 && i11 == 0) ? false : true);
    }

    static /* synthetic */ void r(TPTimePickerLimit tPTimePickerLimit, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        tPTimePickerLimit.q(z10);
    }

    /* access modifiers changed from: private */
    public final String t() {
        String str;
        TPLoopView tPLoopView = this.f46486b;
        TPLoopView tPLoopView2 = null;
        if (tPLoopView == null) {
            f0.S("hourLoopView");
            tPLoopView = null;
        }
        if (tPLoopView.getSelectedItemPosition() != 0) {
            TPLoopView tPLoopView3 = this.f46486b;
            if (tPLoopView3 == null) {
                f0.S("hourLoopView");
                tPLoopView3 = null;
            }
            if (tPLoopView3.getSelectedItemPosition() != 1) {
                s0 s0Var = s0.f92571a;
                String string = this.f46485a.getString(b.o.tpds_time_picker_hours);
                f0.o(string, "context.getString(R.string.tpds_time_picker_hours)");
                Object[] objArr = new Object[1];
                TPLoopView tPLoopView4 = this.f46486b;
                if (tPLoopView4 == null) {
                    f0.S("hourLoopView");
                } else {
                    tPLoopView2 = tPLoopView4;
                }
                String selectedItem = tPLoopView2.getSelectedItem();
                f0.o(selectedItem, "hourLoopView.selectedItem");
                objArr[0] = TPWheelExtViewKt.a(selectedItem);
                str = String.format(string, Arrays.copyOf(objArr, 1));
                f0.o(str, "format(format, *args)");
                return str;
            }
        }
        s0 s0Var2 = s0.f92571a;
        String string2 = this.f46485a.getString(b.o.tpds_time_picker_hour);
        f0.o(string2, "context.getString(R.string.tpds_time_picker_hour)");
        Object[] objArr2 = new Object[1];
        TPLoopView tPLoopView5 = this.f46486b;
        if (tPLoopView5 == null) {
            f0.S("hourLoopView");
        } else {
            tPLoopView2 = tPLoopView5;
        }
        String selectedItem2 = tPLoopView2.getSelectedItem();
        f0.o(selectedItem2, "hourLoopView.selectedItem");
        objArr2[0] = TPWheelExtViewKt.a(selectedItem2);
        str = String.format(string2, Arrays.copyOf(objArr2, 1));
        f0.o(str, "format(format, *args)");
        return str;
    }

    /* access modifiers changed from: private */
    public final String u() {
        String str;
        TPLoopView tPLoopView = this.f46487c;
        TPLoopView tPLoopView2 = null;
        if (tPLoopView == null) {
            f0.S("minuteLoopView");
            tPLoopView = null;
        }
        if (tPLoopView.getSelectedItemPosition() == 0) {
            s0 s0Var = s0.f92571a;
            String string = this.f46485a.getString(b.o.tpds_time_picker_minute);
            f0.o(string, "context.getString(R.stri….tpds_time_picker_minute)");
            Object[] objArr = new Object[1];
            TPLoopView tPLoopView3 = this.f46487c;
            if (tPLoopView3 == null) {
                f0.S("minuteLoopView");
            } else {
                tPLoopView2 = tPLoopView3;
            }
            String selectedItem = tPLoopView2.getSelectedItem();
            f0.o(selectedItem, "minuteLoopView.selectedItem");
            objArr[0] = TPWheelExtViewKt.a(selectedItem);
            str = String.format(string, Arrays.copyOf(objArr, 1));
        } else {
            s0 s0Var2 = s0.f92571a;
            String string2 = this.f46485a.getString(b.o.tpds_time_picker_minutes);
            f0.o(string2, "context.getString(R.stri…tpds_time_picker_minutes)");
            Object[] objArr2 = new Object[1];
            TPLoopView tPLoopView4 = this.f46487c;
            if (tPLoopView4 == null) {
                f0.S("minuteLoopView");
            } else {
                tPLoopView2 = tPLoopView4;
            }
            String selectedItem2 = tPLoopView2.getSelectedItem();
            f0.o(selectedItem2, "minuteLoopView.selectedItem");
            objArr2[0] = TPWheelExtViewKt.a(selectedItem2);
            str = String.format(string2, Arrays.copyOf(objArr2, 1));
        }
        f0.o(str, "format(format, *args)");
        return str;
    }

    private final void v() {
        TPLoopView tPLoopView = this.f46486b;
        TPLoopView tPLoopView2 = null;
        if (tPLoopView == null) {
            f0.S("hourLoopView");
            tPLoopView = null;
        }
        g.g(tPLoopView).r(new TPTimePickerLimit$initAccessibility$1(this)).c(new TPTimePickerLimit$initAccessibility$2(this)).j(new TPTimePickerLimit$initAccessibility$3(this));
        TPLoopView tPLoopView3 = this.f46487c;
        if (tPLoopView3 == null) {
            f0.S("minuteLoopView");
        } else {
            tPLoopView2 = tPLoopView3;
        }
        g.g(tPLoopView2).r(new TPTimePickerLimit$initAccessibility$4(this)).c(new TPTimePickerLimit$initAccessibility$5(this)).j(new TPTimePickerLimit$initAccessibility$6(this));
    }

    /* access modifiers changed from: private */
    public static final void x(TPTimePickerLimit tPTimePickerLimit, DialogInterface dialogInterface, int i10) {
        f0.p(tPTimePickerLimit, "this$0");
        c cVar = tPTimePickerLimit.f46497m;
        if (cVar != null) {
            TPLoopView tPLoopView = tPTimePickerLimit.f46486b;
            TPLoopView tPLoopView2 = null;
            if (tPLoopView == null) {
                f0.S("hourLoopView");
                tPLoopView = null;
            }
            int selectedItemPosition = tPLoopView.getSelectedItemPosition();
            TPLoopView tPLoopView3 = tPTimePickerLimit.f46487c;
            if (tPLoopView3 == null) {
                f0.S("minuteLoopView");
            } else {
                tPLoopView2 = tPLoopView3;
            }
            cVar.a(selectedItemPosition, tPLoopView2.getSelectedItemPosition());
        }
    }

    /* access modifiers changed from: private */
    public static final void y(TPTimePickerLimit tPTimePickerLimit, DialogInterface dialogInterface) {
        f0.p(tPTimePickerLimit, "this$0");
        DialogInterface.OnDismissListener onDismissListener = tPTimePickerLimit.f46501q;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    /* access modifiers changed from: private */
    public static final void z(TPTimePickerLimit tPTimePickerLimit, int i10) {
        f0.p(tPTimePickerLimit, "this$0");
        TPLoopView tPLoopView = null;
        r(tPTimePickerLimit, false, 1, (Object) null);
        d dVar = tPTimePickerLimit.f46500p;
        if (dVar != null) {
            TPLoopView tPLoopView2 = tPTimePickerLimit.f46486b;
            if (tPLoopView2 == null) {
                f0.S("hourLoopView");
                tPLoopView2 = null;
            }
            TPLoopView tPLoopView3 = tPTimePickerLimit.f46487c;
            if (tPLoopView3 == null) {
                f0.S("minuteLoopView");
            } else {
                tPLoopView = tPLoopView3;
            }
            dVar.a(tPLoopView2, tPLoopView);
        }
    }

    @NotNull
    public final Context s() {
        return this.f46485a;
    }

    public final void w() {
        int i10;
        int i11;
        TPLoopView tPLoopView;
        String str;
        String str2;
        Float f10 = this.f46491g;
        float f11 = 0.0f;
        float floatValue = f10 != null ? f10.floatValue() : 0.0f;
        int i12 = (int) floatValue;
        Float f12 = this.f46494j;
        if (f12 != null) {
            f11 = f12.floatValue();
        }
        int i13 = (int) f11;
        if (floatValue < 13.0f) {
            double d10 = (double) floatValue;
            if (!(Math.floor(d10) == Math.ceil(d10))) {
                i13++;
            }
        }
        x2.b bVar = new x2.b(this.f46485a);
        View inflate = LayoutInflater.from(this.f46485a).inflate(b.k.tpds_time_picker_wheel_view, (ViewGroup) null);
        f0.o(inflate, "from(context).inflate(R.…_picker_wheel_view, null)");
        View findViewById = inflate.findViewById(b.h.loopView_hour);
        f0.o(findViewById, "contentView.findViewById(R.id.loopView_hour)");
        this.f46486b = (TPLoopView) findViewById;
        View findViewById2 = inflate.findViewById(b.h.loopView_minute);
        f0.o(findViewById2, "contentView.findViewById(R.id.loopView_minute)");
        this.f46487c = (TPLoopView) findViewById2;
        ArrayList arrayList = new ArrayList();
        int i14 = this.f46495k;
        if (i14 > 0) {
            int c10 = kotlin.internal.c.c(0, 59, i14);
            if (c10 >= 0) {
                int i15 = 0;
                while (true) {
                    if (i15 >= 0 && i15 < 10) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append('0');
                        sb2.append(i15);
                        str2 = sb2.toString();
                    } else {
                        str2 = String.valueOf(i15);
                    }
                    arrayList.add(str2);
                    if (i15 == c10) {
                        break;
                    }
                    i15 += i14;
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int i16 = this.f46492h;
            int i17 = this.f46493i;
            if (i17 > 0) {
                int c11 = kotlin.internal.c.c(0, i16, i17);
                if (c11 >= 0) {
                    int i18 = 0;
                    while (true) {
                        if (i18 >= 0 && i18 < 10) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append('0');
                            sb3.append(i18);
                            str = sb3.toString();
                        } else {
                            str = String.valueOf(i18);
                        }
                        arrayList2.add(str);
                        if (i18 == c11) {
                            break;
                        }
                        i18 += i17;
                    }
                }
                TPLoopView tPLoopView2 = this.f46486b;
                if (tPLoopView2 == null) {
                    f0.S("hourLoopView");
                    tPLoopView2 = null;
                }
                tPLoopView2.setItems(arrayList2);
                TPLoopView tPLoopView3 = this.f46487c;
                if (tPLoopView3 == null) {
                    f0.S("minuteLoopView");
                    tPLoopView3 = null;
                }
                tPLoopView3.setItems(arrayList);
                if (i12 >= 0 && i12 < arrayList2.size()) {
                    TPLoopView tPLoopView4 = this.f46486b;
                    if (tPLoopView4 == null) {
                        f0.S("hourLoopView");
                        tPLoopView4 = null;
                    }
                    tPLoopView4.setInitPosition(i12);
                }
                if (i13 >= 0 && i13 < arrayList.size()) {
                    TPLoopView tPLoopView5 = this.f46487c;
                    if (tPLoopView5 == null) {
                        f0.S("minuteLoopView");
                        tPLoopView5 = null;
                    }
                    tPLoopView5.setInitPosition(i13);
                }
                Integer num = this.f46489e;
                if (num != null) {
                    bVar.J(num.intValue());
                }
                CharSequence charSequence = this.f46490f;
                if (charSequence != null) {
                    bVar.K(charSequence);
                }
                bVar.M(inflate);
                Integer num2 = this.f46496l;
                if (num2 == null) {
                    i10 = 17039370;
                } else {
                    f0.m(num2);
                    i10 = num2.intValue();
                }
                bVar.B(i10, new f(this));
                Integer num3 = this.f46498n;
                if (num3 == null) {
                    i11 = 17039360;
                } else {
                    f0.m(num3);
                    i11 = num3.intValue();
                }
                bVar.r(i11, this.f46499o);
                androidx.appcompat.app.c a10 = bVar.a();
                f0.o(a10, "builder.create()");
                this.f46488d = a10;
                if (a10 == null) {
                    f0.S("materialDialog");
                    a10 = null;
                }
                a10.setOnDismissListener(new g(this));
                androidx.appcompat.app.c cVar = this.f46488d;
                if (cVar == null) {
                    f0.S("materialDialog");
                    cVar = null;
                }
                cVar.show();
                q(true);
                TPLoopView tPLoopView6 = this.f46486b;
                if (tPLoopView6 == null) {
                    f0.S("hourLoopView");
                    tPLoopView6 = null;
                }
                tPLoopView6.setListener(new h(this));
                TPLoopView tPLoopView7 = this.f46487c;
                if (tPLoopView7 == null) {
                    f0.S("minuteLoopView");
                    tPLoopView = null;
                } else {
                    tPLoopView = tPLoopView7;
                }
                tPLoopView.setListener(new i(this));
                v();
                return;
            }
            throw new IllegalArgumentException("Step must be positive, was: " + i17 + '.');
        }
        throw new IllegalArgumentException("Step must be positive, was: " + i14 + '.');
    }
}
