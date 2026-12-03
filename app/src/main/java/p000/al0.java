package p000;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class al0 implements h20 {

    /* JADX INFO: renamed from: a */
    public final String f320a;

    /* JADX INFO: renamed from: b */
    public final AssetManager f321b;

    /* JADX INFO: renamed from: c */
    public Object f322c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f323d;

    public al0(AssetManager assetManager, String str, int i) {
        this.f323d = i;
        this.f321b = assetManager;
        this.f320a = str;
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: a */
    public final Class mo249a() {
        switch (this.f323d) {
            case 0:
                return AssetFileDescriptor.class;
            default:
                return InputStream.class;
        }
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: d */
    public final void mo250d() {
        Object obj = this.f322c;
        if (obj == null) {
            return;
        }
        try {
            switch (this.f323d) {
                case 0:
                    ((AssetFileDescriptor) obj).close();
                    break;
                default:
                    ((InputStream) obj).close();
                    break;
            }
        } catch (IOException unused) {
        }
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: e */
    public final void mo251e(oz1 oz1Var, g20 g20Var) {
        Object objOpenFd;
        try {
            AssetManager assetManager = this.f321b;
            String str = this.f320a;
            switch (this.f323d) {
                case 0:
                    objOpenFd = assetManager.openFd(str);
                    break;
                default:
                    objOpenFd = assetManager.open(str);
                    break;
            }
            this.f322c = objOpenFd;
            g20Var.mo878f(objOpenFd);
        } catch (IOException e) {
            Log.isLoggable("AssetPathFetcher", 3);
            g20Var.mo877c(e);
        }
    }

    @Override // p000.h20
    /* JADX INFO: renamed from: g */
    public final int mo252g() {
        return 1;
    }

    @Override // p000.h20
    public final void cancel() {
    }
}
