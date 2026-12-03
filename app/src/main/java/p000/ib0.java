package p000;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ib0 implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5454a;

    public /* synthetic */ ib0(int i) {
        this.f5454a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f5454a) {
            case 0:
                return ((jb0) obj).compareTo((jb0) obj2);
            case 1:
                mb0 mb0Var = (mb0) obj;
                mb0 mb0Var2 = (mb0) obj2;
                int iM4438a = mb0Var.f7696a.compareTo(mb0Var2.f7696a);
                return iM4438a != 0 ? iM4438a : Integer.compare(mb0Var.f7697b, mb0Var2.f7697b);
            case 2:
                mb0 mb0Var3 = (mb0) obj;
                mb0 mb0Var4 = (mb0) obj2;
                int iCompare = Integer.compare(mb0Var3.f7697b, mb0Var4.f7697b);
                return iCompare != 0 ? iCompare : mb0Var3.f7696a.compareTo(mb0Var4.f7696a);
            case 3:
                return C0309ee.m2680c((kp1) obj).m2681a(C0309ee.m2680c((kp1) obj2));
            case 4:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    byte b2 = bArr2[i];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 5:
                C0023am c0023am = (C0023am) obj;
                C0023am c0023am2 = (C0023am) obj2;
                if (c0023am.m283w() && !c0023am2.m283w()) {
                    return -1;
                }
                if (!c0023am2.m283w() || c0023am.m283w()) {
                    return Integer.compare(c0023am.m285y().m667u(), c0023am2.m285y().m667u());
                }
                return 1;
            case 6:
                return ((Long) obj2).compareTo((Long) obj);
            case 7:
                C0273de c0273de = (C0273de) obj;
                C0273de c0273de2 = (C0273de) obj2;
                int iCompare2 = Long.compare(c0273de.f2957d.f3900a, c0273de2.f2957d.f3900a);
                return iCompare2 == 0 ? c0273de.f2955b.compareTo(c0273de2.f2955b) : iCompare2;
            case 8:
                return Integer.compare(((op1) obj).f9901a, ((op1) obj2).f9901a);
            case 9:
                return ((lk0) obj).f7318c.compareTo(((lk0) obj2).f7318c);
            default:
                return ((Comparable) obj).compareTo((Comparable) obj2);
        }
    }
}
