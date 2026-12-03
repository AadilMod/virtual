package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class wj3 extends ek3 {

    /* JADX INFO: renamed from: a */
    public final lg3 f13948a;

    /* JADX INFO: renamed from: b */
    public final int f13949b;

    public wj3(gh3 gh3Var) throws C0323es {
        gh3Var.getClass();
        this.f13948a = gh3Var;
        int i = 0;
        int i2 = 0;
        while (true) {
            lg3 lg3Var = this.f13948a;
            if (i >= lg3Var.size()) {
                break;
            }
            int iMo1073a = ((ek3) lg3Var.get(i)).mo1073a();
            if (i2 < iMo1073a) {
                i2 = iMo1073a;
            }
            i++;
        }
        int i3 = i2 + 1;
        this.f13949b = i3;
        if (i3 > 8) {
            throw new C0323es("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // p000.ek3
    /* JADX INFO: renamed from: a */
    public final int mo1073a() {
        return this.f13949b;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        ek3 ek3Var = (ek3) obj;
        int iZza = ek3Var.zza();
        int iM2748d = ek3.m2748d((byte) -128);
        if (iM2748d != iZza) {
            return iM2748d - ek3Var.zza();
        }
        lg3 lg3Var = ((wj3) ek3Var).f13948a;
        lg3 lg3Var2 = this.f13948a;
        if (lg3Var2.size() != lg3Var.size()) {
            return lg3Var2.size() - lg3Var.size();
        }
        for (int i = 0; i < lg3Var2.size(); i++) {
            int iCompareTo = ((ek3) lg3Var2.get(i)).compareTo((ek3) lg3Var.get(i));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wj3.class == obj.getClass()) {
            return this.f13948a.equals(((wj3) obj).f13948a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(ek3.m2748d((byte) -128)), this.f13948a});
    }

    public final String toString() {
        lg3 lg3Var = this.f13948a;
        if (lg3Var.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int size = lg3Var.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((ek3) lg3Var.get(i)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(sg1.m7286l(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(sg1.m7286l(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            C0933v1.m7857d(e);
            return null;
        }
    }

    @Override // p000.ek3
    public final int zza() {
        return ek3.m2748d((byte) -128);
    }
}
