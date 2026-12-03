package p000;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class n90 implements fo1, q90 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8297a;

    /* JADX INFO: renamed from: b */
    public final Context f8298b;

    public /* synthetic */ n90(Context context, int i) {
        this.f8297a = i;
        this.f8298b = context;
    }

    @Override // p000.q90
    /* JADX INFO: renamed from: a */
    public Class mo5575a() {
        return AssetFileDescriptor.class;
    }

    @Override // p000.q90
    /* JADX INFO: renamed from: b */
    public void mo5576b(Object obj) throws IOException {
        ((AssetFileDescriptor) obj).close();
    }

    @Override // p000.q90
    /* JADX INFO: renamed from: c */
    public Object mo5577c(int i, Resources.Theme theme, Resources resources) {
        return resources.openRawResourceFd(i);
    }

    @Override // p000.fo1
    /* JADX INFO: renamed from: s */
    public eo1 mo169s(if2 if2Var) {
        int i = this.f8297a;
        Context context = this.f8298b;
        switch (i) {
            case 0:
                return new C0526kb(context, this);
            case 1:
                return new zk1(context, 2);
            default:
                return new C0526kb(context, if2Var.m4066j(Integer.class, AssetFileDescriptor.class));
        }
    }
}
