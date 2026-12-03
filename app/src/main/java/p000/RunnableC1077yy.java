package p000;

import android.content.Context;
import java.io.File;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: renamed from: yy */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1077yy implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15169a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f15170b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15171c;

    public /* synthetic */ RunnableC1077yy(int i, Object obj, boolean z) {
        this.f15169a = i;
        this.f15171c = obj;
        this.f15170b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15169a) {
            case 0:
                Context context = (Context) this.f15171c;
                boolean z = this.f15170b;
                File file = C0661nz.f8742a;
                context.getClass();
                File filesDir = context.getFilesDir();
                filesDir.getClass();
                C0661nz.m5711I(filesDir, "autoUpload", Boolean.valueOf(z));
                if (!z) {
                    Iterator it = AbstractC0654ns.m5682E("pending", "active", "launch").iterator();
                    while (it.hasNext()) {
                        File[] fileArrListFiles = C0661nz.m5734k(filesDir, (String) it.next()).listFiles();
                        if (fileArrListFiles == null) {
                            fileArrListFiles = new File[0];
                        }
                        for (File file2 : fileArrListFiles) {
                            file2.delete();
                        }
                    }
                }
                C0661nz.m5725b(filesDir, "\n===== Auto crash reports " + (z ? "ON" : "OFF") + " " + new Date() + " =====\n");
                break;
            default:
                qo0 qo0Var = (qo0) this.f15171c;
                boolean z2 = this.f15170b;
                File file3 = C0661nz.f8742a;
                C0661nz.m5715M(qo0Var.f11070b, z2);
                break;
        }
    }
}
