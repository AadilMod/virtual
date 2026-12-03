package p000;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class wu0 extends ni0 {

    /* JADX INFO: renamed from: a */
    public final String f14093a;

    /* JADX INFO: renamed from: b */
    public final vt0 f14094b;

    /* JADX INFO: renamed from: c */
    public final ni0[] f14095c;

    /* JADX INFO: renamed from: d */
    public final m71 f14096d;

    public wu0(String str, ArrayList arrayList, m71 m71Var) {
        str.getClass();
        m71Var.getClass();
        vt0 vt0Var = (vt0) zu0.f15736a.get(str);
        vt0Var = vt0Var == null ? uw2.f13023b : vt0Var;
        ni0[] ni0VarArr = (ni0[]) arrayList.toArray(new ni0[0]);
        ni0VarArr.getClass();
        this.f14093a = str;
        this.f14094b = vt0Var;
        this.f14095c = ni0VarArr;
        this.f14096d = m71Var;
    }

    @Override // p000.ni0
    /* JADX INFO: renamed from: a */
    public final String mo4133a() {
        ni0[] ni0VarArr = this.f14095c;
        ArrayList arrayList = new ArrayList(ni0VarArr.length);
        for (ni0 ni0Var : ni0VarArr) {
            arrayList.add(ni0Var.mo4133a());
        }
        StringBuilder sb = new StringBuilder("fn(");
        sb.append(this.f14093a);
        sb.append('[');
        return li2.m5071l(sb, AbstractC0617ms.m5431Q(arrayList, ",", null, null, null, 62), "])");
    }

    @Override // p000.ni0
    /* JADX INFO: renamed from: b */
    public final vt0 mo4134b(po2 po2Var) {
        ni0[] ni0VarArr = this.f14095c;
        ArrayList arrayList = new ArrayList(ni0VarArr.length);
        for (ni0 ni0Var : ni0VarArr) {
            arrayList.add(ni0Var.mo4134b(po2Var));
        }
        return (vt0) this.f14094b.invoke(arrayList);
    }

    @Override // p000.ni0
    /* JADX INFO: renamed from: c */
    public final gx2 mo4135c(z42 z42Var) {
        rt0 rt0VarM3154z = fu0.m3154z();
        rt0VarM3154z.m3527d();
        fu0.m3150t((fu0) rt0VarM3154z.f4710b, this.f14093a);
        for (ni0 ni0Var : this.f14095c) {
            gx2 gx2VarMo4135c = ni0Var.mo4135c(z42Var);
            rt0VarM3154z.m3527d();
            fu0.m3152v((fu0) rt0VarM3154z.f4710b, gx2VarMo4135c);
        }
        vu0 vu0Var = new vu0(rt0VarM3154z, rt0.class, "putOptions(Ljava/lang/String;Lcom/google/firestore/v1/Value;)Lcom/google/firestore/v1/Function$Builder;", 0);
        this.f14096d.getClass();
        m71.m5268a(vu0Var);
        fx2 fx2VarM3539b0 = gx2.m3539b0();
        fx2VarM3539b0.m3527d();
        gx2.m3534C((fu0) rt0VarM3154z.m3525b(), (gx2) fx2VarM3539b0.f4710b);
        return (gx2) fx2VarM3539b0.m3525b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wu0)) {
            return false;
        }
        wu0 wu0Var = (wu0) obj;
        return mb1.m5298b(this.f14093a, wu0Var.f14093a) && Arrays.equals(this.f14095c, wu0Var.f14095c) && mb1.m5298b(this.f14096d, wu0Var.f14096d);
    }

    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f14095c) + (this.f14093a.hashCode() * 31)) * 31;
        this.f14096d.getClass();
        return t62.f12265m.hashCode() + iHashCode;
    }
}
