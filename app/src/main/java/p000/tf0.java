package p000;

import java.util.AbstractMap;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class tf0 implements e41 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f12368a;

    public tf0(int i) {
        switch (i) {
            case 2:
                this.f12368a = new ArrayList();
                break;
            default:
                this.f12368a = new ArrayList();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized ArrayList m7539a(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        ArrayList arrayList2 = this.f12368a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            fs2 fs2Var = (fs2) obj;
            if ((fs2Var.f4201a.isAssignableFrom(cls) && cls2.isAssignableFrom(fs2Var.f4202b)) && !arrayList.contains(fs2Var.f4202b)) {
                arrayList.add(fs2Var.f4202b);
            }
        }
        return arrayList;
    }

    @Override // p000.e41
    /* JADX INFO: renamed from: w */
    public Object mo823w(iw1 iw1Var, Object obj, Object obj2) {
        this.f12368a.add(new AbstractMap.SimpleImmutableEntry(iw1Var, obj));
        return null;
    }

    public tf0(ArrayList arrayList) {
        this.f12368a = arrayList;
    }
}
