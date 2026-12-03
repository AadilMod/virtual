package p000;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class v80 {

    /* JADX INFO: renamed from: a */
    public final Executor f13196a;

    /* JADX INFO: renamed from: b */
    public final xz1 f13197b;

    /* JADX INFO: renamed from: c */
    public final byte[] f13198c;

    /* JADX INFO: renamed from: d */
    public final File f13199d;

    /* JADX INFO: renamed from: e */
    public final String f13200e;

    /* JADX INFO: renamed from: f */
    public boolean f13201f = false;

    /* JADX INFO: renamed from: g */
    public w80[] f13202g;

    /* JADX INFO: renamed from: h */
    public byte[] f13203h;

    public v80(AssetManager assetManager, Executor executor, xz1 xz1Var, String str, File file) {
        byte[] bArr;
        this.f13196a = executor;
        this.f13197b = xz1Var;
        this.f13200e = str;
        this.f13199d = file;
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            switch (i) {
                case 24:
                case 25:
                    bArr = f40.f3773p;
                    break;
                case 26:
                    bArr = f40.f3772o;
                    break;
                case 27:
                    bArr = f40.f3771n;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = f40.f3770m;
                    break;
                default:
                    bArr = null;
                    break;
            }
        } else {
            bArr = f40.f3769l;
        }
        this.f13198c = bArr;
    }

    /* JADX INFO: renamed from: a */
    public final FileInputStream m7939a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null) {
                return null;
            }
            message.contains("compressed");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7940b(int i, Serializable serializable) {
        this.f13196a.execute(new RunnableC0516k1(this, i, 4, serializable));
    }
}
