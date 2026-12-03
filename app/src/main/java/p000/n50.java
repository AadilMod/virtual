package p000;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;

/* JADX INFO: loaded from: classes.dex */
public final class n50 implements ImageDecoder$OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a */
    public final l11 f8211a = l11.m4913a();

    /* JADX INFO: renamed from: b */
    public final int f8212b;

    /* JADX INFO: renamed from: c */
    public final int f8213c;

    /* JADX INFO: renamed from: d */
    public final h40 f8214d;

    /* JADX INFO: renamed from: e */
    public final gc0 f8215e;

    /* JADX INFO: renamed from: f */
    public final boolean f8216f;

    /* JADX INFO: renamed from: g */
    public final jz1 f8217g;

    public n50(int i, int i2, xu1 xu1Var) {
        this.f8212b = i;
        this.f8213c = i2;
        this.f8214d = (h40) xu1Var.m8648c(ic0.f5462f);
        this.f8215e = (gc0) xu1Var.m8648c(gc0.f4439g);
        uu1 uu1Var = ic0.f5465i;
        this.f8216f = xu1Var.m8648c(uu1Var) != null && ((Boolean) xu1Var.m8648c(uu1Var)).booleanValue();
        this.f8217g = (jz1) xu1Var.m8648c(ic0.f5463g);
    }

    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        boolean z = this.f8216f;
        l11 l11Var = this.f8211a;
        int width = this.f8212b;
        int height = this.f8213c;
        if (l11Var.m4915c(width, height, z, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f8214d == h40.f4825b) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new m50());
        Size size = imageInfo.getSize();
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fM3332b = this.f8215e.m3332b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fM3332b);
        int iRound2 = Math.round(fM3332b * size.getHeight());
        if (Log.isLoggable("ImageDecoder", 2)) {
            size.getWidth();
            size.getHeight();
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        jz1 jz1Var = this.f8217g;
        if (jz1Var != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((jz1Var == jz1.f6460a && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else if (i >= 26) {
                ColorSpace.Named unused = ColorSpace.Named.SRGB;
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }
}
