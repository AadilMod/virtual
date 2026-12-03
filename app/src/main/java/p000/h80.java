package p000;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h80 implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4861a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4862b;

    public /* synthetic */ h80(Object obj, int i) {
        this.f4861a = i;
        this.f4862b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.f4861a;
        Object obj = this.f4862b;
        switch (i) {
            case 0:
                ((s80) obj).f11866h0 = null;
                break;
            default:
                hv0.f5239b.post(new RunnableC0590m1((gv0) obj, 20));
                break;
        }
    }
}
