package p000;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ni2 extends cj2 {

    /* JADX INFO: renamed from: d */
    public static final ni2 f8487d;

    /* JADX INFO: renamed from: c */
    public final av1[] f8488c;

    static {
        ik0 ik0Var = ik0.f5630c;
        ik0Var.getClass();
        f8487d = new ni2(new av1[]{new av1(ik0Var, zu1.f15737b)}, m71.f7649a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni2(av1[] av1VarArr, m71 m71Var) {
        super("sort", m71Var);
        av1VarArr.getClass();
        m71Var.getClass();
        this.f8488c = av1VarArr;
    }

    @Override // p000.cj2
    /* JADX INFO: renamed from: a */
    public final qe2 mo1409a(z42 z42Var) {
        return new f70(AbstractC0380gb.m3305O(this.f8488c), new C0782r(z42Var, 16), 3);
    }

    @Override // p000.cj2
    /* JADX INFO: renamed from: b */
    public final String mo1410b() {
        return this.f1721a + '(' + AbstractC0380gb.m3319c0(this.f8488c, new lw1(6), 30) + ')';
    }

    @Override // p000.cj2
    /* JADX INFO: renamed from: c */
    public final List mo1411c(po2 po2Var, List list) {
        list.getClass();
        return AbstractC0617ms.m5437W(list, new dj2(this.f8488c, po2Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ni2)) {
            return false;
        }
        ni2 ni2Var = (ni2) obj;
        return Arrays.equals(this.f8488c, ni2Var.f8488c) && mb1.m5298b(this.f1722b, ni2Var.f1722b);
    }

    public final int hashCode() {
        int iHashCode = Arrays.hashCode(this.f8488c) * 31;
        this.f1722b.getClass();
        return t62.f12265m.hashCode() + iHashCode;
    }
}
