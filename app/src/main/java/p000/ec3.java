package p000;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class ec3 {

    /* JADX INFO: renamed from: a */
    public final int f3413a;

    /* JADX INFO: renamed from: b */
    public final wz1 f3414b = new wz1(this, 13);

    /* JADX INFO: renamed from: c */
    public hm0 f3415c;

    /* JADX INFO: renamed from: d */
    public va3 f3416d;

    /* JADX INFO: renamed from: e */
    public dl3 f3417e;

    /* JADX INFO: renamed from: f */
    public sg3 f3418f;

    /* JADX INFO: renamed from: g */
    public sy2 f3419g;

    /* JADX INFO: renamed from: h */
    public pc3 f3420h;

    /* JADX INFO: renamed from: i */
    public nc3 f3421i;

    /* JADX INFO: renamed from: j */
    public AbstractC0527kc f3422j;

    /* JADX INFO: renamed from: k */
    public sy2 f3423k;

    /* JADX INFO: renamed from: l */
    public oc3 f3424l;

    /* JADX INFO: renamed from: m */
    public boolean f3425m;

    public ec3(int i) {
        new ArrayList();
        this.f3413a = i;
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo2644a();

    /* JADX INFO: renamed from: b */
    public abstract void mo2645b();

    /* JADX INFO: renamed from: c */
    public abstract void mo2646c(TaskCompletionSource taskCompletionSource, vb3 vb3Var);

    /* JADX INFO: renamed from: d */
    public final void m2647d(hm0 hm0Var) {
        do0.m2307j(hm0Var, "firebaseApp cannot be null");
        this.f3415c = hm0Var;
    }

    /* JADX INFO: renamed from: e */
    public final void m2648e(Status status) {
        this.f3425m = true;
        this.f3419g.m7395w(null, status);
    }

    /* JADX INFO: renamed from: f */
    public final void m2649f(Object obj) {
        this.f3425m = true;
        this.f3419g.m7395w(obj, null);
    }
}
