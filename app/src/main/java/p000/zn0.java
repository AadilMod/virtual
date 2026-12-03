package p000;

import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes.dex */
public final class zn0 extends sr0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC0772qq[] f15653a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Task f15654b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ao0 f15655c;

    public zn0(ao0 ao0Var, AbstractC0772qq[] abstractC0772qqArr, Task task) {
        this.f15655c = ao0Var;
        this.f15653a = abstractC0772qqArr;
        this.f15654b = task;
    }

    @Override // p000.sr0, p000.AbstractC0772qq
    /* JADX INFO: renamed from: b */
    public final void mo4979b() {
        if (this.f15653a[0] != null) {
            super.mo4979b();
            return;
        }
        this.f15654b.addOnSuccessListener(this.f15655c.f888a.f13803a, new qm0(6));
    }

    @Override // p000.sr0
    /* JADX INFO: renamed from: f */
    public final AbstractC0772qq mo3389f() {
        AbstractC0772qq[] abstractC0772qqArr = this.f15653a;
        iw2.m4271v(abstractC0772qqArr[0] != null, "ClientCall used before onOpen() callback", new Object[0]);
        return abstractC0772qqArr[0];
    }
}
