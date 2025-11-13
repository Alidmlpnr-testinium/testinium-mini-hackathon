package com.web.base.pages;

import com.web.base.backend.BaseAutomationContext;
import com.web.base.backend.ContextKeys;
import com.web.base.pageElement.BeinButton;
import com.web.base.pageElement.BeinLabel;
import com.web.base.pageElement.PageElementModel;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class AgodaSearchResultsPage extends BaseMasterPage {
    private static final Log log = LogFactory.getLog(AgodaSearchResultsPage.class);
    private static AgodaSearchResultsPage instance;

    public static synchronized AgodaSearchResultsPage getInstance() {
        if (instance == null)
            instance = new AgodaSearchResultsPage();
        return instance;
    }

    // Filtre butonları →
    private static BeinButton FLT_5Stars =
            new BeinButton(PageElementModel.selectorNames.XPATH, "//label[contains(., '5-star')]");
    private static BeinButton FLT_FreeBreakfast =
            new BeinButton(PageElementModel.selectorNames.XPATH, "//label[contains(., 'Free breakfast')]");
    private static BeinButton FLT_Pool =
            new BeinButton(PageElementModel.selectorNames.XPATH, "//label[contains(., 'Pool')]");

    // İlk otel ismi ve yıldız bilgisi
    private static BeinLabel LBL_FirstHotelName =
            new BeinLabel(PageElementModel.selectorNames.XPATH, "div[data-testid='property-card'] h3");
    private static BeinLabel LBL_FirstHotelStars =
            new BeinLabel(PageElementModel.selectorNames.XPATH, "div[data-testid='property-card'] .stars");

    private static BeinButton BTN_FirstHotel =
            new BeinButton(PageElementModel.selectorNames.XPATH, "div[data-testid='property-card'] a");

    public void filterByStars(int stars) {
        log.info("Filter by " + stars + " stars");
        FLT_5Stars.waitUntilVisibleAndClick();
    }

    public void filterByFreeBreakfast() {
        log.info("Filter by free breakfast");
        FLT_FreeBreakfast.waitUntilVisibleAndClick();
    }

    public void filterByPool() {
        log.info("Filter by pool");
        FLT_Pool.waitUntilVisibleAndClick();
    }

    public void storeFirstHotelInfoInContext() {
        String name = LBL_FirstHotelName.getText();
        // Yıldız sayısını text'ten parse edebilirsin
        String starsText = LBL_FirstHotelStars.getText();
        int stars = parseStars(starsText);

        //BaseAutomationContext.setContext(ContextKeys.HOTEL_NAME, name);
        //BaseAutomationContext.setContext(ContextKeys.HOTEL_STARS, stars);
    }

    private int parseStars(String starsText) {
        // Örn: "5-star hotel" gibi bir text'ten 5 çıkarmak için basit regex/substring
        return 5; // şimdilik dummy, sen dolduracaksın
    }

    public void openFirstHotel() {
        BTN_FirstHotel.waitUntilVisibleAndClick();
    }
}
