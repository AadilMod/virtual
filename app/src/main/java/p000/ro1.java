package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class ro1 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f11625a;

    static {
        int[] iArr = new int[g61.values().length];
        try {
            iArr[g61.BUSY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[g61.INSTALLED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[g61.UPDATE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[g61.NOT_INSTALLED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f11625a = iArr;
    }
}
