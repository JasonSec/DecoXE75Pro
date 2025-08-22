package com.tplink.tpm5.component.more.managers.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole;
import gk.yf;
import java.util.List;
import sb.d;

public class g extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f63829a;

    /* renamed from: b  reason: collision with root package name */
    private final List<ph.a> f63830b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f63831c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f63832d;

    /* renamed from: e  reason: collision with root package name */
    private c f63833e;

    /* renamed from: f  reason: collision with root package name */
    private sb.c f63834f;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f63835a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole[] r0 = com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f63835a = r0
                com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole r1 = com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole.NETWORK_MANAGER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f63835a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole r1 = com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole.CLIENT_MANAGER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f63835a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole r1 = com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole.IOT_MANAGER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f63835a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole r1 = com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole.HOMECARE_MANAGER     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f63835a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole r1 = com.tplink.tpm5.component.more.managers.repository.bo.EnumManagerRole.PARENTAL_CONTROLS_MANAGER     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.managers.adapter.g.a.<clinit>():void");
        }
    }

    public static class b extends RecyclerView.a0 {
        yf I;

        b(@NonNull yf yfVar) {
            super(yfVar.getRoot());
            this.I = yfVar;
        }
    }

    public interface c {
        void a(EnumManagerRole enumManagerRole, boolean z10);
    }

    public g(Context context, List<ph.a> list, boolean z10) {
        this.f63830b = list;
        this.f63831c = context;
        this.f63829a = z10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(b bVar, ph.a aVar, View view) {
        if (this.f63834f == null) {
            this.f63834f = new sb.c();
        }
        if (!this.f63834f.b(d.b("com/tplink/tpm5/component/more/managers/adapter/ManagerPermissionAdapter", "lambda$onBindViewHolder$0", new Object[]{view}))) {
            bVar.I.f86706b.getActionCheckbox().toggle();
            aVar.c(bVar.I.f86706b.getActionCheckbox().isChecked());
            c cVar = this.f63833e;
            if (cVar != null) {
                cVar.a(aVar.a(), aVar.b());
            }
        }
    }

    public List<ph.a> f() {
        return this.f63830b;
    }

    public int getItemCount() {
        List<ph.a> list = this.f63830b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        int i11;
        int i12;
        ph.a aVar = this.f63830b.get(i10);
        bVar.I.f86706b.setEnabled(this.f63832d);
        bVar.I.f86706b.setOnClickListener(new f(this, bVar, aVar));
        bVar.I.f86706b.getActionCheckbox().setClickable(false);
        bVar.I.f86706b.getActionCheckbox().setChecked(aVar.b());
        int i13 = a.f63835a[aVar.a().ordinal()];
        if (i13 == 1) {
            i11 = R.string.manager_permission_role_network;
            i12 = R.string.manager_function_network_note;
        } else if (i13 == 2) {
            i11 = R.string.manager_permission_role_client;
            i12 = R.string.manager_function_client;
        } else if (i13 == 3) {
            i11 = R.string.manager_permission_role_iot;
            i12 = R.string.manager_function_iot;
        } else if (i13 == 4) {
            i12 = this.f63829a ? R.string.manager_function_homecare_m4r : R.string.manager_function_homecare;
            i11 = R.string.manager_permission_role_homecare;
        } else if (i13 != 5) {
            i11 = -1;
            i12 = -1;
        } else {
            i11 = R.string.m6_setting_setting_parent_control;
            i12 = R.string.manager_function_parental_controls;
        }
        if (i11 != -1) {
            bVar.I.f86706b.getTitle().setText(i11);
        }
        if (i12 != -1) {
            bVar.I.f86706b.setDescriptionText(this.f63831c.getResources().getString(i12));
        }
    }

    @NonNull
    /* renamed from: i */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(yf.d(LayoutInflater.from(viewGroup.getContext()), viewGroup, false));
    }

    public void j(boolean z10) {
        this.f63832d = z10;
        notifyDataSetChanged();
    }

    public void k(c cVar) {
        this.f63833e = cVar;
    }

    public void l(List<ph.a> list) {
        this.f63830b.clear();
        this.f63830b.addAll(list);
        notifyDataSetChanged();
    }
}
