package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h01 {

    /* JADX INFO: renamed from: a */
    public final cx2 f4766a;

    /* JADX INFO: renamed from: b */
    public final String f4767b;

    /* JADX INFO: renamed from: c */
    public final bx2 f4768c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f4769d;

    /* JADX INFO: renamed from: e */
    public final boolean f4770e;

    /* JADX INFO: renamed from: f */
    public final List f4771f;

    public h01(cx2 cx2Var, String str, bx2 bx2Var, ArrayList arrayList, boolean z, List list) {
        cx2Var.getClass();
        str.getClass();
        bx2Var.getClass();
        this.f4766a = cx2Var;
        this.f4767b = str;
        this.f4768c = bx2Var;
        this.f4769d = arrayList;
        this.f4770e = z;
        this.f4771f = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h01)) {
            return false;
        }
        h01 h01Var = (h01) obj;
        return mb1.m5298b(this.f4766a, h01Var.f4766a) && mb1.m5298b(this.f4767b, h01Var.f4767b) && this.f4768c == h01Var.f4768c && this.f4769d.equals(h01Var.f4769d) && this.f4770e == h01Var.f4770e && this.f4771f.equals(h01Var.f4771f);
    }

    public final int hashCode() {
        return this.f4771f.hashCode() + ((Boolean.hashCode(this.f4770e) + ((this.f4769d.hashCode() + ((this.f4768c.hashCode() + li2.m5063d(this.f4766a.hashCode() * 31, 31, this.f4767b)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Row(slot=" + this.f4766a + ", title=" + this.f4767b + ", kind=" + this.f4768c + ", missing=" + this.f4769d + ", anyGoogle=" + this.f4770e + ", emails=" + this.f4771f + ")";
    }
}
