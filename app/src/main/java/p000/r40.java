package p000;

import android.content.pm.PackageManager;
import android.content.pm.Signature;

/* JADX INFO: loaded from: classes.dex */
public final class r40 extends po2 {
    @Override // p000.po2
    /* JADX INFO: renamed from: E */
    public final Signature[] mo6539E(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
