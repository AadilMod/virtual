package p000;

import androidx.recyclerview.widget.RecyclerView;
import com.aadil.virtual.helper.NativeBridge;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: renamed from: cs */
/* JADX INFO: loaded from: classes.dex */
public final class C0250cs {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2548a;

    /* JADX INFO: renamed from: b */
    public int f2549b;

    /* JADX INFO: renamed from: c */
    public int f2550c;

    /* JADX INFO: renamed from: d */
    public int f2551d;

    /* JADX INFO: renamed from: e */
    public Object f2552e;

    public C0250cs(AbstractC0044as abstractC0044as) {
        this.f2548a = 0;
        this.f2551d = 0;
        byte[] bArr = z61.f15270a;
        if (abstractC0044as == null) {
            C0933v1.m7865l("input");
            throw null;
        }
        this.f2552e = abstractC0044as;
        abstractC0044as.f949d = this;
    }

    /* JADX INFO: renamed from: Y */
    public static void m1804Y(int i) throws f81 {
        if ((i & 3) != 0) {
            throw f81.m2997f();
        }
    }

    /* JADX INFO: renamed from: Z */
    public static void m1805Z(int i) throws f81 {
        if ((i & 7) != 0) {
            throw f81.m2997f();
        }
    }

    /* JADX INFO: renamed from: A */
    public void m1806A(x61 x61Var) throws f81 {
        int iMo620E;
        int iMo620E2;
        AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
        boolean z = x61Var instanceof mo0;
        int i = this.f2549b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iMo621F = abstractC0044as.mo621F();
                m1804Y(iMo621F);
                int iMo632i = abstractC0044as.mo632i() + iMo621F;
                do {
                    x61Var.add(Float.valueOf(abstractC0044as.mo643v()));
                } while (abstractC0044as.mo632i() < iMo632i);
                return;
            }
            if (i2 != 5) {
                throw f81.m2994c();
            }
            do {
                x61Var.add(Float.valueOf(abstractC0044as.mo643v()));
                if (abstractC0044as.mo634k()) {
                    return;
                } else {
                    iMo620E = abstractC0044as.mo620E();
                }
            } while (iMo620E == this.f2549b);
            this.f2551d = iMo620E;
            return;
        }
        mo0 mo0Var = (mo0) x61Var;
        int i3 = i & 7;
        if (i3 == 2) {
            int iMo621F2 = abstractC0044as.mo621F();
            m1804Y(iMo621F2);
            int iMo632i2 = abstractC0044as.mo632i() + iMo621F2;
            do {
                mo0Var.m5386d(abstractC0044as.mo643v());
            } while (abstractC0044as.mo632i() < iMo632i2);
            return;
        }
        if (i3 != 5) {
            throw f81.m2994c();
        }
        do {
            mo0Var.m5386d(abstractC0044as.mo643v());
            if (abstractC0044as.mo634k()) {
                return;
            } else {
                iMo620E2 = abstractC0044as.mo620E();
            }
        } while (iMo620E2 == this.f2549b);
        this.f2551d = iMo620E2;
    }

    /* JADX INFO: renamed from: B */
    public void m1807B(y61 y61Var) throws g81 {
        int iMo1185u;
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 2) {
            int iMo1186v = abstractC0081bs.mo1186v();
            if ((iMo1186v & 3) != 0) {
                throw new g81("Failed to parse the message.");
            }
            int iMo1166b = abstractC0081bs.mo1166b() + iMo1186v;
            do {
                ((x02) y61Var).add(Float.valueOf(abstractC0081bs.mo1176l()));
            } while (abstractC0081bs.mo1166b() < iMo1166b);
            return;
        }
        if (i != 5) {
            throw g81.m3283b();
        }
        do {
            ((x02) y61Var).add(Float.valueOf(abstractC0081bs.mo1176l()));
            if (abstractC0081bs.mo1167c()) {
                return;
            } else {
                iMo1185u = abstractC0081bs.mo1185u();
            }
        } while (iMo1185u == this.f2549b);
        this.f2551d = iMo1185u;
    }

    /* JADX INFO: renamed from: C */
    public void m1808C(x61 x61Var) throws g81, f81 {
        int iMo620E;
        int iMo620E2;
        AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
        boolean z = x61Var instanceof o61;
        int i = this.f2549b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    x61Var.add(Integer.valueOf(abstractC0044as.mo644w()));
                    if (abstractC0044as.mo634k()) {
                        return;
                    } else {
                        iMo620E = abstractC0044as.mo620E();
                    }
                } while (iMo620E == this.f2549b);
                this.f2551d = iMo620E;
                return;
            }
            if (i2 != 2) {
                throw f81.m2994c();
            }
            int iMo632i = abstractC0044as.mo632i() + abstractC0044as.mo621F();
            do {
                x61Var.add(Integer.valueOf(abstractC0044as.mo644w()));
            } while (abstractC0044as.mo632i() < iMo632i);
            m1827V(iMo632i);
            return;
        }
        o61 o61Var = (o61) x61Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                o61Var.m5805d(abstractC0044as.mo644w());
                if (abstractC0044as.mo634k()) {
                    return;
                } else {
                    iMo620E2 = abstractC0044as.mo620E();
                }
            } while (iMo620E2 == this.f2549b);
            this.f2551d = iMo620E2;
            return;
        }
        if (i3 != 2) {
            throw f81.m2994c();
        }
        int iMo632i2 = abstractC0044as.mo632i() + abstractC0044as.mo621F();
        do {
            o61Var.m5805d(abstractC0044as.mo644w());
        } while (abstractC0044as.mo632i() < iMo632i2);
        m1827V(iMo632i2);
    }

    /* JADX INFO: renamed from: D */
    public void m1809D(y61 y61Var) throws g81, f81 {
        int iMo1185u;
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 0) {
            do {
                ((x02) y61Var).add(Integer.valueOf(abstractC0081bs.mo1177m()));
                if (abstractC0081bs.mo1167c()) {
                    return;
                } else {
                    iMo1185u = abstractC0081bs.mo1185u();
                }
            } while (iMo1185u == this.f2549b);
            this.f2551d = iMo1185u;
            return;
        }
        if (i != 2) {
            throw g81.m3283b();
        }
        int iMo1166b = abstractC0081bs.mo1166b() + abstractC0081bs.mo1186v();
        do {
            ((x02) y61Var).add(Integer.valueOf(abstractC0081bs.mo1177m()));
        } while (abstractC0081bs.mo1166b() < iMo1166b);
        m1827V(iMo1166b);
    }

    /* JADX INFO: renamed from: E */
    public void m1810E(x61 x61Var) throws g81, f81 {
        int iMo620E;
        int iMo620E2;
        AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
        boolean z = x61Var instanceof bg1;
        int i = this.f2549b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    x61Var.add(Long.valueOf(abstractC0044as.mo645x()));
                    if (abstractC0044as.mo634k()) {
                        return;
                    } else {
                        iMo620E = abstractC0044as.mo620E();
                    }
                } while (iMo620E == this.f2549b);
                this.f2551d = iMo620E;
                return;
            }
            if (i2 != 2) {
                throw f81.m2994c();
            }
            int iMo632i = abstractC0044as.mo632i() + abstractC0044as.mo621F();
            do {
                x61Var.add(Long.valueOf(abstractC0044as.mo645x()));
            } while (abstractC0044as.mo632i() < iMo632i);
            m1827V(iMo632i);
            return;
        }
        bg1 bg1Var = (bg1) x61Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                bg1Var.m1042d(abstractC0044as.mo645x());
                if (abstractC0044as.mo634k()) {
                    return;
                } else {
                    iMo620E2 = abstractC0044as.mo620E();
                }
            } while (iMo620E2 == this.f2549b);
            this.f2551d = iMo620E2;
            return;
        }
        if (i3 != 2) {
            throw f81.m2994c();
        }
        int iMo632i2 = abstractC0044as.mo632i() + abstractC0044as.mo621F();
        do {
            bg1Var.m1042d(abstractC0044as.mo645x());
        } while (abstractC0044as.mo632i() < iMo632i2);
        m1827V(iMo632i2);
    }

    /* JADX INFO: renamed from: F */
    public void m1811F(y61 y61Var) throws g81, f81 {
        int iMo1185u;
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 0) {
            do {
                ((x02) y61Var).add(Long.valueOf(abstractC0081bs.mo1178n()));
                if (abstractC0081bs.mo1167c()) {
                    return;
                } else {
                    iMo1185u = abstractC0081bs.mo1185u();
                }
            } while (iMo1185u == this.f2549b);
            this.f2551d = iMo1185u;
            return;
        }
        if (i != 2) {
            throw g81.m3283b();
        }
        int iMo1166b = abstractC0081bs.mo1166b() + abstractC0081bs.mo1186v();
        do {
            ((x02) y61Var).add(Long.valueOf(abstractC0081bs.mo1178n()));
        } while (abstractC0081bs.mo1166b() < iMo1166b);
        m1827V(iMo1166b);
    }

    /* JADX INFO: renamed from: G */
    public void m1812G(x61 x61Var) throws f81 {
        int iMo620E;
        int iMo620E2;
        AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
        boolean z = x61Var instanceof o61;
        int i = this.f2549b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iMo621F = abstractC0044as.mo621F();
                m1804Y(iMo621F);
                int iMo632i = abstractC0044as.mo632i() + iMo621F;
                do {
                    x61Var.add(Integer.valueOf(abstractC0044as.mo646y()));
                } while (abstractC0044as.mo632i() < iMo632i);
                return;
            }
            if (i2 != 5) {
                throw f81.m2994c();
            }
            do {
                x61Var.add(Integer.valueOf(abstractC0044as.mo646y()));
                if (abstractC0044as.mo634k()) {
                    return;
                } else {
                    iMo620E = abstractC0044as.mo620E();
                }
            } while (iMo620E == this.f2549b);
            this.f2551d = iMo620E;
            return;
        }
        o61 o61Var = (o61) x61Var;
        int i3 = i & 7;
        if (i3 == 2) {
            int iMo621F2 = abstractC0044as.mo621F();
            m1804Y(iMo621F2);
            int iMo632i2 = abstractC0044as.mo632i() + iMo621F2;
            do {
                o61Var.m5805d(abstractC0044as.mo646y());
            } while (abstractC0044as.mo632i() < iMo632i2);
            return;
        }
        if (i3 != 5) {
            throw f81.m2994c();
        }
        do {
            o61Var.m5805d(abstractC0044as.mo646y());
            if (abstractC0044as.mo634k()) {
                return;
            } else {
                iMo620E2 = abstractC0044as.mo620E();
            }
        } while (iMo620E2 == this.f2549b);
        this.f2551d = iMo620E2;
    }

    /* JADX INFO: renamed from: H */
    public void m1813H(y61 y61Var) throws g81 {
        int iMo1185u;
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 2) {
            int iMo1186v = abstractC0081bs.mo1186v();
            if ((iMo1186v & 3) != 0) {
                throw new g81("Failed to parse the message.");
            }
            int iMo1166b = abstractC0081bs.mo1166b() + iMo1186v;
            do {
                ((x02) y61Var).add(Integer.valueOf(abstractC0081bs.mo1179o()));
            } while (abstractC0081bs.mo1166b() < iMo1166b);
            return;
        }
        if (i != 5) {
            throw g81.m3283b();
        }
        do {
            ((x02) y61Var).add(Integer.valueOf(abstractC0081bs.mo1179o()));
            if (abstractC0081bs.mo1167c()) {
                return;
            } else {
                iMo1185u = abstractC0081bs.mo1185u();
            }
        } while (iMo1185u == this.f2549b);
        this.f2551d = iMo1185u;
    }

    /* JADX INFO: renamed from: I */
    public void m1814I(x61 x61Var) throws f81 {
        int iMo620E;
        int iMo620E2;
        AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
        boolean z = x61Var instanceof bg1;
        int i = this.f2549b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    x61Var.add(Long.valueOf(abstractC0044as.mo647z()));
                    if (abstractC0044as.mo634k()) {
                        return;
                    } else {
                        iMo620E = abstractC0044as.mo620E();
                    }
                } while (iMo620E == this.f2549b);
                this.f2551d = iMo620E;
                return;
            }
            if (i2 != 2) {
                throw f81.m2994c();
            }
            int iMo621F = abstractC0044as.mo621F();
            m1805Z(iMo621F);
            int iMo632i = abstractC0044as.mo632i() + iMo621F;
            do {
                x61Var.add(Long.valueOf(abstractC0044as.mo647z()));
            } while (abstractC0044as.mo632i() < iMo632i);
            return;
        }
        bg1 bg1Var = (bg1) x61Var;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                bg1Var.m1042d(abstractC0044as.mo647z());
                if (abstractC0044as.mo634k()) {
                    return;
                } else {
                    iMo620E2 = abstractC0044as.mo620E();
                }
            } while (iMo620E2 == this.f2549b);
            this.f2551d = iMo620E2;
            return;
        }
        if (i3 != 2) {
            throw f81.m2994c();
        }
        int iMo621F2 = abstractC0044as.mo621F();
        m1805Z(iMo621F2);
        int iMo632i2 = abstractC0044as.mo632i() + iMo621F2;
        do {
            bg1Var.m1042d(abstractC0044as.mo647z());
        } while (abstractC0044as.mo632i() < iMo632i2);
    }

    /* JADX INFO: renamed from: J */
    public void m1815J(y61 y61Var) throws g81 {
        int iMo1185u;
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 1) {
            do {
                ((x02) y61Var).add(Long.valueOf(abstractC0081bs.mo1180p()));
                if (abstractC0081bs.mo1167c()) {
                    return;
                } else {
                    iMo1185u = abstractC0081bs.mo1185u();
                }
            } while (iMo1185u == this.f2549b);
            this.f2551d = iMo1185u;
            return;
        }
        if (i != 2) {
            throw g81.m3283b();
        }
        int iMo1186v = abstractC0081bs.mo1186v();
        if ((iMo1186v & 7) != 0) {
            throw new g81("Failed to parse the message.");
        }
        int iMo1166b = abstractC0081bs.mo1166b() + iMo1186v;
        do {
            ((x02) y61Var).add(Long.valueOf(abstractC0081bs.mo1180p()));
        } while (abstractC0081bs.mo1166b() < iMo1166b);
    }

    /* JADX INFO: renamed from: K */
    public void m1816K(x61 x61Var) throws g81, f81 {
        int iMo620E;
        int iMo620E2;
        AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
        boolean z = x61Var instanceof o61;
        int i = this.f2549b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    x61Var.add(Integer.valueOf(abstractC0044as.mo616A()));
                    if (abstractC0044as.mo634k()) {
                        return;
                    } else {
                        iMo620E = abstractC0044as.mo620E();
                    }
                } while (iMo620E == this.f2549b);
                this.f2551d = iMo620E;
                return;
            }
            if (i2 != 2) {
                throw f81.m2994c();
            }
            int iMo632i = abstractC0044as.mo632i() + abstractC0044as.mo621F();
            do {
                x61Var.add(Integer.valueOf(abstractC0044as.mo616A()));
            } while (abstractC0044as.mo632i() < iMo632i);
            m1827V(iMo632i);
            return;
        }
        o61 o61Var = (o61) x61Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                o61Var.m5805d(abstractC0044as.mo616A());
                if (abstractC0044as.mo634k()) {
                    return;
                } else {
                    iMo620E2 = abstractC0044as.mo620E();
                }
            } while (iMo620E2 == this.f2549b);
            this.f2551d = iMo620E2;
            return;
        }
        if (i3 != 2) {
            throw f81.m2994c();
        }
        int iMo632i2 = abstractC0044as.mo632i() + abstractC0044as.mo621F();
        do {
            o61Var.m5805d(abstractC0044as.mo616A());
        } while (abstractC0044as.mo632i() < iMo632i2);
        m1827V(iMo632i2);
    }

    /* JADX INFO: renamed from: L */
    public void m1817L(y61 y61Var) throws g81, f81 {
        int iMo1185u;
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 0) {
            do {
                ((x02) y61Var).add(Integer.valueOf(abstractC0081bs.mo1181q()));
                if (abstractC0081bs.mo1167c()) {
                    return;
                } else {
                    iMo1185u = abstractC0081bs.mo1185u();
                }
            } while (iMo1185u == this.f2549b);
            this.f2551d = iMo1185u;
            return;
        }
        if (i != 2) {
            throw g81.m3283b();
        }
        int iMo1166b = abstractC0081bs.mo1166b() + abstractC0081bs.mo1186v();
        do {
            ((x02) y61Var).add(Integer.valueOf(abstractC0081bs.mo1181q()));
        } while (abstractC0081bs.mo1166b() < iMo1166b);
        m1827V(iMo1166b);
    }

    /* JADX INFO: renamed from: M */
    public void m1818M(x61 x61Var) throws g81, f81 {
        int iMo620E;
        int iMo620E2;
        AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
        boolean z = x61Var instanceof bg1;
        int i = this.f2549b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    x61Var.add(Long.valueOf(abstractC0044as.mo617B()));
                    if (abstractC0044as.mo634k()) {
                        return;
                    } else {
                        iMo620E = abstractC0044as.mo620E();
                    }
                } while (iMo620E == this.f2549b);
                this.f2551d = iMo620E;
                return;
            }
            if (i2 != 2) {
                throw f81.m2994c();
            }
            int iMo632i = abstractC0044as.mo632i() + abstractC0044as.mo621F();
            do {
                x61Var.add(Long.valueOf(abstractC0044as.mo617B()));
            } while (abstractC0044as.mo632i() < iMo632i);
            m1827V(iMo632i);
            return;
        }
        bg1 bg1Var = (bg1) x61Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                bg1Var.m1042d(abstractC0044as.mo617B());
                if (abstractC0044as.mo634k()) {
                    return;
                } else {
                    iMo620E2 = abstractC0044as.mo620E();
                }
            } while (iMo620E2 == this.f2549b);
            this.f2551d = iMo620E2;
            return;
        }
        if (i3 != 2) {
            throw f81.m2994c();
        }
        int iMo632i2 = abstractC0044as.mo632i() + abstractC0044as.mo621F();
        do {
            bg1Var.m1042d(abstractC0044as.mo617B());
        } while (abstractC0044as.mo632i() < iMo632i2);
        m1827V(iMo632i2);
    }

    /* JADX INFO: renamed from: N */
    public void m1819N(y61 y61Var) throws g81, f81 {
        int iMo1185u;
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 0) {
            do {
                ((x02) y61Var).add(Long.valueOf(abstractC0081bs.mo1182r()));
                if (abstractC0081bs.mo1167c()) {
                    return;
                } else {
                    iMo1185u = abstractC0081bs.mo1185u();
                }
            } while (iMo1185u == this.f2549b);
            this.f2551d = iMo1185u;
            return;
        }
        if (i != 2) {
            throw g81.m3283b();
        }
        int iMo1166b = abstractC0081bs.mo1166b() + abstractC0081bs.mo1186v();
        do {
            ((x02) y61Var).add(Long.valueOf(abstractC0081bs.mo1182r()));
        } while (abstractC0081bs.mo1166b() < iMo1166b);
        m1827V(iMo1166b);
    }

    /* JADX INFO: renamed from: O */
    public void m1820O(x61 x61Var, boolean z) throws d81 {
        String strMo618C;
        int iMo620E;
        AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
        if ((this.f2549b & 7) != 2) {
            throw f81.m2994c();
        }
        do {
            if (z) {
                m1828W(2);
                strMo618C = abstractC0044as.mo619D();
            } else {
                m1828W(2);
                strMo618C = abstractC0044as.mo618C();
            }
            x61Var.add(strMo618C);
            if (abstractC0044as.mo634k()) {
                return;
            } else {
                iMo620E = abstractC0044as.mo620E();
            }
        } while (iMo620E == this.f2549b);
        this.f2551d = iMo620E;
    }

    /* JADX INFO: renamed from: P */
    public void m1821P(y61 y61Var, boolean z) throws e81 {
        String strMo1183s;
        int iMo1185u;
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f2552e;
        if ((this.f2549b & 7) != 2) {
            throw g81.m3283b();
        }
        do {
            if (z) {
                m1828W(2);
                strMo1183s = abstractC0081bs.mo1184t();
            } else {
                m1828W(2);
                strMo1183s = abstractC0081bs.mo1183s();
            }
            ((x02) y61Var).add(strMo1183s);
            if (abstractC0081bs.mo1167c()) {
                return;
            } else {
                iMo1185u = abstractC0081bs.mo1185u();
            }
        } while (iMo1185u == this.f2549b);
        this.f2551d = iMo1185u;
    }

    /* JADX INFO: renamed from: Q */
    public void m1822Q(x61 x61Var) throws g81, f81 {
        int iMo620E;
        int iMo620E2;
        AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
        boolean z = x61Var instanceof o61;
        int i = this.f2549b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    x61Var.add(Integer.valueOf(abstractC0044as.mo621F()));
                    if (abstractC0044as.mo634k()) {
                        return;
                    } else {
                        iMo620E = abstractC0044as.mo620E();
                    }
                } while (iMo620E == this.f2549b);
                this.f2551d = iMo620E;
                return;
            }
            if (i2 != 2) {
                throw f81.m2994c();
            }
            int iMo632i = abstractC0044as.mo632i() + abstractC0044as.mo621F();
            do {
                x61Var.add(Integer.valueOf(abstractC0044as.mo621F()));
            } while (abstractC0044as.mo632i() < iMo632i);
            m1827V(iMo632i);
            return;
        }
        o61 o61Var = (o61) x61Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                o61Var.m5805d(abstractC0044as.mo621F());
                if (abstractC0044as.mo634k()) {
                    return;
                } else {
                    iMo620E2 = abstractC0044as.mo620E();
                }
            } while (iMo620E2 == this.f2549b);
            this.f2551d = iMo620E2;
            return;
        }
        if (i3 != 2) {
            throw f81.m2994c();
        }
        int iMo632i2 = abstractC0044as.mo632i() + abstractC0044as.mo621F();
        do {
            o61Var.m5805d(abstractC0044as.mo621F());
        } while (abstractC0044as.mo632i() < iMo632i2);
        m1827V(iMo632i2);
    }

    /* JADX INFO: renamed from: R */
    public void m1823R(y61 y61Var) throws g81, f81 {
        int iMo1185u;
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 0) {
            do {
                ((x02) y61Var).add(Integer.valueOf(abstractC0081bs.mo1186v()));
                if (abstractC0081bs.mo1167c()) {
                    return;
                } else {
                    iMo1185u = abstractC0081bs.mo1185u();
                }
            } while (iMo1185u == this.f2549b);
            this.f2551d = iMo1185u;
            return;
        }
        if (i != 2) {
            throw g81.m3283b();
        }
        int iMo1166b = abstractC0081bs.mo1166b() + abstractC0081bs.mo1186v();
        do {
            ((x02) y61Var).add(Integer.valueOf(abstractC0081bs.mo1186v()));
        } while (abstractC0081bs.mo1166b() < iMo1166b);
        m1827V(iMo1166b);
    }

    /* JADX INFO: renamed from: S */
    public void m1824S(x61 x61Var) throws g81, f81 {
        int iMo620E;
        int iMo620E2;
        AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
        boolean z = x61Var instanceof bg1;
        int i = this.f2549b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    x61Var.add(Long.valueOf(abstractC0044as.mo622G()));
                    if (abstractC0044as.mo634k()) {
                        return;
                    } else {
                        iMo620E = abstractC0044as.mo620E();
                    }
                } while (iMo620E == this.f2549b);
                this.f2551d = iMo620E;
                return;
            }
            if (i2 != 2) {
                throw f81.m2994c();
            }
            int iMo632i = abstractC0044as.mo632i() + abstractC0044as.mo621F();
            do {
                x61Var.add(Long.valueOf(abstractC0044as.mo622G()));
            } while (abstractC0044as.mo632i() < iMo632i);
            m1827V(iMo632i);
            return;
        }
        bg1 bg1Var = (bg1) x61Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                bg1Var.m1042d(abstractC0044as.mo622G());
                if (abstractC0044as.mo634k()) {
                    return;
                } else {
                    iMo620E2 = abstractC0044as.mo620E();
                }
            } while (iMo620E2 == this.f2549b);
            this.f2551d = iMo620E2;
            return;
        }
        if (i3 != 2) {
            throw f81.m2994c();
        }
        int iMo632i2 = abstractC0044as.mo632i() + abstractC0044as.mo621F();
        do {
            bg1Var.m1042d(abstractC0044as.mo622G());
        } while (abstractC0044as.mo632i() < iMo632i2);
        m1827V(iMo632i2);
    }

    /* JADX INFO: renamed from: T */
    public void m1825T(y61 y61Var) throws g81, f81 {
        int iMo1185u;
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 0) {
            do {
                ((x02) y61Var).add(Long.valueOf(abstractC0081bs.mo1187w()));
                if (abstractC0081bs.mo1167c()) {
                    return;
                } else {
                    iMo1185u = abstractC0081bs.mo1185u();
                }
            } while (iMo1185u == this.f2549b);
            this.f2551d = iMo1185u;
            return;
        }
        if (i != 2) {
            throw g81.m3283b();
        }
        int iMo1166b = abstractC0081bs.mo1166b() + abstractC0081bs.mo1186v();
        do {
            ((x02) y61Var).add(Long.valueOf(abstractC0081bs.mo1187w()));
        } while (abstractC0081bs.mo1166b() < iMo1166b);
        m1827V(iMo1166b);
    }

    /* JADX INFO: renamed from: U */
    public void m1826U(int i, int i2, Object[] objArr) {
        int i3;
        Object obj;
        this.f2550c--;
        while (true) {
            int i4 = i + 1;
            while (true) {
                i3 = i4 & i2;
                obj = objArr[i3];
                if (obj != null) {
                    int iHashCode = obj.hashCode() * (-1640531527);
                    int i5 = (iHashCode ^ (iHashCode >>> 16)) & i2;
                    if (i > i3) {
                        if (i >= i5 && i5 > i3) {
                            break;
                        } else {
                            i4 = i3 + 1;
                        }
                    } else if (i >= i5 || i5 > i3) {
                        break;
                    } else {
                        i4 = i3 + 1;
                    }
                } else {
                    objArr[i] = null;
                    return;
                }
            }
            objArr[i] = obj;
            i = i3;
        }
    }

    /* JADX INFO: renamed from: V */
    public void m1827V(int i) throws g81, f81 {
        switch (this.f2548a) {
            case 0:
                if (((AbstractC0044as) this.f2552e).mo632i() != i) {
                    throw f81.m2998g();
                }
                return;
            default:
                if (((AbstractC0081bs) this.f2552e).mo1166b() != i) {
                    throw g81.m3286e();
                }
                return;
        }
    }

    /* JADX INFO: renamed from: W */
    public void m1828W(int i) {
        switch (this.f2548a) {
            case 0:
                if ((this.f2549b & 7) != i) {
                    throw f81.m2994c();
                }
                return;
            default:
                if ((this.f2549b & 7) != i) {
                    throw g81.m3283b();
                }
                return;
        }
    }

    /* JADX INFO: renamed from: X */
    public boolean m1829X() {
        int i;
        int i2;
        switch (this.f2548a) {
            case 0:
                AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
                if (abstractC0044as.mo634k() || (i = this.f2549b) == this.f2550c) {
                    return false;
                }
                return abstractC0044as.mo625J(i);
            default:
                AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f2552e;
                if (abstractC0081bs.mo1167c() || (i2 = this.f2549b) == this.f2550c) {
                    return false;
                }
                return abstractC0081bs.mo1188x(i2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1830a(ra0 ra0Var) {
        Object obj;
        Object obj2;
        Object[] objArr = (Object[]) this.f2552e;
        int i = this.f2549b;
        int iHashCode = ra0Var.hashCode() * (-1640531527);
        int i2 = (iHashCode ^ (iHashCode >>> 16)) & i;
        Object obj3 = objArr[i2];
        if (obj3 != null) {
            if (obj3.equals(ra0Var)) {
                return;
            }
            do {
                i2 = (i2 + 1) & i;
                obj2 = objArr[i2];
                if (obj2 == null) {
                }
            } while (!obj2.equals(ra0Var));
            return;
        }
        objArr[i2] = ra0Var;
        int i3 = this.f2550c + 1;
        this.f2550c = i3;
        if (i3 < this.f2551d) {
            return;
        }
        Object[] objArr2 = (Object[]) this.f2552e;
        int length = objArr2.length;
        int i4 = length << 1;
        int i5 = i4 - 1;
        Object[] objArr3 = new Object[i4];
        while (true) {
            int i6 = i3 - 1;
            if (i3 == 0) {
                this.f2549b = i5;
                this.f2551d = (int) (i4 * 0.75f);
                this.f2552e = objArr3;
                return;
            }
            do {
                length--;
                obj = objArr2[length];
            } while (obj == null);
            int iHashCode2 = obj.hashCode() * (-1640531527);
            int i7 = (iHashCode2 ^ (iHashCode2 >>> 16)) & i5;
            if (objArr3[i7] != null) {
                do {
                    i7 = (i7 + 1) & i5;
                } while (objArr3[i7] != null);
            }
            objArr3[i7] = objArr2[length];
            i3 = i6;
        }
    }

    /* JADX INFO: renamed from: a0 */
    public void m1831a0(sd3 sd3Var) throws vd3 {
        int iMo3241q;
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 1) {
            do {
                ((ce3) sd3Var).add(Long.valueOf(abstractC0370g1.mo3243s()));
                if (abstractC0370g1.mo3228a()) {
                    return;
                } else {
                    iMo3241q = abstractC0370g1.mo3241q();
                }
            } while (iMo3241q == this.f2549b);
            this.f2551d = iMo3241q;
            return;
        }
        if (i != 2) {
            xv2.m8658a();
            return;
        }
        int iMo3242r = abstractC0370g1.mo3242r();
        if ((iMo3242r & 7) != 0) {
            xv2.m8666i("Failed to parse the message.");
            return;
        }
        int iMo3233i = abstractC0370g1.mo3233i() + iMo3242r;
        while (abstractC0370g1.mo3233i() < iMo3233i) {
            ((ce3) sd3Var).add(Long.valueOf(abstractC0370g1.mo3243s()));
        }
        m1861p0(iMo3233i);
    }

    /* JADX INFO: renamed from: b */
    public void m1832b(int i, int i2) {
        if (i < 0) {
            pt1.m6581o("Layout positions must be non-negative");
            return;
        }
        if (i2 < 0) {
            pt1.m6581o("Pixel distance must be non-negative");
            return;
        }
        int i3 = this.f2551d;
        int i4 = i3 * 2;
        int[] iArr = (int[]) this.f2552e;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.f2552e = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i4 >= iArr.length) {
            int[] iArr3 = new int[i3 * 4];
            this.f2552e = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = (int[]) this.f2552e;
        iArr4[i4] = i;
        iArr4[i4 + 1] = i2;
        this.f2551d++;
    }

    /* JADX INFO: renamed from: b0 */
    public void m1833b0(sd3 sd3Var) throws vd3 {
        int iMo3241q;
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 2) {
            int iMo3242r = abstractC0370g1.mo3242r();
            if ((iMo3242r & 3) != 0) {
                xv2.m8666i("Failed to parse the message.");
                return;
            }
            int iMo3233i = abstractC0370g1.mo3233i() + iMo3242r;
            while (abstractC0370g1.mo3233i() < iMo3233i) {
                ((ce3) sd3Var).add(Float.valueOf(abstractC0370g1.mo3231f()));
            }
            m1861p0(iMo3233i);
            return;
        }
        if (i != 5) {
            xv2.m8658a();
            return;
        }
        do {
            ((ce3) sd3Var).add(Float.valueOf(abstractC0370g1.mo3231f()));
            if (abstractC0370g1.mo3228a()) {
                return;
            } else {
                iMo3241q = abstractC0370g1.mo3241q();
            }
        } while (iMo3241q == this.f2549b);
        this.f2551d = iMo3241q;
    }

    /* JADX INFO: renamed from: c */
    public int m1834c(int i, int i2) {
        d61 d61Var;
        int i3;
        if (i == 0) {
            return i2;
        }
        if (i2 == 0) {
            return i;
        }
        int i4 = i;
        while (true) {
            d61Var = ((d61[]) this.f2552e)[i4 >> 1];
            i3 = i4 & 1;
            int i5 = i3 == 0 ? d61Var.f2868b : d61Var.f2869c;
            if (i5 == 0) {
                break;
            }
            i4 = i5;
        }
        if (i3 == 0) {
            d61Var.f2868b = i2;
            return i;
        }
        d61Var.f2869c = i2;
        return i;
    }

    /* JADX INFO: renamed from: c0 */
    public void m1835c0(sd3 sd3Var, fe3 fe3Var, md3 md3Var) throws vd3 {
        int iMo3241q;
        int i = this.f2549b;
        if ((i & 7) != 3) {
            xv2.m8658a();
            return;
        }
        do {
            qd3 qd3VarZze = fe3Var.zze();
            m1857n0(qd3VarZze, fe3Var, md3Var);
            fe3Var.zzf(qd3VarZze);
            ((ce3) sd3Var).add(qd3VarZze);
            AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
            if (abstractC0370g1.mo3228a() || this.f2551d != 0) {
                return;
            } else {
                iMo3241q = abstractC0370g1.mo3241q();
            }
        } while (iMo3241q == i);
        this.f2551d = iMo3241q;
    }

    /* JADX INFO: renamed from: d */
    public void m1836d(RecyclerView recyclerView, boolean z) {
        this.f2551d = 0;
        int[] iArr = (int[]) this.f2552e;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        b52 b52Var = recyclerView.f785s;
        if (recyclerView.f783r == null || b52Var == null || !b52Var.f1162i) {
            return;
        }
        if (z) {
            if (!recyclerView.f761d.m4354l()) {
                b52Var.mo484i(recyclerView.f783r.mo3434a(), this);
            }
        } else if (!recyclerView.m503I()) {
            b52Var.mo483h(this.f2549b, this.f2550c, recyclerView.f774m0, this);
        }
        int i = this.f2551d;
        if (i > b52Var.f1163j) {
            b52Var.f1163j = i;
            b52Var.f1164k = z;
            recyclerView.f757b.m3625l();
        }
    }

    /* JADX INFO: renamed from: d0 */
    public void m1837d0(sd3 sd3Var) throws vd3 {
        int iMo3241q;
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 0) {
            do {
                ((ce3) sd3Var).add(Integer.valueOf(abstractC0370g1.mo3237m()));
                if (abstractC0370g1.mo3228a()) {
                    return;
                } else {
                    iMo3241q = abstractC0370g1.mo3241q();
                }
            } while (iMo3241q == this.f2549b);
            this.f2551d = iMo3241q;
            return;
        }
        if (i != 2) {
            xv2.m8658a();
            return;
        }
        int iMo3233i = abstractC0370g1.mo3233i() + abstractC0370g1.mo3242r();
        while (abstractC0370g1.mo3233i() < iMo3233i) {
            ((ce3) sd3Var).add(Integer.valueOf(abstractC0370g1.mo3237m()));
        }
        m1861p0(iMo3233i);
    }

    /* JADX INFO: renamed from: e */
    public int m1838e() {
        switch (this.f2548a) {
            case 0:
                int i = this.f2551d;
                if (i != 0) {
                    this.f2549b = i;
                    this.f2551d = 0;
                } else {
                    this.f2549b = ((AbstractC0044as) this.f2552e).mo620E();
                }
                int i2 = this.f2549b;
                if (i2 == 0 || i2 == this.f2550c) {
                    return Integer.MAX_VALUE;
                }
                return i2 >>> 3;
            default:
                int i3 = this.f2551d;
                if (i3 != 0) {
                    this.f2549b = i3;
                    this.f2551d = 0;
                } else {
                    this.f2549b = ((AbstractC0081bs) this.f2552e).mo1185u();
                }
                int i4 = this.f2549b;
                if (i4 == 0 || i4 == this.f2550c) {
                    return Integer.MAX_VALUE;
                }
                return i4 >>> 3;
        }
    }

    /* JADX INFO: renamed from: e0 */
    public void m1839e0(sd3 sd3Var) throws vd3 {
        int iMo3241q;
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 0) {
            do {
                ((ce3) sd3Var).add(Long.valueOf(abstractC0370g1.mo3244u()));
                if (abstractC0370g1.mo3228a()) {
                    return;
                } else {
                    iMo3241q = abstractC0370g1.mo3241q();
                }
            } while (iMo3241q == this.f2549b);
            this.f2551d = iMo3241q;
            return;
        }
        if (i != 2) {
            xv2.m8658a();
            return;
        }
        int iMo3233i = abstractC0370g1.mo3233i() + abstractC0370g1.mo3242r();
        while (abstractC0370g1.mo3233i() < iMo3233i) {
            ((ce3) sd3Var).add(Long.valueOf(abstractC0370g1.mo3244u()));
        }
        m1861p0(iMo3233i);
    }

    /* JADX INFO: renamed from: f */
    public void m1840f(Object obj, nd2 nd2Var, qi0 qi0Var) throws f81 {
        AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
        int i = abstractC0044as.f946a;
        int i2 = abstractC0044as.f947b;
        if (i + i2 >= abstractC0044as.f948c) {
            throw new f81("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i3 = this.f2550c;
        this.f2550c = ((this.f2549b >>> 3) << 3) | 4;
        abstractC0044as.f947b = i2 + 1;
        try {
            nd2Var.mo4525f(obj, this, qi0Var);
            if (this.f2549b != this.f2550c) {
                throw f81.m2997f();
            }
            abstractC0044as.f947b--;
            this.f2550c = i3;
        } catch (Throwable th) {
            abstractC0044as.f947b--;
            this.f2550c = i3;
            throw th;
        }
    }

    /* JADX INFO: renamed from: f0 */
    public void m1841f0(sd3 sd3Var, fe3 fe3Var, md3 md3Var) throws vd3 {
        int iMo3241q;
        int i = this.f2549b;
        if ((i & 7) != 2) {
            xv2.m8658a();
            return;
        }
        do {
            qd3 qd3VarZze = fe3Var.zze();
            m1859o0(qd3VarZze, fe3Var, md3Var);
            fe3Var.zzf(qd3VarZze);
            ((ce3) sd3Var).add(qd3VarZze);
            AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
            if (abstractC0370g1.mo3228a() || this.f2551d != 0) {
                return;
            } else {
                iMo3241q = abstractC0370g1.mo3241q();
            }
        } while (iMo3241q == i);
        this.f2551d = iMo3241q;
    }

    /* JADX INFO: renamed from: g */
    public void m1842g(Object obj, od2 od2Var, ri0 ri0Var) {
        int i = this.f2550c;
        this.f2550c = ((this.f2549b >>> 3) << 3) | 4;
        try {
            od2Var.mo4824f(obj, this, ri0Var);
            if (this.f2549b != this.f2550c) {
                throw new g81("Failed to parse the message.");
            }
            this.f2550c = i;
        } catch (Throwable th) {
            this.f2550c = i;
            throw th;
        }
    }

    /* JADX INFO: renamed from: g0 */
    public void m1843g0(sd3 sd3Var) throws vd3 {
        int iMo3241q;
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 2) {
            int iMo3242r = abstractC0370g1.mo3242r();
            if ((iMo3242r & 3) != 0) {
                xv2.m8666i("Failed to parse the message.");
                return;
            }
            int iMo3233i = abstractC0370g1.mo3233i() + iMo3242r;
            while (abstractC0370g1.mo3233i() < iMo3233i) {
                ((ce3) sd3Var).add(Integer.valueOf(abstractC0370g1.mo3239o()));
            }
            m1861p0(iMo3233i);
            return;
        }
        if (i != 5) {
            xv2.m8658a();
            return;
        }
        do {
            ((ce3) sd3Var).add(Integer.valueOf(abstractC0370g1.mo3239o()));
            if (abstractC0370g1.mo3228a()) {
                return;
            } else {
                iMo3241q = abstractC0370g1.mo3241q();
            }
        } while (iMo3241q == this.f2549b);
        this.f2551d = iMo3241q;
    }

    /* JADX INFO: renamed from: h */
    public void m1844h(Object obj, nd2 nd2Var, qi0 qi0Var) throws f81 {
        AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
        int iMo621F = abstractC0044as.mo621F();
        if (abstractC0044as.f946a + abstractC0044as.f947b >= abstractC0044as.f948c) {
            throw new f81("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iMo636o = abstractC0044as.mo636o(iMo621F);
        abstractC0044as.f946a++;
        nd2Var.mo4525f(obj, this, qi0Var);
        abstractC0044as.mo629d(0);
        abstractC0044as.f946a--;
        abstractC0044as.mo635n(iMo636o);
    }

    /* JADX INFO: renamed from: h0 */
    public void m1845h0(sd3 sd3Var) throws vd3 {
        int iMo3241q;
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 1) {
            do {
                ((ce3) sd3Var).add(Long.valueOf(abstractC0370g1.mo3245v()));
                if (abstractC0370g1.mo3228a()) {
                    return;
                } else {
                    iMo3241q = abstractC0370g1.mo3241q();
                }
            } while (iMo3241q == this.f2549b);
            this.f2551d = iMo3241q;
            return;
        }
        if (i != 2) {
            xv2.m8658a();
            return;
        }
        int iMo3242r = abstractC0370g1.mo3242r();
        if ((iMo3242r & 7) != 0) {
            xv2.m8666i("Failed to parse the message.");
            return;
        }
        int iMo3233i = abstractC0370g1.mo3233i() + iMo3242r;
        while (abstractC0370g1.mo3233i() < iMo3233i) {
            ((ce3) sd3Var).add(Long.valueOf(abstractC0370g1.mo3245v()));
        }
        m1861p0(iMo3233i);
    }

    /* JADX INFO: renamed from: i */
    public void m1846i(Object obj, od2 od2Var, ri0 ri0Var) throws g81 {
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f2552e;
        int iMo1186v = abstractC0081bs.mo1186v();
        if (abstractC0081bs.f1420b >= 100) {
            throw new g81("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iMo1169e = abstractC0081bs.mo1169e(iMo1186v);
        abstractC0081bs.f1420b++;
        od2Var.mo4824f(obj, this, ri0Var);
        abstractC0081bs.mo1165a(0);
        abstractC0081bs.f1420b--;
        abstractC0081bs.mo1168d(iMo1169e);
    }

    /* JADX INFO: renamed from: i0 */
    public void m1847i0(sd3 sd3Var) throws vd3 {
        int iMo3241q;
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 0) {
            do {
                ((ce3) sd3Var).add(Integer.valueOf(abstractC0370g1.mo3240p()));
                if (abstractC0370g1.mo3228a()) {
                    return;
                } else {
                    iMo3241q = abstractC0370g1.mo3241q();
                }
            } while (iMo3241q == this.f2549b);
            this.f2551d = iMo3241q;
            return;
        }
        if (i != 2) {
            xv2.m8658a();
            return;
        }
        int iMo3233i = abstractC0370g1.mo3233i() + abstractC0370g1.mo3242r();
        while (abstractC0370g1.mo3233i() < iMo3233i) {
            ((ce3) sd3Var).add(Integer.valueOf(abstractC0370g1.mo3240p()));
        }
        m1861p0(iMo3233i);
    }

    /* JADX INFO: renamed from: j */
    public void m1848j(int i, int i2) {
        while (i != 0) {
            d61 d61Var = ((d61[]) this.f2552e)[i >> 1];
            if ((i & 1) == 0) {
                i = d61Var.f2868b;
                d61Var.f2868b = i2;
            } else {
                i = d61Var.f2869c;
                d61Var.f2869c = i2;
            }
        }
    }

    /* JADX INFO: renamed from: j0 */
    public void m1849j0(sd3 sd3Var) throws vd3 {
        int iMo3241q;
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 0) {
            do {
                ((ce3) sd3Var).add(Long.valueOf(abstractC0370g1.mo3246w()));
                if (abstractC0370g1.mo3228a()) {
                    return;
                } else {
                    iMo3241q = abstractC0370g1.mo3241q();
                }
            } while (iMo3241q == this.f2549b);
            this.f2551d = iMo3241q;
            return;
        }
        if (i != 2) {
            xv2.m8658a();
            return;
        }
        int iMo3233i = abstractC0370g1.mo3233i() + abstractC0370g1.mo3242r();
        while (abstractC0370g1.mo3233i() < iMo3233i) {
            ((ce3) sd3Var).add(Long.valueOf(abstractC0370g1.mo3246w()));
        }
        m1861p0(iMo3233i);
    }

    /* JADX INFO: renamed from: k */
    public void m1850k(x61 x61Var) throws g81, f81 {
        int iMo620E;
        int iMo620E2;
        AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
        boolean z = x61Var instanceof AbstractC0913ui;
        int i = this.f2549b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    x61Var.add(Boolean.valueOf(abstractC0044as.mo637p()));
                    if (abstractC0044as.mo634k()) {
                        return;
                    } else {
                        iMo620E = abstractC0044as.mo620E();
                    }
                } while (iMo620E == this.f2549b);
                this.f2551d = iMo620E;
                return;
            }
            if (i2 != 2) {
                throw f81.m2994c();
            }
            int iMo632i = abstractC0044as.mo632i() + abstractC0044as.mo621F();
            do {
                x61Var.add(Boolean.valueOf(abstractC0044as.mo637p()));
            } while (abstractC0044as.mo632i() < iMo632i);
            m1827V(iMo632i);
            return;
        }
        AbstractC0913ui abstractC0913ui = (AbstractC0913ui) x61Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                abstractC0913ui.m7718d(abstractC0044as.mo637p());
                if (abstractC0044as.mo634k()) {
                    return;
                } else {
                    iMo620E2 = abstractC0044as.mo620E();
                }
            } while (iMo620E2 == this.f2549b);
            this.f2551d = iMo620E2;
            return;
        }
        if (i3 != 2) {
            throw f81.m2994c();
        }
        int iMo632i2 = abstractC0044as.mo632i() + abstractC0044as.mo621F();
        do {
            abstractC0913ui.m7718d(abstractC0044as.mo637p());
        } while (abstractC0044as.mo632i() < iMo632i2);
        m1827V(iMo632i2);
    }

    /* JADX INFO: renamed from: k0 */
    public void m1851k0(sd3 sd3Var, boolean z) throws ud3 {
        String strMo3249z;
        int iMo3241q;
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
        if ((this.f2549b & 7) != 2) {
            xv2.m8658a();
            return;
        }
        do {
            if (z) {
                m1863q0(2);
                strMo3249z = abstractC0370g1.mo3225A();
            } else {
                m1863q0(2);
                strMo3249z = abstractC0370g1.mo3249z();
            }
            ((ce3) sd3Var).add(strMo3249z);
            if (abstractC0370g1.mo3228a()) {
                return;
            } else {
                iMo3241q = abstractC0370g1.mo3241q();
            }
        } while (iMo3241q == this.f2549b);
        this.f2551d = iMo3241q;
    }

    /* JADX INFO: renamed from: l */
    public void m1852l(y61 y61Var) throws g81, f81 {
        int iMo1185u;
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 0) {
            do {
                ((x02) y61Var).add(Boolean.valueOf(abstractC0081bs.mo1170f()));
                if (abstractC0081bs.mo1167c()) {
                    return;
                } else {
                    iMo1185u = abstractC0081bs.mo1185u();
                }
            } while (iMo1185u == this.f2549b);
            this.f2551d = iMo1185u;
            return;
        }
        if (i != 2) {
            throw g81.m3283b();
        }
        int iMo1166b = abstractC0081bs.mo1166b() + abstractC0081bs.mo1186v();
        do {
            ((x02) y61Var).add(Boolean.valueOf(abstractC0081bs.mo1170f()));
        } while (abstractC0081bs.mo1166b() < iMo1166b);
        m1827V(iMo1166b);
    }

    /* JADX INFO: renamed from: l0 */
    public void m1853l0(sd3 sd3Var) throws vd3 {
        int iMo3241q;
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 0) {
            do {
                ((ce3) sd3Var).add(Integer.valueOf(abstractC0370g1.mo3242r()));
                if (abstractC0370g1.mo3228a()) {
                    return;
                } else {
                    iMo3241q = abstractC0370g1.mo3241q();
                }
            } while (iMo3241q == this.f2549b);
            this.f2551d = iMo3241q;
            return;
        }
        if (i != 2) {
            xv2.m8658a();
            return;
        }
        int iMo3233i = abstractC0370g1.mo3233i() + abstractC0370g1.mo3242r();
        while (abstractC0370g1.mo3233i() < iMo3233i) {
            ((ce3) sd3Var).add(Integer.valueOf(abstractC0370g1.mo3242r()));
        }
        m1861p0(iMo3233i);
    }

    /* JADX INFO: renamed from: m */
    public C0022al m1854m() {
        m1828W(2);
        return ((AbstractC0081bs) this.f2552e).mo1171g();
    }

    /* JADX INFO: renamed from: m0 */
    public void m1855m0(sd3 sd3Var) throws vd3 {
        int iMo3241q;
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 0) {
            do {
                ((ce3) sd3Var).add(Long.valueOf(abstractC0370g1.mo3247x()));
                if (abstractC0370g1.mo3228a()) {
                    return;
                } else {
                    iMo3241q = abstractC0370g1.mo3241q();
                }
            } while (iMo3241q == this.f2549b);
            this.f2551d = iMo3241q;
            return;
        }
        if (i != 2) {
            xv2.m8658a();
            return;
        }
        int iMo3233i = abstractC0370g1.mo3233i() + abstractC0370g1.mo3242r();
        while (abstractC0370g1.mo3233i() < iMo3233i) {
            ((ce3) sd3Var).add(Long.valueOf(abstractC0370g1.mo3247x()));
        }
        m1861p0(iMo3233i);
    }

    /* JADX INFO: renamed from: n */
    public AbstractC0074bl m1856n() {
        m1828W(2);
        return ((AbstractC0044as) this.f2552e).mo638q();
    }

    /* JADX INFO: renamed from: n0 */
    public void m1857n0(Object obj, fe3 fe3Var, md3 md3Var) throws vd3 {
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
        int i = abstractC0370g1.f4324a;
        int i2 = abstractC0370g1.f4325b;
        if (i + i2 >= 100) {
            xv2.m8666i("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return;
        }
        int i3 = this.f2550c;
        this.f2550c = ((this.f2549b >>> 3) << 3) | 4;
        abstractC0370g1.f4325b = i2 + 1;
        try {
            fe3Var.mo176b(obj, this, md3Var);
            if (this.f2549b != this.f2550c) {
                throw new vd3("Failed to parse the message.");
            }
            abstractC0370g1.f4325b--;
            this.f2550c = i3;
        } catch (Throwable th) {
            abstractC0370g1.f4325b--;
            this.f2550c = i3;
            throw th;
        }
    }

    /* JADX INFO: renamed from: o */
    public void m1858o(x61 x61Var) throws d81 {
        int iMo620E;
        AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
        if ((this.f2549b & 7) != 2) {
            throw f81.m2994c();
        }
        do {
            x61Var.add(m1856n());
            if (abstractC0044as.mo634k()) {
                return;
            } else {
                iMo620E = abstractC0044as.mo620E();
            }
        } while (iMo620E == this.f2549b);
        this.f2551d = iMo620E;
    }

    /* JADX INFO: renamed from: o0 */
    public void m1859o0(Object obj, fe3 fe3Var, md3 md3Var) throws vd3 {
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
        int iMo3238n = abstractC0370g1.mo3238n();
        if (abstractC0370g1.f4324a + abstractC0370g1.f4325b >= 100) {
            xv2.m8666i("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return;
        }
        int iMo3234j = abstractC0370g1.mo3234j(iMo3238n);
        abstractC0370g1.f4324a++;
        fe3Var.mo176b(obj, this, md3Var);
        abstractC0370g1.mo3226B();
        abstractC0370g1.f4324a--;
        if (abstractC0370g1.mo3232h() == 0) {
            abstractC0370g1.mo3227C(iMo3234j);
        } else {
            xv2.m8666i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    /* JADX INFO: renamed from: p */
    public void m1860p(y61 y61Var) throws e81 {
        int iMo1185u;
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f2552e;
        if ((this.f2549b & 7) != 2) {
            throw g81.m3283b();
        }
        do {
            ((x02) y61Var).add(m1854m());
            if (abstractC0081bs.mo1167c()) {
                return;
            } else {
                iMo1185u = abstractC0081bs.mo1185u();
            }
        } while (iMo1185u == this.f2549b);
        this.f2551d = iMo1185u;
    }

    /* JADX INFO: renamed from: p0 */
    public void m1861p0(int i) throws vd3 {
        if (((AbstractC0370g1) this.f2552e).mo3233i() == i) {
            return;
        }
        xv2.m8666i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: q */
    public void m1862q(x61 x61Var) throws f81 {
        int iMo620E;
        int iMo620E2;
        AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
        boolean z = x61Var instanceof zb0;
        int i = this.f2549b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    x61Var.add(Double.valueOf(abstractC0044as.mo639r()));
                    if (abstractC0044as.mo634k()) {
                        return;
                    } else {
                        iMo620E = abstractC0044as.mo620E();
                    }
                } while (iMo620E == this.f2549b);
                this.f2551d = iMo620E;
                return;
            }
            if (i2 != 2) {
                throw f81.m2994c();
            }
            int iMo621F = abstractC0044as.mo621F();
            m1805Z(iMo621F);
            int iMo632i = abstractC0044as.mo632i() + iMo621F;
            do {
                x61Var.add(Double.valueOf(abstractC0044as.mo639r()));
            } while (abstractC0044as.mo632i() < iMo632i);
            return;
        }
        zb0 zb0Var = (zb0) x61Var;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                zb0Var.m9109d(abstractC0044as.mo639r());
                if (abstractC0044as.mo634k()) {
                    return;
                } else {
                    iMo620E2 = abstractC0044as.mo620E();
                }
            } while (iMo620E2 == this.f2549b);
            this.f2551d = iMo620E2;
            return;
        }
        if (i3 != 2) {
            throw f81.m2994c();
        }
        int iMo621F2 = abstractC0044as.mo621F();
        m1805Z(iMo621F2);
        int iMo632i2 = abstractC0044as.mo632i() + iMo621F2;
        do {
            zb0Var.m9109d(abstractC0044as.mo639r());
        } while (abstractC0044as.mo632i() < iMo632i2);
    }

    /* JADX INFO: renamed from: q0 */
    public void m1863q0(int i) {
        if ((this.f2549b & 7) == i) {
            return;
        }
        xv2.m8658a();
    }

    /* JADX INFO: renamed from: r */
    public void m1864r(y61 y61Var) throws g81 {
        int iMo1185u;
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 1) {
            do {
                ((x02) y61Var).add(Double.valueOf(abstractC0081bs.mo1172h()));
                if (abstractC0081bs.mo1167c()) {
                    return;
                } else {
                    iMo1185u = abstractC0081bs.mo1185u();
                }
            } while (iMo1185u == this.f2549b);
            this.f2551d = iMo1185u;
            return;
        }
        if (i != 2) {
            throw g81.m3283b();
        }
        int iMo1186v = abstractC0081bs.mo1186v();
        if ((iMo1186v & 7) != 0) {
            throw new g81("Failed to parse the message.");
        }
        int iMo1166b = abstractC0081bs.mo1166b() + iMo1186v;
        do {
            ((x02) y61Var).add(Double.valueOf(abstractC0081bs.mo1172h()));
        } while (abstractC0081bs.mo1166b() < iMo1166b);
    }

    /* JADX INFO: renamed from: r0 */
    public int m1865r0() {
        int iMo3241q = this.f2551d;
        if (iMo3241q != 0) {
            this.f2549b = iMo3241q;
            this.f2551d = 0;
        } else {
            iMo3241q = ((AbstractC0370g1) this.f2552e).mo3241q();
            this.f2549b = iMo3241q;
        }
        if (iMo3241q == 0 || iMo3241q == this.f2550c) {
            return Integer.MAX_VALUE;
        }
        return iMo3241q >>> 3;
    }

    /* JADX INFO: renamed from: s */
    public void m1866s(x61 x61Var) throws g81, f81 {
        int iMo620E;
        int iMo620E2;
        AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
        boolean z = x61Var instanceof o61;
        int i = this.f2549b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    x61Var.add(Integer.valueOf(abstractC0044as.mo640s()));
                    if (abstractC0044as.mo634k()) {
                        return;
                    } else {
                        iMo620E = abstractC0044as.mo620E();
                    }
                } while (iMo620E == this.f2549b);
                this.f2551d = iMo620E;
                return;
            }
            if (i2 != 2) {
                throw f81.m2994c();
            }
            int iMo632i = abstractC0044as.mo632i() + abstractC0044as.mo621F();
            do {
                x61Var.add(Integer.valueOf(abstractC0044as.mo640s()));
            } while (abstractC0044as.mo632i() < iMo632i);
            m1827V(iMo632i);
            return;
        }
        o61 o61Var = (o61) x61Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                o61Var.m5805d(abstractC0044as.mo640s());
                if (abstractC0044as.mo634k()) {
                    return;
                } else {
                    iMo620E2 = abstractC0044as.mo620E();
                }
            } while (iMo620E2 == this.f2549b);
            this.f2551d = iMo620E2;
            return;
        }
        if (i3 != 2) {
            throw f81.m2994c();
        }
        int iMo632i2 = abstractC0044as.mo632i() + abstractC0044as.mo621F();
        do {
            o61Var.m5805d(abstractC0044as.mo640s());
        } while (abstractC0044as.mo632i() < iMo632i2);
        m1827V(iMo632i2);
    }

    /* JADX INFO: renamed from: s0 */
    public void m1867s0(sd3 sd3Var) throws vd3 {
        int iMo3241q;
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 0) {
            do {
                ((ce3) sd3Var).add(Boolean.valueOf(abstractC0370g1.mo3229c()));
                if (abstractC0370g1.mo3228a()) {
                    return;
                } else {
                    iMo3241q = abstractC0370g1.mo3241q();
                }
            } while (iMo3241q == this.f2549b);
            this.f2551d = iMo3241q;
            return;
        }
        if (i != 2) {
            xv2.m8658a();
            return;
        }
        int iMo3233i = abstractC0370g1.mo3233i() + abstractC0370g1.mo3242r();
        while (abstractC0370g1.mo3233i() < iMo3233i) {
            ((ce3) sd3Var).add(Boolean.valueOf(abstractC0370g1.mo3229c()));
        }
        m1861p0(iMo3233i);
    }

    /* JADX INFO: renamed from: t */
    public void m1868t(y61 y61Var) throws g81, f81 {
        int iMo1185u;
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 0) {
            do {
                ((x02) y61Var).add(Integer.valueOf(abstractC0081bs.mo1173i()));
                if (abstractC0081bs.mo1167c()) {
                    return;
                } else {
                    iMo1185u = abstractC0081bs.mo1185u();
                }
            } while (iMo1185u == this.f2549b);
            this.f2551d = iMo1185u;
            return;
        }
        if (i != 2) {
            throw g81.m3283b();
        }
        int iMo1166b = abstractC0081bs.mo1166b() + abstractC0081bs.mo1186v();
        do {
            ((x02) y61Var).add(Integer.valueOf(abstractC0081bs.mo1173i()));
        } while (abstractC0081bs.mo1166b() < iMo1166b);
        m1827V(iMo1166b);
    }

    /* JADX INFO: renamed from: t0 */
    public void m1869t0(sd3 sd3Var) throws ud3 {
        int iMo3241q;
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
        if ((this.f2549b & 7) != 2) {
            xv2.m8658a();
            return;
        }
        do {
            m1863q0(2);
            ((ce3) sd3Var).add(abstractC0370g1.mo3248y());
            if (abstractC0370g1.mo3228a()) {
                return;
            } else {
                iMo3241q = abstractC0370g1.mo3241q();
            }
        } while (iMo3241q == this.f2549b);
        this.f2551d = iMo3241q;
    }

    public String toString() {
        switch (this.f2548a) {
            case 4:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < this.f2549b; i++) {
                    int length = sb.length();
                    sb.append(i);
                    if (i == this.f2550c) {
                        sb.append('*');
                    }
                    sb.append("        ".substring(sb.length() - length));
                    sb.append(((d61[]) this.f2552e)[i]);
                    sb.append('\n');
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public Object m1870u(n33 n33Var, Class cls, qi0 qi0Var) throws f81 {
        AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
        switch (n33Var.ordinal()) {
            case 0:
                m1828W(1);
                return Double.valueOf(abstractC0044as.mo639r());
            case 1:
                m1828W(5);
                return Float.valueOf(abstractC0044as.mo643v());
            case 2:
                m1828W(0);
                return Long.valueOf(abstractC0044as.mo645x());
            case 3:
                m1828W(0);
                return Long.valueOf(abstractC0044as.mo622G());
            case 4:
                m1828W(0);
                return Integer.valueOf(abstractC0044as.mo644w());
            case 5:
                m1828W(1);
                return Long.valueOf(abstractC0044as.mo642u());
            case 6:
                m1828W(5);
                return Integer.valueOf(abstractC0044as.mo641t());
            case 7:
                m1828W(0);
                return Boolean.valueOf(abstractC0044as.mo637p());
            case 8:
                m1828W(2);
                return abstractC0044as.mo619D();
            case 9:
            default:
                pt1.m6581o("unsupported field type.");
                return null;
            case 10:
                m1828W(2);
                nd2 nd2VarM7612a = u02.f12596c.m7612a(cls);
                kw0 kw0VarMo4523d = nd2VarM7612a.mo4523d();
                m1844h(kw0VarMo4523d, nd2VarM7612a, qi0Var);
                nd2VarM7612a.mo4521b(kw0VarMo4523d);
                return kw0VarMo4523d;
            case 11:
                return m1856n();
            case 12:
                m1828W(0);
                return Integer.valueOf(abstractC0044as.mo621F());
            case 13:
                m1828W(0);
                return Integer.valueOf(abstractC0044as.mo640s());
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                m1828W(5);
                return Integer.valueOf(abstractC0044as.mo646y());
            case 15:
                m1828W(1);
                return Long.valueOf(abstractC0044as.mo647z());
            case 16:
                m1828W(0);
                return Integer.valueOf(abstractC0044as.mo616A());
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                m1828W(0);
                return Long.valueOf(abstractC0044as.mo617B());
        }
    }

    /* JADX INFO: renamed from: u0 */
    public void m1871u0(sd3 sd3Var) throws vd3 {
        int iMo3241q;
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 1) {
            do {
                ((ce3) sd3Var).add(Double.valueOf(abstractC0370g1.mo3230e()));
                if (abstractC0370g1.mo3228a()) {
                    return;
                } else {
                    iMo3241q = abstractC0370g1.mo3241q();
                }
            } while (iMo3241q == this.f2549b);
            this.f2551d = iMo3241q;
            return;
        }
        if (i != 2) {
            xv2.m8658a();
            return;
        }
        int iMo3242r = abstractC0370g1.mo3242r();
        if ((iMo3242r & 7) != 0) {
            xv2.m8666i("Failed to parse the message.");
            return;
        }
        int iMo3233i = abstractC0370g1.mo3233i() + iMo3242r;
        while (abstractC0370g1.mo3233i() < iMo3233i) {
            ((ce3) sd3Var).add(Double.valueOf(abstractC0370g1.mo3230e()));
        }
        m1861p0(iMo3233i);
    }

    /* JADX INFO: renamed from: v */
    public Object m1872v(o33 o33Var, Class cls, ri0 ri0Var) throws g81 {
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f2552e;
        switch (o33Var.ordinal()) {
            case 0:
                m1828W(1);
                return Double.valueOf(abstractC0081bs.mo1172h());
            case 1:
                m1828W(5);
                return Float.valueOf(abstractC0081bs.mo1176l());
            case 2:
                m1828W(0);
                return Long.valueOf(abstractC0081bs.mo1178n());
            case 3:
                m1828W(0);
                return Long.valueOf(abstractC0081bs.mo1187w());
            case 4:
                m1828W(0);
                return Integer.valueOf(abstractC0081bs.mo1177m());
            case 5:
                m1828W(1);
                return Long.valueOf(abstractC0081bs.mo1175k());
            case 6:
                m1828W(5);
                return Integer.valueOf(abstractC0081bs.mo1174j());
            case 7:
                m1828W(0);
                return Boolean.valueOf(abstractC0081bs.mo1170f());
            case 8:
                m1828W(2);
                return abstractC0081bs.mo1184t();
            case 9:
            default:
                pt1.m6581o("unsupported field type.");
                return null;
            case 10:
                m1828W(2);
                od2 od2VarM7854a = v02.f13073c.m7854a(cls);
                lw0 lw0VarMo4822d = od2VarM7854a.mo4822d();
                m1846i(lw0VarMo4822d, od2VarM7854a, ri0Var);
                od2VarM7854a.mo4820b(lw0VarMo4822d);
                return lw0VarMo4822d;
            case 11:
                return m1854m();
            case 12:
                m1828W(0);
                return Integer.valueOf(abstractC0081bs.mo1186v());
            case 13:
                m1828W(0);
                return Integer.valueOf(abstractC0081bs.mo1173i());
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                m1828W(5);
                return Integer.valueOf(abstractC0081bs.mo1179o());
            case 15:
                m1828W(1);
                return Long.valueOf(abstractC0081bs.mo1180p());
            case 16:
                m1828W(0);
                return Integer.valueOf(abstractC0081bs.mo1181q());
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                m1828W(0);
                return Long.valueOf(abstractC0081bs.mo1182r());
        }
    }

    /* JADX INFO: renamed from: v0 */
    public void m1873v0(sd3 sd3Var) throws vd3 {
        int iMo3241q;
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 0) {
            do {
                ((ce3) sd3Var).add(Integer.valueOf(abstractC0370g1.mo3235k()));
                if (abstractC0370g1.mo3228a()) {
                    return;
                } else {
                    iMo3241q = abstractC0370g1.mo3241q();
                }
            } while (iMo3241q == this.f2549b);
            this.f2551d = iMo3241q;
            return;
        }
        if (i != 2) {
            xv2.m8658a();
            return;
        }
        int iMo3233i = abstractC0370g1.mo3233i() + abstractC0370g1.mo3242r();
        while (abstractC0370g1.mo3233i() < iMo3233i) {
            ((ce3) sd3Var).add(Integer.valueOf(abstractC0370g1.mo3235k()));
        }
        m1861p0(iMo3233i);
    }

    /* JADX INFO: renamed from: w */
    public void m1874w(x61 x61Var) throws f81 {
        int iMo620E;
        int iMo620E2;
        AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
        boolean z = x61Var instanceof o61;
        int i = this.f2549b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iMo621F = abstractC0044as.mo621F();
                m1804Y(iMo621F);
                int iMo632i = abstractC0044as.mo632i() + iMo621F;
                do {
                    x61Var.add(Integer.valueOf(abstractC0044as.mo641t()));
                } while (abstractC0044as.mo632i() < iMo632i);
                return;
            }
            if (i2 != 5) {
                throw f81.m2994c();
            }
            do {
                x61Var.add(Integer.valueOf(abstractC0044as.mo641t()));
                if (abstractC0044as.mo634k()) {
                    return;
                } else {
                    iMo620E = abstractC0044as.mo620E();
                }
            } while (iMo620E == this.f2549b);
            this.f2551d = iMo620E;
            return;
        }
        o61 o61Var = (o61) x61Var;
        int i3 = i & 7;
        if (i3 == 2) {
            int iMo621F2 = abstractC0044as.mo621F();
            m1804Y(iMo621F2);
            int iMo632i2 = abstractC0044as.mo632i() + iMo621F2;
            do {
                o61Var.m5805d(abstractC0044as.mo641t());
            } while (abstractC0044as.mo632i() < iMo632i2);
            return;
        }
        if (i3 != 5) {
            throw f81.m2994c();
        }
        do {
            o61Var.m5805d(abstractC0044as.mo641t());
            if (abstractC0044as.mo634k()) {
                return;
            } else {
                iMo620E2 = abstractC0044as.mo620E();
            }
        } while (iMo620E2 == this.f2549b);
        this.f2551d = iMo620E2;
    }

    /* JADX INFO: renamed from: w0 */
    public void m1875w0(sd3 sd3Var) throws vd3 {
        int iMo3241q;
        AbstractC0370g1 abstractC0370g1 = (AbstractC0370g1) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 2) {
            int iMo3242r = abstractC0370g1.mo3242r();
            if ((iMo3242r & 3) != 0) {
                xv2.m8666i("Failed to parse the message.");
                return;
            }
            int iMo3233i = abstractC0370g1.mo3233i() + iMo3242r;
            while (abstractC0370g1.mo3233i() < iMo3233i) {
                ((ce3) sd3Var).add(Integer.valueOf(abstractC0370g1.mo3236l()));
            }
            m1861p0(iMo3233i);
            return;
        }
        if (i != 5) {
            xv2.m8658a();
            return;
        }
        do {
            ((ce3) sd3Var).add(Integer.valueOf(abstractC0370g1.mo3236l()));
            if (abstractC0370g1.mo3228a()) {
                return;
            } else {
                iMo3241q = abstractC0370g1.mo3241q();
            }
        } while (iMo3241q == this.f2549b);
        this.f2551d = iMo3241q;
    }

    /* JADX INFO: renamed from: x */
    public void m1876x(y61 y61Var) throws g81 {
        int iMo1185u;
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 2) {
            int iMo1186v = abstractC0081bs.mo1186v();
            if ((iMo1186v & 3) != 0) {
                throw new g81("Failed to parse the message.");
            }
            int iMo1166b = abstractC0081bs.mo1166b() + iMo1186v;
            do {
                ((x02) y61Var).add(Integer.valueOf(abstractC0081bs.mo1174j()));
            } while (abstractC0081bs.mo1166b() < iMo1166b);
            return;
        }
        if (i != 5) {
            throw g81.m3283b();
        }
        do {
            ((x02) y61Var).add(Integer.valueOf(abstractC0081bs.mo1174j()));
            if (abstractC0081bs.mo1167c()) {
                return;
            } else {
                iMo1185u = abstractC0081bs.mo1185u();
            }
        } while (iMo1185u == this.f2549b);
        this.f2551d = iMo1185u;
    }

    /* JADX INFO: renamed from: y */
    public void m1877y(x61 x61Var) throws f81 {
        int iMo620E;
        int iMo620E2;
        AbstractC0044as abstractC0044as = (AbstractC0044as) this.f2552e;
        boolean z = x61Var instanceof bg1;
        int i = this.f2549b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    x61Var.add(Long.valueOf(abstractC0044as.mo642u()));
                    if (abstractC0044as.mo634k()) {
                        return;
                    } else {
                        iMo620E = abstractC0044as.mo620E();
                    }
                } while (iMo620E == this.f2549b);
                this.f2551d = iMo620E;
                return;
            }
            if (i2 != 2) {
                throw f81.m2994c();
            }
            int iMo621F = abstractC0044as.mo621F();
            m1805Z(iMo621F);
            int iMo632i = abstractC0044as.mo632i() + iMo621F;
            do {
                x61Var.add(Long.valueOf(abstractC0044as.mo642u()));
            } while (abstractC0044as.mo632i() < iMo632i);
            return;
        }
        bg1 bg1Var = (bg1) x61Var;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                bg1Var.m1042d(abstractC0044as.mo642u());
                if (abstractC0044as.mo634k()) {
                    return;
                } else {
                    iMo620E2 = abstractC0044as.mo620E();
                }
            } while (iMo620E2 == this.f2549b);
            this.f2551d = iMo620E2;
            return;
        }
        if (i3 != 2) {
            throw f81.m2994c();
        }
        int iMo621F2 = abstractC0044as.mo621F();
        m1805Z(iMo621F2);
        int iMo632i2 = abstractC0044as.mo632i() + iMo621F2;
        do {
            bg1Var.m1042d(abstractC0044as.mo642u());
        } while (abstractC0044as.mo632i() < iMo632i2);
    }

    /* JADX INFO: renamed from: z */
    public void m1878z(y61 y61Var) throws g81 {
        int iMo1185u;
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f2552e;
        int i = this.f2549b & 7;
        if (i == 1) {
            do {
                ((x02) y61Var).add(Long.valueOf(abstractC0081bs.mo1175k()));
                if (abstractC0081bs.mo1167c()) {
                    return;
                } else {
                    iMo1185u = abstractC0081bs.mo1185u();
                }
            } while (iMo1185u == this.f2549b);
            this.f2551d = iMo1185u;
            return;
        }
        if (i != 2) {
            throw g81.m3283b();
        }
        int iMo1186v = abstractC0081bs.mo1186v();
        if ((iMo1186v & 7) != 0) {
            throw new g81("Failed to parse the message.");
        }
        int iMo1166b = abstractC0081bs.mo1166b() + iMo1186v;
        do {
            ((x02) y61Var).add(Long.valueOf(abstractC0081bs.mo1175k()));
        } while (abstractC0081bs.mo1166b() < iMo1166b);
    }

    public C0250cs(AbstractC0370g1 abstractC0370g1) {
        this.f2548a = 5;
        this.f2551d = 0;
        this.f2552e = abstractC0370g1;
        abstractC0370g1.f4326c = this;
    }

    public C0250cs(AbstractC0081bs abstractC0081bs) {
        this.f2548a = 1;
        this.f2551d = 0;
        Charset charset = a71.f92a;
        this.f2552e = abstractC0081bs;
        abstractC0081bs.f1421c = this;
    }

    public /* synthetic */ C0250cs(int i) {
        this.f2548a = i;
    }
}
