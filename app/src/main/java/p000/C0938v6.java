package p000;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: renamed from: v6 */
/* JADX INFO: loaded from: classes.dex */
public final class C0938v6 implements pc2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13181a;

    /* JADX INFO: renamed from: b */
    public final Object f13182b;

    public C0938v6(ev1 ev1Var) {
        this.f13181a = 1;
        this.f13182b = new LinkedHashSet();
        ev1Var.m2825I("androidx.savedstate.Restarter", this);
    }

    @Override // p000.pc2
    /* JADX INFO: renamed from: a */
    public final Bundle mo3519a() {
        int i = this.f13181a;
        Object obj = this.f13182b;
        switch (i) {
            case 0:
                Bundle bundle = new Bundle();
                ((AbstractActivityC1012x6) obj).m8477p().getClass();
                return bundle;
            default:
                Bundle bundleM9288a = zx0.m9288a((wv1[]) Arrays.copyOf(new wv1[0], 0));
                List listM5442b0 = AbstractC0617ms.m5442b0((LinkedHashSet) obj);
                bundleM9288a.putStringArrayList("classes_to_restore", listM5442b0 instanceof ArrayList ? (ArrayList) listM5442b0 : new ArrayList<>(listM5442b0));
                return bundleM9288a;
        }
    }

    public C0938v6(AbstractActivityC1012x6 abstractActivityC1012x6) {
        this.f13181a = 0;
        this.f13182b = abstractActivityC1012x6;
    }
}
