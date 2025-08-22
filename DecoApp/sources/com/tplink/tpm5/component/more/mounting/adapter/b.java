package com.tplink.tpm5.component.more.mounting.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.mounting.bean.EnumMountingDetailTag;
import com.tplink.tpm5.component.more.mounting.bean.EnumMountingTag;
import gk.bk;
import sb.c;
import sb.d;

public class b extends RecyclerView.Adapter<C0482b> {

    /* renamed from: a  reason: collision with root package name */
    private final EnumMountingTag f63966a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f63967b;

    /* renamed from: c  reason: collision with root package name */
    private int[] f63968c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnClickListener f63969d;

    /* renamed from: e  reason: collision with root package name */
    private c f63970e;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f63971a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.tplink.tpm5.component.more.mounting.bean.EnumMountingTag[] r0 = com.tplink.tpm5.component.more.mounting.bean.EnumMountingTag.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f63971a = r0
                com.tplink.tpm5.component.more.mounting.bean.EnumMountingTag r1 = com.tplink.tpm5.component.more.mounting.bean.EnumMountingTag.TAG_POE_MOUNTING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f63971a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.more.mounting.bean.EnumMountingTag r1 = com.tplink.tpm5.component.more.mounting.bean.EnumMountingTag.TAG_OUTDOOR_MOUNTING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.mounting.adapter.b.a.<clinit>():void");
        }
    }

    /* renamed from: com.tplink.tpm5.component.more.mounting.adapter.b$b  reason: collision with other inner class name */
    public static class C0482b extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final bk I;

        public C0482b(@NonNull View view) {
            super(view);
            this.I = bk.a(view);
        }
    }

    public b(EnumMountingTag enumMountingTag) {
        this.f63966a = enumMountingTag;
        g();
    }

    private EnumMountingDetailTag f(int i10) {
        return EnumMountingTag.TAG_POE_MOUNTING.equals(this.f63966a) ? i10 == 0 ? EnumMountingDetailTag.TAG_POE_WALL_CEILING : EnumMountingDetailTag.TAG_POE_JUNCTION_BOX : i10 == 0 ? EnumMountingDetailTag.TAG_OUTDOOR_WALL : EnumMountingDetailTag.TAG_OUTDOOR_POLE;
    }

    private void g() {
        int i10 = a.f63971a[this.f63966a.ordinal()];
        if (i10 == 1) {
            this.f63967b = new int[]{R.string.poe_mounting_on_the_wall_ceiling, R.string.poe_mounting_on_the_junction_box};
            this.f63968c = new int[]{R.mipmap.ill_poe_mounting_wall_ceiling, R.mipmap.ill_poe_mounting_wall_junction_box};
        } else if (i10 == 2) {
            this.f63967b = new int[]{R.string.outdoor_mounting_on_the_wall, R.string.outdoor_mounting_on_the_pole};
            this.f63968c = new int[]{R.mipmap.ill_outdoor_mounting_wall, R.mipmap.ill_outdoor_mounting_pole};
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        if (this.f63970e == null) {
            this.f63970e = new c();
        }
        if (!this.f63970e.b(d.b("com/tplink/tpm5/component/more/mounting/adapter/MountingGuideAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            this.f63969d.onClick(view);
        }
    }

    public int getItemCount() {
        return this.f63967b.length;
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull C0482b bVar, int i10) {
        int i11 = this.f63967b[i10];
        int i12 = this.f63968c[i10];
        bVar.I.f80791c.setEnabled(false);
        bVar.I.f80791c.setClickable(false);
        bVar.I.f80791c.setTitleText(i11);
        bVar.I.f80790b.setImageResource(i12);
        if (this.f63969d != null) {
            bVar.I.getRoot().setTag(f(i10));
            bVar.I.getRoot().setOnClickListener(new a(this));
        }
        g.g(bVar.I.getRoot()).g();
    }

    @NonNull
    /* renamed from: j */
    public C0482b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new C0482b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_item_poe_mounting_guide, viewGroup, false));
    }

    public void k(View.OnClickListener onClickListener) {
        this.f63969d = onClickListener;
    }
}
