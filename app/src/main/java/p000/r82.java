package p000;

import java.io.EOFException;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r82 extends ol0 {

    /* JADX INFO: renamed from: e */
    public static final hw1 f11405e;

    /* JADX INFO: renamed from: b */
    public final ClassLoader f11406b;

    /* JADX INFO: renamed from: c */
    public final ol0 f11407c;

    /* JADX INFO: renamed from: d */
    public final io2 f11408d;

    static {
        String str = hw1.f5262b;
        f11405e = di1.m2252r("/");
    }

    public r82(ClassLoader classLoader) {
        ba1 ba1Var = ol0.f9835a;
        ba1Var.getClass();
        this.f11406b = classLoader;
        this.f11407c = ba1Var;
        this.f11408d = new io2(new C0331f(this, 11));
    }

    @Override // p000.ol0
    /* JADX INFO: renamed from: f */
    public final aa1 mo1003f(hw1 hw1Var) throws EOFException, FileNotFoundException {
        hw1 hw1Var2 = hw1Var;
        if (!di1.m2247i(hw1Var2)) {
            pt1.m6583r(hw1Var2, "file not found: ");
            return null;
        }
        hw1 hw1Var3 = f11405e;
        hw1Var3.getClass();
        hw1 hw1VarM1272b = AbstractC0088c.m1272b(hw1Var3, hw1Var2, true);
        C0110cl c0110cl = hw1VarM1272b.f5263a;
        C0110cl c0110cl2 = hw1Var3.f5263a;
        int iM1271a = AbstractC0088c.m1271a(hw1VarM1272b);
        hw1 hw1Var4 = iM1271a == -1 ? null : new hw1(c0110cl.mo1429C(0, iM1271a));
        int iM1271a2 = AbstractC0088c.m1271a(hw1Var3);
        if (!mb1.m5298b(hw1Var4, iM1271a2 == -1 ? null : new hw1(c0110cl2.mo1429C(0, iM1271a2)))) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + hw1VarM1272b + " and " + hw1Var3).toString());
        }
        ArrayList arrayListM3904a = hw1VarM1272b.m3904a();
        ArrayList arrayListM3904a2 = hw1Var3.m3904a();
        int iMin = Math.min(arrayListM3904a.size(), arrayListM3904a2.size());
        int i = 0;
        while (i < iMin && mb1.m5298b(arrayListM3904a.get(i), arrayListM3904a2.get(i))) {
            i++;
        }
        if (i == iMin && c0110cl.mo1437q() == c0110cl2.mo1437q()) {
            hw1VarM1272b = di1.m2252r(".");
        } else {
            if (arrayListM3904a2.subList(i, arrayListM3904a2.size()).indexOf(AbstractC0088c.f1510e) != -1) {
                throw new IllegalArgumentException(("Impossible relative path to resolve: " + hw1VarM1272b + " and " + hw1Var3).toString());
            }
            if (!mb1.m5298b(c0110cl2, AbstractC0088c.f1509d)) {
                C0802rj c0802rj = new C0802rj();
                C0110cl c0110clM1273c = AbstractC0088c.m1273c(hw1Var3);
                if (c0110clM1273c == null && (c0110clM1273c = AbstractC0088c.m1273c(hw1VarM1272b)) == null) {
                    c0110clM1273c = AbstractC0088c.m1276f(hw1.f5262b);
                }
                int size = arrayListM3904a2.size();
                for (int i2 = i; i2 < size; i2++) {
                    c0802rj.m7019H(AbstractC0088c.f1510e);
                    c0802rj.m7019H(c0110clM1273c);
                }
                int size2 = arrayListM3904a.size();
                while (i < size2) {
                    c0802rj.m7019H((C0110cl) arrayListM3904a.get(i));
                    c0802rj.m7019H(c0110clM1273c);
                    i++;
                }
                hw1VarM1272b = AbstractC0088c.m1274d(c0802rj, false);
            }
        }
        String strM1432G = hw1VarM1272b.f5263a.m1432G();
        for (wv1 wv1Var : (List) this.f11408d.m4182a()) {
            try {
                return ((ol0) wv1Var.f14111a).mo1003f(((hw1) wv1Var.f14112b).m3905c(strM1432G));
            } catch (FileNotFoundException unused) {
            }
        }
        pt1.m6583r(hw1Var2, "file not found: ");
        return null;
    }
}
