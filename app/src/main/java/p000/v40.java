package p000;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v40 implements InterfaceC0813ru {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13136a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ d22 f13137b;

    public /* synthetic */ v40(d22 d22Var, int i) {
        this.f13136a = i;
        this.f13137b = d22Var;
    }

    @Override // p000.InterfaceC0813ru
    /* JADX INFO: renamed from: q */
    public final Object mo167q(C0865t7 c0865t7) {
        int i = this.f13136a;
        d22 d22Var = this.f13137b;
        switch (i) {
            case 0:
                return new x40((Context) c0865t7.mo5687a(Context.class), ((hm0) c0865t7.mo5687a(hm0.class)).m3765g(), c0865t7.mo5689c(d22.m2178a(w11.class)), c0865t7.mo5690d(b60.class), (Executor) c0865t7.mo5693g(d22Var));
            default:
                return FirebaseMessagingRegistrar.lambda$getComponents$0(d22Var, c0865t7);
        }
    }
}
