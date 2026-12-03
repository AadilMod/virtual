package p000;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class ut2 extends ReplacementSpan {

    /* JADX INFO: renamed from: b */
    public final tt2 f12989b;

    /* JADX INFO: renamed from: e */
    public TextPaint f12992e;

    /* JADX INFO: renamed from: a */
    public final Paint.FontMetricsInt f12988a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c */
    public short f12990c = -1;

    /* JADX INFO: renamed from: d */
    public float f12991d = 1.0f;

    public ut2(tt2 tt2Var) {
        by0.m1241f(tt2Var, "rasterizer cannot be null");
        this.f12989b = tt2Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i, i2, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.f12992e;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.f12992e = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        characterStyle.updateDrawState(textPaint);
                    }
                } else if (paint instanceof TextPaint) {
                    textPaint = (TextPaint) paint;
                }
            } else if (paint instanceof TextPaint) {
                textPaint = (TextPaint) paint;
            }
        } else if (paint instanceof TextPaint) {
            textPaint = (TextPaint) paint;
        }
        TextPaint textPaint3 = textPaint;
        if (textPaint3 != null && textPaint3.bgColor != 0) {
            int color = textPaint3.getColor();
            Paint.Style style = textPaint3.getStyle();
            textPaint3.setColor(textPaint3.bgColor);
            textPaint3.setStyle(Paint.Style.FILL);
            canvas.drawRect(f, i3, f + this.f12990c, i5, textPaint3);
            textPaint3.setStyle(style);
            textPaint3.setColor(color);
        }
        je0.m4466a().getClass();
        float f2 = i4;
        Paint paint2 = textPaint3;
        if (textPaint3 == null) {
            paint2 = paint;
        }
        tt2 tt2Var = this.f12989b;
        if2 if2Var = tt2Var.f12530b;
        Typeface typeface = (Typeface) if2Var.f5509e;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) if2Var.f5507c, tt2Var.f12529a * 2, 2, f, f2, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f12988a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        tt2 tt2Var = this.f12989b;
        jn1 jn1VarM7594b = tt2Var.m7594b();
        int iM627b = jn1VarM7594b.m627b(14);
        this.f12991d = fAbs / (iM627b != 0 ? ((ByteBuffer) jn1VarM7594b.f949d).getShort(iM627b + jn1VarM7594b.f946a) : (short) 0);
        jn1 jn1VarM7594b2 = tt2Var.m7594b();
        int iM627b2 = jn1VarM7594b2.m627b(14);
        if (iM627b2 != 0) {
            ((ByteBuffer) jn1VarM7594b2.f949d).getShort(iM627b2 + jn1VarM7594b2.f946a);
        }
        jn1 jn1VarM7594b3 = tt2Var.m7594b();
        int iM627b3 = jn1VarM7594b3.m627b(12);
        short s = (short) ((iM627b3 != 0 ? ((ByteBuffer) jn1VarM7594b3.f949d).getShort(iM627b3 + jn1VarM7594b3.f946a) : (short) 0) * this.f12991d);
        this.f12990c = s;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s;
    }
}
