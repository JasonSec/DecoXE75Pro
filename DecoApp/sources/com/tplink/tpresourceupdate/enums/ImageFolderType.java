package com.tplink.tpresourceupdate.enums;

import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/tpresourceupdate/enums/ImageFolderType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "MIPMAP", "DRAWABLE", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
public enum ImageFolderType {
    MIPMAP,
    DRAWABLE;
    
    @NotNull
    public static final a Companion = null;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/tpresourceupdate/enums/ImageFolderType$a;", "", "", "value", "Lcom/tplink/tpresourceupdate/enums/ImageFolderType;", "a", "<init>", "()V", "tpresourceupdate_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final ImageFolderType a(int i10) {
            if (i10 == 0) {
                return ImageFolderType.MIPMAP;
            }
            if (i10 == 1) {
                return ImageFolderType.DRAWABLE;
            }
            throw new IllegalArgumentException("Invalid value for ImageFolderType");
        }
    }

    static {
        Companion = new a((u) null);
    }
}
