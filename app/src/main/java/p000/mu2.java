package p000;

/* JADX INFO: loaded from: classes.dex */
public final class mu2 {
    /* JADX INFO: renamed from: a */
    public static lu2 m5470a(Object obj) {
        lw0 lw0Var = (lw0) obj;
        lu2 lu2Var = lw0Var.unknownFields;
        if (lu2Var != lu2.f7461f) {
            return lu2Var;
        }
        lu2 lu2Var2 = new lu2(0, new int[8], new Object[8], true);
        lw0Var.unknownFields = lu2Var2;
        return lu2Var2;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5471b(int i, C0250cs c0250cs, Object obj) throws g81 {
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) c0250cs.f2552e;
        int i2 = c0250cs.f2549b;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            c0250cs.m1828W(0);
            ((lu2) obj).m5186c(i3 << 3, Long.valueOf(abstractC0081bs.mo1178n()));
            return true;
        }
        if (i4 == 1) {
            c0250cs.m1828W(1);
            ((lu2) obj).m5186c((i3 << 3) | 1, Long.valueOf(abstractC0081bs.mo1175k()));
            return true;
        }
        if (i4 == 2) {
            ((lu2) obj).m5186c((i3 << 3) | 2, c0250cs.m1854m());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw g81.m3283b();
            }
            c0250cs.m1828W(5);
            ((lu2) obj).m5186c(5 | (i3 << 3), Integer.valueOf(abstractC0081bs.mo1174j()));
            return true;
        }
        lu2 lu2Var = new lu2(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new g81("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c0250cs.m1838e() != Integer.MAX_VALUE && m5471b(i7, c0250cs, lu2Var)) {
        }
        if (i6 != c0250cs.f2549b) {
            throw new g81("Protocol message end-group tag did not match expected tag.");
        }
        if (lu2Var.f7466e) {
            lu2Var.f7466e = false;
        }
        ((lu2) obj).m5186c(i5 | 3, lu2Var);
        return true;
    }
}
