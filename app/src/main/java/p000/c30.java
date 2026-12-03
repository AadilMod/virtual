package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c30 extends cn2 implements ju0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1544a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f1545b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1546c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c30(Object obj, InterfaceC0659nx interfaceC0659nx, int i) {
        super(2, interfaceC0659nx);
        this.f1544a = i;
        this.f1546c = obj;
    }

    @Override // p000.AbstractC0422hg
    public final InterfaceC0659nx create(Object obj, InterfaceC0659nx interfaceC0659nx) {
        int i = this.f1544a;
        Object obj2 = this.f1546c;
        switch (i) {
            case 0:
                c30 c30Var = new c30((oj2) obj2, interfaceC0659nx, 0);
                c30Var.f1545b = obj;
                return c30Var;
            case 1:
                c30 c30Var2 = new c30((vt0) obj2, interfaceC0659nx, 1);
                c30Var2.f1545b = obj;
                return c30Var2;
            default:
                c30 c30Var3 = new c30((Set) obj2, interfaceC0659nx, 2);
                c30Var3.f1545b = obj;
                return c30Var3;
        }
    }

    @Override // p000.ju0
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f1544a;
        fu2 fu2Var = fu2.f4218a;
        switch (i) {
            case 0:
                return ((c30) create((oj2) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
            case 1:
                ((c30) create((mp1) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
                return fu2Var;
            default:
                return ((c30) create((mp1) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2Var);
        }
    }

    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        int i = this.f1544a;
        boolean z = true;
        Object obj2 = this.f1546c;
        switch (i) {
            case 0:
                iw2.m4236H(obj);
                oj2 oj2Var = (oj2) this.f1545b;
                return Boolean.valueOf((oj2Var instanceof a20) && oj2Var.f9103a <= ((oj2) obj2).f9103a);
            case 1:
                iw2.m4236H(obj);
                ((vt0) obj2).invoke((mp1) this.f1545b);
                return fu2.f4218a;
            default:
                iw2.m4236H(obj);
                Set setKeySet = ((mp1) this.f1545b).m5405a().keySet();
                ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(setKeySet, 10));
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((zy1) it.next()).f15782a);
                }
                Set set = (Set) obj2;
                if (set != ig2.f5525a) {
                    if (set == null || !set.isEmpty()) {
                        Iterator it2 = set.iterator();
                        while (it2.hasNext()) {
                            if (!arrayList.contains((String) it2.next())) {
                            }
                        }
                        z = false;
                    } else {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
