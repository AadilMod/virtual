package p000;

import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jz0 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6458a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ tt0 f6459b;

    public /* synthetic */ jz0(tt0 tt0Var, int i) {
        this.f6458a = i;
        this.f6459b = tt0Var;
    }

    @Override // p000.tt0
    public final Object invoke() {
        int i = this.f6458a;
        fu2 fu2Var = fu2.f4218a;
        tt0 tt0Var = this.f6459b;
        switch (i) {
            case 0:
                tt0Var.invoke();
                return fu2Var;
            case 1:
                tt0Var.invoke();
                return fu2Var;
            case 2:
                tt0Var.invoke();
                return fu2Var;
            default:
                try {
                    return (List) tt0Var.invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return hf0.f4949a;
                }
        }
    }
}
