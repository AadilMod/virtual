package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class lu1 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f7460a;

    static {
        int[] iArr = new int[vb1.values().length];
        try {
            iArr[vb1.ON_START.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[vb1.ON_STOP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[vb1.ON_DESTROY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f7460a = iArr;
    }
}
