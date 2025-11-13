package com.web.base.pages;

import com.web.base.pageElement.BeinButton;
import com.web.base.pageElement.BeinTextBox;
import com.web.base.pageElement.PageElementModel;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class AgodaHomePage extends BaseMasterPage {
    private static final Log log = LogFactory.getLog(AgodaHomePage.class);
    private static AgodaHomePage instance;

    // Singleton
    public static synchronized AgodaHomePage getInstance() {
        if (instance == null)
            instance = new AgodaHomePage();
        return instance;
    }

    // Elementler (selector'ları sen dolduracaksın, Agoda DOM'a bakarak)
    private static BeinTextBox TXT_Destination =
            new BeinTextBox(PageElementModel.selectorNames.ID, "textInput");
    private static BeinButton BTN_DestinationInput =
            new BeinButton(PageElementModel.selectorNames.CLASS_NAME, "Box-sc-kv6pi1-0 sc-kLgntA gGiMIZ bpbISf IconBox IconBox--autocomplete");



    private static BeinButton BTN_SelectCityFromDropdown =
            new BeinButton(PageElementModel.selectorNames.XPATH,
                    "//li[@data-text='Antalya']");


    private static BeinButton BTN_CheckIn =
            new BeinButton(PageElementModel.selectorNames.XPATH, "button[data-testid='datePicker-checkIn']");
    private static BeinButton BTN_CheckOut =
            new BeinButton(PageElementModel.selectorNames.XPATH, "button[data-testid='datePicker-checkOut']");

    private static BeinButton BTN_Guests =
            new BeinButton(PageElementModel.selectorNames.XPATH, "button[data-testid='occupancy-config']");
    private static BeinButton BTN_Search =
            new BeinButton(PageElementModel.selectorNames.XPATH, "button[type='submit']");

    private static BeinButton BTN_CheckInJuly1 =
            new BeinButton(
                    PageElementModel.selectorNames.XPATH,
                    "//div[@class='PriceSurgePicker-Day__container PriceSurgePicker-Day__container--checkIn PriceSurgePicker-Day__container--selected PriceSurgePicker-Day__container--wide']/div[@class='PriceSurgePicker-Day__circle PriceSurgePicker-Day__circle--filled PriceSurgePicker-Day__circle--selected PriceSurgePicker-Day__circle--wide']"
            );
    private static BeinButton BTN_CheckOutJuly6 =
            new BeinButton(
                    PageElementModel.selectorNames.XPATH,
                    "//div[@class='PriceSurgePicker-Day__container PriceSurgePicker-Day__container--checkOut PriceSurgePicker-Day__container--selected PriceSurgePicker-Day__container--wide']/div[@class='PriceSurgePicker-Day__circle PriceSurgePicker-Day__circle--filled PriceSurgePicker-Day__circle--selected PriceSurgePicker-Day__circle--wide']"
            );

    public void selectAntalyaFromDropdown() {
        BTN_SelectCityFromDropdown.waitUntilVisibleAndClick();
    }

    public void setDestination(String city) {
        log.info("Setting destination: " + city);

        // 1) Önce input'a tıkla
        BTN_DestinationInput.waitUntilVisibleAndClick();

        // 2) Sonra yaz
        TXT_Destination.waitUntilVisibleAndType(city, 10);

        // 3) Dropdown’dan Antalya’yı seç
        BTN_SelectCityFromDropdown.waitUntilVisibleAndClick();
    }







    public void setDates(String checkIn, String checkOut) {
        log.info("Setting dates: " + checkIn + " - " + checkOut);

        // Takvim zaten açılmış oluyor, yine de garanti olsun diye:
        // BTN_CheckIn.waitUntilVisibleAndClick();

        // Check-in günü → 1 Temmuz
        BTN_CheckInJuly1.waitUntilVisibleAndClick();

        // Check-out günü → 6 Temmuz
        BTN_CheckOutJuly6.waitUntilVisibleAndClick();
    }


    public void setGuests(int adults, int children, int childAge) {
        log.info("Setting guests: adults=" + adults + ", children=" + children + ", childAge=" + childAge);
        BTN_Guests.click();
        // Adults +/-, children +/-, çocuk yaşı dropdown'u için BeinButton/BeinSelect kullan
    }

    public void clickSearch() {
        log.info("Click Search");
        BTN_Search.click();
    }
}
