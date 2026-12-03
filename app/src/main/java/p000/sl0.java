package p000;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class sl0 extends pl0 {

    /* JADX INFO: renamed from: b */
    public boolean f12042b;

    /* JADX INFO: renamed from: c */
    public File[] f12043c;

    /* JADX INFO: renamed from: d */
    public int f12044d;

    @Override // p000.ul0
    /* JADX INFO: renamed from: a */
    public final File mo6790a() {
        boolean z = this.f12042b;
        File file = this.f12852a;
        if (!z) {
            this.f12042b = true;
            return file;
        }
        File[] fileArr = this.f12043c;
        if (fileArr != null && this.f12044d >= fileArr.length) {
            return null;
        }
        if (fileArr == null) {
            File[] fileArrListFiles = file.listFiles();
            this.f12043c = fileArrListFiles;
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return null;
            }
        }
        File[] fileArr2 = this.f12043c;
        fileArr2.getClass();
        int i = this.f12044d;
        this.f12044d = i + 1;
        return fileArr2[i];
    }
}
