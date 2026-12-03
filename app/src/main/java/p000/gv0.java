package p000;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class gv0 {

    /* JADX INFO: renamed from: a */
    public final ks0 f4699a;

    /* JADX INFO: renamed from: b */
    public final s31 f4700b;

    /* JADX INFO: renamed from: c */
    public final tt0 f4701c;

    /* JADX INFO: renamed from: d */
    public final tt0 f4702d;

    /* JADX INFO: renamed from: e */
    public boolean f4703e;

    /* JADX INFO: renamed from: f */
    public boolean f4704f;

    public gv0(ks0 ks0Var, s31 s31Var, tt0 tt0Var, tt0 tt0Var2) {
        this.f4699a = ks0Var;
        this.f4700b = s31Var;
        this.f4701c = tt0Var;
        this.f4702d = tt0Var2;
    }

    /* JADX INFO: renamed from: a */
    public final void m3520a() {
        if (this.f4703e) {
            return;
        }
        this.f4703e = true;
        hv0 hv0Var = hv0.f5238a;
        hv0.f5240c = false;
        Context applicationContext = this.f4699a.getApplicationContext();
        applicationContext.getClass();
        try {
            File filesDir = applicationContext.getFilesDir();
            filesDir.getClass();
            new File(new File(filesDir, "dev"), "access.grant").delete();
        } catch (Throwable unused) {
        }
        this.f4702d.invoke();
    }

    /* JADX INFO: renamed from: b */
    public final void m3521b(long j) {
        if (this.f4703e) {
            return;
        }
        this.f4703e = true;
        hv0 hv0Var = hv0.f5238a;
        hv0.f5240c = false;
        Context applicationContext = this.f4699a.getApplicationContext();
        applicationContext.getClass();
        b40.INSTANCE.getClass();
        long jM902j = b40.m902j();
        try {
            File filesDir = applicationContext.getFilesDir();
            filesDir.getClass();
            File file = new File(new File(filesDir, "dev"), "access.grant");
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File file2 = new File(file.getPath() + ".tmp");
            yl0.m8886a0(file2, "until=" + j + "\noffset=" + jM902j + "\nwall=" + System.currentTimeMillis() + "\n");
            if (!file2.renameTo(file)) {
                yl0.m8886a0(file, yl0.m8885Z(file2));
                file2.delete();
            }
        } catch (Throwable th) {
            File file3 = C0661nz.f8742a;
            File file4 = C0661nz.f8742a;
            if (file4 != null) {
                C0661nz.m5721S(file4, "LAUNCH", "Could not save the access grant", th);
            }
        }
        this.f4701c.invoke();
    }
}
