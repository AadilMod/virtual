package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class vn2 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ gh0 f13475a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f13476b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ do2 f13477c;

    public vn2(do2 do2Var, gh0 gh0Var, boolean z) {
        this.f13477c = do2Var;
        this.f13475a = gh0Var;
        this.f13476b = z;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0117  */
    /* JADX WARN: Code duplicated, block: B:65:0x015d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0176 A[LOOP:1: B:66:0x0170->B:68:0x0176, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x018d  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b1 A[LOOP:2: B:74:0x01ab->B:76:0x01b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:87:0x0208  */
    /* JADX WARN: Code duplicated, block: B:89:0x0218  */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        boolean z;
        C0316el c0316elM8923b;
        boolean z2;
        rr1 rr1VarM6823c;
        boolean z3;
        HashMap map;
        py2 py2VarM6826f;
        p22 p22Var;
        C0316el c0316el;
        ArrayList arrayList;
        i51 i51Var;
        Iterator it;
        ArrayList arrayListM6608a;
        qo2 qo2VarM2338k;
        f41 f41VarM2981w;
        HashSet hashSet;
        Iterator it2;
        gh0 gh0Var = this.f13475a;
        t22 t22VarMo1124d = gh0Var.mo1124d();
        iw1 iw1Var = t22VarMo1124d.f12212a;
        p22 p22Var2 = t22VarMo1124d.f12213b;
        do2 do2Var = this.f13477c;
        f41 f41VarM2977s = do2Var.f3092a;
        HashMap map2 = do2Var.f3095d;
        yr1 yr1Var = do2Var.f3098g;
        iw1 iw1VarM4228y = iw1Var;
        boolean z4 = false;
        rr1 rr1VarM6823c2 = null;
        while (true) {
            z = true;
            if (f41VarM2977s.isEmpty()) {
                break;
            }
            qn2 qn2Var = (qn2) f41VarM2977s.f3778a;
            if (qn2Var != null) {
                if (rr1VarM6823c2 == null) {
                    rr1VarM6823c2 = qn2Var.m6823c(iw1VarM4228y);
                }
                z4 = z4 || qn2Var.m6827g();
            }
            f41VarM2977s = f41VarM2977s.m2977s(iw1VarM4228y.isEmpty() ? C1067yo.m8899c("") : iw1VarM4228y.m4226v());
            iw1VarM4228y = iw1VarM4228y.m4228y();
        }
        qn2 qn2Var2 = (qn2) do2Var.f3092a.m2976q(iw1Var);
        if (qn2Var2 == null) {
            qn2Var2 = new qn2(yr1Var);
            do2Var.f3092a = do2Var.f3092a.m2979u(iw1Var, qn2Var2);
        } else {
            z4 = z4 || qn2Var2.m6827g();
            if (rr1VarM6823c2 == null) {
                rr1VarM6823c2 = qn2Var2.m6823c(iw1.f5843d);
            }
        }
        yr1Var.m8924c(t22VarMo1124d);
        if (rr1VarM6823c2 == null) {
            c0316elM8923b = yr1Var.m8923b(t22VarMo1124d);
            if (!c0316elM8923b.f3542b) {
                jf0 jf0VarMo1766b = jf0.f6169e;
                for (Map.Entry entry : do2Var.f3092a.m2981w(iw1Var).f3779b) {
                    boolean z5 = z;
                    qn2 qn2Var3 = (qn2) ((f41) entry.getValue()).f3778a;
                    if (qn2Var3 != null && (rr1VarM6823c = qn2Var3.m6823c(iw1.f5843d)) != null) {
                        jf0VarMo1766b = jf0VarMo1766b.mo1766b((C1067yo) entry.getKey(), rr1VarM6823c);
                    }
                    z = z5;
                }
                z2 = z;
                for (zp1 zp1Var : c0316elM8923b.f3541a.f5391a) {
                    if (!jf0VarMo1766b.mo1775l(zp1Var.f15691a)) {
                        jf0VarMo1766b = jf0VarMo1766b.mo1766b(zp1Var.f15691a, zp1Var.f15692b);
                    }
                }
                c0316elM8923b = new C0316el(new i51(jf0VarMo1766b, p22Var2.f10097e), false, false);
            }
            z3 = qn2Var2.m6828h(t22VarMo1124d) != null ? z2 : false;
            if (!z3 && !p22Var2.m6395d()) {
                mb1.m5310r("View does not exist but we have a tag", !map2.containsKey(t22VarMo1124d));
                long j = do2Var.f3100i;
                do2Var.f3100i = 1 + j;
                qo2 qo2Var = new qo2(j);
                map2.put(t22VarMo1124d, qo2Var);
                do2Var.f3094c.put(qo2Var, t22VarMo1124d);
            }
            o51 o51Var = do2Var.f3093b;
            o51Var.getClass();
            sy2 sy2Var = new sy2(6, iw1Var, o51Var);
            map = qn2Var2.f11066a;
            t22 t22VarMo1124d2 = gh0Var.mo1124d();
            py2VarM6826f = qn2Var2.m6826f(t22VarMo1124d2, sy2Var, c0316elM8923b);
            p22Var = t22VarMo1124d2.f12213b;
            if (!p22Var.m6395d()) {
                hashSet = new HashSet();
                it2 = ((C0316el) py2VarM6826f.f10591c.f3682b).f3541a.f5391a.iterator();
                while (it2.hasNext()) {
                    hashSet.add(((zp1) it2.next()).f15691a);
                }
                qn2Var2.f11067b.m8928g();
            }
            if (!map.containsKey(p22Var)) {
                map.put(p22Var, py2VarM6826f);
            }
            map.put(p22Var, py2VarM6826f);
            py2VarM6826f.f10592d.add(gh0Var);
            c0316el = (C0316el) py2VarM6826f.f10591c.f3682b;
            arrayList = new ArrayList();
            i51Var = c0316el.f3541a;
            for (it = i51Var.f5391a.iterator(); it.hasNext(); it = it) {
                zp1 zp1Var2 = (zp1) it.next();
                arrayList.add(new C0112cn(2, i51.m3971d(zp1Var2.f15692b), zp1Var2.f15691a, null));
            }
            if (c0316el.f3542b) {
                arrayList.add(new C0112cn(5, i51Var, null, null));
            }
            arrayListM6608a = py2VarM6826f.m6608a(arrayList, i51Var, gh0Var);
            if (!z3 && !z4 && !this.f13476b) {
                py2 py2VarM6828h = qn2Var2.m6828h(t22VarMo1124d);
                iw1 iw1Var2 = t22VarMo1124d.f12212a;
                qo2VarM2338k = do2Var.m2338k(t22VarMo1124d);
                s31 s31Var = new s31(do2Var, py2VarM6828h);
                do2Var.f3097f.mo818c(do2.m2331i(t22VarMo1124d), qo2VarM2338k, s31Var, s31Var);
                f41VarM2981w = do2Var.f3092a.m2981w(iw1Var2);
                if (qo2VarM2338k != null) {
                    mb1.m5310r("If we're adding a query, it shouldn't be shadowed", !((qn2) f41VarM2981w.f3778a).m6827g());
                    return arrayListM6608a;
                }
                b02 b02Var = new b02(do2Var);
                f41VarM2981w.getClass();
                f41VarM2981w.m2975d(iw1.f5843d, b02Var, null);
            }
            return arrayListM6608a;
        }
        c0316elM8923b = new C0316el(new i51(rr1VarM6823c2, p22Var2.f10097e), true, false);
        z2 = true;
        if (qn2Var2.m6828h(t22VarMo1124d) != null) {
        }
        if (!z3) {
            mb1.m5310r("View does not exist but we have a tag", !map2.containsKey(t22VarMo1124d));
            long j2 = do2Var.f3100i;
            do2Var.f3100i = 1 + j2;
            qo2 qo2Var2 = new qo2(j2);
            map2.put(t22VarMo1124d, qo2Var2);
            do2Var.f3094c.put(qo2Var2, t22VarMo1124d);
        }
        o51 o51Var2 = do2Var.f3093b;
        o51Var2.getClass();
        sy2 sy2Var2 = new sy2(6, iw1Var, o51Var2);
        map = qn2Var2.f11066a;
        t22 t22VarMo1124d3 = gh0Var.mo1124d();
        py2VarM6826f = qn2Var2.m6826f(t22VarMo1124d3, sy2Var2, c0316elM8923b);
        p22Var = t22VarMo1124d3.f12213b;
        if (!p22Var.m6395d()) {
            hashSet = new HashSet();
            it2 = ((C0316el) py2VarM6826f.f10591c.f3682b).f3541a.f5391a.iterator();
            while (it2.hasNext()) {
                hashSet.add(((zp1) it2.next()).f15691a);
            }
            qn2Var2.f11067b.m8928g();
        }
        if (!map.containsKey(p22Var)) {
            map.put(p22Var, py2VarM6826f);
        }
        map.put(p22Var, py2VarM6826f);
        py2VarM6826f.f10592d.add(gh0Var);
        c0316el = (C0316el) py2VarM6826f.f10591c.f3682b;
        arrayList = new ArrayList();
        i51Var = c0316el.f3541a;
        while (it.hasNext()) {
            zp1 zp1Var3 = (zp1) it.next();
            arrayList.add(new C0112cn(2, i51.m3971d(zp1Var3.f15692b), zp1Var3.f15691a, null));
        }
        if (c0316el.f3542b) {
            arrayList.add(new C0112cn(5, i51Var, null, null));
        }
        arrayListM6608a = py2VarM6826f.m6608a(arrayList, i51Var, gh0Var);
        if (!z3) {
            py2 py2VarM6828h2 = qn2Var2.m6828h(t22VarMo1124d);
            iw1 iw1Var3 = t22VarMo1124d.f12212a;
            qo2VarM2338k = do2Var.m2338k(t22VarMo1124d);
            s31 s31Var2 = new s31(do2Var, py2VarM6828h2);
            do2Var.f3097f.mo818c(do2.m2331i(t22VarMo1124d), qo2VarM2338k, s31Var2, s31Var2);
            f41VarM2981w = do2Var.f3092a.m2981w(iw1Var3);
            if (qo2VarM2338k != null) {
                mb1.m5310r("If we're adding a query, it shouldn't be shadowed", !((qn2) f41VarM2981w.f3778a).m6827g());
                return arrayListM6608a;
            }
            b02 b02Var2 = new b02(do2Var);
            f41VarM2981w.getClass();
            f41VarM2981w.m2975d(iw1.f5843d, b02Var2, null);
        }
        return arrayListM6608a;
    }
}
