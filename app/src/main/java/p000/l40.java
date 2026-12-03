package p000;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class l40 {

    /* JADX INFO: renamed from: a */
    public final Class f7054a;

    /* JADX INFO: renamed from: b */
    public final List f7055b;

    /* JADX INFO: renamed from: c */
    public final w82 f7056c;

    /* JADX INFO: renamed from: d */
    public final my1 f7057d;

    /* JADX INFO: renamed from: e */
    public final String f7058e;

    public l40(Class cls, Class cls2, Class cls3, List list, w82 w82Var, my1 my1Var) {
        this.f7054a = cls;
        this.f7055b = list;
        this.f7056c = w82Var;
        this.f7057d = my1Var;
        this.f7058e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX INFO: renamed from: a */
    public final j82 m4953a(int i, int i2, p20 p20Var, ug1 ug1Var, xu1 xu1Var) {
        j82 j82VarMo3121a;
        hs2 hs2Var;
        int iMo1333j;
        p82 p82VarM6380a;
        j82 j82Var;
        boolean z;
        boolean z2;
        Object c20Var;
        String str;
        my1 my1Var = this.f7057d;
        List list = (List) my1Var.mo5508f();
        f40.m2929f(list, "Argument must not be null");
        try {
            j82 j82VarM4954b = m4954b(p20Var, i, i2, xu1Var, list);
            my1Var.mo5507c(list);
            k40 k40Var = (k40) ug1Var.f12786c;
            int i3 = ug1Var.f12785b;
            i40 i40Var = k40Var.f6546a;
            Class<?> cls = j82VarM4954b.get().getClass();
            if (i3 != 4) {
                hs2 hs2VarM3967e = i40Var.m3967e(cls);
                hs2Var = hs2VarM3967e;
                j82VarMo3121a = hs2VarM3967e.mo3121a(k40Var.f6553n, j82VarM4954b, k40Var.f6557r, k40Var.f6558s);
            } else {
                j82VarMo3121a = j82VarM4954b;
                hs2Var = null;
            }
            if (!j82VarM4954b.equals(j82VarMo3121a)) {
                j82VarM4954b.mo3710e();
            }
            if (i40Var.f5359c.m2866a().f8249d.m6380a(j82VarMo3121a.mo3708c()) != null) {
                p82VarM6380a = i40Var.f5359c.m2866a().f8249d.m6380a(j82VarMo3121a.mo3708c());
                if (p82VarM6380a == null) {
                    throw new m62(j82VarMo3121a.mo3708c());
                }
                iMo1333j = p82VarM6380a.mo1333j(k40Var.f6560u);
            } else {
                iMo1333j = 3;
                p82VarM6380a = null;
            }
            na1 na1Var = k40Var.f6535B;
            ArrayList arrayListM3964b = i40Var.m3964b();
            int size = arrayListM3964b.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    j82Var = null;
                    z = false;
                    break;
                }
                j82Var = null;
                if (((do1) arrayListM3964b.get(i4)).f3089a.equals(na1Var)) {
                    z = true;
                    break;
                }
                i4++;
            }
            switch (k40Var.f6559t.f12310a) {
                default:
                    if (((!z && i3 == 3) || i3 == 1) && iMo1333j == 2) {
                        z2 = true;
                        break;
                    }
                case 0:
                case 1:
                    z2 = false;
                    break;
            }
            if (z2) {
                if (p82VarM6380a == null) {
                    throw new m62(j82VarMo3121a.get().getClass());
                }
                int iM5079t = li2.m5079t(iMo1333j);
                if (iM5079t == 0) {
                    c20Var = new c20(k40Var.f6535B, k40Var.f6554o);
                } else {
                    if (iM5079t != 1) {
                        if (iMo1333j == 1) {
                            str = "SOURCE";
                        } else if (iMo1333j != 2) {
                            str = iMo1333j != 3 ? "null" : "NONE";
                        } else {
                            str = "TRANSFORMED";
                        }
                        pt1.m6581o("Unknown strategy: ".concat(str));
                        return j82Var;
                    }
                    c20Var = new l82(i40Var.f5359c.f3704a, k40Var.f6535B, k40Var.f6554o, k40Var.f6557r, k40Var.f6558s, hs2Var, cls, k40Var.f6560u);
                }
                lf1 lf1Var = (lf1) lf1.f7216e.mo5508f();
                lf1Var.f7220d = false;
                lf1Var.f7219c = true;
                lf1Var.f7218b = j82VarMo3121a;
                o51 o51Var = k40Var.f6551f;
                o51Var.f8859b = c20Var;
                o51Var.f8860c = p82VarM6380a;
                o51Var.f8861d = lf1Var;
                j82VarMo3121a = lf1Var;
            }
            return this.f7056c.mo3393m(j82VarMo3121a, xu1Var);
        } catch (Throwable th) {
            my1Var.mo5507c(list);
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final j82 m4954b(p20 p20Var, int i, int i2, xu1 xu1Var, List list) throws hy0 {
        List list2 = this.f7055b;
        int size = list2.size();
        j82 j82VarMo3083a = null;
        for (int i3 = 0; i3 < size; i3++) {
            m82 m82Var = (m82) list2.get(i3);
            try {
                if (m82Var.mo3084b(p20Var.mo1495i(), xu1Var)) {
                    j82VarMo3083a = m82Var.mo3083a(p20Var.mo1495i(), i, i2, xu1Var);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Objects.toString(m82Var);
                }
                list.add(e);
            }
            if (j82VarMo3083a != null) {
                break;
            }
        }
        if (j82VarMo3083a != null) {
            return j82VarMo3083a;
        }
        throw new hy0(this.f7058e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.f7054a + ", decoders=" + this.f7055b + ", transcoder=" + this.f7056c + '}';
    }
}
