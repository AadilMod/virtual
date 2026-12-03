package p000;

import android.database.Cursor;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: xd */
/* JADX INFO: loaded from: classes.dex */
public final class C1019xd {

    /* JADX INFO: renamed from: a */
    public Object f14348a;

    /* JADX INFO: renamed from: b */
    public Object f14349b = new ta2();

    /* JADX INFO: renamed from: c */
    public Object f14350c = new ta2();

    /* JADX INFO: renamed from: d */
    public Object f14351d = new ta2();

    /* JADX INFO: renamed from: e */
    public Object f14352e = new ta2();

    /* JADX INFO: renamed from: f */
    public Object f14353f = new C0625n(0.0f);

    /* JADX INFO: renamed from: g */
    public Object f14354g = new C0625n(0.0f);

    /* JADX INFO: renamed from: h */
    public Object f14355h = new C0625n(0.0f);

    /* JADX INFO: renamed from: i */
    public Object f14356i = new C0625n(0.0f);

    /* JADX INFO: renamed from: j */
    public Object f14357j;

    /* JADX INFO: renamed from: k */
    public Object f14358k;

    /* JADX INFO: renamed from: l */
    public Object f14359l;

    public C1019xd() {
        int i = 0;
        this.f14348a = new ae0(i);
        this.f14357j = new ae0(i);
        this.f14358k = new ae0(i);
        this.f14359l = new ae0(i);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m8530g(ip2 ip2Var, ip2 ip2Var2, hp2 hp2Var) {
        if (ip2Var.f5719g.isEmpty() || ip2Var2.f5717e.f4542a.f4184a - ip2Var.f5717e.f4542a.f4184a >= 300 || ip2Var2.f5718f.f4542a.f4184a - ip2Var.f5718f.f4542a.f4184a >= 300) {
            return true;
        }
        if (hp2Var == null) {
            return false;
        }
        return hp2Var.f5130e.f2849a.size() + (hp2Var.f5129d.f2849a.size() + hp2Var.f5128c.f2849a.size()) > 0;
    }

    /* JADX INFO: renamed from: a */
    public void m8531a(String str, String str2) {
        HashMap map = (HashMap) this.f14348a;
        if (map != null) {
            map.put(str, str2);
        } else {
            C0933v1.m7860g("Property \"autoMetadata\" has not been set");
        }
    }

    /* JADX INFO: renamed from: b */
    public ip2 m8532b(iw2 iw2Var) {
        iw2 iw2Var2;
        int i;
        ip2 ip2Var;
        SparseArray sparseArray = (SparseArray) this.f14358k;
        ip2 ip2VarM7678c = ((ub2) this.f14357j).m7678c(iw2Var);
        if (ip2VarM7678c != null) {
            i = ip2VarM7678c.f5714b;
            iw2Var2 = iw2Var;
            ip2Var = new ip2(iw2Var2, i, ip2VarM7678c.f5715c, ip2VarM7678c.f5716d, ip2VarM7678c.f5717e, ip2VarM7678c.f5718f, ip2VarM7678c.f5719g, ip2VarM7678c.f5720h);
        } else {
            iw2Var2 = iw2Var;
            ug1 ug1Var = new ug1((char) 0, 9);
            ((ob2) this.f14349b).m5842i(new RunnableC0563lb(this, ug1Var, iw2Var2, 15), "Allocate target");
            i = ug1Var.f12785b;
            ip2Var = (ip2) ug1Var.f12786c;
        }
        if (sparseArray.get(i) == null) {
            sparseArray.put(i, ip2Var);
            ((HashMap) this.f14348a).put(iw2Var2, Integer.valueOf(i));
        }
        return ip2Var;
    }

    /* JADX INFO: renamed from: c */
    public C1056yd m8533c() {
        String strConcat = ((String) this.f14349b) == null ? " transportName" : "";
        if (((of0) this.f14354g) == null) {
            strConcat = strConcat.concat(" encodedPayload");
        }
        if (((Long) this.f14355h) == null) {
            strConcat = strConcat.concat(" eventMillis");
        }
        if (((Long) this.f14356i) == null) {
            strConcat = strConcat.concat(" uptimeMillis");
        }
        if (((HashMap) this.f14348a) == null) {
            strConcat = strConcat.concat(" autoMetadata");
        }
        if (strConcat.isEmpty()) {
            return new C1056yd((String) this.f14349b, (Integer) this.f14352e, (of0) this.f14354g, ((Long) this.f14355h).longValue(), ((Long) this.f14356i).longValue(), (HashMap) this.f14348a, (Integer) this.f14353f, (String) this.f14350c, (byte[]) this.f14357j, (byte[]) this.f14358k, (List) this.f14359l, (String) this.f14351d);
        }
        C0933v1.m7860g("Missing required properties:".concat(strConcat));
        return null;
    }

    /* JADX INFO: renamed from: d */
    public sf2 m8534d() {
        sf2 sf2Var = new sf2();
        sf2Var.f11945a = (zx0) this.f14349b;
        sf2Var.f11946b = (zx0) this.f14350c;
        sf2Var.f11947c = (zx0) this.f14351d;
        sf2Var.f11948d = (zx0) this.f14352e;
        sf2Var.f11949e = (InterfaceC1002wx) this.f14353f;
        sf2Var.f11950f = (InterfaceC1002wx) this.f14354g;
        sf2Var.f11951g = (InterfaceC1002wx) this.f14355h;
        sf2Var.f11952h = (InterfaceC1002wx) this.f14356i;
        sf2Var.f11953i = (ae0) this.f14348a;
        sf2Var.f11954j = (ae0) this.f14357j;
        sf2Var.f11955k = (ae0) this.f14358k;
        sf2Var.f11956l = (ae0) this.f14359l;
        return sf2Var;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00d3  */
    /* JADX INFO: renamed from: e */
    public ev1 m8535e(o22 o22Var, boolean z) {
        d41 d41VarM2183a;
        gi2 gi2Var;
        boolean zM3960e;
        ub2 ub2Var = (ub2) this.f14357j;
        iw2 iw2VarM5760c = o22Var.m5760c();
        Integer num = (Integer) ((HashMap) this.f14348a).get(iw2VarM5760c);
        ip2 ip2VarM7678c = num != null ? (ip2) ((SparseArray) this.f14358k).get(num.intValue()) : ub2Var.m7678c(iw2VarM5760c);
        gi2 gi2Var2 = gi2.f4541b;
        d41 d41Var = jb0.f6105c;
        if (ip2VarM7678c != null) {
            gi2Var = ip2VarM7678c.f5718f;
            int i = ip2VarM7678c.f5714b;
            ub2Var.getClass();
            d41VarM2183a = jb0.f6105c;
            s31 s31VarM5840g = ub2Var.f12726a.m5840g("SELECT path FROM target_documents WHERE target_id = ?");
            s31VarM5840g.m7203m(Integer.valueOf(i));
            Cursor cursorM7194V = s31VarM5840g.m7194V();
            while (cursorM7194V.moveToNext()) {
                try {
                    d41VarM2183a = d41VarM2183a.m2183a(new jb0(mb1.m5302f(cursorM7194V.getString(0))));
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
            cursorM7194V.close();
        } else {
            d41VarM2183a = d41Var;
            gi2Var = gi2Var2;
        }
        ph2 ph2Var = (ph2) this.f14355h;
        if (z) {
            gi2Var2 = gi2Var;
        }
        iw2.m4271v(ph2Var.f10335b, "initialize() not called", new Object[0]);
        b41 b41VarM6490k = ph2Var.m6490k(o22Var);
        if (b41VarM6490k == null) {
            if (o22Var instanceof m22) {
                Iterator it = ((m22) o22Var).f7595a.m5542b().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        zM3960e = true;
                        break;
                    }
                    cj2 cj2Var = (cj2) it.next();
                    if (cj2Var.f1721a.equals("limit") || (cj2Var instanceof q13)) {
                        zM3960e = false;
                        break;
                    }
                }
            } else {
                if (!(o22Var instanceof n22)) {
                    p41.m6402a();
                    return null;
                }
                zM3960e = ((n22) o22Var).f8147a.m3960e();
            }
            if (zM3960e || gi2Var2.equals(gi2.f4541b)) {
                b41VarM6490k = null;
            } else {
                d41 d41VarM6482d = ph2.m6482d(o22Var, ((if2) ph2Var.f10336c).m4035H(d41VarM2183a));
                if (ph2.m6484j(o22Var, d41VarM2183a.f2849a.size(), d41VarM6482d, gi2Var2)) {
                    b41VarM6490k = null;
                } else {
                    xx0.m8677e(1, "QueryEngine", "Re-using previous result from %s to execute query: %s", gi2Var2.toString(), o22Var.toString());
                    C0309ee c0309ee = C0309ee.f3466d;
                    fr2 fr2Var = gi2Var2.f4542a;
                    long j = fr2Var.f4184a;
                    int i2 = fr2Var.f4185b + 1;
                    b41VarM6490k = ph2Var.m6485c(d41VarM6482d, o22Var, new C0309ee(new gi2(((double) i2) == 1.0E9d ? new fr2(0, j + 1) : new fr2(i2, j)), jb0.m4435c(), -1));
                }
            }
            if (b41VarM6490k == null) {
                di1 di1Var = new di1(6);
                xx0.m8677e(1, "QueryEngine", "Using full collection scan to execute query: %s", o22Var.toString());
                b41VarM6490k = ((if2) ph2Var.f10336c).m4037J(o22Var, C0309ee.f3466d, di1Var);
            }
        }
        return new ev1(5, b41VarM6490k, d41VarM2183a);
    }

    /* JADX INFO: renamed from: f */
    public void m8536f(vv2 vv2Var) {
        ob2 ob2Var = (ob2) this.f14349b;
        hb2 hb2VarM5837d = ob2Var.m5837d(vv2Var);
        this.f14350c = hb2VarM5837d;
        this.f14351d = ob2Var.m5838e(vv2Var, hb2VarM5837d);
        s31 s31VarM5836c = ob2Var.m5836c(vv2Var);
        this.f14352e = s31VarM5836c;
        if2 if2Var = (if2) this.f14353f;
        C0482j4 c0482j4 = (C0482j4) this.f14351d;
        hb2 hb2Var = (hb2) this.f14350c;
        this.f14354g = new if2(if2Var, c0482j4, s31VarM5836c, hb2Var, 14);
        if2Var.f5508d = hb2Var;
        ph2 ph2Var = (ph2) this.f14355h;
        if2 if2Var2 = (if2) this.f14354g;
        hb2 hb2Var2 = (hb2) this.f14350c;
        ph2Var.f10336c = if2Var2;
        ph2Var.f10337d = hb2Var2;
        ph2Var.f10335b = true;
    }
}
