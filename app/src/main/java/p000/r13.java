package p000;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class r13 {

    /* JADX INFO: renamed from: f */
    public static int f11325f;

    /* JADX INFO: renamed from: a */
    public ArrayList f11326a;

    /* JADX INFO: renamed from: b */
    public int f11327b;

    /* JADX INFO: renamed from: c */
    public int f11328c;

    /* JADX INFO: renamed from: d */
    public ArrayList f11329d;

    /* JADX INFO: renamed from: e */
    public int f11330e;

    /* JADX INFO: renamed from: a */
    public final void m6885a(ArrayList arrayList) {
        int size = this.f11326a.size();
        if (this.f11330e != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                r13 r13Var = (r13) arrayList.get(i);
                if (this.f11330e == r13Var.f11327b) {
                    m6887c(this.f11328c, r13Var);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m6886b(ed1 ed1Var, int i) {
        int iM2652n;
        int iM2652n2;
        ArrayList arrayList = this.f11326a;
        if (arrayList.size() == 0) {
            return 0;
        }
        C1001ww c1001ww = (C1001ww) ((C0964vw) arrayList.get(0)).f13580S;
        ed1Var.m2671t();
        c1001ww.mo3380b(ed1Var, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((C0964vw) arrayList.get(i2)).mo3380b(ed1Var, false);
        }
        if (i == 0 && c1001ww.f14133y0 > 0) {
            k61.m4668b(c1001ww, ed1Var, arrayList, 0);
        }
        if (i == 1 && c1001ww.f14134z0 > 0) {
            k61.m4668b(c1001ww, ed1Var, arrayList, 1);
        }
        try {
            ed1Var.m2667p();
        } catch (Exception e) {
            System.err.println(e.toString() + "\n" + Arrays.toString(e.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.f11329d = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            C0964vw c0964vw = (C0964vw) arrayList.get(i3);
            sg1 sg1Var = new sg1(17);
            new WeakReference(c0964vw);
            ed1.m2652n(c0964vw.f13569H);
            ed1.m2652n(c0964vw.f13570I);
            ed1.m2652n(c0964vw.f13571J);
            ed1.m2652n(c0964vw.f13572K);
            ed1.m2652n(c0964vw.f13573L);
            this.f11329d.add(sg1Var);
        }
        if (i == 0) {
            iM2652n = ed1.m2652n(c1001ww.f13569H);
            iM2652n2 = ed1.m2652n(c1001ww.f13571J);
            ed1Var.m2671t();
        } else {
            iM2652n = ed1.m2652n(c1001ww.f13570I);
            iM2652n2 = ed1.m2652n(c1001ww.f13572K);
            ed1Var.m2671t();
        }
        return iM2652n2 - iM2652n;
    }

    /* JADX INFO: renamed from: c */
    public final void m6887c(int i, r13 r13Var) {
        int i2 = r13Var.f11327b;
        ArrayList arrayList = this.f11326a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            C0964vw c0964vw = (C0964vw) obj;
            ArrayList arrayList2 = r13Var.f11326a;
            if (!arrayList2.contains(c0964vw)) {
                arrayList2.add(c0964vw);
            }
            if (i == 0) {
                c0964vw.f13613m0 = i2;
            } else {
                c0964vw.f13615n0 = i2;
            }
        }
        this.f11330e = i2;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i = this.f11328c;
        if (i == 0) {
            str = "Horizontal";
        } else if (i == 1) {
            str = "Vertical";
        } else {
            str = i == 2 ? "Both" : "Unknown";
        }
        sb.append(str);
        sb.append(" [");
        String strM5070k = li2.m5070k(sb, this.f11327b, "] <");
        ArrayList arrayList = this.f11326a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            strM5070k = strM5070k + " " + ((C0964vw) obj).f13601g0;
        }
        return strM5070k.concat(" >");
    }
}
