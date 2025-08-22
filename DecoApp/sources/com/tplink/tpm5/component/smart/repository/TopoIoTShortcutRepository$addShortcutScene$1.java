package com.tplink.tpm5.component.smart.repository;

import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSceneBean;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickSceneBean;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/tpm5/component/smart/smartaction/shortcut/repository/bo/OneClickSceneBean;", "it", "Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutSceneBean;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/tpm5/component/smart/smartaction/shortcut/repository/bo/OneClickSceneBean;)Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutSceneBean;"}, k = 3, mv = {1, 7, 1})
final class TopoIoTShortcutRepository$addShortcutScene$1 extends Lambda implements l<OneClickSceneBean, ShortcutSceneBean> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoIoTShortcutRepository$addShortcutScene$1 f79197a = new TopoIoTShortcutRepository$addShortcutScene$1();

    TopoIoTShortcutRepository$addShortcutScene$1() {
        super(1);
    }

    /* renamed from: a */
    public final ShortcutSceneBean invoke(@NotNull OneClickSceneBean oneClickSceneBean) {
        f0.p(oneClickSceneBean, "it");
        return m0.i(oneClickSceneBean);
    }
}
