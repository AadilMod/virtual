package p000;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p11 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f10064a;

    public p11(int i) {
        switch (i) {
            case 1:
                this.f10064a = new ArrayList();
                break;
            case 2:
                this.f10064a = new ArrayList();
                break;
            default:
                this.f10064a = new ArrayList(20);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized p82 m6380a(Class cls) {
        int size = this.f10064a.size();
        for (int i = 0; i < size; i++) {
            q82 q82Var = (q82) this.f10064a.get(i);
            if (q82Var.f10809a.isAssignableFrom(cls)) {
                return q82Var.f10810b;
            }
        }
        return null;
    }
}
