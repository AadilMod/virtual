package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ir0 implements InterfaceC0049ax {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5739a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5740b;

    public /* synthetic */ ir0(Object obj, int i) {
        this.f5739a = i;
        this.f5740b = obj;
    }

    @Override // p000.InterfaceC0049ax
    public final void accept(Object obj) {
        switch (this.f5739a) {
            case 0:
                jr0 jr0Var = (jr0) obj;
                if (jr0Var == null) {
                    jr0Var = new jr0(-3);
                }
                ((C0097c8) this.f5740b).m1342s(jr0Var);
                return;
            default:
                jr0 jr0Var2 = (jr0) obj;
                synchronized (kr0.f6911c) {
                    try {
                        ah2 ah2Var = kr0.f6912d;
                        ArrayList arrayList = (ArrayList) ah2Var.get((String) this.f5740b);
                        if (arrayList == null) {
                            return;
                        }
                        ah2Var.remove((String) this.f5740b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((InterfaceC0049ax) arrayList.get(i)).accept(jr0Var2);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
