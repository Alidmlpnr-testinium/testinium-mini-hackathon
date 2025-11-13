package com.web.base.pages;

import com.web.base.backend.BaseAutomationContext;
import com.web.base.backend.ContextKeys;
import com.web.base.pageElement.BeinButton;
import com.web.base.pageElement.BeinLabel;
import com.web.base.pageElement.PageElementModel;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class AgodaHotelDetailPage extends BaseMasterPage {
    private static final Log log = LogFactory.getLog(AgodaHotelDetailPage.class);
    private static AgodaHotelDetailPage instance;

    public static synchronized AgodaHotelDetailPage getInstance() {
        if (instance == null)
            instance = new AgodaHotelDetailPage();
        return instance;
    }

    private static BeinLabel LBL_HotelName =
            new BeinLabel(PageElementModel.selectorNames.XPATH, "h1[data-testid='hotel-name']");
    private static BeinLabel LBL_HotelStars =
            new BeinLabel(PageElementModel.selectorNames.XPATH, ".RatingStar .IconStar"); // örnek
    private static BeinButton BTN_Favorite =
            new BeinButton(PageElementModel.selectorNames.XPATH, "button[data-testid='favorite-button']");

    public String getHotelName() {
        return LBL_HotelName.getText();
    }

    public int getHotelStars() {
        // sayfa üzerindeki yıldız ikon sayısına göre veya text'e göre parse
        return 5; // şimdilik placeholder
    }

//    public String getHotelNameFromContext() {
//        //return (String) BaseAutomationContext.getContextValue(ContextKeys.HOTEL_NAME);
//    }
//
//    public int getHotelStarsFromContext() {
//        //Object val = BaseAutomationContext.getContextValue(ContextKeys.HOTEL_STARS);
//        //return val == null ? 0 : (Integer) val;
//    }

    public void addToFavorites() {
        BTN_Favorite.waitUntilVisibleAndClick();
    }

    public boolean isFavoriteSelected() {
        // Favori ikonu dolu mu, aria-pressed="true" mı, class değişiyor mu ona göre kontrol
        return true; // şimdilik placeholder
    }
}
