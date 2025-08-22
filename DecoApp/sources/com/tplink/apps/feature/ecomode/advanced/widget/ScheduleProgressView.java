package com.tplink.apps.feature.ecomode.advanced.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.util.accessibility.g;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 ?2\u00020\u0001:\u0001\u000eB'\b\u0007\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u000109\u0012\b\b\u0002\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J+\u0010\u000b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0014\u0010$\u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0014\u0010&\u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0014\u0010(\u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001fR\u0014\u0010,\u001a\u00020)8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0016R\u0014\u00104\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0016R\u0014\u00106\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0016R\u0014\u00108\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0016¨\u0006@"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/widget/ScheduleProgressView;", "Landroid/view/View;", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/d1;", "onDraw", "", "start", "end", "", "now", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;)V", "Landroid/content/Context;", "a", "Landroid/content/Context;", "ecoContext", "b", "Ljava/lang/String;", "startTime", "endTime", "d", "F", "nowPosition", "e", "Landroid/graphics/drawable/Drawable;", "f", "Landroid/graphics/drawable/Drawable;", "drawableNow", "Landroid/graphics/Paint;", "g", "Landroid/graphics/Paint;", "circlePaint", "h", "progressPaint", "i", "unProgressPaint", "j", "nowPaint", "k", "timePaint", "Landroid/graphics/RectF;", "l", "Landroid/graphics/RectF;", "rectF", "Landroid/graphics/Rect;", "m", "Landroid/graphics/Rect;", "textRect", "n", "lineTopMargin", "o", "lineHeight", "p", "circleRadius", "q", "timeLineMargin", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "r", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class ScheduleProgressView extends View {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f31013r = new a((u) null);

    /* renamed from: s  reason: collision with root package name */
    public static final float f31014s = 12.0f;

    /* renamed from: t  reason: collision with root package name */
    public static final float f31015t = 16.0f;

    /* renamed from: u  reason: collision with root package name */
    public static final float f31016u = 6.0f;

    /* renamed from: v  reason: collision with root package name */
    public static final float f31017v = 10.0f;

    /* renamed from: w  reason: collision with root package name */
    public static final float f31018w = 0.5f;

    /* renamed from: x  reason: collision with root package name */
    public static final float f31019x = 8.0f;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f31020a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public String f31021b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public String f31022c;

    /* renamed from: d  reason: collision with root package name */
    private float f31023d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f31024e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private final Drawable f31025f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final Paint f31026g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final Paint f31027h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final Paint f31028i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final Paint f31029j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final Paint f31030k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final RectF f31031l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final Rect f31032m;

    /* renamed from: n  reason: collision with root package name */
    private final float f31033n;

    /* renamed from: o  reason: collision with root package name */
    private final float f31034o;

    /* renamed from: p  reason: collision with root package name */
    private final float f31035p;

    /* renamed from: q  reason: collision with root package name */
    private final float f31036q;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/widget/ScheduleProgressView$a;", "", "", "DEFAULT_NOW", "F", "LINE_HEIGHT", "LINE_TOP_MARGIN", "RADIUS", "TEXT_SIZE", "TIME_LINE_MARGIN", "<init>", "()V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScheduleProgressView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "ecoContext");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScheduleProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "ecoContext");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ScheduleProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "ecoContext");
        this.f31020a = context;
        this.f31021b = "8 AM";
        this.f31022c = "10 AM";
        this.f31023d = 0.5f;
        String string = getContext().getString(c.h.mp_ad_common_now);
        f0.o(string, "context.getString(R.string.mp_ad_common_now)");
        this.f31024e = string;
        this.f31025f = e.a.b(getContext(), c.d.mp_ad_svg_eco_mode_on_leaf);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(ContextCompat.getColor(getContext(), b.e.tpds_white));
        paint.setAntiAlias(true);
        this.f31026g = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.FILL);
        Context context2 = getContext();
        int i11 = c.b.mp_ad_color_eco_green;
        paint2.setColor(ContextCompat.getColor(context2, i11));
        paint2.setAntiAlias(true);
        this.f31027h = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(Paint.Style.FILL);
        paint3.setColor(ContextCompat.getColor(getContext(), c.b.mp_ad_color_eco_green_back_stick));
        paint3.setAntiAlias(true);
        this.f31028i = paint3;
        Paint paint4 = new Paint();
        paint4.setColor(ContextCompat.getColor(getContext(), i11));
        paint4.setTextSize((float) com.tplink.libtputility.platform.a.b(getContext(), 12.0f));
        this.f31029j = paint4;
        Paint paint5 = new Paint();
        paint5.setColor(ContextCompat.getColor(getContext(), b.e.tpds_color_text_color_secondary));
        paint5.setTextSize((float) com.tplink.libtputility.platform.a.b(getContext(), 12.0f));
        this.f31030k = paint5;
        this.f31031l = new RectF();
        this.f31032m = new Rect();
        this.f31033n = (float) com.tplink.libtputility.platform.a.b(getContext(), 16.0f);
        this.f31034o = (float) com.tplink.libtputility.platform.a.b(getContext(), 6.0f);
        this.f31035p = (float) com.tplink.libtputility.platform.a.b(getContext(), 10.0f);
        this.f31036q = (float) com.tplink.libtputility.platform.a.b(getContext(), 8.0f);
        g.g(this).r(new gm.a<String>(this) {
            final /* synthetic */ ScheduleProgressView this$0;

            {
                this.this$0 = r1;
            }

            @Nullable
            /* renamed from: a */
            public final String invoke() {
                return this.this$0.getContext().getString(c.h.mp_ad_eco_mode_accessibility_schedule_effective_from_to, new Object[]{this.this$0.f31021b, this.this$0.f31022c});
            }
        });
        ViewCompat.R1(this, 1);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ScheduleProgressView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final void c(@Nullable String str, @Nullable String str2, @Nullable Float f10) {
        if (str != null) {
            this.f31021b = str;
        }
        if (str2 != null) {
            this.f31022c = str2;
        }
        this.f31023d = f10 != null ? f10.floatValue() : 0.5f;
        invalidate();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        float width = ((float) getWidth()) * this.f31023d;
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        Paint paint = this.f31029j;
        String str = this.f31024e;
        paint.getTextBounds(str, 0, str.length(), this.f31032m);
        float height = (float) this.f31032m.height();
        int b10 = com.tplink.libtputility.platform.a.b(getContext(), 4.0f);
        float f10 = (float) paddingTop;
        canvas.drawText(this.f31024e, (width - ((float) (this.f31032m.width() / 2)) < 0.0f ? 0 : (((float) (this.f31032m.width() / 2)) + width) + ((float) b10) > ((float) getWidth()) ? Integer.valueOf((getWidth() - this.f31032m.width()) - b10) : Float.valueOf(width - ((float) (this.f31032m.width() / 2)))).floatValue(), height + f10, this.f31029j);
        RectF rectF = this.f31031l;
        float f11 = this.f31033n;
        rectF.set(0.0f, height + f11 + f10, width, f11 + f10 + this.f31034o + height);
        RectF rectF2 = this.f31031l;
        float f12 = this.f31034o;
        float f13 = (float) 2;
        canvas.drawRoundRect(rectF2, f12 / f13, f12 / f13, this.f31027h);
        this.f31031l.set(width, this.f31033n + height + f10, (float) getWidth(), this.f31033n + height + this.f31034o + f10);
        RectF rectF3 = this.f31031l;
        float f14 = this.f31034o;
        canvas.drawRoundRect(rectF3, f14 / f13, f14 / f13, this.f31028i);
        Paint paint2 = this.f31030k;
        String str2 = this.f31021b;
        paint2.getTextBounds(str2, 0, str2.length(), this.f31032m);
        canvas.drawText(this.f31021b, ((float) com.tplink.libtputility.platform.a.b(getContext(), 2.0f)) + 0.0f, this.f31033n + height + this.f31034o + f10 + this.f31036q + ((float) this.f31032m.height()), this.f31030k);
        Paint paint3 = this.f31030k;
        String str3 = this.f31022c;
        paint3.getTextBounds(str3, 0, str3.length(), this.f31032m);
        canvas.drawText(this.f31022c, ((float) (getWidth() - this.f31032m.width())) - ((float) com.tplink.libtputility.platform.a.b(getContext(), 4.0f)), this.f31033n + height + this.f31034o + f10 + this.f31036q + ((float) this.f31032m.height()), this.f31030k);
        canvas.drawCircle(width, (this.f31034o / f13) + height + this.f31033n + f10, this.f31035p, this.f31026g);
        Drawable drawable = this.f31025f;
        if (drawable != null) {
            drawable.setBounds((int) (width - ((float) (drawable.getIntrinsicWidth() / 2))), (int) ((((this.f31033n + height) + f10) + (this.f31034o / f13)) - ((float) (drawable.getIntrinsicHeight() / 2))), (int) (width + ((float) (drawable.getIntrinsicWidth() / 2))), (int) (height + this.f31033n + f10 + (this.f31034o / f13) + ((float) (drawable.getIntrinsicHeight() / 2))));
            drawable.draw(canvas);
        }
    }
}
