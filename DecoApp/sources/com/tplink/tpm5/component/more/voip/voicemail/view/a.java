package com.tplink.tpm5.component.more.voip.voicemail.view;

import android.view.View;
import android.widget.AdapterView;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.VoiceMailModifyParams;
import dj.b;
import java.util.List;

public final /* synthetic */ class a implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VoiceMailActivity f69190a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f69191b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ VoiceMailModifyParams.VoiceMailModifyBean f69192c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ b f69193d;

    public /* synthetic */ a(VoiceMailActivity voiceMailActivity, List list, VoiceMailModifyParams.VoiceMailModifyBean voiceMailModifyBean, b bVar) {
        this.f69190a = voiceMailActivity;
        this.f69191b = list;
        this.f69192c = voiceMailModifyBean;
        this.f69193d = bVar;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f69190a.J2(this.f69191b, this.f69192c, this.f69193d, adapterView, view, i10, j10);
    }
}
