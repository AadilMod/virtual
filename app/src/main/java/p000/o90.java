package p000;

import android.content.Context;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class o90 implements fo1, q90, ky0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8899a;

    /* JADX INFO: renamed from: b */
    public final Context f8900b;

    public /* synthetic */ o90(Context context, int i) {
        this.f8899a = i;
        this.f8900b = context;
    }

    @Override // p000.q90
    /* JADX INFO: renamed from: a */
    public Class mo5575a() {
        return InputStream.class;
    }

    @Override // p000.q90
    /* JADX INFO: renamed from: b */
    public void mo5576b(Object obj) throws IOException {
        ((InputStream) obj).close();
    }

    @Override // p000.q90
    /* JADX INFO: renamed from: c */
    public Object mo5577c(int i, Resources.Theme theme, Resources resources) {
        return resources.openRawResource(i);
    }

    @Override // p000.ky0
    public Object get() {
        return (ConnectivityManager) this.f8900b.getSystemService("connectivity");
    }

    @Override // p000.fo1
    /* JADX INFO: renamed from: s */
    public eo1 mo169s(if2 if2Var) {
        int i = this.f8899a;
        Context context = this.f8900b;
        switch (i) {
            case 0:
                return new C0526kb(context, this);
            default:
                return new zk1(context, 0);
        }
    }
}
