package p000;

import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public final class qf2 {

    /* JADX INFO: renamed from: i */
    public static final int[] f10889i = new int[3];

    /* JADX INFO: renamed from: j */
    public static final float[] f10890j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k */
    public static final int[] f10891k = new int[4];

    /* JADX INFO: renamed from: l */
    public static final float[] f10892l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a */
    public final Paint f10893a;

    /* JADX INFO: renamed from: b */
    public final Paint f10894b;

    /* JADX INFO: renamed from: c */
    public final Paint f10895c;

    /* JADX INFO: renamed from: d */
    public final int f10896d;

    /* JADX INFO: renamed from: e */
    public final int f10897e;

    /* JADX INFO: renamed from: f */
    public final int f10898f;

    /* JADX INFO: renamed from: g */
    public final Path f10899g = new Path();

    /* JADX INFO: renamed from: h */
    public final Paint f10900h;

    public qf2() {
        Paint paint = new Paint();
        this.f10900h = paint;
        Paint paint2 = new Paint();
        this.f10893a = paint2;
        this.f10896d = AbstractC0997ws.m8325d(-16777216, 68);
        this.f10897e = AbstractC0997ws.m8325d(-16777216, 20);
        this.f10898f = AbstractC0997ws.m8325d(-16777216, 0);
        paint2.setColor(this.f10896d);
        paint.setColor(0);
        Paint paint3 = new Paint(4);
        this.f10894b = paint3;
        paint3.setStyle(Paint.Style.FILL);
        this.f10895c = new Paint(paint3);
    }
}
