package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class we1 {

    /* JADX INFO: renamed from: a */
    public final my1 f13857a;

    /* JADX INFO: renamed from: b */
    public final List f13858b;

    /* JADX INFO: renamed from: c */
    public final String f13859c;

    public we1(Class cls, Class cls2, Class cls3, List list, my1 my1Var) {
        this.f13857a = my1Var;
        if (list.isEmpty()) {
            pt1.m6581o("Must not be empty.");
            throw null;
        }
        this.f13858b = list;
        this.f13859c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX INFO: renamed from: a */
    public final j82 m8256a(int i, int i2, p20 p20Var, ug1 ug1Var, xu1 xu1Var) {
        my1 my1Var = this.f13857a;
        List list = (List) my1Var.mo5508f();
        f40.m2929f(list, "Argument must not be null");
        try {
            List list2 = this.f13858b;
            int size = list2.size();
            j82 j82VarM4953a = null;
            for (int i3 = 0; i3 < size; i3++) {
                try {
                    j82VarM4953a = ((l40) list2.get(i3)).m4953a(i, i2, p20Var, ug1Var, xu1Var);
                } catch (hy0 e) {
                    list.add(e);
                }
                if (j82VarM4953a != null) {
                    break;
                }
            }
            if (j82VarM4953a == null) {
                throw new hy0(this.f13859c, new ArrayList(list));
            }
            my1Var.mo5507c(list);
            return j82VarM4953a;
        } catch (Throwable th) {
            my1Var.mo5507c(list);
            throw th;
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f13858b.toArray()) + '}';
    }
}
