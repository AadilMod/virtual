package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class wn2 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ t22 f13980a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ gh0 f13981b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ u30 f13982c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f13983d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ do2 f13984e;

    public wn2(do2 do2Var, t22 t22Var, gh0 gh0Var, u30 u30Var, boolean z) {
        this.f13984e = do2Var;
        this.f13980a = t22Var;
        this.f13981b = gh0Var;
        this.f13982c = u30Var;
        this.f13983d = z;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object obj;
        t22 t22Var = this.f13980a;
        iw1 iw1Var = t22Var.f12212a;
        do2 do2Var = this.f13984e;
        f41 f41Var = do2Var.f3092a;
        co2 co2Var = do2Var.f3097f;
        qn2 qn2Var = (qn2) f41Var.m2976q(iw1Var);
        ArrayList arrayList = new ArrayList();
        if (qn2Var == null) {
            return arrayList;
        }
        HashMap map = qn2Var.f11066a;
        if (!t22Var.m7412b() && qn2Var.m6828h(t22Var) == null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        boolean zM6827g = qn2Var.m6827g();
        boolean zM7412b = t22Var.m7412b();
        p22 p22Var = t22Var.f12213b;
        u30 u30Var = this.f13982c;
        gh0 gh0Var = this.f13981b;
        if (zM7412b) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                py2 py2Var = (py2) ((Map.Entry) it.next()).getValue();
                List listM6609b = py2Var.m6609b(gh0Var, u30Var);
                t22 t22Var2 = py2Var.f10589a;
                arrayList3.addAll(listM6609b);
                if (py2Var.f10592d.isEmpty()) {
                    it.remove();
                    if (!t22Var2.f12213b.m6395d()) {
                        arrayList2.add(t22Var2);
                    }
                }
            }
        } else {
            py2 py2Var2 = (py2) map.get(p22Var);
            if (py2Var2 != null) {
                t22 t22Var3 = py2Var2.f10589a;
                arrayList3.addAll(py2Var2.m6609b(gh0Var, u30Var));
                if (py2Var2.f10592d.isEmpty()) {
                    map.remove(p22Var);
                    if (!t22Var3.f12213b.m6395d()) {
                        arrayList2.add(t22Var3);
                    }
                }
            }
        }
        if (zM6827g && !qn2Var.m6827g()) {
            arrayList2.add(t22.m7411a(t22Var.f12212a));
        }
        if (map.isEmpty()) {
            do2Var.f3092a = do2Var.f3092a.m2978t(iw1Var);
        }
        int size = arrayList2.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            t22 t22Var4 = (t22) obj2;
            do2Var.f3098g.m8928g();
            z = z || t22Var4.f12213b.m6395d();
        }
        if (this.f13983d) {
            return null;
        }
        f41 f41VarM2977s = do2Var.f3092a;
        Object obj3 = f41VarM2977s.f3778a;
        boolean z2 = obj3 != null && ((qn2) obj3).m6827g();
        gw1 gw1Var = new gw1(iw1Var);
        while (gw1Var.hasNext()) {
            f41VarM2977s = f41VarM2977s.m2977s((C1067yo) gw1Var.next());
            z2 = z2 || ((obj = f41VarM2977s.f3778a) != null && ((qn2) obj).m6827g());
            if (z2 || f41VarM2977s.isEmpty()) {
                break;
            }
        }
        if (z && !z2) {
            f41 f41VarM2981w = do2Var.f3092a.m2981w(iw1Var);
            if (!f41VarM2981w.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                do2.m2330h(f41VarM2981w, arrayList4);
                int size2 = arrayList4.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj4 = arrayList4.get(i2);
                    i2++;
                    py2 py2Var3 = (py2) obj4;
                    s31 s31Var = new s31(do2Var, py2Var3);
                    co2Var.mo818c(do2.m2331i(py2Var3.f10589a), (qo2) s31Var.f11802c, s31Var, s31Var);
                }
            }
        }
        if (!z2 && !arrayList2.isEmpty() && u30Var == null) {
            if (z) {
                co2Var.mo816a(do2.m2331i(t22Var));
            } else {
                int size3 = arrayList2.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj5 = arrayList2.get(i3);
                    i3++;
                    t22 t22Var5 = (t22) obj5;
                    mb1.m5311s(do2Var.m2338k(t22Var5) != null);
                    co2Var.mo816a(do2.m2331i(t22Var5));
                }
            }
        }
        int size4 = arrayList2.size();
        int i4 = 0;
        while (i4 < size4) {
            Object obj6 = arrayList2.get(i4);
            i4++;
            t22 t22Var6 = (t22) obj6;
            if (!t22Var6.f12213b.m6395d()) {
                qo2 qo2VarM2338k = do2Var.m2338k(t22Var6);
                mb1.m5311s(qo2VarM2338k != null);
                do2Var.f3095d.remove(t22Var6);
                do2Var.f3094c.remove(qo2VarM2338k);
            }
        }
        return arrayList3;
    }
}
