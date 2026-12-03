package p000;

import java.net.SocketAddress;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class px1 extends v41 {

    /* JADX INFO: renamed from: J */
    public static final Logger f10557J = Logger.getLogger(px1.class.getName());

    /* JADX INFO: renamed from: K */
    public static final boolean f10558K;

    /* JADX INFO: renamed from: A */
    public boolean f10559A;

    /* JADX INFO: renamed from: B */
    public ev1 f10560B;

    /* JADX INFO: renamed from: C */
    public EnumC0254cw f10561C;

    /* JADX INFO: renamed from: D */
    public EnumC0254cw f10562D;

    /* JADX INFO: renamed from: E */
    public boolean f10563E;

    /* JADX INFO: renamed from: F */
    public final vg3 f10564F;

    /* JADX INFO: renamed from: G */
    public ji0 f10565G;

    /* JADX INFO: renamed from: H */
    public ev1 f10566H;

    /* JADX INFO: renamed from: I */
    public final boolean f10567I;

    /* JADX INFO: renamed from: v */
    public final boolean f10568v;

    /* JADX INFO: renamed from: w */
    public final f40 f10569w;

    /* JADX INFO: renamed from: x */
    public final HashMap f10570x;

    /* JADX INFO: renamed from: y */
    public final C0477j f10571y;

    /* JADX INFO: renamed from: z */
    public int f10572z;

    static {
        Logger logger = x01.f14169a;
        f10558K = sj0.m7294a("GRPC_EXPERIMENTAL_PF_WEIGHTED_SHUFFLING", true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public px1(f40 f40Var) {
        boolean z;
        Logger logger = x01.f14169a;
        if (sj0.m7294a("GRPC_SERIALIZE_RETRIES", false)) {
            z = false;
        } else {
            boolean z2 = tx1.f12562b;
            if (sj0.m7294a("GRPC_PF_USE_HAPPY_EYEBALLS", false)) {
                z = true;
            } else {
                z = false;
            }
        }
        this.f10568v = z;
        this.f10570x = new HashMap();
        zq0 zq0Var = y31.f14711b;
        o62 o62Var = o62.f8875e;
        C0477j c0477j = new C0477j();
        c0477j.f5902a = 0;
        c0477j.f5903b = z;
        c0477j.m4323k(o62Var);
        this.f10571y = c0477j;
        this.f10572z = 0;
        this.f10559A = true;
        this.f10560B = null;
        EnumC0254cw enumC0254cw = EnumC0254cw.f2728d;
        this.f10561C = enumC0254cw;
        this.f10562D = enumC0254cw;
        this.f10563E = true;
        this.f10564F = new vg3(19);
        this.f10566H = null;
        this.f10567I = sj0.m7294a("GRPC_SERIALIZE_RETRIES", false);
        this.f10569w = f40Var;
    }

    /* JADX INFO: renamed from: K */
    public static AbstractList m6602K(List list, Random random) {
        if (!f10558K) {
            ArrayList arrayList = new ArrayList(list);
            Collections.shuffle(arrayList, random);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            lg0 lg0Var = (lg0) it.next();
            Long l = (Long) lg0Var.f7228b.f6118a.get(lg0.f7226g);
            if (l == null) {
                l = 1L;
            }
            arrayList2.add(new ox1(lg0Var, Math.pow(random.nextDouble(), 1.0d / l.longValue())));
        }
        Collections.sort(arrayList2, Collections.reverseOrder());
        return new je1(arrayList2, new xv2());
    }

    /* JADX INFO: renamed from: I */
    public final void m6603I() {
        if (this.f10567I && this.f10566H == null) {
            if (this.f10565G == null) {
                this.f10564F.getClass();
                this.f10565G = vg3.m7984s();
            }
            long jM4484a = this.f10565G.m4484a();
            f40 f40Var = this.f10569w;
            this.f10566H = f40Var.mo2969n().m3114c(new jx1(this, 0), jM4484a, TimeUnit.NANOSECONDS, f40Var.mo2968m());
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m6604J() {
        if (this.f10568v) {
            ev1 ev1Var = this.f10560B;
            if (ev1Var != null) {
                eo2 eo2Var = (eo2) ev1Var.f3682b;
                if (!eo2Var.f3597c && !eo2Var.f3596b) {
                    return;
                }
            }
            f40 f40Var = this.f10569w;
            this.f10560B = f40Var.mo2969n().m3114c(new jx1(this, 1), 250L, TimeUnit.MILLISECONDS, f40Var.mo2968m());
        }
    }

    /* JADX INFO: renamed from: L */
    public final boolean m6605L(y31 y31Var) {
        HashMap map = this.f10570x;
        HashSet<SocketAddress> hashSet = new HashSet(map.keySet());
        HashSet hashSet2 = new HashSet();
        zq0 zq0VarListIterator = y31Var.listIterator(0);
        while (zq0VarListIterator.hasNext()) {
            hashSet2.addAll(((lg0) zq0VarListIterator.next()).f7227a);
        }
        for (SocketAddress socketAddress : hashSet) {
            if (!hashSet2.contains(socketAddress)) {
                ((nx1) map.remove(socketAddress)).f8721a.mo2320D();
            }
        }
        return hashSet.isEmpty();
    }

    /* JADX INFO: renamed from: M */
    public final void m6606M(EnumC0254cw enumC0254cw, se1 se1Var) {
        if (enumC0254cw == this.f10562D && (enumC0254cw == EnumC0254cw.f2728d || enumC0254cw == EnumC0254cw.f2725a)) {
            return;
        }
        this.f10562D = enumC0254cw;
        this.f10569w.mo2973y(enumC0254cw, se1Var);
    }

    /* JADX INFO: renamed from: N */
    public final void m6607N(nx1 nx1Var) {
        C0290dw c0290dw;
        EnumC0254cw enumC0254cw;
        EnumC0254cw enumC0254cw2 = nx1Var.f8722b;
        EnumC0254cw enumC0254cw3 = EnumC0254cw.f2726b;
        if (enumC0254cw2 != enumC0254cw3) {
            return;
        }
        if (this.f10563E || (enumC0254cw = (c0290dw = nx1Var.f8724d).f3204a) == enumC0254cw3) {
            do0 do0Var = nx1Var.f8721a;
            wx0.m8388l(do0Var, "subchannel");
            m6606M(enumC0254cw3, new oe1(new qe1(do0Var, ak2.f300e, false)));
            return;
        }
        EnumC0254cw enumC0254cw4 = EnumC0254cw.f2727c;
        if (enumC0254cw == enumC0254cw4) {
            m6606M(enumC0254cw4, new oe1(qe1.m6742a(c0290dw.f3205b)));
        } else if (this.f10562D != enumC0254cw4) {
            m6606M(enumC0254cw, new oe1(qe1.m6743b("health check state: " + nx1Var.f8724d.f3204a)));
        }
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: b */
    public final ak2 mo596b(re1 re1Var) {
        if (this.f10561C == EnumC0254cw.f2729e) {
            return ak2.f307l.m242h("Already shut down");
        }
        C0490jc c0490jc = re1Var.f11487b;
        List<lg0> list = re1Var.f11486a;
        Boolean bool = (Boolean) c0490jc.f6118a.get(v41.f13145h);
        this.f10563E = bool == null || !bool.booleanValue();
        if (list.isEmpty()) {
            ak2 ak2VarM242h = ak2.f309n.m242h("NameResolver returned no usable address. addrs=" + list + ", attrs=" + c0490jc);
            mo597o(ak2VarM242h);
            return ak2VarM242h;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((lg0) it.next()) == null) {
                ak2 ak2VarM242h2 = ak2.f309n.m242h("NameResolver returned address list with null endpoint. addrs=" + list + ", attrs=" + c0490jc);
                mo597o(ak2VarM242h2);
                return ak2VarM242h2;
            }
        }
        this.f10559A = true;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (lg0 lg0Var : list) {
            ArrayList arrayList2 = new ArrayList();
            for (SocketAddress socketAddress : lg0Var.f7227a) {
                if (hashSet.add(socketAddress)) {
                    arrayList2.add(socketAddress);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(new lg0(arrayList2, lg0Var.f7228b));
            }
        }
        Object obj = re1Var.f11488c;
        AbstractList abstractListM6602K = arrayList;
        if (obj instanceof lx1) {
            Boolean bool2 = ((lx1) obj).f7550a;
            abstractListM6602K = arrayList;
            if (bool2 != null) {
                abstractListM6602K = arrayList;
                if (bool2.booleanValue()) {
                    abstractListM6602K = m6602K(arrayList, new Random());
                }
            }
        }
        y31 y31VarM8731y = y31.m8731y(abstractListM6602K);
        EnumC0254cw enumC0254cw = this.f10561C;
        EnumC0254cw enumC0254cw2 = EnumC0254cw.f2725a;
        C0477j c0477j = this.f10571y;
        EnumC0254cw enumC0254cw3 = EnumC0254cw.f2726b;
        if (enumC0254cw == enumC0254cw3 || (enumC0254cw == enumC0254cw2 && (!this.f10568v || c0477j.m4321i()))) {
            SocketAddress socketAddressM4319f = c0477j.m4319f();
            c0477j.m4323k(y31VarM8731y);
            if (c0477j.m4322j(socketAddressM4319f)) {
                do0 do0Var = ((nx1) this.f10570x.get(socketAddressM4319f)).f8721a;
                if (!c0477j.m4321i()) {
                    C0933v1.m7860g("Index is past the end of the address group list");
                    return null;
                }
                kx1 kx1Var = (kx1) ((List) c0477j.f5904c).get(c0477j.f5902a);
                do0Var.mo2322H(Collections.singletonList(new lg0(kx1Var.f6990a, kx1Var.f6991b)));
                m6605L(y31VarM8731y);
                return ak2.f300e;
            }
        } else {
            c0477j.m4323k(y31VarM8731y);
        }
        if (m6605L(y31VarM8731y)) {
            this.f10561C = enumC0254cw2;
            m6606M(enumC0254cw2, new oe1(qe1.m6743b("pick_first: address list updated")));
        }
        EnumC0254cw enumC0254cw4 = this.f10561C;
        if (enumC0254cw4 == enumC0254cw3) {
            EnumC0254cw enumC0254cw5 = EnumC0254cw.f2728d;
            this.f10561C = enumC0254cw5;
            m6606M(enumC0254cw5, new mx1(this, this));
        } else if (enumC0254cw4 == enumC0254cw2 || enumC0254cw4 == EnumC0254cw.f2727c) {
            ev1 ev1Var = this.f10560B;
            if (ev1Var != null) {
                ev1Var.m2834g();
                this.f10560B = null;
            }
            mo1015r();
        }
        return ak2.f300e;
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: o */
    public final void mo597o(ak2 ak2Var) {
        if (this.f10561C == EnumC0254cw.f2729e) {
            return;
        }
        HashMap map = this.f10570x;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((nx1) it.next()).f8721a.mo2320D();
        }
        map.clear();
        zq0 zq0Var = y31.f14711b;
        this.f10571y.m4323k(o62.f8875e);
        EnumC0254cw enumC0254cw = EnumC0254cw.f2727c;
        this.f10561C = enumC0254cw;
        m6606M(enumC0254cw, new oe1(qe1.m6742a(ak2Var)));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0090  */
    @Override // p000.v41
    /* JADX INFO: renamed from: r */
    public final void mo1015r() {
        C0477j c0477j = this.f10571y;
        if (c0477j.m4321i() && this.f10561C != EnumC0254cw.f2729e && this.f10566H == null) {
            SocketAddress socketAddressM4319f = c0477j.m4319f();
            HashMap map = this.f10570x;
            nx1 nx1Var = (nx1) map.get(socketAddressM4319f);
            boolean z = this.f10567I;
            if (nx1Var == null) {
                if (!c0477j.m4321i()) {
                    C0933v1.m7860g("Index is off the end of the address group list");
                    return;
                }
                C0490jc c0490jc = ((kx1) ((List) c0477j.f5904c).get(c0477j.f5902a)).f6990a;
                t11 t11Var = new t11(this);
                ne1 ne1Var = new ne1();
                ne1Var.f8410b = C0490jc.f6117b;
                ne1Var.f8411c = ne1.f8408d;
                ne1Var.m5612c(e20.m2511D(new lg0(c0490jc, socketAddressM4319f)));
                ne1Var.m5610a(v41.f13142e, t11Var);
                ne1Var.m5610a(v41.f13143f, Boolean.valueOf(z));
                do0 do0VarMo2966g = this.f10569w.mo2966g(ne1Var.m5611b());
                if (do0VarMo2966g == null) {
                    f10557J.warning("Was not able to create subchannel for " + socketAddressM4319f);
                    C0933v1.m7860g("Can't create subchannel");
                    return;
                }
                final nx1 nx1Var2 = new nx1(do0VarMo2966g);
                t11Var.f12195b = nx1Var2;
                map.put(socketAddressM4319f, nx1Var2);
                C0490jc c0490jcMo2325u = do0VarMo2966g.mo2325u();
                if (this.f10563E) {
                    nx1Var2.f8724d = C0290dw.m2404a(EnumC0254cw.f2726b);
                } else {
                    if (c0490jcMo2325u.f6118a.get(v41.f13144g) == null) {
                        nx1Var2.f8724d = C0290dw.m2404a(EnumC0254cw.f2726b);
                    }
                }
                do0VarMo2966g.mo2321E(new te1() { // from class: ix1
                    @Override // p000.te1
                    /* JADX INFO: renamed from: a */
                    public final void mo4278a(C0290dw c0290dw) {
                        px1 px1Var = this.f5863a;
                        f40 f40Var = px1Var.f10569w;
                        C0477j c0477j2 = px1Var.f10571y;
                        EnumC0254cw enumC0254cw = c0290dw.f3204a;
                        HashMap map2 = px1Var.f10570x;
                        nx1 nx1Var3 = nx1Var2;
                        do0 do0Var = nx1Var3.f8721a;
                        if (nx1Var3 == map2.get((SocketAddress) do0Var.m2323s().f7227a.get(0)) && enumC0254cw != EnumC0254cw.f2729e) {
                            EnumC0254cw enumC0254cw2 = EnumC0254cw.f2726b;
                            EnumC0254cw enumC0254cw3 = EnumC0254cw.f2728d;
                            if (enumC0254cw == enumC0254cw3 && nx1Var3.f8722b == enumC0254cw2) {
                                f40Var.mo2972u();
                            }
                            nx1.m5700a(nx1Var3, enumC0254cw);
                            EnumC0254cw enumC0254cw4 = px1Var.f10561C;
                            EnumC0254cw enumC0254cw5 = EnumC0254cw.f2725a;
                            EnumC0254cw enumC0254cw6 = EnumC0254cw.f2727c;
                            if (enumC0254cw4 == enumC0254cw6 || px1Var.f10562D == enumC0254cw6) {
                                if (enumC0254cw == enumC0254cw5) {
                                    return;
                                }
                                if (enumC0254cw == enumC0254cw3) {
                                    px1Var.mo1015r();
                                    return;
                                }
                            }
                            int iOrdinal = enumC0254cw.ordinal();
                            if (iOrdinal == 0) {
                                px1Var.f10561C = enumC0254cw5;
                                if ((!px1Var.f10568v && !c0477j2.m4321i()) || (c0477j2.m4321i() && !map2.containsKey(c0477j2.m4319f()))) {
                                    c0477j2.m4322j((SocketAddress) do0Var.m2323s().f7227a.get(0));
                                }
                                px1Var.m6606M(enumC0254cw5, new oe1(qe1.m6743b("pick_first: attempting to connect")));
                                return;
                            }
                            if (iOrdinal == 1) {
                                ev1 ev1Var = px1Var.f10566H;
                                if (ev1Var != null) {
                                    ev1Var.m2834g();
                                    px1Var.f10566H = null;
                                }
                                px1Var.f10565G = null;
                                ev1 ev1Var2 = px1Var.f10560B;
                                if (ev1Var2 != null) {
                                    ev1Var2.m2834g();
                                    px1Var.f10560B = null;
                                }
                                for (nx1 nx1Var4 : map2.values()) {
                                    if (!nx1Var4.f8721a.equals(do0Var)) {
                                        nx1Var4.f8721a.mo2320D();
                                    }
                                }
                                map2.clear();
                                nx1.m5700a(nx1Var3, enumC0254cw2);
                                map2.put((SocketAddress) do0Var.m2323s().f7227a.get(0), nx1Var3);
                                c0477j2.m4322j((SocketAddress) do0Var.m2323s().f7227a.get(0));
                                px1Var.f10561C = enumC0254cw2;
                                px1Var.m6607N(nx1Var3);
                                return;
                            }
                            if (iOrdinal != 2) {
                                if (iOrdinal != 3) {
                                    p41.m6413m(enumC0254cw, "Unsupported state:");
                                    return;
                                }
                                c0477j2.f5902a = 0;
                                px1Var.f10561C = enumC0254cw3;
                                px1Var.m6606M(enumC0254cw3, new mx1(px1Var, px1Var));
                                return;
                            }
                            if (c0477j2.m4321i() && map2.get(c0477j2.m4319f()) == nx1Var3) {
                                if (c0477j2.m4320g()) {
                                    ev1 ev1Var3 = px1Var.f10560B;
                                    if (ev1Var3 != null) {
                                        ev1Var3.m2834g();
                                        px1Var.f10560B = null;
                                    }
                                    px1Var.mo1015r();
                                } else if (map2.size() >= ((List) c0477j2.f5904c).size()) {
                                    px1Var.m6603I();
                                } else {
                                    c0477j2.f5902a = 0;
                                    px1Var.mo1015r();
                                }
                            }
                            if (map2.size() < ((List) c0477j2.f5904c).size()) {
                                return;
                            }
                            Iterator it = map2.values().iterator();
                            while (it.hasNext()) {
                                if (!((nx1) it.next()).f8723c) {
                                    return;
                                }
                            }
                            px1Var.f10561C = enumC0254cw6;
                            px1Var.m6606M(enumC0254cw6, new oe1(qe1.m6742a(c0290dw.f3205b)));
                            int i = px1Var.f10572z + 1;
                            px1Var.f10572z = i;
                            if (i >= ((List) c0477j2.f5904c).size() || px1Var.f10559A) {
                                px1Var.f10559A = false;
                                px1Var.f10572z = 0;
                                f40Var.mo2972u();
                            }
                        }
                    }
                });
                nx1Var = nx1Var2;
            }
            do0 do0Var = nx1Var.f8721a;
            int iOrdinal = nx1Var.f8722b.ordinal();
            if (iOrdinal == 0) {
                m6604J();
                return;
            }
            EnumC0254cw enumC0254cw = EnumC0254cw.f2725a;
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    return;
                }
                do0Var.mo2319A();
                nx1.m5700a(nx1Var, enumC0254cw);
                m6604J();
                return;
            }
            if (!z) {
                c0477j.m4320g();
                mo1015r();
            } else if (!c0477j.m4321i()) {
                m6603I();
            } else {
                do0Var.mo2319A();
                nx1.m5700a(nx1Var, enumC0254cw);
            }
        }
    }

    @Override // p000.v41
    /* JADX INFO: renamed from: v */
    public final void mo598v() {
        Level level = Level.FINE;
        HashMap map = this.f10570x;
        f10557J.log(level, "Shutting down, currently have {} subchannels created", Integer.valueOf(map.size()));
        EnumC0254cw enumC0254cw = EnumC0254cw.f2729e;
        this.f10561C = enumC0254cw;
        this.f10562D = enumC0254cw;
        ev1 ev1Var = this.f10560B;
        if (ev1Var != null) {
            ev1Var.m2834g();
            this.f10560B = null;
        }
        ev1 ev1Var2 = this.f10566H;
        if (ev1Var2 != null) {
            ev1Var2.m2834g();
            this.f10566H = null;
        }
        this.f10565G = null;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((nx1) it.next()).f8721a.mo2320D();
        }
        map.clear();
    }
}
