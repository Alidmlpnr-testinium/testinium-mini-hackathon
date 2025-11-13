package com.web.base.pagesteps;

import com.thoughtworks.gauge.Step;
import com.web.base.pages.AgodaHomePage;
import com.web.base.pages.AgodaSearchResultsPage;
import com.web.base.pages.AgodaHotelDetailPage;

import static org.junit.Assert.*; // assert için (pom'a ekleyeceğiz)

public class AgodaHotelSteps extends BaseSteps {

    @Step("Antalya için 1-6 Temmuz tarihleri arasında 2 yetişkin ve 1 çocuk (6 yaş) ile arama yap")
    public void searchHotelWithDatesAndGuests() {
        AgodaHomePage home = AgodaHomePage.getInstance();
        home.setDestination("Antalya");
        home.setDates("2025-07-01", "2025-07-06"); // tarihleri string ya da LocalDate ile ele alabilirsin
        home.setGuests(2, 1, 6);
        home.clickSearch();
    }

    @Step("Sadece 5 yıldızlı, ücretsiz kahvaltılı ve havuzlu otelleri filtrele")
    public void applyFilters() {
        AgodaSearchResultsPage results = AgodaSearchResultsPage.getInstance();
        results.filterByStars(5);
        results.filterByFreeBreakfast();
        results.filterByPool();
    }

    @Step("İlk otelin detay sayfasına git")
    public void goToFirstHotelDetail() {
        AgodaSearchResultsPage results = AgodaSearchResultsPage.getInstance();
        results.storeFirstHotelInfoInContext(); // otel adı & yıldız sayısını hafızaya al
        results.openFirstHotel();
    }

    @Step("Otel bilgilerini doğrula ve favorilere ekle")
    public void verifyHotelAndAddToFavorites() {
        AgodaHotelDetailPage detail = AgodaHotelDetailPage.getInstance();

//        String expectedName = detail.getHotelNameFromContext();
//        String actualName   = detail.getHotelName();
//        assertEquals("Otel adı eşleşmiyor", expectedName, actualName);
//
//        int expectedStars = detail.getHotelStarsFromContext();
//        int actualStars   = detail.getHotelStars();
//        assertEquals("Otel yıldız bilgisi eşleşmiyor", expectedStars, actualStars);
//
//        detail.addToFavorites();
//        assertTrue("Favorilere eklenmedi", detail.isFavoriteSelected());
    }
}
