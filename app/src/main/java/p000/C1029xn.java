package p000;

/* JADX INFO: renamed from: xn */
/* JADX INFO: loaded from: classes.dex */
public final class C1029xn extends gf2 {

    /* JADX INFO: renamed from: q */
    public final char f14513q;

    public C1029xn(char c) {
        this.f14513q = c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CharMatcher.is('");
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        char c = this.f14513q;
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        sb.append(String.copyValueOf(cArr));
        sb.append("')");
        return sb.toString();
    }

    @Override // p000.gf2
    /* JADX INFO: renamed from: u */
    public final boolean mo3374u(char c) {
        return c == this.f14513q;
    }
}
