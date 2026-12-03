package p000;

/* JADX INFO: renamed from: yn */
/* JADX INFO: loaded from: classes.dex */
public final class C1066yn extends gf2 {

    /* JADX INFO: renamed from: r */
    public static final int f15045r = Integer.numberOfLeadingZeros(31);

    /* JADX INFO: renamed from: s */
    public static final C1066yn f15046s = new C1066yn("CharMatcher.whitespace()");

    /* JADX INFO: renamed from: q */
    public final String f15047q;

    public C1066yn(String str) {
        this.f15047q = str;
    }

    public final String toString() {
        return this.f15047q;
    }

    @Override // p000.gf2
    /* JADX INFO: renamed from: u */
    public final boolean mo3374u(char c) {
        return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c) >>> f15045r) == c;
    }
}
