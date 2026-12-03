package p000;

/* JADX INFO: loaded from: classes.dex */
public final class bx0 extends tw0 {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f1474d = 0;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f1475e = 0;

    /* JADX INFO: renamed from: c */
    public final String f1476c;

    /* JADX WARN: Illegal instructions before constructor call */
    public bx0(C0405h c0405h, String str) {
        String strConcat = "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/".concat(c0405h.f4757a);
        super(str, strConcat);
        this.f1476c = strConcat;
        if (strConcat.length() > 0) {
            return;
        }
        pt1.m6581o("type must not be empty");
        throw null;
    }

    @Override // p000.tw0
    /* JADX INFO: renamed from: a */
    public final String mo1225a() {
        return this.f1476c;
    }
}
