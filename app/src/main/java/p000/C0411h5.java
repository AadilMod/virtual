package p000;

import android.content.Context;
import android.util.Log;

/* JADX INFO: renamed from: h5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0411h5 extends rr0 {

    /* JADX INFO: renamed from: v */
    public final nt1 f4830v;

    /* JADX INFO: renamed from: w */
    public Context f4831w;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    static {
        try {
            try {
                ((uh1) ot1.class.asSubclass(uh1.class).getConstructor(null).newInstance(null)).getClass();
            } catch (Exception e) {
                Log.w("AndroidChannelBuilder", "Failed to construct OkHttpChannelProvider", e);
            }
        } catch (ClassCastException e2) {
            Log.w("AndroidChannelBuilder", "Couldn't cast OkHttpChannelProvider to ManagedChannelProvider", e2);
        }
    }

    public C0411h5(nt1 nt1Var) {
        this.f4830v = nt1Var;
    }

    @Override // p000.rr0
    /* JADX INFO: renamed from: I */
    public final v41 mo3611I() {
        return this.f4830v;
    }

    @Override // p000.rr0, p000.v41
    /* JADX INFO: renamed from: f */
    public final ah1 mo3612f() {
        return new C0374g5(this.f4830v.mo3612f(), this.f4831w);
    }
}
