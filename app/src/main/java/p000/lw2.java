package p000;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class lw2 {

    /* JADX INFO: renamed from: a */
    public static final Charset f7547a = Charset.forName("US-ASCII");

    static {
        Charset.forName("UTF-8");
    }

    /* JADX INFO: renamed from: a */
    public static void m5199a(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            xv2.m8665h(file, "not a readable directory: ");
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                m5199a(file2);
            }
            if (!file2.delete()) {
                xv2.m8665h(file2, "failed to delete file: ");
                return;
            }
        }
    }
}
