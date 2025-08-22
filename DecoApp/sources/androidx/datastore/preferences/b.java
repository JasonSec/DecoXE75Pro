package androidx.datastore.preferences;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.preferences.PreferencesProto;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import com.tplink.tpm5.component.more.voip.voicemail.view.VoiceSettingInputFragment;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/datastore/preferences/b;", "", "<init>", "()V", "a", "datastore-preferences-proto"}, k = 1, mv = {1, 5, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f10422a = new a((u) null);

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Landroidx/datastore/preferences/b$a;", "", "Ljava/io/InputStream;", "input", "Landroidx/datastore/preferences/PreferencesProto$b;", "a", "<init>", "()V", "datastore-preferences-proto"}, k = 1, mv = {1, 5, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final PreferencesProto.b a(@NotNull InputStream inputStream) {
            f0.p(inputStream, VoiceSettingInputFragment.f69184y2);
            try {
                PreferencesProto.b S2 = PreferencesProto.b.S2(inputStream);
                f0.o(S2, "{\n                PreferencesProto.PreferenceMap.parseFrom(input)\n            }");
                return S2;
            } catch (InvalidProtocolBufferException e10) {
                throw new CorruptionException("Unable to parse preferences proto.", e10);
            }
        }
    }
}
