package p000;

import android.graphics.Rect;
import android.text.StaticLayout;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: renamed from: pm */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnLayoutChangeListenerC0730pm implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10379a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f10380b;

    public /* synthetic */ ViewOnLayoutChangeListenerC0730pm(Object obj, int i) {
        this.f10379a = i;
        this.f10380b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        C1095zf c1095zf;
        int i9 = this.f10379a;
        boolean z = false;
        boolean z2 = true;
        Object obj = this.f10380b;
        switch (i9) {
            case 0:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    view.post(new RunnableC0590m1(carouselLayoutManager, 8));
                }
                break;
            case 1:
                C0650no c0650no = (C0650no) obj;
                if (i4 < i8) {
                    c0650no.m5658X();
                }
                break;
            case 2:
                String strM3801e = (String) obj;
                if (i3 - i != i7 - i5) {
                    view.getClass();
                    TextView textView = (TextView) view;
                    int width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
                    if (width > 0) {
                        if (StaticLayout.Builder.obtain(strM3801e, 0, strM3801e.length(), textView.getPaint(), width).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).build().getLineCount() > 3) {
                            int length = strM3801e.length() - 1;
                            int i10 = 0;
                            while (i10 < length) {
                                int i11 = ((i10 + length) + 1) / 2;
                                String strM3801e2 = ho3.m3801e(i11, strM3801e);
                                if (StaticLayout.Builder.obtain(strM3801e2, 0, strM3801e2.length(), textView.getPaint(), width).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).build().getLineCount() <= 3) {
                                    i10 = i11;
                                } else {
                                    length = i11 - 1;
                                }
                            }
                            strM3801e = ho3.m3801e(i10, strM3801e);
                        }
                        if (!mb1.m5298b(textView.getText().toString(), strM3801e)) {
                            textView.post(new bo0(6, textView, strM3801e));
                        }
                        break;
                    }
                }
                break;
            default:
                C0020aj c0020aj = (C0020aj) obj;
                View view2 = c0020aj.f4161x;
                ImageView imageView = c0020aj.f4163z;
                if (imageView.getVisibility() == 0 && (c1095zf = c0020aj.f4141g0) != null) {
                    Rect rect = new Rect();
                    imageView.getDrawingRect(rect);
                    c1095zf.setBounds(rect);
                    c1095zf.m9146h(imageView, null);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c0020aj.f4160w.getLayoutParams();
                int i12 = (i3 - i) + layoutParams.rightMargin + layoutParams.leftMargin;
                int i13 = (i4 - i2) + layoutParams.topMargin + layoutParams.bottomMargin;
                if (c0020aj.f4142h0 == 1 && c0020aj.f4132b0 == -2) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
                    if (c0020aj.f4132b0 == -2 && view2.getMeasuredWidth() != i12) {
                        layoutParams2.width = Math.max(i12, Math.min(c0020aj.f4128W, c0020aj.getMeasuredWidth() - (c0020aj.f4138e0 * 2)));
                        z = true;
                    }
                    if (view2.getMeasuredHeight() < i13) {
                        layoutParams2.height = i13;
                    } else {
                        z2 = z;
                    }
                    if (z2) {
                        view2.setLayoutParams(layoutParams2);
                    }
                    break;
                }
                break;
        }
    }
}
