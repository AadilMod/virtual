package p000;

import com.google.firebase.inappmessaging.model.MessageType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class un1 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f12896a;

    static {
        int[] iArr = new int[MessageType.values().length];
        f12896a = iArr;
        try {
            iArr[MessageType.CARD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f12896a[MessageType.MODAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f12896a[MessageType.BANNER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f12896a[MessageType.IMAGE_ONLY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
