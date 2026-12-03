package p000;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class oh2 implements InterfaceC1111zv {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ph2 f9040a;

    public oh2(ph2 ph2Var) {
        this.f9040a = ph2Var;
    }

    @Override // p000.InterfaceC1111zv
    /* JADX INFO: renamed from: a */
    public final void mo5875a(boolean z) {
        ArrayList arrayList;
        iw2.m4254c();
        synchronized (this.f9040a) {
            arrayList = new ArrayList((HashSet) this.f9040a.f10337d);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((InterfaceC1111zv) obj).mo5875a(z);
        }
    }
}
