package com.tplink.tpm5.component.network.qos.adpater;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.ScaleAnimation;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.qos.bean.QoSModeBean;
import com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode;
import gk.uk;
import gk.vk;
import java.util.List;

public class g extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: a  reason: collision with root package name */
    private c f74292a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f74293b;

    /* renamed from: c  reason: collision with root package name */
    private final List<QoSModeBean> f74294c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f74295d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f74296e;

    /* renamed from: f  reason: collision with root package name */
    private ScaleAnimation f74297f;

    /* renamed from: g  reason: collision with root package name */
    private sb.c f74298g;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f74299a;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|(3:17|18|20)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode[] r0 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f74299a = r0
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.GAMING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f74299a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.STEAMING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f74299a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.STREAMING_MEDIA     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f74299a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.SURFING     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f74299a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.CHATING     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f74299a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.SOCIAL     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f74299a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.ONLINE_CONFERENCE     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f74299a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.CUSTOM     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f74299a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode r1 = com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode.STANDARD     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.qos.adpater.g.a.<clinit>():void");
        }
    }

    static class b extends RecyclerView.a0 {
        uk I;

        b(uk ukVar) {
            super(ukVar.getRoot());
            this.I = ukVar;
        }
    }

    public interface c {
        void a(View view);
    }

    static class d extends RecyclerView.a0 {
        vk I;

        d(vk vkVar) {
            super(vkVar.getRoot());
            this.I = vkVar;
        }
    }

    public g(Context context, List<QoSModeBean> list, boolean z10, boolean z11) {
        this.f74293b = context;
        this.f74294c = list;
        this.f74295d = z10;
        this.f74296e = z11;
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.95f, 1.0f, 0.95f, 1, 0.5f, 1, 0.5f);
        this.f74297f = scaleAnimation;
        scaleAnimation.setRepeatCount(0);
        this.f74297f.setInterpolator(new LinearInterpolator());
        this.f74297f.setFillAfter(true);
        this.f74297f.setDuration(1000);
    }

    public static int i(EnumQosMode enumQosMode) {
        if (enumQosMode == null) {
            return -1;
        }
        int i10 = a.f74299a[enumQosMode.ordinal()];
        return i10 != 1 ? i10 != 3 ? i10 != 6 ? i10 != 7 ? i10 != 8 ? R.string.qos_main_setting_justice : R.string.location_custom : R.string.qos_scene_name_online_conference : R.string.qos_scene_name_social : R.string.qos_scene_name_streaming_media : R.string.qos_scene_name_game;
    }

    private int j(EnumQosMode enumQosMode) {
        switch (a.f74299a[enumQosMode.ordinal()]) {
            case 1:
                return R.string.network_qos_game_mode_tip;
            case 2:
            case 3:
                return R.string.network_qos_video_mode_tip;
            case 4:
                return R.string.network_qos_read_mode_tip;
            case 5:
                return R.string.network_qos_chat_mode_tip;
            case 6:
                return R.string.network_qos_social_mode_tip;
            case 7:
                return R.string.network_qos_conference_mode_tip;
            case 9:
                return R.string.network_qos_standard_mode_tip;
            default:
                return R.string.network_qos_custom_mode_tip;
        }
    }

    private int k(EnumQosMode enumQosMode) {
        if (enumQosMode == null) {
            return -1;
        }
        switch (a.f74299a[enumQosMode.ordinal()]) {
            case 1:
                return R.drawable.svg_qos_mode_game_bg;
            case 2:
            case 3:
                return R.drawable.svg_qos_mode_video_bg;
            case 4:
            case 7:
                return R.drawable.svg_qos_mode_surfing_bg;
            case 5:
            case 6:
                return R.drawable.svg_qos_mode_chat_bg;
            default:
                return R.drawable.svg_qos_mode_standard_bg;
        }
    }

    private int l(EnumQosMode enumQosMode) {
        if (enumQosMode == null) {
            return -1;
        }
        switch (a.f74299a[enumQosMode.ordinal()]) {
            case 1:
                return R.drawable.svg_qos_mode_game;
            case 2:
            case 3:
                return R.drawable.svg_qos_mode_video;
            case 4:
                return R.drawable.svg_qos_mode_surfing;
            case 5:
            case 6:
                return R.drawable.svg_qos_mode_chat;
            case 7:
                return R.drawable.svg_qos_mode_conference;
            case 8:
                return R.drawable.svg_qos_mode_custom;
            default:
                return R.drawable.svg_qos_mode_standard;
        }
    }

    public static int m(EnumQosMode enumQosMode) {
        if (enumQosMode == null) {
            return -1;
        }
        int i10 = a.f74299a[enumQosMode.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 4 ? i10 != 5 ? i10 != 8 ? R.string.qos_main_setting_justice : R.string.location_custom : R.string.qos_main_setting_netchat : R.string.qos_main_setting_web : R.string.qos_main_setting_video : R.string.qos_main_setting_game;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(RecyclerView.a0 a0Var, View view) {
        c cVar;
        if (this.f74298g == null) {
            this.f74298g = new sb.c();
        }
        if (!this.f74298g.b(sb.d.b("com/tplink/tpm5/component/network/qos/adpater/NetworkQoSModeAdapter", "lambda$onBindViewHolder$0", new Object[]{view})) && (cVar = this.f74292a) != null) {
            cVar.a(view);
            a0Var.f13134a.requestFocus();
            a0Var.f13134a.sendAccessibilityEvent(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String o(QoSModeBean qoSModeBean) {
        String[] strArr = new String[2];
        strArr[0] = this.f74293b.getString(this.f74296e ? i(qoSModeBean.getQosMode()) : m(qoSModeBean.getQosMode()));
        strArr[1] = this.f74293b.getString(j(qoSModeBean.getQosMode()));
        return com.tplink.design.util.accessibility.g.s(strArr);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean p(d dVar, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            dVar.I.f85986b.clearAnimation();
            dVar.I.f85986b.setAnimation(this.f74297f);
            return false;
        } else if (action != 1 && action != 3) {
            return false;
        } else {
            dVar.I.f85986b.clearAnimation();
            return false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String q(d dVar, QoSModeBean qoSModeBean) {
        return com.tplink.design.util.accessibility.g.s(dVar.I.f85988d.getText().toString(), this.f74293b.getString(j(qoSModeBean.getQosMode())));
    }

    public int getItemCount() {
        List<QoSModeBean> list = this.f74294c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i10) {
        QoSModeBean qoSModeBean = this.f74294c.get(i10);
        a0Var.f13134a.setTag(qoSModeBean);
        a0Var.f13134a.setOnClickListener(new b(this, a0Var));
        if (a0Var instanceof b) {
            b bVar = (b) a0Var;
            if (qoSModeBean.isSelect()) {
                bVar.I.f85735b.setImageResource(l(qoSModeBean.getQosMode()));
                bVar.I.f85736c.setBackgroundResource(k(qoSModeBean.getQosMode()));
            } else {
                bVar.I.f85736c.setBackground((Drawable) null);
                bVar.I.f85735b.setImageResource(l(qoSModeBean.getQosMode()));
                bVar.I.f85735b.setContentDescription(bVar.f13134a.getContext().getString(this.f74296e ? i(qoSModeBean.getQosMode()) : m(qoSModeBean.getQosMode())));
            }
            com.tplink.design.util.accessibility.g.g(bVar.I.getRoot()).g().r(new c(this, qoSModeBean)).f(new d(qoSModeBean));
            return;
        }
        d dVar = (d) a0Var;
        dVar.I.f85988d.setText(this.f74296e ? i(qoSModeBean.getQosMode()) : m(qoSModeBean.getQosMode()));
        a0Var.f13134a.setOnTouchListener(new e(this, dVar));
        if (qoSModeBean.isSelect()) {
            dVar.I.f85988d.setEnabled(true);
            dVar.I.f85986b.setImageResource(l(qoSModeBean.getQosMode()));
            dVar.I.f85987c.setBackgroundResource(k(qoSModeBean.getQosMode()));
        } else {
            dVar.I.f85987c.setBackground((Drawable) null);
            dVar.I.f85988d.setEnabled(false);
            dVar.I.f85986b.setImageResource(l(qoSModeBean.getQosMode()));
        }
        com.tplink.design.util.accessibility.g.g(dVar.I.getRoot()).g().f(new d(qoSModeBean)).r(new f(this, dVar, qoSModeBean));
    }

    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return this.f74295d ? new b(uk.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false)) : new d(vk.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void r(c cVar) {
        this.f74292a = cVar;
    }

    public void s(EnumQosMode enumQosMode) {
        for (QoSModeBean next : this.f74294c) {
            next.setSelect(next.getQosMode() == enumQosMode);
        }
        notifyDataSetChanged();
    }
}
