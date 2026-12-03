package p000;

import android.database.Cursor;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class na0 implements gn0 {

    /* JADX INFO: renamed from: a */
    public boolean f8319a;

    /* JADX INFO: renamed from: b */
    public final Object f8320b;

    /* JADX INFO: renamed from: c */
    public final Object f8321c;

    /* JADX INFO: renamed from: d */
    public final Object f8322d;

    /* JADX INFO: renamed from: e */
    public final Object f8323e;

    /* JADX INFO: renamed from: f */
    public final Object f8324f;

    /* JADX INFO: renamed from: g */
    public final Object f8325g;

    /* JADX INFO: renamed from: h */
    public final Object f8326h;

    /* JADX INFO: renamed from: i */
    public Object f8327i;

    /* JADX INFO: renamed from: j */
    public final Serializable f8328j;

    public na0(w30 w30Var, ja2 ja2Var, C1019xd c1019xd, z30 z30Var, C0980wb c0980wb, C0097c8 c0097c8) {
        this.f8319a = false;
        this.f8320b = w30Var;
        this.f8321c = ja2Var;
        this.f8322d = c1019xd;
        this.f8323e = new HashMap();
        this.f8328j = new ArrayDeque();
        this.f8324f = new ru1(c0980wb, new ij1(ja2Var, 9));
        c72 c72Var = new c72(this);
        z30Var.getClass();
        this.f8325g = new i13(z30Var.f15235c, z30Var.f15234b, z30Var.f15233a, c72Var);
        this.f8326h = new i43(z30Var.f15235c, z30Var.f15234b, z30Var.f15233a, new d72(this));
        b72 b72Var = new b72(0, this, c0980wb);
        synchronized (((ArrayList) c0097c8.f1600c)) {
            ((ArrayList) c0097c8.f1600c).add(b72Var);
        }
    }

    /* JADX INFO: renamed from: h */
    public static Task m5584h(xj1 xj1Var, bd2 bd2Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        int i = 2;
        ik1 ik1Var = new ik1(new fk1(new qk1(xj1Var, new la0(taskCompletionSource), xx0.f14612n), new jk1(new CallableC0757qb(taskCompletionSource, i)), 2), new la0(taskCompletionSource), i);
        xk1.m8604v(bd2Var, "scheduler is null");
        yj1 yj1Var = new yj1();
        try {
            C0435ht c0435ht = new C0435ht(yj1Var);
            ua0.m7668s(yj1Var, c0435ht);
            df0 df0Var = (df0) c0435ht.f5214b;
            ra0 ra0VarM1017b = bd2Var.m1017b(new RunnableC0592m3(29, c0435ht, ik1Var, false));
            df0Var.getClass();
            ua0.m7667q(df0Var, ra0VarM1017b);
            return taskCompletionSource.getTask();
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            lt2.m5156N(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* JADX INFO: renamed from: a */
    public Task m5585a(fn0 fn0Var) {
        if (!((C0097c8) this.f8326h).m1335l()) {
            m5590f("render error to metrics logger");
            return new TaskCompletionSource().getTask();
        }
        zx0.m9300q();
        int i = 0;
        return m5584h(new C0507jt(i, new C0507jt(i, m5591g(), new C0655nt(new C0058b5(7, this, fn0Var), i)), new C0655nt(new ma0(this, 2), i)).m3518e(), ((ld2) this.f8322d).f7194a);
    }

    /* JADX INFO: renamed from: b */
    public void m5586b() {
        this.f8319a = true;
        i43 i43Var = (i43) this.f8326h;
        AbstractC0074bl abstractC0074bl = (AbstractC0074bl) ((C0482j4) ((C1019xd) this.f8322d).f14351d).f5992f;
        i43Var.getClass();
        abstractC0074bl.getClass();
        i43Var.f5384o = abstractC0074bl;
        if (m5596m()) {
            m5598o();
        } else {
            ((ru1) this.f8324f).m7091c(1);
        }
        m5587c();
    }

    /* JADX INFO: renamed from: c */
    public void m5587c() {
        op1 op1VarM4347e;
        i43 i43Var = (i43) this.f8326h;
        ArrayDeque arrayDeque = (ArrayDeque) this.f8328j;
        int i = arrayDeque.isEmpty() ? -1 : ((op1) arrayDeque.getLast()).f9901a;
        while (this.f8319a && arrayDeque.size() < 10) {
            C0482j4 c0482j4 = (C0482j4) ((C1019xd) this.f8322d).f14351d;
            s31 s31VarM5840g = ((ob2) c0482j4.f5988b).m5840g("SELECT batch_id, SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? AND batch_id >= ? ORDER BY batch_id ASC LIMIT 1");
            s31VarM5840g.m7203m(1000000, (String) c0482j4.f5991e, Integer.valueOf(i + 1));
            Cursor cursorM7194V = s31VarM5840g.m7194V();
            try {
                if (cursorM7194V.moveToFirst()) {
                    op1VarM4347e = c0482j4.m4347e(cursorM7194V.getBlob(1), cursorM7194V.getInt(0));
                    cursorM7194V.close();
                } else {
                    cursorM7194V.close();
                    op1VarM4347e = null;
                }
                if (op1VarM4347e == null) {
                    if (arrayDeque.size() != 0 || !i43Var.m6377c() || i43Var.f10052b != null) {
                        break;
                        break;
                        break;
                    } else {
                        i43Var.f10052b = i43Var.f10056f.m8221b(i43Var.f10057g, 60000L, i43Var.f10055e);
                        break;
                    }
                }
                iw2.m4271v(this.f8319a && arrayDeque.size() < 10, "addToWritePipeline called when pipeline is full", new Object[0]);
                arrayDeque.add(op1VarM4347e);
                if (i43Var.m6377c() && i43Var.f5383n) {
                    i43Var.m3970j(op1VarM4347e.f9904d);
                }
                i = op1VarM4347e.f9901a;
            } catch (Throwable th) {
                if (cursorM7194V != null) {
                    try {
                        cursorM7194V.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        if (m5597n()) {
            iw2.m4271v(m5597n(), "startWriteStream() called when shouldStartWriteStream() is false.", new Object[0]);
            i43Var.mo3968g();
        }
    }

    /* JADX INFO: renamed from: d */
    public Task m5588d() {
        if (!((C0097c8) this.f8326h).m1335l() || this.f8319a) {
            m5590f("message impression to metrics logger");
            return new TaskCompletionSource().getTask();
        }
        zx0.m9300q();
        int i = 0;
        return m5584h(new C0507jt(i, new C0507jt(i, m5591g(), new C0655nt(new ma0(this, i), i)), new C0655nt(new ma0(this, 2), i)).m3518e(), ((ld2) this.f8322d).f7194a);
    }

    /* JADX INFO: renamed from: e */
    public void m5589e(ip2 ip2Var) {
        Integer numValueOf = Integer.valueOf(ip2Var.f5714b);
        HashMap map = (HashMap) this.f8323e;
        if (map.containsKey(numValueOf)) {
            return;
        }
        map.put(numValueOf, ip2Var);
        if (m5596m()) {
            m5598o();
        } else if (((i13) this.f8325g).m6377c()) {
            m5595l(ip2Var);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m5590f(String str) {
        if (((l41) this.f8327i).f7060b.f14484d) {
            zx0.m9300q();
        } else if (((C0097c8) this.f8326h).m1335l()) {
            zx0.m9300q();
        } else {
            zx0.m9300q();
        }
    }

    /* JADX INFO: renamed from: g */
    public AbstractC0398gt m5591g() {
        String str = ((l41) this.f8327i).f7060b.f14482b;
        zx0.m9300q();
        k41 k41Var = (k41) this.f8320b;
        C0879tl c0879tlM7769w = C0916ul.m7769w();
        ((no2) this.f8321c).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c0879tlM7769w.m3527d();
        C0916ul.m7768u((C0916ul) c0879tlM7769w.f4710b, jCurrentTimeMillis);
        c0879tlM7769w.m3527d();
        C0916ul.m7767t((C0916ul) c0879tlM7769w.f4710b, str);
        C0916ul c0916ul = (C0916ul) c0879tlM7769w.m3525b();
        qk1 qk1VarM4643a = k41Var.m4643a();
        C0990wl c0990wl = k41.f6566c;
        xk1.m8604v(c0990wl, "defaultItem is null");
        int i = 2;
        C0507jt c0507jt = new C0507jt(i, new fk1(qk1VarM4643a, xj1.m8563a(c0990wl), 2), new C0058b5(14, k41Var, c0916ul));
        C0933v1 c0933v1 = new C0933v1(19);
        ae0 ae0Var = xx0.f14611m;
        C0775qt c0775qtM3514a = new C0775qt(c0507jt, c0933v1, ae0Var).m3514a(new C0933v1(20));
        if (!((String) this.f8328j).equals("ON_FOREGROUND")) {
            return c0775qtM3514a;
        }
        d42 d42Var = (d42) this.f8323e;
        C1020xe c1020xe = (C1020xe) this.f8324f;
        qk1 qk1VarM2186a = d42Var.m2186a();
        a42 a42Var = d42.f2850d;
        xk1.m8604v(a42Var, "defaultItem is null");
        int i2 = 0;
        return new C0507jt(i2, new C0655nt(new C0775qt(new C0507jt(i, new fk1(qk1VarM2186a, xj1.m8563a(a42Var), 2), new b42(d42Var, c1020xe, i2)), new C0933v1(21), ae0Var).m3514a(new C0933v1(22)), i), c0775qtM3514a);
    }

    /* JADX INFO: renamed from: i */
    public Task m5592i(en0 en0Var) {
        if (!((C0097c8) this.f8326h).m1335l()) {
            m5590f("message dismissal to metrics logger");
            return new TaskCompletionSource().getTask();
        }
        zx0.m9300q();
        C0655nt c0655nt = new C0655nt(new C0058b5(8, this, en0Var), 0);
        if (!this.f8319a) {
            m5588d();
        }
        return m5584h(c0655nt.m3518e(), ((ld2) this.f8322d).f7194a);
    }

    /* JADX INFO: renamed from: j */
    public void m5593j() {
        this.f8319a = false;
        i13 i13Var = (i13) this.f8325g;
        boolean zM6378d = i13Var.m6378d();
        lk2 lk2Var = lk2.f7319a;
        if (zM6378d) {
            i13Var.m6375a(lk2Var, ak2.f300e);
        }
        i43 i43Var = (i43) this.f8326h;
        if (i43Var.m6378d()) {
            i43Var.m6375a(lk2Var, ak2.f300e);
        }
        ArrayDeque arrayDeque = (ArrayDeque) this.f8328j;
        if (!arrayDeque.isEmpty()) {
            xx0.m8677e(1, "RemoteStore", "Stopping write stream with %d pending writes", Integer.valueOf(arrayDeque.size()));
            arrayDeque.clear();
        }
        this.f8327i = null;
        ((ru1) this.f8324f).m7091c(1);
        i43Var.m6376b();
        i13Var.m6376b();
        m5586b();
    }

    /* JADX INFO: renamed from: k */
    public void m5594k(int i) {
        ((C0865t7) this.f8327i).m7431k(i).f7399a++;
        i13 i13Var = (i13) this.f8325g;
        iw2.m4271v(i13Var.m6377c(), "Unwatching targets requires an open stream", new Object[0]);
        ce1 ce1VarM2687y = ee1.m2687y();
        String str = i13Var.f5335m.f14220c;
        ce1VarM2687y.m3527d();
        ee1.m2683u((ee1) ce1VarM2687y.f4710b, str);
        ce1VarM2687y.m3527d();
        ee1.m2685w((ee1) ce1VarM2687y.f4710b, i);
        i13Var.m6379i((ee1) ce1VarM2687y.m3525b());
    }

    /* JADX INFO: renamed from: l */
    public void m5595l(ip2 ip2Var) {
        String str;
        ((C0865t7) this.f8327i).m7431k(ip2Var.f5714b).f7399a++;
        if (!ip2Var.f5719g.isEmpty() || ip2Var.f5717e.compareTo(gi2.f4541b) > 0) {
            ip2Var = new ip2(ip2Var.f5713a, ip2Var.f5714b, ip2Var.f5715c, ip2Var.f5716d, ip2Var.f5717e, ip2Var.f5718f, ip2Var.f5719g, Integer.valueOf(((ja2) this.f8321c).m4433y(ip2Var.f5714b).f2849a.size()));
        }
        i13 i13Var = (i13) this.f8325g;
        iw2.m4271v(i13Var.m6377c(), "Watching queries requires an open stream", new Object[0]);
        ce1 ce1VarM2687y = ee1.m2687y();
        x30 x30Var = i13Var.f5335m;
        String str2 = x30Var.f14220c;
        ce1VarM2687y.m3527d();
        ee1.m2683u((ee1) ce1VarM2687y.f4710b, str2);
        ro2 ro2VarM1782A = cp2.m1782A();
        iw2 iw2Var = ip2Var.f5713a;
        Integer num = ip2Var.f5720h;
        gi2 gi2Var = ip2Var.f5717e;
        AbstractC0074bl abstractC0074bl = ip2Var.f5719g;
        iw2Var.getClass();
        if (iw2Var instanceof jp2) {
            vo2 vo2VarM8298x = wo2.m8298x();
            ll2 ll2VarM5543c = ((jp2) iw2Var).f6312n.m5543c();
            vo2VarM8298x.m3527d();
            wo2.m8296t((wo2) vo2VarM8298x.f4710b, ll2VarM5543c);
            ro2VarM1782A.m3527d();
            cp2.m1785v((cp2) ro2VarM1782A.f4710b, (wo2) vo2VarM8298x.m3525b());
        } else {
            ap2 ap2Var = ((kp2) iw2Var).f6896n;
            if (ap2Var.m602d()) {
                to2 to2VarM7783x = uo2.m7783x();
                String strM8452k = x30.m8452k(x30Var.f14219b, ap2Var.f919d);
                to2VarM7783x.m3527d();
                uo2.m7781t((uo2) to2VarM7783x.f4710b, strM8452k);
                uo2 uo2Var = (uo2) to2VarM7783x.m3525b();
                ro2VarM1782A.m3527d();
                cp2.m1784u((cp2) ro2VarM1782A.f4710b, uo2Var);
            } else {
                yo2 yo2VarM8461j = x30Var.m8461j(ap2Var);
                ro2VarM1782A.m3527d();
                cp2.m1783t((cp2) ro2VarM1782A.f4710b, yo2VarM8461j);
            }
        }
        int i = ip2Var.f5714b;
        ro2VarM1782A.m3527d();
        cp2.m1788y((cp2) ro2VarM1782A.f4710b, i);
        if (!abstractC0074bl.isEmpty() || gi2Var.compareTo(gi2.f4541b) <= 0) {
            ro2VarM1782A.m3527d();
            cp2.m1786w((cp2) ro2VarM1782A.f4710b, abstractC0074bl);
        } else {
            er2 er2VarM8453l = x30.m8453l(gi2Var.f4542a);
            ro2VarM1782A.m3527d();
            cp2.m1787x((cp2) ro2VarM1782A.f4710b, er2VarM8453l);
        }
        if (num != null && (!abstractC0074bl.isEmpty() || gi2Var.compareTo(gi2.f4541b) > 0)) {
            l61 l61VarM5257w = m61.m5257w();
            int iIntValue = num.intValue();
            l61VarM5257w.m3527d();
            m61.m5255t((m61) l61VarM5257w.f4710b, iIntValue);
            ro2VarM1782A.m3527d();
            cp2.m1789z((cp2) ro2VarM1782A.f4710b, (m61) l61VarM5257w.m3525b());
        }
        cp2 cp2Var = (cp2) ro2VarM1782A.m3525b();
        ce1VarM2687y.m3527d();
        ee1.m2684v((ee1) ce1VarM2687y.f4710b, cp2Var);
        q22 q22Var = ip2Var.f5716d;
        int iOrdinal = q22Var.ordinal();
        HashMap map = null;
        if (iOrdinal == 0) {
            str = null;
        } else if (iOrdinal == 1) {
            str = "existence-filter-mismatch";
        } else if (iOrdinal == 2) {
            str = "existence-filter-mismatch-bloom";
        } else {
            if (iOrdinal != 3) {
                iw2.m4262l("Unrecognized query purpose: %s", q22Var);
                throw null;
            }
            str = "limbo-document";
        }
        if (str != null) {
            map = new HashMap(1);
            map.put("goog-listen-tags", str);
        }
        if (map != null) {
            ce1VarM2687y.m3527d();
            ee1.m2682t((ee1) ce1VarM2687y.f4710b).putAll(map);
        }
        i13Var.m6379i((ee1) ce1VarM2687y.m3525b());
    }

    /* JADX INFO: renamed from: m */
    public boolean m5596m() {
        return (!this.f8319a || ((i13) this.f8325g).m6378d() || ((HashMap) this.f8323e).isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: n */
    public boolean m5597n() {
        return (!this.f8319a || ((i43) this.f8326h).m6378d() || ((ArrayDeque) this.f8328j).isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: o */
    public void m5598o() {
        iw2.m4271v(m5596m(), "startWatchStream() called when shouldStartWatchStream() is false.", new Object[0]);
        w30 w30Var = (w30) this.f8320b;
        C0865t7 c0865t7 = new C0865t7();
        c0865t7.f12273b = new HashMap();
        c0865t7.f12274c = new HashMap();
        c0865t7.f12275d = new HashMap();
        c0865t7.f12276e = new HashMap();
        c0865t7.f12277f = w30Var;
        c0865t7.f12272a = this;
        this.f8327i = c0865t7;
        ((i13) this.f8325g).mo3968g();
        ru1 ru1Var = (ru1) this.f8324f;
        if (ru1Var.f11679b == 0) {
            ru1Var.m7090b(1);
            iw2.m4271v(ru1Var.f11680c == null, "onlineStateTimer shouldn't be started yet", new Object[0]);
            ru1Var.f11680c = ru1Var.f11682e.m8221b(EnumC0943vb.f13257f, 10000L, new RunnableC0590m1(ru1Var, 25));
        }
    }

    /* JADX INFO: renamed from: p */
    public void m5599p(int i) {
        i13 i13Var = (i13) this.f8325g;
        HashMap map = (HashMap) this.f8323e;
        iw2.m4271v(((ip2) map.remove(Integer.valueOf(i))) != null, "stopListening called on target no currently watched: %d", Integer.valueOf(i));
        if (i13Var.m6377c()) {
            m5594k(i);
        }
        if (map.isEmpty()) {
            if (!i13Var.m6377c()) {
                if (this.f8319a) {
                    ((ru1) this.f8324f).m7091c(1);
                }
            } else if (i13Var.m6377c() && i13Var.f10052b == null) {
                i13Var.f10052b = i13Var.f10056f.m8221b(i13Var.f10057g, 60000L, i13Var.f10055e);
            }
        }
    }

    public na0(k41 k41Var, no2 no2Var, ld2 ld2Var, d42 d42Var, C1020xe c1020xe, vn1 vn1Var, C0097c8 c0097c8, l41 l41Var, String str) {
        this.f8320b = k41Var;
        this.f8321c = no2Var;
        this.f8322d = ld2Var;
        this.f8323e = d42Var;
        this.f8324f = c1020xe;
        this.f8325g = vn1Var;
        this.f8326h = c0097c8;
        this.f8327i = l41Var;
        this.f8328j = str;
        this.f8319a = false;
    }
}
