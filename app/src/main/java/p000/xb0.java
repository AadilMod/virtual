package p000;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class xb0 {

    /* JADX INFO: renamed from: a */
    public final HashMap f14317a;

    public xb0(int i) {
        switch (i) {
            case 1:
                this.f14317a = new HashMap();
                break;
            default:
                this.f14317a = new HashMap();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m8525a(wb0 wb0Var) {
        kp1 kp1Var = wb0Var.f13807b;
        jb0 jb0Var = kp1Var.f6890a;
        HashMap map = this.f14317a;
        wb0 wb0Var2 = (wb0) map.get(jb0Var);
        if (wb0Var2 == null) {
            map.put(jb0Var, wb0Var);
            return;
        }
        vb0 vb0Var = wb0Var2.f13806a;
        vb0 vb0Var2 = wb0Var.f13806a;
        vb0 vb0Var3 = vb0.f13265d;
        vb0 vb0Var4 = vb0.f13263b;
        if (vb0Var2 != vb0Var4 && vb0Var == vb0Var3) {
            map.put(jb0Var, wb0Var);
            return;
        }
        vb0 vb0Var5 = vb0.f13262a;
        if (vb0Var2 == vb0Var3 && vb0Var != vb0Var5) {
            map.put(jb0Var, new wb0(vb0Var, kp1Var));
            return;
        }
        vb0 vb0Var6 = vb0.f13264c;
        if (vb0Var2 == vb0Var6 && vb0Var == vb0Var6) {
            map.put(jb0Var, new wb0(vb0Var6, kp1Var));
            return;
        }
        if (vb0Var2 == vb0Var6 && vb0Var == vb0Var4) {
            map.put(jb0Var, new wb0(vb0Var4, kp1Var));
            return;
        }
        if (vb0Var2 == vb0Var5 && vb0Var == vb0Var4) {
            map.remove(jb0Var);
            return;
        }
        if (vb0Var2 == vb0Var5 && vb0Var == vb0Var6) {
            map.put(jb0Var, new wb0(vb0Var5, wb0Var2.f13807b));
        } else if (vb0Var2 == vb0Var4 && vb0Var == vb0Var5) {
            map.put(jb0Var, new wb0(vb0Var6, kp1Var));
        } else {
            iw2.m4262l("Unsupported combination of changes %s after %s", vb0Var2, vb0Var);
            throw null;
        }
    }
}
