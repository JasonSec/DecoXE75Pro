package com.tplink.apps.feature.parentalcontrols.athome.adapter;

import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.parentalcontrols.athome.model.FamilyTime;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import g8.g0;

public class k1 extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    private FamilyTime f35890a;

    /* renamed from: b  reason: collision with root package name */
    private CountDownTimer f35891b;

    /* renamed from: c  reason: collision with root package name */
    private View.OnClickListener f35892c;

    class a extends CountDownTimer {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f35893a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f35894b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(long j10, long j11, b bVar, int i10) {
            super(j10, j11);
            this.f35893a = bVar;
            this.f35894b = i10;
        }

        public void onFinish() {
            k1.this.g();
            this.f35893a.I.f47281b.setVisibility(8);
        }

        public void onTick(long j10) {
            k1.this.k(this.f35893a, b7.b.B((int) (j10 / ((long) this.f35894b))));
        }
    }

    static class b extends RecyclerView.a0 {
        /* access modifiers changed from: private */
        public final g0 I;

        public b(@NonNull View view) {
            super(view);
            this.I = g0.a(view);
        }
    }

    /* access modifiers changed from: private */
    public void g() {
        CountDownTimer countDownTimer = this.f35891b;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f35891b = null;
        }
    }

    private void h(b bVar, int i10, long j10) {
        long j11 = (long) 1000;
        a aVar = new a((j10 > System.currentTimeMillis() / 1000 ? j10 - (System.currentTimeMillis() / 1000) : i10 > 0 ? ((long) i10) * 60 : 0) * j11, j11, bVar, 1000);
        this.f35891b = aVar;
        aVar.start();
    }

    /* access modifiers changed from: private */
    public void k(b bVar, String str) {
        if (str != null && str.length() >= 8) {
            bVar.I.f47283d.f47696d.setText(str.substring(0, 1));
            bVar.I.f47283d.f47697e.setText(str.substring(1, 2));
            bVar.I.f47283d.f47698f.setText(str.substring(3, 4));
            bVar.I.f47283d.f47699g.setText(str.substring(4, 5));
            bVar.I.f47283d.f47700h.setText(str.substring(6, 7));
            bVar.I.f47283d.f47701i.setText(str.substring(7, 8));
        }
    }

    public int getItemCount() {
        FamilyTime familyTime = this.f35890a;
        return (familyTime == null || !familyTime.isEnable()) ? 0 : 1;
    }

    /* renamed from: i */
    public void onBindViewHolder(@NonNull b bVar, int i10) {
        FamilyTime familyTime = this.f35890a;
        if (familyTime == null || !familyTime.isEnable()) {
            bVar.I.f47281b.setVisibility(8);
        } else {
            bVar.I.f47281b.setVisibility(0);
            g();
            h(bVar, this.f35890a.getRemainingTimeValue(), this.f35890a.getEndTimestampValue());
        }
        bVar.I.f47281b.setOnClickListener(this.f35892c);
    }

    @NonNull
    /* renamed from: j */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(c.e.item_parent_control_family_time, viewGroup, false));
    }

    public void l(FamilyTime familyTime) {
        this.f35890a = familyTime;
        notifyDataSetChanged();
    }

    public void m(View.OnClickListener onClickListener) {
        this.f35892c = onClickListener;
    }
}
