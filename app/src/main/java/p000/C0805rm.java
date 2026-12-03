package p000;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import com.aadil.virtual.R;
import com.google.android.material.carousel.CarouselLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: rm */
/* JADX INFO: loaded from: classes.dex */
public final class C0805rm extends y42 {

    /* JADX INFO: renamed from: a */
    public final Paint f11595a;

    /* JADX INFO: renamed from: b */
    public final List f11596b;

    public C0805rm() {
        Paint paint = new Paint();
        this.f11595a = paint;
        this.f11596b = Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
    }

    @Override // p000.y42
    /* JADX INFO: renamed from: a */
    public final void mo5877a(Canvas canvas, RecyclerView recyclerView) {
        int iM942F;
        Canvas canvas2;
        int iM940D;
        float dimension = recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width);
        Paint paint = this.f11595a;
        paint.setStrokeWidth(dimension);
        Iterator it = this.f11596b.iterator();
        while (it.hasNext()) {
            ((ra1) it.next()).getClass();
            ThreadLocal threadLocal = AbstractC0997ws.f14032a;
            float f = 1.0f - 0.0f;
            paint.setColor(Color.argb((int) ((Color.alpha(-16776961) * 0.0f) + (Color.alpha(-65281) * f)), (int) ((Color.red(-16776961) * 0.0f) + (Color.red(-65281) * f)), (int) ((Color.green(-16776961) * 0.0f) + (Color.green(-65281) * f)), (int) ((Color.blue(-16776961) * 0.0f) + (Color.blue(-65281) * f))));
            int iM941E = 0;
            if (((CarouselLayoutManager) recyclerView.getLayoutManager()).m1594E0()) {
                C0842sm c0842sm = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f2099q;
                switch (c0842sm.f12053b) {
                    case 0:
                        break;
                    default:
                        iM941E = c0842sm.f12054c.m943G();
                        break;
                }
                float f2 = iM941E;
                C0842sm c0842sm2 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f2099q;
                switch (c0842sm2.f12053b) {
                    case 0:
                        iM940D = c0842sm2.f12054c.f1168o;
                        break;
                    default:
                        CarouselLayoutManager carouselLayoutManager = c0842sm2.f12054c;
                        iM940D = carouselLayoutManager.f1168o - carouselLayoutManager.m940D();
                        break;
                }
                float f3 = iM940D;
                canvas2 = canvas;
                canvas2.drawLine(0.0f, f2, 0.0f, f3, paint);
            } else {
                C0842sm c0842sm3 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f2099q;
                switch (c0842sm3.f12053b) {
                    case 0:
                        iM941E = c0842sm3.f12054c.m941E();
                        break;
                }
                float f4 = iM941E;
                C0842sm c0842sm4 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f2099q;
                switch (c0842sm4.f12053b) {
                    case 0:
                        CarouselLayoutManager carouselLayoutManager2 = c0842sm4.f12054c;
                        iM942F = carouselLayoutManager2.f1167n - carouselLayoutManager2.m942F();
                        break;
                    default:
                        iM942F = c0842sm4.f12054c.f1167n;
                        break;
                }
                canvas2 = canvas;
                canvas2.drawLine(f4, 0.0f, iM942F, 0.0f, paint);
            }
            canvas = canvas2;
        }
    }
}
