package p000;

import com.google.firebase.inappmessaging.model.MessageType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class cn0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f1765a;

    static {
        int[] iArr = new int[MessageType.values().length];
        f1765a = iArr;
        try {
            iArr[MessageType.BANNER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f1765a[MessageType.MODAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f1765a[MessageType.IMAGE_ONLY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f1765a[MessageType.CARD.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
