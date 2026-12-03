package p000;

/* JADX INFO: loaded from: classes.dex */
public final class vi3 {

    /* JADX INFO: renamed from: a */
    public final char f13396a;

    public vi3(char c) {
        this.f13396a = c;
    }

    public final String toString() {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        int i = this.f13396a;
        for (int i2 = 0; i2 < 4; i2++) {
            cArr[5 - i2] = "0123456789ABCDEF".charAt(i & 15);
            i >>= 4;
        }
        return hl0.m3742g("CharMatcher.is('", String.copyValueOf(cArr), "')");
    }
}
