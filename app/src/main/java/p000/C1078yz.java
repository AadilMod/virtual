package p000;

import android.content.Context;

/* JADX INFO: renamed from: yz */
/* JADX INFO: loaded from: classes.dex */
public final class C1078yz implements yi0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15175a;

    /* JADX INFO: renamed from: b */
    public final Object f15176b;

    public /* synthetic */ C1078yz(Object obj, int i) {
        this.f15175a = i;
        this.f15176b = obj;
    }

    @Override // p000.e12
    public final Object get() {
        int i = this.f15175a;
        Object obj = this.f15176b;
        switch (i) {
            case 0:
                return new o51((Context) ((C1078yz) obj).f15176b, new vh1(16), new vh1(13), 15);
            default:
                return obj;
        }
    }
}
