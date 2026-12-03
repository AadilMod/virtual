package p000;

import java.io.Closeable;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class cm1 implements Closeable {

    /* JADX INFO: renamed from: a */
    public qt1 f1738a;

    /* JADX INFO: renamed from: b */
    public int f1739b;

    /* JADX INFO: renamed from: c */
    public final yj2 f1740c;

    /* JADX INFO: renamed from: d */
    public final et2 f1741d;

    /* JADX INFO: renamed from: e */
    public InterfaceC0959vr f1742e;

    /* JADX INFO: renamed from: f */
    public byte[] f1743f;

    /* JADX INFO: renamed from: m */
    public int f1744m;

    /* JADX INFO: renamed from: n */
    public int f1745n;

    /* JADX INFO: renamed from: o */
    public int f1746o;

    /* JADX INFO: renamed from: p */
    public boolean f1747p;

    /* JADX INFO: renamed from: q */
    public C0084bv f1748q;

    /* JADX INFO: renamed from: r */
    public C0084bv f1749r;

    /* JADX INFO: renamed from: s */
    public long f1750s;

    /* JADX INFO: renamed from: t */
    public boolean f1751t;

    /* JADX INFO: renamed from: u */
    public int f1752u;

    /* JADX INFO: renamed from: v */
    public int f1753v;

    /* JADX INFO: renamed from: w */
    public boolean f1754w;

    /* JADX INFO: renamed from: x */
    public volatile boolean f1755x;

    public cm1(qt1 qt1Var, int i, yj2 yj2Var, et2 et2Var) {
        po2 po2Var = po2.f10419b;
        this.f1745n = 1;
        this.f1746o = 5;
        this.f1749r = new C0084bv();
        this.f1751t = false;
        this.f1752u = -1;
        this.f1754w = false;
        this.f1755x = false;
        this.f1738a = qt1Var;
        this.f1742e = po2Var;
        this.f1739b = i;
        this.f1740c = yj2Var;
        wx0.m8388l(et2Var, "transportTracer");
        this.f1741d = et2Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (isClosed()) {
            return;
        }
        C0084bv c0084bv = this.f1748q;
        boolean z = c0084bv != null && c0084bv.f1461c > 0;
        try {
            C0084bv c0084bv2 = this.f1749r;
            if (c0084bv2 != null) {
                c0084bv2.close();
            }
            C0084bv c0084bv3 = this.f1748q;
            if (c0084bv3 != null) {
                c0084bv3.close();
            }
            this.f1749r = null;
            this.f1748q = null;
            qt1 qt1Var = this.f1738a;
            EnumC0505jr enumC0505jr = EnumC0505jr.f6372a;
            boolean z2 = qt1Var.f11156o;
            wt1 wt1Var = qt1Var.f11136G;
            int i = qt1Var.f11140K;
            if (z2) {
                wt1Var.m8334i(i, null, enumC0505jr, false, null, null);
            } else {
                wt1Var.m8334i(i, null, enumC0505jr, false, ng0.CANCEL, null);
            }
            wx0.m8393q("status should have been reported on deframer closed", qt1Var.f11157p);
            qt1Var.f11154m = true;
            if (qt1Var.f11158q && z) {
                qt1Var.m6854n(ak2.f308m.m242h("Encountered end-of-stream mid-frame"), true, new fn1());
            }
            RunnableC0707p runnableC0707p = qt1Var.f11155n;
            if (runnableC0707p != null) {
                runnableC0707p.run();
                qt1Var.f11155n = null;
            }
        } catch (Throwable th) {
            this.f1749r = null;
            this.f1748q = null;
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m1447f() {
        String str;
        if (this.f1751t) {
            return;
        }
        boolean z = true;
        this.f1751t = true;
        while (!this.f1755x && this.f1750s > 0 && m1450x()) {
            try {
                int iM5079t = li2.m5079t(this.f1745n);
                if (iM5079t == 0) {
                    m1449w();
                } else {
                    if (iM5079t != 1) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Invalid state: ");
                        int i = this.f1745n;
                        if (i != 1) {
                            str = i != 2 ? "null" : "BODY";
                        } else {
                            str = "HEADER";
                        }
                        sb.append(str);
                        throw new AssertionError(sb.toString());
                    }
                    m1448g();
                    this.f1750s--;
                }
            } catch (Throwable th) {
                this.f1751t = false;
                throw th;
            }
        }
        if (this.f1755x) {
            close();
            this.f1751t = false;
            return;
        }
        if (this.f1754w) {
            if (this.f1749r.f1461c != 0) {
                z = false;
            }
            if (z) {
                close();
            }
        }
        this.f1751t = false;
    }

    /* JADX INFO: renamed from: g */
    public final void m1448g() {
        Object bm1Var;
        int i = this.f1752u;
        long j = this.f1753v;
        long j2 = !this.f1747p ? j : -1L;
        yj2 yj2Var = this.f1740c;
        for (ay0 ay0Var : yj2Var.f15005a) {
            ay0Var.mo783t(i, j, j2);
        }
        this.f1753v = 0;
        if (this.f1747p) {
            InterfaceC0959vr interfaceC0959vr = this.f1742e;
            if (interfaceC0959vr == po2.f10419b) {
                throw ak2.f308m.m242h("Can't decode compressed gRPC message as compression not configured").m238a();
            }
            try {
                C0084bv c0084bv = this.f1748q;
                i42 i42Var = j42.f5999a;
                h42 h42Var = new h42();
                wx0.m8388l(c0084bv, "buffer");
                h42Var.f4829a = c0084bv;
                bm1Var = new bm1(interfaceC0959vr.mo6552x(h42Var), this.f1739b, yj2Var);
            } catch (IOException e) {
                qm0.m6797h(e);
                return;
            }
        } else {
            long j3 = this.f1748q.f1461c;
            for (ay0 ay0Var2 : yj2Var.f15005a) {
                ay0Var2.mo785v(j3);
            }
            C0084bv c0084bv2 = this.f1748q;
            i42 i42Var2 = j42.f5999a;
            h42 h42Var2 = new h42();
            wx0.m8388l(c0084bv2, "buffer");
            h42Var2.f4829a = c0084bv2;
            bm1Var = h42Var2;
        }
        this.f1748q.getClass();
        this.f1748q = null;
        qt1 qt1Var = this.f1738a;
        ja2 ja2Var = new ja2(26, false);
        ja2Var.f6097b = bm1Var;
        qt1Var.f11152k.mo2838k(ja2Var);
        this.f1745n = 1;
        this.f1746o = 5;
    }

    public final boolean isClosed() {
        return this.f1749r == null;
    }

    /* JADX INFO: renamed from: w */
    public final void m1449w() {
        int iMo729A = this.f1748q.mo729A();
        if ((iMo729A & 254) != 0) {
            throw ak2.f308m.m242h("gRPC frame header malformed: reserved bits not zero").m238a();
        }
        this.f1747p = (iMo729A & 1) != 0;
        C0084bv c0084bv = this.f1748q;
        c0084bv.m8116f(4);
        int iMo729A2 = c0084bv.mo729A() | (c0084bv.mo729A() << 24) | (c0084bv.mo729A() << 16) | (c0084bv.mo729A() << 8);
        this.f1746o = iMo729A2;
        if (iMo729A2 < 0 || iMo729A2 > this.f1739b) {
            ak2 ak2Var = ak2.f306k;
            Locale locale = Locale.US;
            throw ak2Var.m242h("gRPC message exceeds maximum size " + this.f1739b + ": " + iMo729A2).m238a();
        }
        int i = this.f1752u + 1;
        this.f1752u = i;
        for (ay0 ay0Var : this.f1740c.f15005a) {
            ay0Var.mo782s(i);
        }
        et2 et2Var = this.f1741d;
        et2Var.f3674b.mo99l();
        et2Var.f3673a.mo7987p();
        this.f1745n = 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0061, code lost:
    
        if (r8.f1745n == 2) goto L21;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m1450x() throws Throwable {
        yj2 yj2Var = this.f1740c;
        int i = 0;
        z = false;
        z = false;
        z = false;
        boolean z = false;
        try {
            if (this.f1746o <= 0 || this.f1749r.f1461c != 0) {
                if (this.f1748q == null) {
                    this.f1748q = new C0084bv();
                }
                int i2 = 0;
                while (true) {
                    try {
                        int i3 = this.f1746o - this.f1748q.f1461c;
                        if (i3 <= 0) {
                            z = true;
                            if (i2 > 0) {
                                this.f1738a.m6844c(i2);
                            }
                            return true;
                        }
                        int i4 = this.f1749r.f1461c;
                        if (i4 == 0) {
                            if (i2 <= 0) {
                                break;
                            }
                            this.f1738a.m6844c(i2);
                            if (this.f1745n != 2) {
                                break;
                            }
                            break;
                        }
                        int iMin = Math.min(i3, i4);
                        i2 += iMin;
                        this.f1748q.m1202E(this.f1749r.mo732x(iMin));
                        yj2Var.m8870a(i2);
                        this.f1753v += i2;
                        break;
                    } catch (Throwable th) {
                        int i5 = i2;
                        th = th;
                        i = i5;
                        if (i > 0) {
                            this.f1738a.m6844c(i);
                            if (this.f1745n == 2) {
                                yj2Var.m8870a(i);
                                this.f1753v += i;
                            }
                        }
                        throw th;
                    }
                }
            }
            return z;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
