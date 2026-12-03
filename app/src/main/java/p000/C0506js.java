package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: js */
/* JADX INFO: loaded from: classes.dex */
public final class C0506js extends cj2 {

    /* JADX INFO: renamed from: c */
    public final String f6388c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0506js(String str, m71 m71Var) {
        super("collection_group", m71Var);
        str.getClass();
        m71Var.getClass();
        this.f6388c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.cj2
    /* JADX INFO: renamed from: a */
    public final qe2 mo1409a(z42 z42Var) {
        fx2 fx2VarM3539b0 = gx2.m3539b0();
        fx2VarM3539b0.m3196n("");
        return AbstractC0380gb.m3305O(new gx2[]{fx2VarM3539b0.m3525b(), rx2.m7128n(this.f6388c)});
    }

    @Override // p000.cj2
    /* JADX INFO: renamed from: b */
    public final String mo1410b() {
        return this.f1721a + '(' + this.f6388c + ')';
    }

    @Override // p000.cj2
    /* JADX INFO: renamed from: c */
    public final List mo1411c(po2 po2Var, List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            kp1 kp1Var = (kp1) obj;
            if (kp1Var.m4851d() && mb1.m5298b(kp1Var.f6890a.m4439q(), this.f6388c)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0506js)) {
            return false;
        }
        C0506js c0506js = (C0506js) obj;
        return mb1.m5298b(this.f6388c, c0506js.f6388c) && mb1.m5298b(this.f1722b, c0506js.f1722b);
    }

    public final int hashCode() {
        int iHashCode = this.f6388c.hashCode() * 31;
        this.f1722b.getClass();
        return t62.f12265m.hashCode() + iHashCode;
    }
}
