package p000;

import com.google.firebase.inappmessaging.model.MessageType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class m51 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f7636a;

    static {
        int[] iArr = new int[MessageType.values().length];
        f7636a = iArr;
        try {
            iArr[MessageType.MODAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7636a[MessageType.CARD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f7636a[MessageType.IMAGE_ONLY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f7636a[MessageType.BANNER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
