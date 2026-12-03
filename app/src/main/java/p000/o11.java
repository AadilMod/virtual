package p000;

/* JADX INFO: loaded from: classes.dex */
public final class o11 {

    /* JADX INFO: renamed from: d */
    public static final C0110cl f8808d;

    /* JADX INFO: renamed from: e */
    public static final C0110cl f8809e;

    /* JADX INFO: renamed from: f */
    public static final C0110cl f8810f;

    /* JADX INFO: renamed from: g */
    public static final C0110cl f8811g;

    /* JADX INFO: renamed from: h */
    public static final C0110cl f8812h;

    /* JADX INFO: renamed from: a */
    public final C0110cl f8813a;

    /* JADX INFO: renamed from: b */
    public final C0110cl f8814b;

    /* JADX INFO: renamed from: c */
    public final int f8815c;

    static {
        C0110cl c0110cl = C0110cl.f1730d;
        f8808d = po2.m6533D(":status");
        f8809e = po2.m6533D(":method");
        f8810f = po2.m6533D(":path");
        f8811g = po2.m6533D(":scheme");
        f8812h = po2.m6533D(":authority");
        po2.m6533D(":host");
        po2.m6533D(":version");
    }

    public o11(C0110cl c0110cl, C0110cl c0110cl2) {
        this.f8813a = c0110cl;
        this.f8814b = c0110cl2;
        this.f8815c = c0110cl2.mo1437q() + c0110cl.mo1437q() + 32;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o11) {
            o11 o11Var = (o11) obj;
            if (this.f8813a.equals(o11Var.f8813a) && this.f8814b.equals(o11Var.f8814b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f8814b.hashCode() + ((this.f8813a.hashCode() + 527) * 31);
    }

    public final String toString() {
        return li2.m5068i(this.f8813a.m1432G(), ": ", this.f8814b.m1432G());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o11(String str, String str2) {
        this(po2.m6533D(str), po2.m6533D(str2));
        C0110cl c0110cl = C0110cl.f1730d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o11(C0110cl c0110cl, String str) {
        this(c0110cl, po2.m6533D(str));
        C0110cl c0110cl2 = C0110cl.f1730d;
    }
}
