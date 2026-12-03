package p000;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class ql0 extends pl0 {

    /* JADX INFO: renamed from: b */
    public boolean f11036b;

    /* JADX INFO: renamed from: c */
    public File[] f11037c;

    /* JADX INFO: renamed from: d */
    public int f11038d;

    /* JADX INFO: renamed from: e */
    public boolean f11039e;

    @Override // p000.ul0
    /* JADX INFO: renamed from: a */
    public final File mo6790a() {
        boolean z = this.f11039e;
        File file = this.f12852a;
        if (!z && this.f11037c == null) {
            File[] fileArrListFiles = file.listFiles();
            this.f11037c = fileArrListFiles;
            if (fileArrListFiles == null) {
                this.f11039e = true;
            }
        }
        File[] fileArr = this.f11037c;
        if (fileArr == null || this.f11038d >= fileArr.length) {
            if (this.f11036b) {
                return null;
            }
            this.f11036b = true;
            return file;
        }
        fileArr.getClass();
        int i = this.f11038d;
        this.f11038d = i + 1;
        return fileArr[i];
    }
}
