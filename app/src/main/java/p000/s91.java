package p000;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s91 implements vs1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11877a;

    public /* synthetic */ s91(int i) {
        this.f11877a = i;
    }

    @Override // p000.pf0
    /* JADX INFO: renamed from: a */
    public final void mo144a(Object obj, Object obj2) {
        switch (this.f11877a) {
            case 0:
                throw new vf0("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                ws1 ws1Var = (ws1) obj2;
                ws1Var.mo8326a(y02.f14642g, entry.getKey());
                ws1Var.mo8326a(y02.f14643h, entry.getValue());
                return;
            default:
                throw new vf0("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
