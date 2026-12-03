package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class fm0 implements InterfaceC0798rf {

    /* JADX INFO: renamed from: a */
    public static final AtomicReference f4035a = new AtomicReference();

    @Override // p000.InterfaceC0798rf
    /* JADX INFO: renamed from: a */
    public final void mo3095a(boolean z) {
        synchronized (hm0.f5064k) {
            try {
                ArrayList arrayList = new ArrayList(hm0.f5065l.values());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    hm0 hm0Var = (hm0) obj;
                    if (hm0Var.f5070e.get()) {
                        Iterator it = hm0Var.f5074i.iterator();
                        while (it.hasNext()) {
                            ((em0) it.next()).mo2282a(z);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
