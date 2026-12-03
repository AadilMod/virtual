package p000;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pt1 implements c60, rq0, OnFailureListener, InterfaceC0057b4, dq2, ks2, InterfaceC0813ru {

    /* JADX INFO: renamed from: b */
    public static final pt1 f10496b = new pt1(18);

    /* JADX INFO: renamed from: c */
    public static final pt1 f10497c = new pt1(19);

    /* JADX INFO: renamed from: d */
    public static final pt1 f10498d = new pt1(20);

    /* JADX INFO: renamed from: e */
    public static final pt1 f10499e = new pt1(21);

    /* JADX INFO: renamed from: f */
    public static final pt1 f10500f = new pt1(22);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10501a;

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m6570b() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m6571c(int i, String str) {
        throw new IllegalStateException((str + i).toString());
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m6572d(Object obj, Object obj2, Object obj3, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(obj3);
        throw new IllegalStateException(sb.toString(), th);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m6573e(Object obj, Object obj2, String str) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m6574f(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m6575i(String str) {
        throw new RuntimeException(str);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m6576j(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException(str + obj + obj2 + obj3);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m6577k(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m6578l() {
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m6579m(Object obj, Object obj2, String str) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m6580n(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m6581o(String str) {
        throw new IllegalArgumentException(str);
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m6582p(Object obj, Object obj2, String str) {
        throw new C0961vt(str + obj + obj2, 2);
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m6583r(Object obj, String str) throws FileNotFoundException {
        throw new FileNotFoundException(str + obj);
    }

    @Override // p000.c60
    /* JADX INFO: renamed from: a */
    public void mo918a(d12 d12Var) {
    }

    @Override // p000.ks2
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // p000.InterfaceC0057b4
    /* JADX INFO: renamed from: g */
    public void mo892g(Object obj) {
        ((C0005a4) obj).getClass();
    }

    @Override // p000.rq0
    /* JADX INFO: renamed from: h */
    public void mo5495h() {
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        switch (this.f10501a) {
            case 4:
                exc.getClass();
                File file = C0661nz.f8742a;
                File file2 = C0661nz.f8742a;
                if (file2 != null) {
                    C0661nz.m5721S(file2, "PUSH", "Could not subscribe to topic 'all'", exc);
                    break;
                }
                break;
            default:
                exc.getClass();
                File file3 = C0661nz.f8742a;
                File file4 = C0661nz.f8742a;
                if (file4 != null) {
                    C0661nz.m5721S(file4, "SERVER", "Could not save the user profile", exc);
                    break;
                }
                break;
        }
    }

    @Override // p000.InterfaceC0813ru
    /* JADX INFO: renamed from: q */
    public Object mo167q(C0865t7 c0865t7) {
        switch (this.f10501a) {
            case 25:
                return TransportRegistrar.lambda$getComponents$0(c0865t7);
            case 26:
                return TransportRegistrar.lambda$getComponents$1(c0865t7);
            default:
                return TransportRegistrar.lambda$getComponents$2(c0865t7);
        }
    }

    public /* synthetic */ pt1(int i) {
        this.f10501a = i;
    }
}
